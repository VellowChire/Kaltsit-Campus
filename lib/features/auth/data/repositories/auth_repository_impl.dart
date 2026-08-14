import 'package:kaltsit_campus/core/storage/secure_storage.dart';
import 'package:kaltsit_campus/core/utils/logger.dart';

import '../../domain/entities/login_response.dart';
import '../../domain/entities/user_info.dart';
import '../../domain/repositories/auth_repository.dart';
import '../datasources/auth_remote_datasource.dart';

/// 认证仓库实现
class AuthRepositoryImpl implements AuthRepository {
  AuthRepositoryImpl({
    required AuthRemoteDataSource remoteDataSource,
    required SecureStorage secureStorage,
  })  : _remote = remoteDataSource,
        _secureStorage = secureStorage;

  final AuthRemoteDataSource _remote;
  final SecureStorage _secureStorage;

  @override
  Future<UserInfo?> getCurrentUser() async {
    final token = await _secureStorage.getAccessToken();
    if (token == null || token.isEmpty) return null;
    try {
      final data = await _remote.getUser();
      return UserInfo.fromJson(data);
    } catch (e, st) {
      logger.e('getCurrentUser 失败', e, st);
      return null;
    }
  }

  @override
  Future<SendCodeResult> sendSmsCode(String phone) {
    return _remote.sendSmsCode(phone);
  }

  @override
  Future<LoginResponse> login(String phone, String code) async {
    final res = await _remote.login(phone, code);
    if (res.token != null) {
      await _secureStorage.saveAuth(
        accessToken: res.token!.accessToken,
        refreshToken: res.token!.refreshToken,
        userId: res.token!.userId,
        phone: phone,
      );
      logger.i('登录成功: $phone');
    }
    return res;
  }

  @override
  Future<void> logout() async {
    await _secureStorage.clearAll();
    logger.i('已登出');
  }

  @override
  Future<bool> refreshToken() async {
    // TODO: P8 接入真实 refresh token 逻辑
    return false;
  }
}
