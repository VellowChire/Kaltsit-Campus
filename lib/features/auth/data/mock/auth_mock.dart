import 'package:kaltsit_campus/core/constants/api_endpoints.dart';
import 'package:kaltsit_campus/core/network/mock_interceptor.dart';

/// 注册认证相关 Mock 数据
void registerAuthMocks(MockInterceptor mock) {
  // 发送验证码: 返回 mockCode=1234 (仅 Mock 模式, 方便测试)
  mock.register(ApiEndpoints.sendSmsCode, (data) {
    final phone = data['phone'] as String? ?? '13800138000';
    return <String, dynamic>{
      'success': true,
      'expireSeconds': 60,
      'mockCode': '1234',
      'phone': phone,
    };
  });

  // 验证码登录: 任意验证码均成功 (Mock 模式)
  mock.register(ApiEndpoints.loginBySmsCode, (data) {
    final phone = data['phone'] as String? ?? '13800138000';
    return <String, dynamic>{
      'token': <String, dynamic>{
        'access_token': 'mock_access_${phone}_${DateTime.now().millisecondsSinceEpoch}',
        'refresh_token': 'mock_refresh_token',
        'user_id': '10086',
        'expires_in': 7200,
      },
      'user': <String, dynamic>{
        'midNickName': '校园用户',
        'campusNickName': '校园用户',
        'phone': phone,
        'avatarUrl': null,
        'doHaveLogin': true,
        'realNameAuthentication': false,
      },
    };
  });

  // 获取用户信息
  mock.register(ApiEndpoints.getUser, (data) {
    return <String, dynamic>{
      'midNickName': '校园用户',
      'campusNickName': '校园用户',
      'phone': '13800138000',
      'avatarUrl': null,
      'doHaveLogin': true,
      'realNameAuthentication': false,
    };
  });
}
