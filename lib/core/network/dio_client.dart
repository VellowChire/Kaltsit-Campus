import 'dart:convert';

import 'package:dio/dio.dart';
import '../constants/app_constants.dart';
import '../utils/logger.dart';
import 'api_client.dart';
import 'api_response.dart';
import 'auth_interceptor.dart';
import 'mock_interceptor.dart';
import 'mtop_interceptor.dart';
import '../storage/secure_storage.dart';

/// 创建 Dio 实例 (装配 MTOP + Auth + Mock 拦截器)
Dio createDio({
  required SecureStorage secureStorage,
  required MockInterceptor mockInterceptor,
}) {
  final dio = Dio(BaseOptions(
    baseUrl: AppConstants.mtopGateway,
    connectTimeout: AppConstants.connectTimeout,
    receiveTimeout: AppConstants.receiveTimeout,
    responseType: ResponseType.json,
    headers: {
      'Accept': 'application/json',
    },
  ));

  // 拦截器顺序: Mock(最先,命中即返回) -> Auth(注入Cookie/Token) -> MTOP(构造请求头)
  dio.interceptors.add(mockInterceptor);
  dio.interceptors.add(AuthInterceptor(secureStorage: secureStorage));
  dio.interceptors.add(MtopInterceptor());

  if (AppConstants.useMock) {
    logger.i('网络层运行在 Mock 模式 (不会发起真实请求)');
  }

  return dio;
}

/// Dio 实现 ApiClient
///
/// MTOP 请求格式 (抓包确认): GET /gw/{api}/{version}/?data=urlencoded JSON
class DioApiClient implements ApiClient {
  DioApiClient({required this.dio});

  final Dio dio;

  @override
  Future<ApiResponse<T>> invoke<T>({
    required String api,
    String version = '1.0',
    Map<String, dynamic>? data,
    T Function(dynamic)? fromJson,
  }) async {
    final urlPath = '${AppConstants.mtopGwPath}/$api/$version/';

    try {
      // POST, data 走 body (避免 GET URL 过长: submitpay 的 submit 串可达 10KB+ -> HTTP 431)
      final response = await dio.post<dynamic>(
        urlPath,
        data: data == null ? '{}' : jsonEncode(data),
        options: Options(
          extra: {'mtopApi': api, 'mtopVersion': version},
          contentType: 'application/json',
        ),
      );

      final json = response.data is Map
          ? Map<String, dynamic>.from(response.data as Map)
          : <String, dynamic>{};

      return ApiResponse.fromMtop(json, fromJson: fromJson);
    } on DioException catch (e, st) {
      logger.e('Dio invoke 失败: $api', e, st);
      return ApiResponse.failure(
        code: e.type.name,
        message: e.message ?? '网络请求失败',
      );
    } catch (e, st) {
      logger.e('invoke 解析失败: $api', e, st);
      return ApiResponse.failure(message: '响应解析失败: $e');
    }
  }
}
