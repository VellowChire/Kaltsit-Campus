# Kaltsit Campus 开发日志 (processing.md)

> 每个大阶段完成后追加记录。记录实际完成的工作、产出文件、遇到的问题和下一步。

---

## P0: Flutter 脚手架 + 基础架构

**状态**: ✅ 完成

### 实际完成
- Flutter 项目脚手架 (com.kaltsit.kaltsit_campus, minSdk=26, multidex, AndroidManifest 权限)
- pubspec 依赖: riverpod/go_router/dio/freezed/mobile_scanner/secure_storage/local_notifications 等
- analysis_options 严格 lint
- core 层: constants(MTOP API清单) / errors / network(Dio+MTOP+Mock拦截器) / storage / theme / utils(logger) / routing(GoRouter) / providers
- 占位 LoginPage + HomePage(6大功能卡片)
- 入口 main.dart + app.dart

### 验证
- ✅ flutter analyze: No issues found
- ✅ flutter test: All tests passed

### 问题
- Dio 5.7 `resolve()` 无 followRedirects 参数
- MTOP 签名算法待逆向; USE_MOCK=true 时不触发真实请求
- import 统一用 package 绝对路径

---

## P1: 登录模块

**状态**: ✅ 完成

### 实际完成
- **数据模型** (Freezed + json_serializable, build_runner 生成):
  - `auth/domain/entities/token_model.dart` - TokenModel
  - `auth/domain/entities/user_info.dart` - UserInfo (逆向自原App字段)
  - `auth/domain/entities/login_response.dart` - LoginResponse + SendCodeResult (含mockCode方便测试)
- **Domain**: `auth_repository.dart` (抽象: getCurrentUser/sendSmsCode/login/logout/refreshToken)
- **Data**:
  - `auth_remote_datasource.dart` - 调用 sendSmsCode/loginBySmsCode/getUser MTOP接口
  - `auth_repository_impl.dart` - 实现登录后 saveAuth 到 SecureStorage
  - `auth_mock.dart` - 注册 Mock 数据 (mockCode=1234, 任意验证码可登录)
- **Presentation**:
  - `auth_provider.dart` - AuthNotifier (AsyncNotifier<UserInfo?>) + 路由守卫
  - `login_page.dart` - 手机号+验证码+60s倒计时+Mock提示 UI
- **路由**: app_router redirect 接入 authProvider 守卫 (未登录->login, 已登录login->home)
- **app.dart**: ConsumerStatefulWidget, initState 注册 auth mock + ref.listenManual authProvider 刷新路由
- 新增自定义 API: `mtop.tmall.campus.auth.smscode.send` / `loginBySmsCode` (原App用淘宝SSO, 第三方App自行实现)

### 验证
- ✅ flutter analyze: No issues found
- ✅ flutter test: All tests passed (Mock模式日志: "网络层运行在 Mock 模式")

### 问题
- ⚠️ `riverpod_generator`/`riverpod_lint`/`custom_lint` 因 `analyzer_plugin 0.12` 与 `analyzer 7.x` 冲突, 已移除, 改用手写 Provider (riverpod_annotation 保留但未用)
- Dart 私有字段 initializing formal 在 callsite 命名冲突, 改用赋值式构造 + 禁用 prefer_initializing_formals lint
- import 路径层级错误统一改 package 绝对路径

---

## P2: QR扫码

**状态**: ✅ 完成

### 实际完成
- `core/utils/qr_parser.dart` - QrParser (支持 JSON / URL / 纯IMEI 三种格式) + ScannedDevice
- `features/scanner/presentation/pages/qr_scanner_page.dart` - QrScannerPage
  - mobile_scanner + detectionSpeed.noDuplicates
  - 扫描框 overlay (ColorFiltered 镂空 + 四角标)
  - 手电筒切换
  - permission_handler 相机权限处理 + 重新授权
  - 扫码成功 pop 返回 ScannedDevice
- 路由 /scanner 接入
- 首页 FAB 扫码 -> 获取 ScannedDevice -> SnackBar 显示 (P3 对接设备页)

### 验证
- ✅ flutter analyze: No issues found
- ✅ flutter test: All tests passed

---

## P3: 设备详情页

**状态**: ✅ 完成

### 实际完成
- 数据模型 (Freezed):
  - `device/domain/entities/device.dart` - Device + DeviceType/Phase/OnlineStatus (JsonValue 映射原App字符串) + isAvailable getter
  - `device/domain/entities/work_mode.dart` - WorkMode (durationMinutes/priceFen) + priceYuan getter
- DeviceRepository + DeviceRemoteDataSource + DeviceRepositoryImpl + device_mock
  - 自定义 API: `device.info.query` / `device.workmode.list`
  - mock 返回不同 type 的设备名/模式列表
- `device/presentation/pages/device_detail_page.dart` - 通用详情页 (洗衣/烘干/吹风)
  - 设备卡片(名称/地址/状态chip) + 模式列表(选中高亮) + 底部支付栏
  - "支付并启动"按钮占位 (P5 对接)
- 路由 /laundry/:deviceId?type= 和 /hair-dryer/:deviceId (均用 DeviceDetailPage, DRY)
- 首页扫码后根据 type 导航到对应设备页
- app 注册 device mock

### 验证
- ✅ flutter analyze: No issues found
- ✅ build_runner: 15 outputs

---

## P4: 订单模块

**状态**: ✅ 完成

### 实际完成
- `order/domain/entities/order.dart` - Order (Freezed) + ServiceType/OrderStatus enum + totalAmountYuan getter
- OrderRepository + OrderRemoteDataSource + Impl + order_mock
  - API: createOrder/orderStatus/userOrderList(逆向)/cancelOrder (后3个自定义)
  - mock: createOrder 返回 running + remainingSeconds; listOrders 返回 3 条历史
- `order/presentation/pages/order_status_page.dart` - 倒计时 Timer + 进度条 + 提前结束(取消订单)
- `order/presentation/pages/order_history_page.dart` - 列表 + 下拉刷新 + 状态chip
- 路由 /order/:orderId (extra: Order) + /orders
- 设备详情页"支付并启动" -> createOrder -> 跳转订单状态页
- 首页 AppBar 历史订单入口

### 验证
- ✅ flutter analyze: No issues found
- ✅ flutter test: All tests passed

---

## P5: 支付模块

**状态**: ✅ 完成

### 实际完成
- `payment/domain/entities/payment.dart` - Payment (Freezed) + PaymentMethod(微信/支付宝)/PaymentStatus + amountYuan
- PaymentRepository + PaymentRemoteDataSource + Impl + payment_mock
  - API: createPayment/verifyPayment (自定义, 原App用阿里Cashier SDK)
  - mock: createPayment 直接返回 paid
