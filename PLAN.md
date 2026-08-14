# Kaltsit Campus 实施计划

> 基于 `com.tmall.campus.and` v5.5.0 APK 逆向分析的第三方 Flutter App 开发计划

---

## 一、项目概述

开发一个 Kaltsit Campus 第三方 App（基于天猫校园逆向），仅保留 6 个核心功能：

| # | 功能 | 说明 |
|---|---|---|
| 1 | 🧺 洗烘 | 洗衣机/烘干机模式选择、启动控制 |
| 2 | 💨 吹风 | 吹风机时长选择、计费、启动 |
| 3 | 📷 扫码 | 扫描设备二维码识别设备 |
| 4 | 🔐 登录 | 手机号 + 验证码登录 |
| 5 | 🔔 消息提示 | 服务完成时推送通知 |
| 6 | 💰 付款 | 微信支付 / 支付宝支付 |

### 技术选型

- **框架**: Flutter 3.x + Dart 3.x
- **平台**: Android only (minSdk 26)
- **网络**: 逆向阿里 MTOP 协议
- **推送**: 国内推送 SDK（极光/个推）
- **支付**: 逆向原 App 支付流程

---

## 二、APK 逆向核心发现

### 整体架构

- **混合 App**: 原生壳（登录/扫码/支付/推送/IoT）+ H5/Weex 内容页（洗衣详情等业务页）
- **架构模式**: MVVM（ViewModel → Repository → ApiService），模块化设计
- **网络协议**: 阿里 **MTOP** (Mobile Taobao Open Platform)，自定义 `@API` 注解 + `APICenter` 动态代理
- **异步**: Kotlin Coroutines
- **后端域名**: `*.confong.cn` / `*.alibaba-inc.com` / `*.tmallcampus.com`

### 后端域名

| 环境 | 域名 | 用途 |
|---|---|---|
| 生产 | `biz.confong.cn` | 业务页面/支付 |
| 生产 | `share.confong.cn` | 分享/洗衣详情 |
| 生产 | `certification.confong.cn` | 学生认证 |
| 生产 | `campus-content.confong.cn` | 社区内容 |
| 生产 | `campusbops.alibaba-inc.com` | 资源管理 |
| 预发 | `pre-*.confong.cn` | 预发环境 |

### 设备类型（WashDeviceType 枚举）

```
WASHING_MACHINE(0)      洗衣机          ✅ 需要
DRINKING_MACHINE(1)    饮水机
DRY_MACHINE(2)          烘干机          ✅ 需要
HAIR_DRIER_MACHINE(3)  吹风机          ✅ 需要
BATHING_MACHINE(4)     洗澡/热水器
SHOE_CLEAN_MACHINE(5)   洗鞋机
FLUID_DISPENSER(6)     洗涤液分配器
```

### 订单状态（OrderDetailStatus - 15 种状态完整生命周期）

```
INIT(初始化) → TO_PAY(待支付) → WAIT_FULFIL(等待启动) → FULFILLING(运行中) → SUCCEED(已完成)
                                                            ├→ FAIL_AND_RETRYABLE(失败可重试)
                                                            ├→ FULFIL_FAIL(订单异常)
                                                            └→ FAULT(有故障)
TO_PAY → CLOSED(已关闭) / EXPIRED(已过期)
REFUNDING(退款中) → REFUNDED(退款成功)
PRICE_CHANGE(改价) / APPEAL(申诉中) / PRESETING(预约中)
```

### 推送系统

- 阿里 **ACCS** (Alibaba Cloud Channel Service) + **Agoo** 框架
- 多厂商通道: 小米 / OPPO / Meizu / 华为 HMS / Vivo / Honor
- 通知点击通过 `NotificationDispatchActivity`（`agoo://` scheme）处理

### 支付系统

- 支付方式: `alipay` / `unionpay` / `wechat`
- 收银台: 阿里 Cashier SDK，模式 `POST_STANDARD_MULTI_PAY_SYSTEM`
- 支付宝: `com.alipay.sdk.app.PayTask.payV2()` 直调，成功码 `"9000"`
- 微信支付: 通过 WebView deeplink（`weixin://` URL scheme）
- 支付页 URL: `{biz}/app/tmall-xiaoyuan/campus-weex-app/payment-success`

### 扫码

- 原生 App 使用**支付宝 BQCScan 库**（非 ZXing/MLKit）
- 我们用 `mobile_scanner` 替代

### IoT 设备控制

- **BLE Mesh**: `com.mxchip.sdk.*` 用于设备配网和控制
- **MTOP Mesh API**: `mtop.tmall.campus.guide.mesh.seq.get.usr` / `update`

---

## 三、完整 MTOP API 清单

### 用户/认证

