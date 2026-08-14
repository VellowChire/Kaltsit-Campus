import 'package:dio/dio.dart';
import '../storage/secure_storage.dart';

/// 认证拦截器 - 注入 Token 到请求头
class AuthInterceptor extends Interceptor {
  AuthInterceptor({required this.secureStorage});

  final SecureStorage secureStorage;

  @override
  Future<void> onRequest(
    RequestOptions options,
    RequestInterceptorHandler handler,
  ) async {
    // Mock 模式下不需要 token
    if (options.extra['isMock'] == true) {
      return handler.next(options);
    }

    final token = await secureStorage.getAccessToken();
    if (token != null && token.isNotEmpty) {
      options.headers['x-auth-token'] = token;
      options.headers['Authorization'] = 'Bearer $token';
    }
    handler.next(options);
  }
}