- `payment/presentation/pages/payment_page.dart` - 支付方式选择(微信/支付宝 radio) + 金额确认 + 立即支付
- 路由 /payment/:orderId (extra: Order)
- 设备页流程: createOrder -> PaymentPage -> 支付(mock成功) -> pushReplacement OrderStatusPage
- 真实 fluwx/tobias 调用留 P8 (代码 TODO)

### 验证
- ✅ flutter analyze: No issues found
- ✅ flutter test: All tests passed

---

## P6: 推送通知

**状态**: ✅ 完成

### 实际完成
- `notification/data/notification_service.dart` - NotificationService 单例
  - flutter_local_notifications + Android 渠道(order_complete/payment_update)
  - initialize + requestPermission(加 try-catch 兼容测试环境)
  - showOrderComplete / showPaymentSuccess
- OrderStatusPage 倒计时到 0 触发 showOrderComplete
- `notification/presentation/pages/notification_settings_page.dart` - 通知开关(持久化 LocalStorage) + 测试通知
- 路由 /notifications + 首页通知入口
- app initState 初始化 NotificationService

### 验证
- ✅ flutter analyze: No issues found
- ✅ flutter test: All tests passed

### 问题
- NotificationService.initialize() 在测试环境抛 MissingPluginException, 加 try-catch 兼容

---

## P7: 首页整合 + 底部导航

**状态**: ✅ 完成

### 实际完成
- `home/presentation/pages/home_page.dart` - HomePage 改为底部导航 shell
  - IndexedStack (首页/订单/我的) + BottomNavigationBar
- _HomeTab: 功能卡片(洗烘/吹风/付款) + 扫码卡片(直接扫码) + 通知入口
- `profile/presentation/pages/profile_page.dart` - 我的页
  - 用户信息头(authProvider) + 历史订单/通知设置/关于/退出登录
- 退出登录 -> authProvider.logout -> 路由守卫 redirect /login

### 验证
- ✅ flutter analyze: No issues found
- ✅ flutter test: All tests passed

---

## P8: MTOP 真实 API 对接

**状态**: ⏸ 待运行时逆向 (非纯代码阶段)

### 现状
- USE_MOCK=true 全流程可用: 登录 -> 扫码 -> 设备选择 -> 支付 -> 订单状态(倒计时) -> 完成通知
- 6 大功能全部实现 (洗烘/吹风/扫码/登录/通知/付款) 且通过 flutter analyze + test

### 待办 (需真机 + 原App 抓包)
1. 逆向 mtopsdk 签名算法 (mitmproxy + Frida 绕 SSL Pinning)
2. 填入真实 appKey/deviceId (AppConstants.mtopAppKey)
3. 实现 MtopInterceptor 的 sign 生成
4. 替换登录为真实手机号验证码接口 (或淘宝SSO)
5. fluwx/tobias 原生配置 (微信 appid + WXEntryActivity / 支付宝)
6. 对接真实推送 (极光/个推 替代阿里 ACCS)
7. USE_MOCK=false 真机联调

### 构建验证
- ✅ `flutter build apk --release` 成功
- ✅ 产物: `build/app/outputs/flutter-apk/app-release.apk` (65.6MB)
- 启用 core library desugaring (flutter_local_notifications 要求)

---

## 总结

**P0-P7 全部完成**, 6 大功能实现 (洗烘/吹风/扫码/登录/通知/付款):

| 阶段 | 内容 | 状态 |
|---|---|---|
| P0 | 脚手架 + 核心架构 (Dio/MTOP/Mock/GoRouter/主题) | ✅ |
| P1 | 登录模块 (手机号+验证码 + Token + 路由守卫) | ✅ |
| P2 | QR扫码 (mobile_scanner + overlay + 权限) | ✅ |
| P3 | 设备详情页 (洗衣机/烘干机/吹风机 + 模式选择) | ✅ |
| P4 | 订单模块 (创建/状态倒计时/历史/取消) | ✅ |
| P5 | 支付模块 (微信/支付宝 + 流程接入) | ✅ |
| P6 | 推送通知 (本地通知 + 设置页) | ✅ |
| P7 | 首页整合 (底部导航 + 我的页) | ✅ |
| P8 | MTOP真实API对接 | ⏸ 待运行时逆向 |

### 全局验证
- ✅ `flutter analyze`: No issues found
- ✅ `flutter test`: All tests passed
- ✅ `flutter build apk --release`: 成功

### Mock 全流程可用 (USE_MOCK=true)
登录 -> 扫码 -> 设备选择(洗衣/烘干/吹风) -> 支付(微信/支付宝) -> 订单状态(倒计时) -> 完成通知

P8 (真实MTOP对接) 需 mitmproxy/Frida 抓包逆向签名算法, 属运行时逆向工作, 非纯代码阶段.

---

## 调整1: 应用名/包名/UI 重构 (用户反馈)

### 完成
- **应用名**: Kaltsit Campus (AndroidManifest label + AppConstants.appName + login_page)
- **包名**: com.kaltsit.kaltsit_campus -> com.kaltsit.campus.and (build.gradle namespace/applicationId + MainActivity.kt 迁移到 kotlin/com/kaltsit/campus/and/)
- **顶栏标题靠左**: AppBarTheme.centerTitle = false
- **摄像头权限加强**: permission_handler 先查 status 再 request; 永久拒绝提供"去系统设置"; didChangeAppLifecycleState 回前台重启相机; loading/ denied 三态 UI
- **首页布局**: 扫码 2x2 大入口(左上, Expanded flex:2) + 洗烘/吹风 小卡片(Row flex:1); 移除付款入口
- **付款入口移到订单**: OrderHistoryPage 待付款订单显示"付款"按钮+待付款标签; OrderStatusPage 按 status 区分 (pending=立即付款 / running=倒计时+提前结束 / completed=已完成 / cancelled=已取消)
- **顶栏右上角**: 通知设置 -> 通知消息列表 (NotificationListPage, mock 3 条消息); 通知设置入口移到该页 AppBar action
- **我的页**: 会员码 / 学生认证 / 我的校区 / 账户与安全 / 检查更新 (均跳 PlaceholderPage) + 退出登录; 底部版本 "Kaltsit Campus v1.0.0"
- 新增 NotificationListPage + PlaceholderPage; order_mock 增加 1 条 pending 订单

### 验证
- ✅ flutter analyze: No issues found (47.9s)
- ✅ flutter test: All tests passed
- ✅ flutter build apk --release: 成功 (65.6MB, 包名 com.kaltsit.campus.and)
- 修复: OrderHistory ListTile trailing 付款按钮过宽溢出 -> 改为统一箭头(付款按钮在订单详情页 OrderStatusPage)