| API | 说明 |
|---|---|
| `mtop.tmall.campus.member.app.user.get` | 获取用户信息 |
| `mtop.tmall.campus.member.user.profile.get/set` | 用户 Profile CRUD |
| `mtop.tmall.campus.content.user.invitation.certification.info.get` | 学生认证信息 |
| `mtop.tmall.campus.user.phone.access.token.get` | 手机号 AccessToken |
| `mtop.tmall.campus.member.user.channel.source.update` | 渠道来源更新 |
| `mtop.tmall.campus.member.app.user.device.login.report` | 设备登录上报 |

### 收银台/支付

| API | 说明 |
|---|---|
| `mtop.tmall.campus.cashier.payment.order.info` | 支付订单详情 |
| `mtop.tmall.campus.cashier.pay.ability.get` | 支付能力查询 |
| `mtop.tmall.campus.cashier.pay.method.get` | 支付方式列表 |
| `mtop.tmall.campus.cashier.pay.method.select` | 选择支付方式 |
| `mtop.tmall.campus.cashier.payment.order.recheck` | 重新检查订单 |
| `mtop.tmall.campus.cashier.membercode.poll` | 轮询会员码 |
| `mtop.tmall.campus.cashier.user.sign.submit/getstatus` | 签约管理 |
| `mtop.tmall.campus.cashier.pay.method.promotion.get` | 支付优惠 |

### 订单（洗衣/洗护）

| API | 说明 |
|---|---|
| `mtop.tmall.campus.share.applet.general.user.order.list` | 订单列表（`businessType=WASH_AND_CARE`, `requestType=USER_ORDER_LIST`） |
| `mtop.tmall.campus.member.membercode.get` | 会员码 |

### Mesh 设备控制

| API | 说明 |
|---|---|
| `mtop.tmall.campus.guide.mesh.seq.get.usr` | Mesh 通信序列号获取 |
| `mtop.tmall.campus.guide.dorm.mesh.seq.update.usr` | Mesh 序列号更新 |

### NFC

| API | 说明 |
|---|---|
| `mtop.tmall.campus.guide.nfc.card.usr.parse` | 解析 NFC 一卡通 |

### 配置

| API | 说明 |
|---|---|
| `mtop.tmall.campus.guide.app.common.template.get` | App 通用配置 |
| `mtop.tmall.kangaroo.core.service.route.FixResPageRecommend` | 页面资源推荐 |

---

## 四、数据模型（从 APK 提取的真实字段）

### OrderResponses（订单，57 字段，仅列关键字段）

```
deviceId, deviceName, deviceDetailAddress, washDeviceType, washDeviceTypeDesc,
laundryType, workMode, workModeName, fluidDispenserWorkMode,
isvOrderId, bizOrderId, isvOrderCreateTime, isvOrderCloseTime,
totalAmount(Long), totalAmountYuan(String), paymentAmount, actualPaymentAmountYuan, fundAmount,
payStatus, payStatusEnum, refundStatusEnum, orderDetailStatus, fulfilStatus,
rideTime, remainTimeMsg, payTime,
paymentChannel, payTool, payToolDesc,
buildingName, floorName, address, campusAreaCode, campusAreaName,
serviceItemDTOList(List<ServiceItemDTO>),
reservedStatusEnum, deviceReservedInfoDTO,
giveOutAmount, giveOutAmountIsSend, recommendActivityCompensateYuan
```

### ServiceItemDTO（服务项目）

```
attrName, buyAmount, linePriceFee, linePriceFeeYuan,
serviceItemId, serviceItemName, unitPrice
```

### OrderInfo（收银台订单）

```
paymentOrderId, payFee(Long), payFeeStr, payeeName, status,
actualPayFee(Long), actualPayFeeStr, payConfirmReason, url
```

### OrderListRequestInfo（订单列表请求）

```
pageNum, startTime, campusAreaCode, pageSize,
businessType(默认"WASH_AND_CARE"), endTime,
isQueryToPayOrderList(默认false), isv(默认"CAMPUS")
```

### UserInfo

```
midNickName, campusNickName, phone, avatarUrl, doHaveLogin,
realNameAuthentication, studentAuth, seniorStudentAuth,
socialInfo, weChatInfo, taobaoInfo, aliPayInfo, memberInfo
```

---

## 五、技术方案

### 技术栈

| 类别 | 选择 |
|---|---|
| 框架 | Flutter 3.x + Dart 3.x (Android only, minSdk 26) |
| 状态管理 | Riverpod 2.0+ (`flutter_riverpod` + `riverpod_generator`) |
| 路由 | GoRouter + Auth Guard |
| HTTP | Dio + 自定义 MTOP 签名拦截器 |
| 模型 | Freezed + json_serializable |
| 扫码 | mobile_scanner |
| 推送 | 极光推送 (JPush) 或 个推 (Getui) |
| 支付 | fluwx (微信) + tobias (支付宝) |
| 存储 | flutter_secure_storage (Token) + shared_preferences |

### MTOP 协议适配策略

MTOP 本质是 HTTP POST 到阿里网关，核心要素：
1. MTOP API Name (e.g., `mtop.tmall.campus.member.app.user.get`)
2. API Version (`1.0`)
3. 请求 Body（JSON）+ 公共参数（timestamp, deviceId, appKey, sign 等）
4. 签名算法（HMAC-SHA1 或 MD5，位于 `mtopsdk` 中）

