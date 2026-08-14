import 'dart:convert';

import 'package:dio/dio.dart';
import '../constants/app_constants.dart';
import '../utils/logger.dart';
import 'api_client.dart';

/// Mock 拦截器 - 开发阶段返回本地模拟数据
///
/// 当 AppConstants.useMock == true 时, 拦截所有 MTOP 请求,
/// 根据 api name 从注册表查找 mock handler 并直接 resolve 响应.
/// 各 feature 通过 register() 注册自己的 mock 数据.
class MockInterceptor extends Interceptor implements MockClient {
  MockInterceptor();

  /// mock handler 注册表: api -> (requestData) -> mockJsonResponse
  final Map<String, Map<String, dynamic> Function(Map<String, dynamic> data)>
      _handlers = {};

  /// 注册 mock handler
  void register(
    String api,
    Map<String, dynamic> Function(Map<String, dynamic> data) handler,
  ) {
    _handlers[api] = handler;
    logger.d('MockInterceptor: 注册 $api');
  }

  @override
  Map<String, dynamic>? getMock(String api) {
    final handler = _handlers[api];
    if (handler == null) return null;
    return handler(<String, dynamic>{});
  }

  @override
  Future<void> onRequest(
    RequestOptions options,
    RequestInterceptorHandler handler,
  ) async {
    if (!AppConstants.useMock) {
      return handler.next(options);
    }

    final api = options.extra['mtopApi'] as String?;
    if (api == null) {
      return handler.next(options);
    }

    final mockHandler = _handlers[api];
    if (mockHandler == null) {
      logger.w('MockInterceptor: 未找到 $api 的 mock, 透传(将失败)');
      return handler.next(options);
    }

    // 提取业务 data (兼容 POST JSON 字符串 body 和旧 Map 格式)
    Map<String, dynamic> bizData;
    if (options.data is Map) {
      final requestData = Map<String, dynamic>.from(options.data as Map);
      bizData = requestData['data'] is Map
          ? Map<String, dynamic>.from(requestData['data'] as Map)
          : requestData;
    } else if (options.data is String) {
      try {
        final decoded = jsonDecode(options.data as String);
        bizData = decoded is Map
            ? Map<String, dynamic>.from(decoded)
            : <String, dynamic>{};
      } catch (_) {
        bizData = <String, dynamic>{};
      }
    } else {
      bizData = <String, dynamic>{};
    }

    // 构造 MTOP 风格响应
    final mockResult = mockHandler(bizData);
    final responseBody = <String, dynamic>{
      'api': api,
      'v': options.extra['mtopVersion'] ?? '1.0',
      'ret': ['SUCCESS::调用成功'],
      'data': mockResult,
    };

    logger.d('MockInterceptor: 命中 $api');

    final response = Response(
      requestOptions: options,
      data: responseBody,
      statusCode: 200,
      statusMessage: 'OK',
    );

    handler.resolve(response);
  }
}
