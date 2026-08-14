/// MTOP 通用响应包装
///
/// MTOP 返回结构示例:
/// {
///   "api": "mtop.tmall.campus.member.app.user.get",
///   "v": "1.0",
///   "ret": ["SUCCESS::调用成功"],
///   "data": { ... },
///   "ret_code": ["SUCCESS::调用成功"]
/// }
class ApiResponse<T> {
  final bool success;
  final String? code;
  final String message;
  final T? data;

  const ApiResponse({
    required this.success,
    this.code,
    required this.message,
    this.data,
  });

  /// 成功响应
  factory ApiResponse.success(T data, [String message = 'ok']) => ApiResponse(
        success: true,
        code: 'SUCCESS',
        message: message,
        data: data,
      );

  /// 失败响应
  factory ApiResponse.failure({
    String? code,
    required String message,
    T? data,
  }) =>
      ApiResponse(
        success: false,
        code: code ?? 'FAIL',
        message: message,
        data: data,
      );

  /// 从 MTOP 原始 JSON 解析
  factory ApiResponse.fromMtop(
    Map<String, dynamic> json, {
    T Function(dynamic)? fromJson,
  }) {
    // ret 数组, 第一项格式 "SUCCESS::调用成功" 或 "FAIL_SYS_TOKEN_EMPTY::..."
    final retList = (json['ret'] as List?)?.cast<String>() ?? [];
    final retFirst = retList.isNotEmpty ? retList.first : '';
    final parts = retFirst.split('::');
    final code = parts.isNotEmpty ? parts[0] : 'UNKNOWN';
    final message = parts.length > 1 ? parts[1] : retFirst;
    final success = code == 'SUCCESS';

    dynamic rawData = json['data'];
    T? parsed;
    if (success && rawData != null && fromJson != null) {
      parsed = fromJson(rawData);
    }

    return ApiResponse(
      success: success,
      code: code,
      message: message,
      data: parsed,
    );
  }

  @override
  String toString() =>
      'ApiResponse(success: $success, code: $code, message: $message, data: $data)';
}