---

## 调整2: 替换应用图标

- 源文件: 项目根 `favicon.ico` (256x256 单帧)
- 用 Python PIL (`convert_icon.py`) 转换为各密度 mipmap:
  - mipmap-mdpi 48, hdpi 72, xhdpi 96, xxhdpi 144, xxxhdpi 192
  - 每个密度生成 `ic_launcher.png` + `ic_launcher_round.png`
- 项目无 adaptive icon 配置 (mipmap-anydpi-v26), 替换的 png 直接生效
- `convert_icon.py` 保留在项目根, 后续换 icon 可直接替换 favicon.ico 后重跑
- ✅ flutter build apk --release 成功 (65.6MB, 新图标已打包)

---

## 调整3: 首个 MTOP 真实请求抓包分析

### 抓包内容
- 接口: `mtop.tmall.campus.content.post.ai.switch.get` (AI 开关, App 启动调用)
- 来源: HttpCanary 导出 (temp/http_req_*.hcy + http_res_*.hcy)

### 关键发现 (协议结构通用)
- 网关: `https://acs.m.taobao.com/gw/{api}/{version}/?data=urlencoded JSON`
- 方法: **GET** (data 在 query 参数, 非 POST body)
- appKey: `34270422` (x-appkey)
- 协议版本: x-pv=6.2, x-bx-version=6.5.90, user-agent=MTOPSDK/3.1.1.7
- 登录态: 淘宝 Cookie (unb/tracknick/cookie2) + x-uid/x-sid/x-campus-id
- 响应结构: `{"api":...,"data":...,"ret":["SUCCESS::调用成功"],"v":"1.0"}` ✅ 与代码 ApiResponse.fromMtop 解析一致

### 已更新代码
- `app_constants.dart`: mtopGateway -> acs.m.taobao.com, 新增 mtopGwPath='/gw', mtopAppKey default='34270422'
- `dio_client.dart`: invoke 改 GET + data 走 queryParameters (jsonEncode)
- `mtop_interceptor.dart`: 添加真实请求头结构 (x-t/x-appkey/x-pv/x-platform/x-app-ver/x-ttid/user-agent), 签名相关头(x-sign/x-mini-wua/x-umt/x-utdid/x-uid/x-sid)占位 TODO

### 仍需 Frida hook (HttpCanary 抓不到)
- x-sign / x-mini-wua / x-umt 签名算法 (动态风控, 复制重放无效)
- 登录态: 淘宝 SSO Cookie 体系, 第三方能否复用待评估

### 验证
- ✅ flutter analyze: No issues found
- 注: USE_MOCK=true 时真实请求不触发(MockInterceptor 拦截), 代码结构已对齐真实协议

---

## 调整4: 首页 3x5 布局

### 完成
- 首页改为 3 列 5 行布局 (Column flex 2:2:1):
  - 行1-2: 扫码 2x2 (1-1,1-2,2-1,2-2) 左侧 + 洗烘(1-3)/吹风(2-3) 右侧上下
  - 行3-4: 进行中订单区 (点击进订单详情)
  - 行5: 留白
- 新增 `order/presentation/providers/order_providers.dart` - inProgressOrdersProvider (listOrders filter running)
- order_mock 新增 1 条 running 订单 (remainingSeconds=1680)
- `_FeatureCard` 用 FittedBox 自适应防小高度溢出
- `home_page.dart` 新增 _InProgressOrdersSection + _OrderMiniCard

### 验证
- ✅ flutter analyze: No issues found
- ✅ flutter test: All tests passed

---

## 调整5: 真实接口抓包确认 (扫码+支付流程)

### 工具
- `parse_hcy.py` - 解压 HttpCanary .hcy 文件 (gzip + chunked), 批量输出接口名+响应

### 真实接口确认 (改之前猜的)
| 功能 | 真实接口名 | 方法/Host |
|---|---|---|
| 设备信息 | `mtop.tmall.campus.share.applet.general.device.info` | POST, acs.m.taobao.com |
| 收银台咨询 | `mtop.cashierplatform.ultron.postcashierconsult` | POST, **acs-m.confong.cn** |
| 提交支付 | `mtop.cashierplatform.ultron.submitpay` | POST, **acs-m.confong.cn** |

### 关键收获
- **支付宝参数拿到了**: submitpay 返回 `actionParams` 含 `trade_no` + `sign` + `service=mobile.securitypay.pay`, 直接喂 `tobias.pay(actionParams)` 即可调支付宝
- **两个网关**: `acs.m.taobao.com`(业务) + `acs-m.confong.cn`(收银台)
- **扫码流程**: App 用 WebView 加载 `share.confong.cn/.../laundry/deviceDetail?result=<扫码URL>`, 设备详情走 H5
- 二维码格式: `share.confong.cn/cf?id=730004902&biz=6&isv=88` (中转URL, id=设备业务ID)

### 还没抓到 (这次扫的是洗涤液分配器 FLUID_DISPENSER, 不是洗衣机/吹风机)
- 设备工作模式列表 (workmode)
- 创建订单 (order.create)
- 微信支付参数 (这次只抓到支付宝)

### 补充确认 (完整解压 device.info 后)
- 这码实际是洗衣机 (deviceType: WASHING_MACHINE, 松下 Panasonic_GT_10kg; 之前看到的 FLUID_DISPENSER 是绑定的洗涤液分配器)
- **工作模式在 device.info 里返回** (deviceWorkingModelDTOS -> priceModelList), 不需要单独 workmode 接口! 模式: 标准洗¥1.84(102:2)/大件洗¥2.76(102:3)/单脱水¥0.46(102:5)/桶自洁¥0.50(102:12), 每模式含洗衣液加购(1-5档)
- 设备字段: deviceId(IMEI)/deviceCode(二维码id)/deviceName/buildingName/campusAreaName/onlineStatus/runningStatus(IDLE)/deviceModel
- 订单创建接口仍未抓到 (postcashierconsult 传 bizOrderIds 但来源不明, 可能漏抓或服务端自动创建)
- 微信支付不需要 (用户只用支付宝)

### 代码更新
- `api_endpoints.dart`: deviceInfo / cashierConsult / submitPay 改为真实接口名
- `payment.dart`: 新增 actionParams 字段 (支付宝 order string)
- `payment_mock.dart`: mock 注册名改 submitPay + 返回 actionParams

### 验证
- ✅ flutter analyze: No issues found (build_runner 5 outputs)

---

