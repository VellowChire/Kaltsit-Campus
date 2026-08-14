# 【WIP】Kaltsit Campus

> ⚠️ **WIP — 项目长期暂停，代码未完成。**
> 本仓库为归档状态，短期内不会再开发。归档时间：2026-08。

一个基于**天猫校园（`com.tmall.campus.and`）逆向分析**的第三方 Flutter App，通过逆向阿里 MTOP 协议，仅保留 6 个核心功能。

---

## 状态概览

| 阶段 | 内容 | 状态 |
|---|---|---|
| P0–P7 | 脚手架 + 登录 / 扫码 / 设备 / 订单 / 支付 / 通知 / 首页 | ✅ 完成（Mock 模式全流程可用） |
| P8 | 真实 MTOP API 对接 | ⏸ 未完成（签名代理已打通、下单链路已抓包确认，真机完整闭环未完成） |

> 详细开发日志见 [processing.md](processing.md)，完整实施计划见 [PLAN.md](PLAN.md)。

## 功能

| # | 功能 | 说明 |
|---|---|---|
| 1 | 🧺 洗烘 | 洗衣机 / 烘干机模式选择、启动控制 |
| 2 | 💨 吹风 | 吹风机时长选择、计费、启动 |
| 3 | 📷 扫码 | 扫描设备二维码识别设备 |
| 4 | 🔐 登录 | 手机号 + 验证码登录 |
| 5 | 🔔 消息提示 | 服务完成时推送通知 |
| 6 | 💰 付款 | 微信支付 / 支付宝支付 |

## 技术栈

- **框架**: Flutter 3.x + Dart 3.x（Android only, minSdk 26）
- **状态管理**: Riverpod 2.0+（手写 Provider）
- **路由**: GoRouter + Auth Guard
- **网络**: Dio + 自定义 MTOP 签名拦截器（Mock 拦截器可切换）
- **模型**: Freezed + json_serializable
- **扫码**: mobile_scanner
- **存储**: flutter_secure_storage + shared_preferences

## 逆向工具链（仓库根目录）

| 文件 | 用途 |
|---|---|
| `sign_proxy.py` | HTTP 签名代理：Flutter → Frida RPC 签名 → 转发真实 MTOP |
| `hook_rpc.js` / `hook_rpc_compiled.js` | Frida 脚本：调用原版 App 的 `InnerSignImpl.getMtopApiSign` |
| `capture_webview.py` | 通过 CDP 抓 H5 / WebView 的下单请求链路 |
| `convert_icon.py` | `favicon.ico` → 各密度 mipmap 图标 |
| `com.tmall.campus.and-decompiled/` | 原版 APK 反编译源码（参考） |

## 构建

```bash
flutter pub get
flutter analyze
flutter test

# 真实模式（需签名代理 + 原版 App 运行中）
flutter build apk --debug \
  --dart-define=USE_MOCK=false \
  --dart-define=MTOP_GATEWAY=http://127.0.0.1:9999
```

默认 `USE_MOCK=true`，纯 Mock 数据即可跑通全流程，无需真实后端。

## ⚠️ 敏感信息说明

- 仓库中的真实登录态凭据（sid / uid / utdid / deviceId）与 adb 设备串号已替换为 `YOUR_*` 占位符，运行真实模式前需自行填入。
- 原版 APK（`*.apk`）、抓包记录（`temp/`）、frida-server 二进制均**未提交**。
- `appKey`（`34270422`）为阿里公开应用标识，非机密。

## 免责声明

本项目仅用于个人学习与技术研究（协议逆向、Flutter 开发），请勿用于任何商业用途或损害原服务。使用本项目产生的风险由使用者自行承担。
