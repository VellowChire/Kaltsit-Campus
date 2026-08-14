import 'package:kaltsit_campus/core/constants/api_endpoints.dart';
import 'package:kaltsit_campus/core/errors/exceptions.dart';
import 'package:kaltsit_campus/core/network/api_client.dart';

import '../../domain/entities/login_response.dart';

/// 认证远程数据源
class AuthRemoteDataSource {
  AuthRemoteDataSource(this._client);

  final ApiClient _client;

  /// 发送短信验证码
  Future<SendCodeResult> sendSmsCode(String phone) async {
    final res = await _client.invoke<Map<String, dynamic>>(
      api: ApiEndpoints.sendSmsCode,
      data: {'phone': phone},
      fromJson: (d) => d is Map ? Map<String, dynamic>.from(d) : <String, dynamic>{},
    );
    if (!res.success || res.data == null) {
      throw ServerException(code: res.code, message: res.message);
    }
    return SendCodeResult.fromJson(res.data!);
  }

  /// 验证码登录
  Future<LoginResponse> login(String phone, String code) async {
    final res = await _client.invoke<Map<String, dynamic>>(
      api: ApiEndpoints.loginBySmsCode,
      data: {'phone': phone, 'code': code},
      fromJson: (d) => d is Map ? Map<String, dynamic>.from(d) : <String, dynamic>{},
    );
    if (!res.success || res.data == null) {
      throw ServerException(code: res.code, message: res.message);
    }
    return LoginResponse.fromJson(res.data!);
  }

  /// 获取用户信息
  Future<Map<String, dynamic>> getUser() async {
    final res = await _client.invoke<Map<String, dynamic>>(
      api: ApiEndpoints.getUser,
      data: {'platForm': 'android'},
      fromJson: (d) => d is Map ? Map<String, dynamic>.from(d) : <String, dynamic>{},
    );
    if (!res.success || res.data == null) {
      throw ServerException(code: res.code, message: res.message);
    }
    return res.data!;
  }
}