## 调整6: 洗衣机 mock 真实化

### 完成
- `work_mode.dart`: 字段对齐真实 deviceWorkingModelDTOS.priceModelList (key/desc/price + priceYuan getter)
- `device_mock.dart`: 洗衣机真实模式+价格 (抓包确认):
  - 标准洗 102:2 ¥1.84 (35min)
  - 大件洗 102:3 ¥2.76 (60min)
  - 单脱水 102:5 ¥0.46 (10min)
  - 桶自洁 102:12 ¥0.50 (5min)
- `device_detail_page.dart`: 适配 m.key/m.desc/m.price

### 验证
- ✅ flutter analyze: No issues found (build_runner 3 outputs)

---

## 调整7: Frida hook 签名 + 创建订单接口确认

### Frida 环境
- frida 17.16.4 + frida-server 17.16.4-android-arm64 (su 启动)
- frida-compile 预编译脚本 (npm install frida-java-bridge, 因 Frida 17 移除全局 Java)
- hook InnerSignImpl.getMtopApiSign/getUnifiedSign 等签名方法

### 重大收获
**1. 签名机制确认**
- 函数: `getMtopApiSign(HashMap, appKey) -> sign`
- 输入 HashMap: {data, api, t, appKey, utdid, sid, uid, deviceId, ttid, pv=6.2, v=1.0, x-features}
- 输出: `ab2e750100` + 50位hex (前缀固定)
- 登录态真实值: sid=YOUR_SID, uid=YOUR_UID, utdid=YOUR_UTDID, deviceId=YOUR_DEVICE_ID

**2. 创建订单接口确认 (之前一直没抓到)**
- `mtop.tmall.campus.share.order.render.execute` (requestType=RENDER_ORDER)
- 入参 requestJson: {isv:CAMPUS, businessType:WASH_AND_CARE, orderTypeCode:SERVICE_ORDER, resNo:730004902, serviceItemDTOList:[{serviceItemId:102:2, serviceItemName:标准洗, buyAmount:1, unitPrice:184, linePriceFee:184, attrName:洗涤模式}], campusAreaCode:500167, paymentChannel:TMXY_APP, deviceType:WASHING_MACHINE, modelType:FIXED_TIME_CHARGE}

**3. device.info 真实入参**
- requestType=DEVICE_INFO_GET, requestJson={isv:CAMPUS, businessType:WASH_AND_CARE, resNo:730004902, needAutoSendCoupon:true, paymentChannel:TMXY_APP}

**4. 完整洗衣机流程 (hook 确认)**
扫码(cf?id=730004902) -> device.info(DEVICE_INFO_GET) -> activity.list -> user.argeement -> customer.pop -> order.render.execute(RENDER_ORDER) -> cashierconsult -> submitpay(返回支付宝actionParams)

### 代码更新
- `api_endpoints.dart`: createOrder -> mtop.tmall.campus.share.order.render.execute
- `qr_parser.dart`: 支持 share.confong.cn/cf?id=xxx 解析 (id param + type 推断)

### 待办
- device/order 数据层入参对齐真实结构 (requestType + requestJson)
- 签名方案: Frida RPC 调用 getMtopApiSign (不逆算法, 直接调用 App 签名函数)

---

## 调整8: device/order 数据层对齐真实结构

### 完成
**Device 数据层**
- `device_remote_datasource.dart`: getDevice/getWorkModes 改用真实入参
  - requestType=DEVICE_INFO_GET + requestJson(isv/businessType/resNo/needAutoSendCoupon/paymentChannel)
  - 解析真实嵌套响应 data.data.deviceResponse + deviceWorkingModelDTOS.priceModelList
  - getWorkModes 从 priceModelList 提取 isOpen=true 的模式
- `device_mock.dart`: 简化为 dart:convert 解析, 返回真实结构(丹景园2栋/松下10kg/4模式)
- 删除未用的 _typeValue

**Order 数据层**
- `order_remote_datasource.dart`: createOrder 改用真实入参
  - requestType=RENDER_ORDER + requestJson(isv/businessType/orderTypeCode/resNo/serviceItemDTOList[serviceItemId/serviceItemName/buyAmount/unitPrice/linePriceFee/attrName]/campusAreaCode/paymentChannel/deviceType/modelType)
  - 解析嵌套 data.data 取 orderId
  - listOrders 改 requestType=USER_ORDER_LIST + requestJson
- `order_mock.dart`: createOrder 返回 data.data 嵌套; listOrders 真实化(标准洗184/大件276); 用 dart:convert 解析 requestJson

### 验证
- ✅ flutter analyze: No issues found
- ✅ flutter test: All tests passed (命中 user.order.list mock)

---

## 调整9: Frida RPC 签名服务打通

### 难点踩坑
- Frida 17 移除全局 `Java`, 需 `import Java from 'frida-java-bridge'` + frida-compile 预编译 (npm install)
- frida by name attach 不可靠 -> 改 adb pidof + pid attach
- **hook 方法 implementation 触发反 Frida** (hook_enum 只读OK, hook_sign 修改方法connection closed) -> 改 Java.choose 找实例 + 直接调用 getMtopApiSign (不修改方法)
- frida RPC 返回 String 不是 Dict (sign_test.py 解析错误)

### 方案 (最终成功)
- `hook_rpc.js`: Java.choose 找 InnerSignImpl 实例 + rpc.exports.getSign(api,data,ts) 直接调用真实 getMtopApiSign
- 用抓包获取的真实登录态参数 (utdid/sid/uid/deviceId/ttid/appKey) 构造 HashMap
- `sign_test.py`: adb pidof -> pid attach -> frida script.exports_sync.get_sign -> 拿到 sign

### 验证
- ✅ sign = ab2e7501001682eedc0b71c73abd1e692065a74e652ddbedce (前缀 ab2e750100 固定, 与抓包一致)
- ✅ 签名 RPC 链路打通

### 下一步
- 搭 HTTP 签名代理 (Flutter App -> Python HTTP -> Frida RPC -> 真实 MTOP)

---

## 调整10: 签名代理端到端打通 + 首个真实 SUCCESS 🎉

### 重大突破
**首次拿到真实 MTOP SUCCESS 响应** (前任所有工作都停留在 Mock/未验证):
- `mtop.tmall.campus.content.post.ai.switch.get` -> `ret: SUCCESS::调用成功`
- `mtop.tmall.campus.share.applet.general.device.info` (resNo=730004902) -> 真实返回:
  deviceName=丹景园2栋1楼24号, deviceModel=CAMPUS-Panasonic_GT_10kg, runningStatus=IDLE

