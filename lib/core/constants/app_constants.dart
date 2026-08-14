/// 全局应用常量
class AppConstants {
  AppConstants._();

  /// App 名称
  static const String appName = 'Kaltsit Campus';

  /// 运行模式: true=使用Mock数据, false=调用真实MTOP接口
  /// 通过 --dart-define=USE_MOCK=false 切换
  static const bool useMock = bool.fromEnvironment(
    'USE_MOCK',
    defaultValue: true,
  );

  /// 环境标识: 0=生产, 1=预发
  static const int env = int.fromEnvironment('ENV', defaultValue: 0);

  /// MTOP 网关地址 (抓包确认: acs.m.taobao.com/gw/{api}/{version}/?data=...)
  static const String mtopGateway = String.fromEnvironment(
    'MTOP_GATEWAY',
    defaultValue: 'https://acs.m.taobao.com',
  );

  /// MTOP 网关路径前缀
  static const String mtopGwPath = '/gw';

  /// 后端域名(逆向自原App LocalUrls.kt)
  static const String bizHost = 'https://biz.confong.cn';
  static const String shareHost = 'https://share.confong.cn';
  static const String certificationHost = 'https://certification.confong.cn';
  static const String campusContentHost = 'https://campus-content.confong.cn';

  /// MTOP 应用标识 (抓包确认 x-appkey: 34270422)
  static const String mtopAppKey = String.fromEnvironment(
    'MTOP_APP_KEY',
    defaultValue: '34270422',
  );
  static const String mtopAppVersion = '1.0.0';
  static const String mtopSdkVersion = '5.5.0';

  /// 网络超时 (签名代理要做 frida 签名+转发, 并发请求在 frida 串行化, 需宽松超时)
  static const Duration connectTimeout = Duration(seconds: 15);
  static const Duration receiveTimeout = Duration(seconds: 30);
}
