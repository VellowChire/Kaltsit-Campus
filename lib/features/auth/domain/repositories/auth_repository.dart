import '../entities/login_response.dart';
import '../entities/user_info.dart';

/// 认证仓库 (domain 抽象)
abstract class AuthRepository {
  /// 获取当前登录用户 (无则 null)
  Future<UserInfo?> getCurrentUser();

  /// 发送短信验证码
  Future<SendCodeResult> sendSmsCode(String phone);

  /// 验证码登录
  Future<LoginResponse> login(String phone, String code);

  /// 登出
  Future<void> logout();

  /// 刷新 token
  Future<bool> refreshToken();
}
