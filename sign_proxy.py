"""HTTP 签名代理

Flutter App -> 本服务 -> Frida RPC 签名 -> 转发真实 MTOP -> 返回

启动:
  python sign_proxy.py
  (需天猫校园 App + frida-server 运行中)

用法 (Flutter):
  GET http://<电脑IP>:9999/mtop?api=mtop.tmall.campus.xxx&data={...}
  返回: MTOP 响应 JSON
"""
import frida
import subprocess
import time
import json
import threading
import urllib.parse
import urllib.request
from http.server import BaseHTTPRequestHandler, HTTPServer, ThreadingHTTPServer

# ===== Frida 全局 session/script =====
SCRIPT = None
SESSION = None
# 重连锁: 防止并发请求同时触发 reset
_RESET_LOCK = threading.Lock()

MTOP_GATEWAY = 'https://acs.m.taobao.com'
CASHIER_GATEWAY = 'https://acs-m.confong.cn'
# 登录态兜底值 (抓包获取). 正常运行时 hook_rpc.js 从原版 App XState 实时读
# sid/uid/utdid/deviceId/ttid/appKey (见 getSign 返回的 live dict), 仅在 frida 读不到时 fallback.
UTDID = 'YOUR_UTDID'
SID = 'YOUR_SID'
UID = 'YOUR_UID'
DEVICE_ID = 'YOUR_DEVICE_ID'
TTID = '36324134270422@TmallCampusAndroid_5.5.2'
APP_KEY = '34270422'


def init_frida():
    """加载/重载 frida 脚本 (attach 到原版 App, 读取实时登录态)"""
    global SCRIPT, SESSION
    # detach 旧 session (若有), 避免泄漏
    try:
        if SESSION is not None:
            SESSION.detach()
    except Exception:
        pass
    dev = frida.get_device('YOUR_DEVICE_SERIAL')
    pid = int(subprocess.check_output(
        ['adb', '-s', 'YOUR_DEVICE_SERIAL', 'shell', 'pidof', 'com.tmall.campus.and'],
        text=True, stderr=subprocess.DEVNULL,
    ).strip().split()[0])
    SESSION = dev.attach(pid)
    # 用编译后的脚本
    SCRIPT = SESSION.create_script(open('hook_rpc_compiled.js', encoding='utf-8').read())
    SCRIPT.on('message', lambda m, d: print('[frida]', m.get('payload', m)))
    SCRIPT.load()
    time.sleep(2)
    print('[proxy] Frida 脚本已加载 (pid %d)' % pid)


def _reset_frida():
    """getSign hang 后重连 frida session, 清掉卡死的 JS 队列"""
    global SCRIPT, SESSION
    with _RESET_LOCK:
        print('[proxy] 检测到 getSign hang, 重连 frida...')
        try:
            if SESSION is not None:
                SESSION.detach()
        except Exception:
            pass
        SESSION = None
        SCRIPT = None
        try:
            init_frida()
            print('[proxy] frida 重连完成')
            return True
        except Exception as e:
            print('[proxy] frida 重连失败: %s' % e)
            return False


def get_sign(api, data, ts):
    # frida RPC 有时会 hang (原版 App 被冻结/状态异常), 用线程+超时避免阻塞整个代理
    box = [None]
    def _worker():
        try:
            box[0] = SCRIPT.exports_sync.get_sign(api, data, str(ts))
        except Exception as e:
            box[0] = {'error': str(e)}
    th = threading.Thread(target=_worker, daemon=True)
    th.start()
    th.join(20)  # 20s 超时
    if th.is_alive():
        # hang: 卡住的 frida JS 调用仍占着队列, 必须 detach+重连清掉
        _reset_frida()
        return {'error': 'frida getSign timeout (20s), 已重连; 原版App可能被冻结, 建议保持原版App前台或分屏'}
    return box[0]


def call_mtop(api, data_str, ts, sign, live):
    """转发真实 MTOP 请求

    live: dict 含 sid/uid/utdid/deviceId/ttid (实时从 Frida 读取)
    关键: 必须发 x-devid 头, 否则服务端重算签名时 deviceId 取空 -> FAIL_SYS_ILEGEL_SIGN
    网关分流: 收银台 (mtop.cashierplatform.*) 走 acs-m.confong.cn, 其余走 acs.m.taobao.com
    """
    sid = live['sid']; uid = live['uid']; utdid = live['utdid']
    device_id = live['deviceId']; ttid = live['ttid']
    gateway = CASHIER_GATEWAY if api.startswith('mtop.cashierplatform') else MTOP_GATEWAY
    url = f'{gateway}/gw/{api}/1.0/'
    # data 放 POST body (form-encoded), 避免 GET URL 过长 (submitpay 串可达 10KB+ -> HTTP 431)
    body = 'data=' + urllib.parse.quote(data_str)
    headers = {
        'x-t': str(ts),
        'x-sign': sign,
        'x-appkey': APP_KEY,
        'x-pv': '6.2',
        'x-platform': 'android',
        'x-app-ver': '5.5.2',
        'x-features': '27',
        'x-bx-version': '6.5.90',
        'x-ttid': urllib.parse.quote(ttid, safe=''),
        'x-uid': uid,
        'x-sid': sid,
        'x-utdid': urllib.parse.quote(utdid, safe=''),
        # ⬇⬇ 关键: deviceId 必须通过 x-devid 头提供给服务端 (签名 INPUT 含此字段)
        'x-devid': device_id,
        'x-campus-id': '801476',
        'x-nettype': 'WIFI',
        'x-nq': 'WIFI',
        'x-c-traceid': urllib.parse.quote(utdid, safe='') + str(ts) + '00038113417',
        'a-orange-dq': f'appKey={APP_KEY}&appVersion=5.5.2&clientAppIndexVersion=1120260710111101384',
        'f-refer': 'mtop',
        'x-air-grey': 'true',
        'user-agent': 'MTOPSDK/3.1.1.7 (Android;15;motorola;XT2533-4)',
        'Content-Type': 'application/x-www-form-urlencoded;charset=UTF-8',
        'Accept-Encoding': 'gzip',
    }
    req = urllib.request.Request(url, data=body.encode('utf-8'), headers=headers, method='POST')
    try:
        with urllib.request.urlopen(req, timeout=15) as resp:
            raw = resp.read()
            if resp.headers.get('Content-Encoding') == 'gzip':
                import gzip
                raw = gzip.decompress(raw)
            return raw.decode('utf-8')
    except Exception as e:
        return json.dumps({'error': str(e)})


