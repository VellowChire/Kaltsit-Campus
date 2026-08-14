"""通过 CDP 注入 JS 包裹 XHR/fetch, 抓 H5 发的请求 (含 JSBridge mtop).

比 Network 域更全: 能抓到 H5 主动发的所有 XHR/fetch.
注入后监听 Runtime.consoleAPICalled 事件, 把请求 URL+body 打印出来.
"""
import json, time, urllib.request, websocket, sys

CDP = 'http://127.0.0.1:9222'

# 注入的 JS: 包裹 XHR + fetch, 把请求信息 console.log 出来
HOOK_JS = r"""
(function(){
  if (window.__hk) return;
  window.__hk = 1;
  function log(tag, url, body){
    try { console.log('##HK## ' + tag + ' ' + url + ' ||BODY|| ' + (body||'')); } catch(e){}
  }
  var XHR = window.XMLHttpRequest;
  if (XHR && XHR.prototype) {
    var origOpen = XHR.prototype.open;
    XHR.prototype.open = function(method, url){
      this.__url = url; this.__method = method;
      return origOpen.apply(this, arguments);
    };
    var origSend = XHR.prototype.send;
    XHR.prototype.send = function(body){
      log('XHR', this.__method + ' ' + (this.__url||''), body ? String(body) : '');
      return origSend.apply(this, arguments);
    };
  }
  // hook fetch
  if (window.fetch) {
    var origFetch = window.fetch;
    window.fetch = function(input, init){
      try {
        var url = typeof input === 'string' ? input : (input && input.url) || '';
        var body = init && init.body ? String(init.body) : '';
        log('FETCH', url, body);
      } catch(e){}
      return origFetch.apply(this, arguments);
    };
  }
  // 尝试 hook mtop JSAPI (天猫 H5 常用 lib.mtop)
  function tryHookMtop(){
    try {
      var libs = [window.lib, window.mtop, (window.AlipayJSBridge)];
      // lib.mtop.request
      if (window.lib && window.lib.mtop && window.lib.mtop.request && !window.lib.mtop.__hk) {
        var o = window.lib.mtop.request;
        window.lib.mtop.request = function(opt){
          log('MTOP', (opt && opt.api || '') + ' v' + (opt && opt.v || '1.0'), JSON.stringify(opt && opt.data || {}));
          return o.apply(this, arguments);
        };
        window.lib.mtop.__hk = 1;
      }
    } catch(e){}
  }
  tryHookMtop();
  setInterval(tryHookMtop, 1000);
  console.log('##HK## INSTALLED');
})();
"""


def main():
    pages = json.loads(urllib.request.urlopen(CDP + '/json/list').read())
    page = [p for p in pages if p.get('type') == 'page'][0]
    print(f'[+] attach: {page["url"][:80]}', flush=True)
    ws = websocket.create_connection(page['webSocketDebuggerUrl'], timeout=15, suppress_origin=True)
    mid = [0]

    def send(method, params=None):
        mid[0] += 1
        m = {'id': mid[0], 'method': method}
        if params: m['params'] = params
        ws.send(json.dumps(m))

    send('Runtime.enable')
    send('Console.enable')
    # 注入 hook
    send('Runtime.evaluate', {'expression': HOOK_JS, 'returnByValue': True})
    print('[*] JS hook 已注入. 请在 App 操作下单 (选模式->确定->收银台). 监听中...', flush=True)

    reqs = []
    ws.settimeout(2)
    last = time.time()
    while time.time() - last < 200:
        try:
            raw = ws.recv()
        except Exception:
            continue
        msg = json.loads(raw)
        m = msg.get('method', '')
        if m == 'Runtime.consoleAPICalled':
            args = msg.get('params', {}).get('args', [])
            parts = []
            for a in args:
                if 'value' in a: parts.append(str(a['value']))
                elif 'description' in a: parts.append(str(a['description']))
                else: parts.append(a.get('type', '?'))
            text = ' '.join(parts)
            if '##HK##' in text:
                # 解析
                line = text.replace('##HK## ', '')
                print('[H5] ' + line, flush=True)
                reqs.append(line)
        elif m == '':
            pass
    ws.close()
    with open('temp/webview_hk.json', 'w', encoding='utf-8') as f:
        json.dump(reqs, f, ensure_ascii=False, indent=2)
    print(f'\n[*] 保存 {len(reqs)} 条到 temp/webview_hk.json', flush=True)


if __name__ == '__main__':
    main()
