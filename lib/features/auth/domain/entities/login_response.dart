import 'package:freezed_annotation/freezed_annotation.dart';

import 'token_model.dart';
import 'user_info.dart';

part 'login_response.freezed.dart';
part 'login_response.g.dart';

/// 登录响应 (token + user)
@freezed
class LoginResponse with _$LoginResponse {
  const factory LoginResponse({
    @JsonKey(name: 'token') TokenModel? token,
    @JsonKey(name: 'user') UserInfo? user,
  }) = _LoginResponse;

  factory LoginResponse.fromJson(Map<String, dynamic> json) =>
      _$LoginResponseFromJson(json);
}

/// 发送验证码结果
@freezed
class SendCodeResult with _$SendCodeResult {
  const factory SendCodeResult({
    @JsonKey(name: 'success') @Default(false) bool success,
    @JsonKey(name: 'expireSeconds') @Default(60) int expireSeconds,
    /// 仅 Mock 模式返回验证码, 方便测试登录 (真实环境不返回)
    @JsonKey(name: 'mockCode') String? mockCode,
  }) = _SendCodeResult;

  factory SendCodeResult.fromJson(Map<String, dynamic> json) =>
      _$SendCodeResultFromJson(json);
}