**方案 A（推荐）**: 在 Dio 中实现 MTOP 拦截器 - 对每个请求自动添加签名 + 公共参数
**方案 B（降级）**: 嵌入 WebView 复用原 App 认证和 API（前期更快但体验差）
**Mock 模式**: MockInterceptor 拦截 API 调用返回本地 JSON，全流程开发不依赖真实 API

### 目录结构

```
lib/
├── main.dart                        # ProviderScope + runApp
├── app.dart                         # MaterialApp.router + 主题
├── core/
│   ├── constants/                   # API 端点, MTOP 配置, 域名
│   ├── network/                     # Dio + MTOP 签名拦截器 + Mock 拦截器
│   │   ├── dio_client.dart
│   │   ├── mtop_interceptor.dart
│   │   └── mock_interceptor.dart
│   ├── storage/                     # Token 安全存储, 偏好设置
│   ├── theme/                       # 颜色, 主题
│   ├── utils/                       # QR 解析器, 验证器, 日志
│   └── routing/                     # GoRouter + Auth Guard
├── features/
│   ├── auth/           # data/domain/presentation - 登录
│   ├── home/           # 首页仪表盘
│   ├── scanner/        # QR 扫码
│   ├── device/         # 设备详情（洗衣机/烘干机/吹风机）
│   ├── order/          # 订单创建/状态/倒计时/历史
│   ├── payment/        # 支付（微信/支付宝）
│   └── notification/   # 推送通知
└── shared/widgets/     # 通用 UI 组件
```

### 页面导航设计

```
LoginPage → HomePage
              ├── 扫码 → QrScannerPage → LaundryDetailPage  → PaymentPage → OrderStatusPage
              ├── 扫码 → QrScannerPage → HairDryerDetailPage → PaymentPage → OrderStatusPage
              ├── 订单列表 → OrderHistoryPage
              └── 底部 Tab: 首页 / 扫码 / 订单 / 我的
```

---

## 六、实施顺序（9 个 Phase）

| Phase | 内容 | 关键产出 | 预估 |
|---|---|---|---|
| **P0** | Flutter 脚手架 + Dio/Mock/GoRouter 基础 + 主题 | 项目框架 | Day 1-2 |
| **P1** | 登录模块（手机号 + 验证码） | LoginPage, Token 管理 | Day 2-4 |
| **P2** | QR 扫码模块 | QrScannerPage | Day 4-5 |
| **P3** | 设备详情页 | LaundryDetailPage, HairDryerDetailPage | Day 5-7 |
| **P4** | 订单模块 | OrderStatusPage(倒计时), 状态轮询 | Day 7-9 |
| **P5** | 支付模块 | PaymentPage, fluwx/tobias | Day 9-11 |
| **P6** | 推送通知 | JPush/Getui + 本地通知 | Day 11-12 |
| **P7** | 首页整合 + 底部导航 | HomePage, 全流程串联 | Day 12-13 |
| **P8** | MTOP 真实 API 对接 | 替换 Mock, 真实后端联调 | Week 3+ |

---

## 七、注意事项与风险

| # | 风险/注意 | 对策 |
|---|---|---|
| 1 | MTOP 签名算法需逆向 | 逆向 `mtopsdk` 库，或通过 MethodChannel 复用其 Java 实现 |
| 2 | 原 App 登录用淘宝 SSO | 第三方 App 自行实现手机号 + 验证码登录 |
| 3 | Mesh/IoT 走 BLE Mesh | 理解 seq(序列号) 通信协议 |
| 4 | 支付用阿里 Cashier SDK | 分拆为独立的微信/支付宝 SDK 调用 |
| 5 | 推送深度绑定阿里 ACCS | 使用 JPush/Getui 替代 |
| 6 | SSL Pinning 可能拦截抓包 | Frida + httptoolkit 绕过 |

---

## 八、校验方案

1. **Mock 模式全流程**: 登录 → 扫码 → 选设备 → 选模式 → 支付 → 订单状态页(倒计时) → 完成通知
2. **静态检查**: `flutter analyze` 零错误
3. **构建**: `flutter build apk --release` 成功
4. **真实联调**: 对接真实 MTOP API 后完整洗衣/吹风流程测试

---

## 九、参考资源

- 反编译源码: `com.tmall.campus.and-decompiled/`
- 关键包路径:
  - `com/tmall/campus/messager/service/api/` - 订单/设备 API
  - `com/tmall/campus/members/` - 收银台/支付
  - `com/tmall/campus/mesh/` - IoT 设备控制
  - `com/tmall/campus/scancode/` - 扫码
  - `com/tmall/campus/push/` - 推送
  - `com/tmall/campus/user/` - 用户/认证
  - `com/tmall/campus/route/LocalUrls.java` - H5 页面 URL
