/// 自定义异常 - 用于 data 层向上抛出
class ServerException implements Exception {
  final String? code;
  final String message;
  ServerException({this.code, required this.message});

  @override
  String toString() => 'ServerException($code): $message';
}

class CacheException implements Exception {
  final String message;
  CacheException({this.message = '缓存读取失败'});

  @override
  String toString() => 'CacheException: $message';
}

class AuthException implements Exception {
  final String message;
  AuthException({this.message = '未登录或登录已过期'});

  @override
  String toString() => 'AuthException: $message';
}

class NetworkException implements Exception {
  final String message;
  NetworkException({this.message = '网络连接失败'});

  @override
  String toString() => 'NetworkException: $message';
}
