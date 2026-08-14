/// MTOP API 端点常量 (逆向自 com.tmall.campus.and v5.5.0)
///
/// 所有 API 走阿里 MTOP 协议, 格式: mtop.domain.action
/// 版本默认 1.0
class ApiEndpoints {
  ApiEndpoints._();

  // ============ 认证 (自定义, 原App用淘宝SSO, 第三方App自行实现手机号验证码) ============
  /// 发送短信验证码
  static const String sendSmsCode = 'mtop.tmall.campus.auth.smscode.send';
  /// 短信验证码登录
  static const String loginBySmsCode = 'mtop.tmall.campus.auth.smscode.login';

  // ============ 用户/认证 ============
  /// 获取用户信息
  static const String getUser = 'mtop.tmall.campus.member.app.user.get';
  /// 获取用户Profile
  static const String getProfile = 'mtop.tmall.campus.member.user.profile.get';
  /// 更新用户Profile
  static const String setProfile = 'mtop.tmall.campus.member.user.profile.set';
  /// 学生认证信息
  static const String getCertification =
      'mtop.tmall.campus.content.user.invitation.certification.info.get';
  /// 手机号AccessToken
  static const String getPhoneAccessToken =
      'mtop.tmall.campus.user.phone.access.token.get';
  /// 设备登录上报
  static const String reportDeviceLogin =
      'mtop.tmall.campus.member.app.user.device.login.report';

  // ============ 收银台/支付 (抓包确认, Host: acs-m.confong.cn) ============
  /// 收银台咨询 - 返回支付方式列表
  static const String cashierConsult =
      'mtop.cashierplatform.ultron.postcashierconsult';
  /// 提交支付 - 返回支付宝/微信支付参数 (actionParams)
  static const String submitPay = 'mtop.cashierplatform.ultron.submitpay';
  /// 验证支付 (待抓, 暂用猜的)
  static const String verifyPayment = 'mtop.tmall.campus.payment.verify';
  /// 支付能力查询
  static const String payAbility = 'mtop.tmall.campus.cashier.pay.ability.get';
  /// 支付方式列表
  static const String payMethodList =
      'mtop.tmall.campus.cashier.pay.method.get';
  /// 选择支付方式
  static const String selectPayMethod =
      'mtop.tmall.campus.cashier.pay.method.select';
  /// 重新检查订单
  static const String recheckOrder =
      'mtop.tmall.campus.cashier.payment.order.recheck';
  /// 轮询会员码
  static const String pollMemberCode =
      'mtop.tmall.campus.cashier.membercode.poll';
  /// 支付优惠查询
  static const String payPromotion =
      'mtop.tmall.campus.cashier.pay.method.promotion.get';

  // ============ 订单(洗衣/洗护) ============
  /// 用户订单列表 (businessType=WASH_AND_CARE) - 逆向自原App
  static const String userOrderList =
      'mtop.tmall.campus.share.applet.general.user.order.list';
  /// 渲染/算价订单 (Frida hook 确认, requestType=RENDER_ORDER) - 仅算价不建单
  static const String orderRenderExecute = 'mtop.tmall.campus.share.order.render.execute';
  /// 下单序列号获取 (CDP 抓包确认, requestType=OUT_UUID_SEQUENCE_GET)
  static const String orderUuidGet = 'mtop.tmall.campus.share.general.uuid.get';
  /// 创建订单 (CDP 抓包确认, requestType=CREATE_ORDER) -> 返回 bizOrderId
  static const String createOrder = 'mtop.tmall.campus.share.order.create.execute';
  /// 查询订单状态 (待抓, 暂用猜的)
  static const String orderStatus = 'mtop.tmall.campus.order.status.get';
  /// 取消订单 (待抓, 暂用猜的)
  static const String cancelOrder = 'mtop.tmall.campus.order.cancel';
  /// 会员码
  static const String memberCode = 'mtop.tmall.campus.member.membercode.get';

  // ============ 设备 (抓包确认) ============
  /// 设备信息查询 (POST, 逆向确认)
  static const String deviceInfo =
      'mtop.tmall.campus.share.applet.general.device.info';
  /// 设备工作模式列表 (待抓, 暂用猜的)
  static const String deviceWorkModes = 'mtop.tmall.campus.device.workmode.list';

  // ============ Mesh设备控制 ============
  /// 获取Mesh通信序列号
  static const String meshSeqGet = 'mtop.tmall.campus.guide.mesh.seq.get.usr';
  /// 更新Mesh序列号
  static const String meshSeqUpdate =
      'mtop.tmall.campus.guide.dorm.mesh.seq.update.usr';

  // ============ NFC ============
  /// 解析NFC一卡通
  static const String nfcCardParse = 'mtop.tmall.campus.guide.nfc.card.usr.parse';

  // ============ 配置 ============
  /// App通用配置
  static const String appTemplate = 'mtop.tmall.campus.guide.app.common.template.get';
  /// 页面资源推荐
  static const String pageRecommend =
      'mtop.tmall.kangaroo.core.service.route.FixResPageRecommend';

  /// 所有 API 默认版本
  static const String defaultVersion = '1.0';
}