### 根因 (踩了一整轮才定位)
签名一直被服务端判 `FAIL_SYS_ILEGEL_SIGN::非法请求签名`。逆向 `InnerSignImpl.convertInnerBaseStrMap` 后发现:
签名 INPUT 字段 = `utdid & uid & reqbiz_ext & appKey & MD5(data) & t & api & v & sid & ttid & deviceId & ...`
其中 **`deviceId`** 这个字段:
- 客户端签名时从 HashMap 取 (我们用 XState 实时读, 值正确)
- **服务端是从 `x-devid` 请求头重取 deviceId 来重算签名的**
- 抓包成功请求里有 `x-devid: YOUR_DEVICE_ID`
- **而 sign_proxy.py 的 call_mtop 漏发了 `x-devid` 头** -> 服务端取空 -> 签名重算不一致 -> ILEGEL_SIGN
- `deviceId` 是签名 INPUT 里唯一"签了却没通过 header 上送"的字段

### 排查过程 (排除的错误猜想)
- dump 实时 XState: sid/uid/utdid/deviceId/ttid 全部 = 抓包值 (没过期), reqbiz-ext/lat/lng/umt 全空
- => 排除 "硬编码 deviceId/ttid 过期" 和 "漏 reqbiz-ext" 猜想
- => 对比磁盘上抓包的成功请求 header, 发现缺 x-devid

### 代码更新
- `sign_proxy.py`: call_mtop 加 `x-devid` 头 (用实时 deviceId) + 补 x-nettype/x-c-traceid/a-orange-dq/f-refer 等; gzip 解压响应; handler 改用 live dict
- `hook_rpc.js`: 全字段实时读 (sid/uid/utdid/deviceId/ttid/reqbizExt/lat/lng), 新增 `dump` RPC 便于诊断
- **frida-compile 在本机不可用** (Node v24 太新, node 版 frida 无 prebuild; 其 Compiler 在原生绑定里):
  改用 **esbuild** 打包: `esbuild hook_rpc.js --bundle --format=iife --platform=neutral -o hook_rpc_compiled.js`
  (注意: ESM 的 `export` 会被 Frida QuickJS 拒, 必须 `--format=iife`; 旧 bundle 备份为 hook_rpc_compiled.old.js)

### 验证
- ✅ ai.switch.get -> SUCCESS
- ✅ device.info -> 真实设备数据
- ✅ 无需 x-mini-wua/x-umt 即可通过 (这两个风控头对 device.info/ai.switch 非必需; 收银台是否必需待测)

### 待办
1. ~~收银台网关路由: postcashierconsult/submitpay 走 **acs-m.confong.cn**~~ ✅ 已加分流并实测
2. ~~Flutter Dio 接代理~~ ✅ 已接 (auth 真实模式自动登录 + adb reverse + analyze 干净)
3. 真机最小闭环联调: 扫码->device.info->选模式->下单->收银台->支付宝拉起 (进行中)

---

## 调整11: 下单到收银台链路命令行预演 (部分闭环) 🔬

> 用 curl 直接打代理, 提前探明收银台网关是否需要额外风控头 (App 还在 Flutter debug 构建中, 不值得干等)

### 探明结果 (4 个真实接口实测)
| 接口 | 网关 | 结果 |
|---|---|---|
| order.render.execute (RENDER_ORDER) | acs.m.taobao.com | ✅ SUCCESS, 返回算价 (actualPayAmount=184, relationshipId=10197) — 仅渲染不产生真实订单 |
| postcashierconsult (历史 bizOrderId) | **acs-m.confong.cn** | ✅ SUCCESS, 返回完整收银台 dinamicx UI 容器 |
| submitpay (我猜的入参) | **acs.m.taobao.com** (不是 confong!) | ⚠️ 网关+签名通过, 业务层 FAIL_SYS_BIZPARAM_MISSED (入参结构猜错) |

### 关键收获
1. **收银台网关分流正确, 无需额外风控头**: postcashierconsult 走 acs-m.confong.cn 一次就 SUCCESS, 证明 x-devid 修复对收银台也生效, 不需要 x-mini-wua/x-umt
2. **order.render.execute 仅"算价/预演"**: 返回 relationshipId + 价格, 但无 bizOrderId; 不产生真实订单
3. **submitpay 的真实网关是 acs.m.taobao.com** (抓包确认), 与 postcashierconsult 的 acs-m.confong.cn 不同!
4. **submitpay 入参是动态容器协议**: `{"submit":"{\"endpoint\":{...},\"data\":{\"paymentMethod_ALIPAY_BATCH_ESCROW_APP\":{...}}}"}` —— 阿里 Cashier dinamicx 协议, 非简单结构, 需用 cashierconsult 返回的真实容器树构造
5. **bizOrderId 来源仍未明**: render.execute 不产生; cashierconsult 传的 bizOrderId 来自历史订单 (user.order.list 里的 bizOrderId); 真实"下单"接口 (产生新 bizOrderId) 仍未抓到

### 仍需抓包确认
- 真实下单接口 (render.execute 之后、cashierconsult 之前, 产生新 bizOrderId 的那步)
- submitpay 完整入参 (从 cashierconsult 返回的容器树提取, 含选中的 paymentMethod)
- orderStatus / cancelOrder 真实接口名 (仍是猜的 mtop.tmall.campus.order.*)

### 操作风险提示
- cashierconsult/submitpay 用真实 bizOrderId 会触碰真实账户 (但本次用历史 CLOSED 订单, 仅咨询不会扣款)
- 真实下单 (新订单) 会产生待支付订单, 建议小金额(标准洗¥1.84)且能后续取消

### 代理稳定性坑 (踩了)
- HTTPServer 单线程: 一个请求卡住会堵住整个代理 (之前 order.render.execute 超时拖死代理)
- flutter run 构建时设备资源紧张 + frida-server 可能被多 attach 压垮 -> attach 抛 ProtocolError timeout
- 应对: 重启 frida-server (`pkill + nohup`) + 重启代理; 代理 init_frida 每次重读 pid (App 可能被系统重启, pid 会变)

---

## 调整12: WebView CDP 抓包 - 完整下单链路全部曝光 🎯🎯

### 为什么 HttpCanary 抓不到下单接口
- order.render.execute / order.create.execute 走 **H5 (WebView) 的 JSBridge -> native mtopsdk**, 但 HttpCanary VPN 漏抓了这部分 (可能 JSBridge native 调用绕过 VPN 或时序问题)
- 设备详情页是 H5: `share.confong.cn/app/tmall-xiaoyuan/tmxy-m-share/laundry/deviceDetail`
- HttpCanary 全库搜不到任何 order/render/create