class Handler(BaseHTTPRequestHandler):
    def do_GET(self):
        parsed = urllib.parse.urlparse(self.path)
        path = parsed.path
        qs = urllib.parse.parse_qs(parsed.query)
        if path.startswith('/gw/'):
            parts = [p for p in path.split('/') if p]
            api = parts[1] if len(parts) > 1 else ''
            data_str = qs.get('data', ['{}'])[0]
            self._process(api, data_str, raw_return=True)
        elif path == '/mtop':
            api = qs.get('api', [''])[0]
            data_str = qs.get('data', ['{}'])[0]
            self._process(api, data_str, raw_return=False)
        else:
            self.send_json({'error': 'use /gw/{api}/{ver}/ 或 /mtop?api=...'})

    def do_POST(self):
        parsed = urllib.parse.urlparse(self.path)
        path = parsed.path
        length = int(self.headers.get('Content-Length', 0) or 0)
        raw = self.rfile.read(length) if length > 0 else b''
        body_str = raw.decode('utf-8', 'replace')
        # body 可能是 application/json (data 即 JSON) 或 form-encoded (data=...)
        if body_str.startswith('data='):
            data_str = urllib.parse.unquote(body_str[5:])
        else:
            data_str = body_str if body_str else '{}'
        if path.startswith('/gw/'):
            parts = [p for p in path.split('/') if p]
            api = parts[1] if len(parts) > 1 else ''
            self._process(api, data_str, raw_return=True)
        elif path == '/mtop':
            api = urllib.parse.parse_qs(parsed.query).get('api', [''])[0]
            self._process(api, data_str, raw_return=False)
        else:
            self.send_json({'error': 'use /gw/{api}/{ver}/ 或 /mtop?api=...'})

    def _process(self, api, data_str, raw_return):
        if not api:
            self.send_json({'error': 'missing api'})
            return
        ts = int(time.time())
        gw = 'cashier' if api.startswith('mtop.cashierplatform') else 'mtop'
        print(f'[proxy] sign: api={api} ts={ts} gateway={gw} datalen={len(data_str)}')
        try:
            result = get_sign(api, data_str, ts)
            sign = result['sign']
            # 用实时读取的登录态 (覆盖全局常量)
            live = {
                'sid': result.get('sid', SID),
                'uid': result.get('uid', UID),
                'utdid': result.get('utdid', UTDID),
                'deviceId': result.get('deviceId', DEVICE_ID),
                'ttid': result.get('ttid', TTID),
            }
            print(f'[proxy] sign={sign} sid={live["sid"]} devid={live["deviceId"][:16]}...')
            mtop_resp = call_mtop(api, data_str, ts, sign, live)
            print(f'[proxy] mtop resp (前200): {mtop_resp[:200]}')
            if raw_return:
                # 直接回原始 MTOP JSON, 让 Flutter ApiResponse.fromMtop 解析
                body = mtop_resp.encode('utf-8')
                self.send_response(200)
                self.send_header('Content-Type', 'application/json; charset=utf-8')
                self.send_header('Access-Control-Allow-Origin', '*')
                self.send_header('Content-Length', str(len(body)))
                self.end_headers()
                self.wfile.write(body)
            else:
                self.send_json({'ok': True, 'sign': sign, 'sid': live['sid'], 'data': mtop_resp})
        except Exception as e:
            print(f'[proxy] error: {e}')
            self.send_json({'ok': False, 'error': str(e)})

    def send_json(self, obj):
        body = json.dumps(obj, ensure_ascii=False).encode('utf-8')
        self.send_response(200)
        self.send_header('Content-Type', 'application/json; charset=utf-8')
        self.send_header('Access-Control-Allow-Origin', '*')
        self.send_header('Content-Length', str(len(body)))
        self.end_headers()
        self.wfile.write(body)

    def log_message(self, *a):
        pass


if __name__ == '__main__':
    print('[proxy] 初始化 Frida...')
    init_frida()
    server = ThreadingHTTPServer(('0.0.0.0', 9999), Handler)
    print('[proxy] HTTP 签名代理运行在 http://0.0.0.0:9999')
    print('[proxy] 测试: curl "http://127.0.0.1:9999/mtop?api=mtop.tmall.campus.content.post.ai.switch.get&data={}"')
    server.serve_forever()