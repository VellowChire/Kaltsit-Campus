import 'package:flutter_secure_storage/flutter_secure_storage.dart';
import '../utils/logger.dart';

/// 安全存储 - 保存 Token 等敏感信息
class SecureStorage {
  SecureStorage();

  final FlutterSecureStorage _storage = const FlutterSecureStorage(
    aOptions: AndroidOptions(encryptedSharedPreferences: true),
  );

  // ============ Keys ============
  static const _kAccessToken = 'access_token';
  static const _kRefreshToken = 'refresh_token';
  static const _kUserId = 'user_id';
  static const _kUserPhone = 'user_phone';

  // ============ Access Token ============
  Future<String?> getAccessToken() => _storage.read(key: _kAccessToken);

  Future<void> saveAccessToken(String token) =>
      _storage.write(key: _kAccessToken, value: token);

  // ============ Refresh Token ============
  Future<String?> getRefreshToken() => _storage.read(key: _kRefreshToken);

  Future<void> saveRefreshToken(String token) =>
      _storage.write(key: _kRefreshToken, value: token);

  // ============ User ID ============
  Future<String?> getUserId() => _storage.read(key: _kUserId);

  Future<void> saveUserId(String id) => _storage.write(key: _kUserId, value: id);

  // ============ User Phone ============
  Future<String?> getUserPhone() => _storage.read(key: _kUserPhone);

  Future<void> saveUserPhone(String phone) =>
      _storage.write(key: _kUserPhone, value: phone);

  // ============ 批量保存 / 清除 ============
  Future<void> saveAuth({
    required String accessToken,
    String? refreshToken,
    String? userId,
    String? phone,
  }) async {
    await Future.wait([
      saveAccessToken(accessToken),
      if (refreshToken != null) saveRefreshToken(refreshToken),
      if (userId != null) saveUserId(userId),
      if (phone != null) saveUserPhone(phone),
    ]);
    logger.d('SecureStorage: 认证信息已保存');
  }

  Future<void> clearAll() async {
    await _storage.deleteAll();
    logger.d('SecureStorage: 已清除全部认证信息');
  }
}