### 解决: Chrome DevTools Protocol (CDP) 抓 H5 流量
设备 Magisk 29 + LSPosed 已装, 且天猫校园 WebView **调试默认开着** (`@webview_devtools_remote_<pid>` socket 存在):
1. `adb forward tcp:9222 localabstract:webview_devtools_remote_<pid>`
2. CDP `/json/list` 拿页面 webSocketDebuggerUrl
3. 注入 JS 包裹 `XMLHttpRequest.send` + `fetch` + `lib.mtop.request`, 通过 `console.log` 回传请求 URL+body
4. 监听 `Runtime.consoleAPICalled` 事件收集

**关键坑:**
- CDP 端点用 `/json/list` (不是 `/json`, 后者返回空)
- websocket-client 要 `suppress_origin=True` (CDP 不接受 Origin header)
- Frida hook Java 方法 (URL/HttpURLConnection) 全触发反 Frida (SIGSEGV/connection closed), 连 URL.<init> 都被杀. **CDP 注入 JS 是唯一不触发反 Frida 的抓法**
- 工具: capture_webview.py (注入 HOOK_JS, 不需 Frida, 不崩 App)

### 完整下单链路 (H5 调用序列, 一次性全部抓到)
```
1. mtop.tmall.campus.share.applet.activity.list.withdetail   (设备活动/优惠)
2. mtop.tmall.campus.share.order.render.execute               (RENDER_ORDER 算价, 返回 totalAmount + relationshipId)
3. mtop.tmall.campus.share.general.uuid.get                   (OUT_UUID_SEQUENCE_GET, sequenceType: ORDER_CREATE_OUT_ID_SEQUENCE) -> 返回 isvOrderId
4. ⭐ mtop.tmall.campus.share.order.create.execute           (CREATE_ORDER, 传 isvOrderId) -> 产生真实订单 bizOrderId
5. mtop.tmall.campus.share.applet.general.user.argeement.update (USER_AGREEMENT_UPDATE)
6. mtop.cashierplatform.ultron.postcashierconsult             (bizOrderIds -> 收银台容器)
7. mtop.cashierplatform.ultron.submitpay                       (从容器树填 paymentMethod -> 支付宝 actionParams)
```

### order.create.execute 完整入参 (CREATE_ORDER)
```json
{
  "isv": "CAMPUS", "businessType": "WASH_AND_CARE", "orderTypeCode": "SERVICE_ORDER",
  "paymentChannel": "TMXY_APP", "resNo": "730004902", "deviceId": "",
  "isvOrderId": 299027895,            // <- 来自 uuid.get
  "discountAmount": 0, "totalAmount": 382, "paymentAmount": 382,   // <- 来自 render.execute (分)
  "serviceItemDTOList": [             // <- 来自 render.execute / 设备模式
    {"itemType":"MAIN","serviceItemId":"102:2","serviceItemName":"标准洗","unitPrice":184,"linePriceFee":184,"serviceItemType":"WASHING_MACHINE","washDeviceType":"WASHING_MACHINE","buyAmount":"1"},
    {"itemType":"INCREMENT","parentServiceItemId":"102:2","serviceItemId":"XLJYQ1:10","unitPrice":99,"linePriceFee":99,"serviceItemType":"LAUNDRY_DETERGENT","washDeviceType":"FLUID_DISPENSER","buyAmount":"1"},
    {"itemType":"INCREMENT","parentServiceItemId":"102:2","serviceItemId":"XLJYQ2:10","unitPrice":99,"linePriceFee":99,"serviceItemType":"DISINFECTANT","washDeviceType":"FLUID_DISPENSER","buyAmount":"1"}
  ],
  "promotionDetailDTOList": [], "modelType": "FIXED_TIME_CHARGE", "campusAreaCode": 500167
}
```

### 至此整条链路 100% 搞清
- 下单: render.execute(算价) -> uuid.get(拿 isvOrderId) -> create.execute(建单) -> cashierconsult(收银台) -> submitpay(支付宝)
- 所有接口名 + 入参结构已知, 且都走 acs.m.taobao.com (仅 cashierconsult/submitpay 走 acs-m.confong.cn)
- 下一步: 在 Flutter App 实现完整闭环 (device页选模式 -> render -> uuid -> create -> cashier -> submitpay -> tobias.pay)

---

## 调整13: Flutter 下单+支付数据层实现 (真实闭环代码) ✅

### 响应结构 (各接口实测确认, 用于解析)
- `order.render.execute` (RENDER_ORDER) -> `data.response.actualPayAmount` (分, 字符串) + `relationshipId`
- `general.uuid.get` (OUT_UUID_SEQUENCE_GET) -> `data.data.response` (isvOrderId 字符串)
- `order.create.execute` (CREATE_ORDER) -> `data.orderParamDto.bizOrderId` (真实订单 id)
- `postcashierconsult` -> `data.{container, data, hierarchy, linkage}`; `data.data.paymentMethod_<PAYOPTIONID>` 是支付方式容器
- `submitpay` -> `data.actionParams` (支付宝 order string: extern_token/biz_type=trade/...)

### 代码更新
- `api_endpoints.dart`: 新增 `orderRenderExecute`/`orderUuidGet`, `createOrder` 改为 `order.create.execute`
- `order_remote_datasource.dart`: createOrder 重写为真实三步 (render->uuid->create), 提取 `_invoke` 公共方法
- `payment_remote_datasource.dart`: createPayment 重写为 cashierconsult->_buildSubmit->submitpay->actionParams
  - `_buildSubmit`: 从 cashierconsult 取所有 paymentMethod 容器(都 submit=true) + hierarchy + linkage, 组 submit 串
  - 关键: submit 与 params 完全相同 (CDP 抓包确认); 必须包含全部 paymentMethod (不只选中的)
- `dio_client.dart`: invoke 改 POST (data 走 body), 解决 submitpay 串 10KB+ 导致 GET HTTP 431
- `mock_interceptor.dart`: 兼容 POST JSON 字符串 body 的 bizData 提取
- `order_mock.dart`/`payment_mock.dart`: 对齐新多步流程 (render/uuid/create + cashierConsult 三接口 mock)

### 闭环验证 (Python 模拟, 全真实接口)
新鲜链路 render(184) -> uuid(299034602) -> create(bizOrderId 3314883361012024693) -> cashierconsult -> submitpay:
- submitpay `succeeded=true`, 拿到 **actionParams** (支付宝 order string, 含 extern_token/biz_type=trade) ✅
- 即 tobias.pay(actionParams) 所需参数已获取

