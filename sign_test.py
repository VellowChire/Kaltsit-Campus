import frida
import time
import subprocess

dev = frida.get_device('YOUR_DEVICE_SERIAL')

# 用 adb pidof 获取天猫校园 pid (frida by name 不可靠)
pid_out = subprocess.check_output(
    ['adb', '-s', 'YOUR_DEVICE_SERIAL', 'shell', 'pidof', 'com.tmall.campus.and'],
    text=True, stderr=subprocess.DEVNULL,
).strip()
pid = int(pid_out.split()[0])
session = dev.attach(pid)
print(f'[*] attach 到天猫校园 pid={pid}')

script = session.create_script(open('hook_rpc_compiled.js', encoding='utf-8').read())
script.on('message', lambda m, d: print(m.get('payload', m)))
script.load()
print('[*] 脚本已加载, 等3秒让 Java.choose 完成...')
time.sleep(3)

ts = str(int(time.time()))
print(f'\n[*] 测试签名: api=ai.switch.get ts={ts}')
try:
    result = script.exports_sync.get_sign(
        'mtop.tmall.campus.content.post.ai.switch.get', '{}', ts
    )
    print(f'[+] >>> sign = {result["sign"]}')
    print(f'[+] sid = {result["sid"]}')
    print(f'[+] uid = {result["uid"]}')
    print(f'[+] utdid = {result["utdid"]}')
    if result.get("sign") and len(result["sign"]) > 20:
        print('\n[+] 签名 RPC 成功! 可以搭 HTTP 代理了')
    else:
        print('[-] 签名为空')
except Exception as e:
    print(f'[-] >>> 签名失败: {e}')

session.detach()
