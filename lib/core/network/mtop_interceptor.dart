import 'package:dio/dio.dart';

import '../constants/app_constants.dart';

/// MTOP 拦截器 - 构造 MTOP 协议请求头
///
/// 抓包确认的请求格式:
///   GET https://acs.m.taobao.com/gw/{api}/{version}/?data=urlencoded JSON
///   Headers: x-t, x-sign, x-appkey, x-pv, x-uid, x-sid, x-utdid, x-mini-wua, x-umt...
///
/// ⚠️ 签名 (x-sign/x-mini-wua/x-umt) 是动态风控值, 算法在 mtopsdk native,
///    必须用 Frida hook 才能生成. 当前为占位, 真实请求会被网关拒(FAIL_SYS_ILLEGAL_ACCESS).
///    USE_MOCK=true 时不触发(被 MockInterceptor 拦截).
class MtopInterceptor extends Interceptor {
  MtopInterceptor();

  @override
  void onRequest(RequestOptions options, RequestInterceptorHandler handler) {
    if (options.extra['isMock'] == true) {
      handler.next(options);
      return;
    }

    final ts = (DateTime.now().millisecondsSinceEpoch ~/ 1000).toString();
    options.headers['x-t'] = ts;
    options.headers['x-appkey'] = AppConstants.mtopAppKey;
    options.headers['x-pv'] = '6.2';
    options.headers['x-platform'] = 'android';
    options.headers['x-app-ver'] = AppConstants.mtopSdkVersion;
    options.headers['x-features'] = '27';
    options.headers['x-bx-version'] = '6.5.90';
    options.headers['x-ttid'] =
        '${AppConstants.mtopAppKey}@TmallCampusAndroid_${AppConstants.mtopSdkVersion}';
    options.headers['user-agent'] =
        'MTOPSDK/3.1.1.7 (Android;15;Flutter;KaltsitCampus)';

    // ===== 以下需 Frida hook mtopsdk 获取/生成 (当前占位) =====
    options.headers['x-utdid'] = ''; // 设备唯一标识
    options.headers['x-uid'] = ''; // 登录用户ID
    options.headers['x-sid'] = ''; // session id
    options.headers['x-campus-id'] = ''; // 校区ID
    options.headers['x-sign'] = ''; // 签名 (ts+appKey+token+data)
    options.headers['x-mini-wua'] = ''; // 风控
    options.headers['x-umt'] = ''; // 风控

    handler.next(options);
  }
}