### 关键坑 (踩了)
- GET URL 过长: submitpay 的 submit 串 9KB+ -> 网关 HTTP 431。必须 POST (data 走 body)
- submitpay 初版只放选中的 paymentMethod -> `PARSE_ASYNC_ULTRON_PARAMS_ERROR`; 必须放**全部** paymentMethod 容器
- 初版 params 缺 hierarchy/linkage -> 同样 parse 错; submit 与 params 结构完全相同
- 订单状态不匹配: 用半小时前的 bizOrderId -> `S_TP3_STATUS_NOT_MATCH`; 必须用新鲜待支付订单

### 验证
- ✅ flutter analyze: No issues found
- ✅ flutter test: All tests passed
- 待: 真机 App 完整闭环 (tobias 接支付宝拉起) + orderStatus/cancelOrder 真名

---

## 调整14: 真机 App 跑通首页+设备详情, 卡在 device.info 超时 (进行中)

### 已验证可用
- App 构建成功 (debug, 真实模式 USE_MOCK=false, MTOP_GATEWAY=http://127.0.0.1:9999), 装机
- App 真实模式启动: 自动登录 -> 首页 `user.order.list` 返回**真实订单** (¥1.84 松林园2栋) ✅
- 即 Flutter -> adb reverse -> 代理 -> Frida 签名 -> 真实 MTOP 在 App 内打通
- 扫码进设备详情页, device.info 真实返回设备数据 ✅

### 当前卡点: device.info 报 ServerException(receiveTimeout)
- App 报 `DioException [receive timeout] 15s` (扫码后), 代理那边却拿到了响应 (WinError 10053 连接被中止)
- 根因: App 加载设备详情页时并发调 getDevice + getWorkModes (都打 device.info) + 首页 listOrders, 这些请求在代理的 **frida getSign 步骤串行化** (frida 单 session 顺序处理 rpc.exports), 叠加超过 App 的 15s receiveTimeout
- 直测代理单次很快 (ai.switch 0.3s, device.info 0.7s), 但并发 + frida 串行 + 偶发 frida hang 导致超 15s

### 已改但未生效的代码 (下次直接重建即可)
- `app_constants.dart`: receiveTimeout 15s -> **30s** (已改, 需 rebuild+重装才生效)
- `sign_proxy.py`: 
  - HTTPServer -> **ThreadingHTTPServer** (多线程, 避免单请求阻塞全部)
  - `get_sign` 加 **20s 超时** (线程+join, 避免 frida hang 卡死代理)
  - 代理仍用 `python -u sign_proxy.py` 启动 (无缓冲看日志)

### 下次接着做 (按顺序)
1. **重建重装 App** (含 30s 超时修复):
   `flutter build apk --debug --dart-define=USE_MOCK=false --dart-define=MTOP_GATEWAY=http://127.0.0.1:9999`
   (构建约 5 分钟, 别中途杀--配置阶段慢是正常的, 之前多次误杀)
2. 运行时启动顺序 (每次):
   - `adb devices` (确认手机)
   - `adb -s YOUR_DEVICE_SERIAL reverse tcp:9999 tcp:9999`
   - 设备起 frida-server: `adb -s YOUR_DEVICE_SERIAL shell "su -c 'pgrep frida-server || nohup /data/local/tmp/frida-server >/dev/null 2>&1 &'"`
   - 打开原版天猫校园 App (保持登录态): `adb -s YOUR_DEVICE_SERIAL shell monkey -p com.tmall.campus.and -c android.intent.category.LAUNCHER 1`
   - `python -u sign_proxy.py` (后台, 看实时日志)
   - 探活: `curl "http://127.0.0.1:9999/mtop?api=mtop.tmall.campus.content.post.ai.switch.get&data=%7B%7D"` 应 <2s
   - `adb -s YOUR_DEVICE_SERIAL install -r build/app/outputs/flutter-apk/app-debug.apk`
   - `adb -s YOUR_DEVICE_SERIAL shell am start -n com.kaltsit.campus.and/.MainActivity`
3. 测完整闭环: 首页扫码 730004902 -> 选模式(标准洗) -> 支付并启动
   - 盯代理日志看 render.execute -> uuid.get -> create.execute -> cashierconsult -> submitpay 序列
   - PaymentPage 应弹出 actionParams (tobias 未接入, 显示参数+标"SDK待接入")
4. 若 30s 还超时: 进一步优化代理 (device.info 响应短缓存, 避免 getDevice+getWorkModes 重复请求)

### 仍遗留
- tobias 支付宝拉起: 工具链冲突 (Gradle9+JDK25), 待解决. 当前能拿到 actionParams, 只差拉起支付宝 App
- orderStatus/cancelOrder 真实接口名: 还是猜的, 下次抓包补

---

## 调整15: 收拾烂摊子 - device.info 超时根因定位 + 全链路打通 + 多处解析 bug 修复 🎯

> 交接摘要说卡点是"并发请求 frida 串行化", 拟靠 30s 超时硬扛。实际排查发现真根因完全不同, 且修了 4 个前任被超时挡住没发现的解析 bug。最终完整闭环在 App 内打通到支付宝 actionParams。

### device.info 超时真正根因 = Android 15 cached app freezer (不是并发串行化)
- 现象: 原版 App 切后台后 ~15-45s, 代理 getSign hang (curl 超时), 代理日志 ConnectionAbortedError [WinError 10053]
- 定位: 原版 App 前台时探活 0.2s, 切后台 45s 后探活 hang 12s。原版 App 进程没死(pid 还在), 是被**冻结**
- 排除的错误猜想:
  - ~~多 frida-server 进程抢端口~~: `pgrep -f frida-server` 自匹配 (命令串含 "frida-server"), 实际只有 1 个进程持 27042。用 `ps -A -o PID,NAME | grep frida-server` 才准
  - ~~attach 时机~~: 冷启动时 attach 会触发 frida-java-bridge tryGetEnvJvmti access violation (NULL JVM env), 等原版 App 到 MainActivity 前台再 attach 即可。这是独立于 freezer 的另一个坑
- 真根因: motorola 的后台冻结机制冻原版 App 进程 -> frida Java.perform/getMtopApiSign hang -> 卡死 frida JS 单线程队列 -> 级联超时
- **无效的修复**: `settings put global cached_app_freezer_enabled 0`; `am set-standby-bucket active`; `dumpsys deviceidle whitelist +`; `cmd appops set RUN_ANY_IN_BACKGROUND allow` (motorola DeviceGuard 独立冻结, adb 改不了)
- **唯一可靠解: split-screen 分屏** (两 App 都 perceivable, 原版不冻)。用户手动从最近任务长按分屏。验证: 分屏后 45s 仍 0.25s SUCCESS
- 30s receiveTimeout (app_constants.dart) + device.info 去重只是缓解兜底

### 修复的真实解析 bug (mock 结构与真实不符, 掩盖了所有问题)
1. **device.info 工作模式**: `getDevice`+`getWorkModes` 两次同参调 device.info -> 合并为 `getDeviceDetail` 一次调用 (record 返回)。真实模式数据在 `data.data.deviceResponse.deviceWorkingModelDTOS[0].priceModelList` (代码原读顶层 `data.data.deviceWorkingModelDTOS` -> 空)。`isOpen:"true"`/`price:"184"` 是字符串 (代码 `==true`/`as num?` 失效) -> 加 `_truthy`/`_parsePrice` 兼容。修后 4 模式正常显示 (标准洗¥1.84/大件¥2.76/单脱水¥0.46/桶自洁¥0.50)
2. **cashierconsult _buildSubmit 双跳**: paymentMethod_* 在 `mtop.data.data` (consultResp['data']), endpoint/hierarchy/linkage 在 `mtop.data` 顶层。原代码 `consultData=consultResp['data']; dd=consultData['data']` 多跳一层 -> 空 -> "收银台未返回支付方式"。改成 `dd=consultResp['data']`, hierarchy/linkage/endpoint 取 consultResp 顶层
3. **真实模式鉴权**: AuthNotifier.build() 真实模式直接返回 doHaveLogin (寄生原版 App 会话, 原版走淘宝 SSO)。SMS 接口是 Mock 专用假 API。logout 真实模式改 no-op+提示 (否则登出卡死登录页)
4. (遗留) **listOrders 解析**: 代码读 `mtop.data['orders']`, 真实在 `mtop.data.data.orderListResponses`。首页能显示真实订单 (另有路径, 待复核)

### 端到端验证 (探针 + App)
- Python 探针 (temp/probe_cashier.py) 走完整 render->uuid->create->cashierconsult->submitpay, 拿到真实 actionParams (`_input_charset="UTF-8"&...&biz_type="trade"&extern_token=...`, succeeded=true)
- App 内实测: 扫码 730004902 -> 选标准洗 -> 支付并启动 -> 立即支付 -> submitpay 返回 actionParams SUCCESS, 弹窗展示 ✅

### 其他清理
- sign_proxy.py: 删内嵌死代码 HOOK_JS (从不用, init_frida 加载 hook_rpc_compiled.js); 修 docstring 端口 8888->9999; 删调试 print (每请求打全 sid/utdid)
- .claude/settings.json: 修 esbuild 命令 `--format=esm`->`--format=iife` (esm 会被 Frida QuickJS 拒), `--outfile`->`-o`
- 验证: flutter analyze 干净 + All tests passed + 构建成功装机

### 仍遗留
- tobias 拉起支付宝 (Gradle9+JDK25 工具链冲突) — 注: tobias 从未装过(pub cache 无留存, "冲突"是预判), 待回原加回 pubspec 实测真实报错
- orderStatus/cancelOrder 真实接口名 (cancelOrder 用猜的, 测试产生的多个 ¥1.84 待支付订单无法可靠取消, 等待自动过期)
- listOrders 解析路径复核 (首页当前能显示订单, 但代码路径疑似不对)

---

## 调整16: 洗衣液/消毒液加购 + listOrders 解析修复 (进行中)

### #1 洗衣液/消毒液加购 ✅ (代码完工, 端到端 render 验证通过, 待限流凉后 App 闭环)
- 真实数据 (探针 dump device.info): 每个 main mode 带 incrementPriceModelList (2 类)
  - fluid 加购 (洗衣液 key=XLJYQ1 / 消毒液 key=XLJYQ2, isFluidDispenserMode="true"): 多档 1-3份可选 (¥0.99/1.79/2.69), fluidDispenserSelectConfig 指定默认 1档(defaultSelect=true) -> 真实订单 ¥3.82 = 标准洗184+洗衣液99+消毒液99
  - simple 加购 (杀菌 key=104:1): isOpen=false 不可用, 跳过
- 改动:
  - NEW add_on.dart (plain 类, 非 Freezed): AddOnOption(档位) / AddOnGroup(分类) / AddOnSelection(传 createOrder) + serviceItemTypeForAddOn (洗衣液LAUNDRY_DETERGENT/消毒液DISINFECTANT/杀菌STERILIZE)
  - device_remote_datasource: getDeviceDetail 返回 addOnsByMode; _parseAddOns 解析 fluid 加购 (isFluidDispenserMode 且 tiers isOpen=true)
  - device_detail_page: 加购 UI (选中模式才显示, group chips: 不添加/各档位), 默认选 defaultTier (1档), 底栏总价 = mode + sum(选中档位), _onPay 构建 AddOnSelection 传 createOrder
  - order_remote_datasource: createOrder 加 addOns 参数 + _buildServiceItems (MAIN + INCREMENT 项, INCREMENT 严格对齐调整12: parentServiceItemId/serviceItemType/washDeviceType)
  - mock: device_mock 给标准洗/大件洗加 incrementPriceModelList
- 端到端探针验证: render datalen 1047 (无加购 586), **actualPayAmount=382 (加购正确计入) ✅**
- **卡限流**: create.execute 返回 `999::亲,操作太频繁了~` (本轮建了太多订单触发), 非代码问题. render 全程对, INCREMENT 结构对. 冷却后正常一单不触发. 设了 25min 提醒重试

### #5 listOrders 解析修复 ✅
- 真实结构 (探针): orders 在 `mtop.data.data.orderListResponses` (代码原读 `mtop.data['orders']` -> home 能显示订单另有路径)
- 每订单字段名与 Order 实体不同 (bizOrderIdStr vs orderId, totalAmountYuan(元字符串) vs totalAmountFen, gmtCreate vs createdAt, payStatusEnum/orderDetailStatus vs status)
- 修: listOrders 双路径 (真实 orderListResponses -> _orderFromListMap 手动字段映射+状态推断; mock orders -> Order.fromJson). 不动 Order 实体/jsonKey, 不动 mock
- 状态映射: 实测仅 CLOSED 一种 (20 单全 CLOSED+ERROR_COMPLETE异常完结); WAIT/UNPAID->pending, TRADE_SUCCESS+FULFIL->running, CLOSED->completed, CANCELLED->cancelled. 真实运行时再微调
- flutter analyze 干净 + All tests passed

### 待办
- #2 tobias (限流凉后重建时加回 pubspec 实测工具链冲突)
- #3/#4 orderStatus/cancelOrder 真名 (需抓包)
- #6 烘干机/吹风机流程验证


