import 'api_response.dart';

/// API 客户端抽象接口
///
/// MTOP 是单一入口调用模式: 一个 endpoint 接收不同 api name,
/// 因此不采用 REST 风格的 get/post, 而是统一 invoke.
abstract class ApiClient {
  /// 调用 MTOP 接口
  ///
  /// [api] MTOP API name, e.g. "mtop.tmall.campus.member.app.user.get"
  /// [version] API版本, 默认 "1.0"
  /// [data] 请求数据 (对应 MTOP data 字段)
  /// [fromJson] 响应 data 字段的解析函数
  Future<ApiResponse<T>> invoke<T>({
    required String api,
    String version = '1.0',
    Map<String, dynamic>? data,
    T Function(dynamic)? fromJson,
  });
}

/// Mock 客户端 - 仅用于开发
abstract class MockClient {
  /// 根据 api name 获取 mock 响应 JSON
  Map<String, dynamic>? getMock(String api);
}
