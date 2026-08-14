/// 失败 - domain 层使用的错误类型 (密封类)
sealed class Failure {
  final String message;
  const Failure(this.message);
}

class ServerFailure extends Failure {
  final String? code;
  const ServerFailure({this.code, String message = '服务器错误'}) : super(message);
}

class CacheFailure extends Failure {
  const CacheFailure({String message = '缓存错误'}) : super(message);
}

class AuthFailure extends Failure {
  const AuthFailure({String message = '未登录或登录已过期'}) : super(message);
}

class NetworkFailure extends Failure {
  const NetworkFailure({String message = '网络连接失败'}) : super(message);
}
