import 'dart:convert';

/// 扫码解析出的设备信息
class ScannedDevice {
  final String deviceId;
  final String? type; // washer / dryer / hair_dryer
  final String? raw;

  const ScannedDevice({required this.deviceId, this.type, this.raw});

  @override
  String toString() => 'ScannedDevice(deviceId: $deviceId, type: $type)';
}

/// 二维码解析器
///
/// 支持三种格式:
/// 1. JSON: {"deviceId":"xxx","type":"washer"}
/// 2. URL: https://...?deviceId=xxx&type=washer
/// 3. 纯 IMEI/deviceId 字符串
class QrParser {
  QrParser._();

  static ScannedDevice? parse(String raw) {
    final trimmed = raw.trim();
    if (trimmed.isEmpty) return null;

    // 1. JSON 格式
    if (trimmed.startsWith('{')) {
      try {
        final map = jsonDecode(trimmed) as Map<String, dynamic>;
        final id = (map['deviceId'] ?? map['device_id'] ?? map['imei'])
            ?.toString();
        if (id != null && id.isNotEmpty) {
          return ScannedDevice(
            deviceId: id,
            type: map['type']?.toString(),
            raw: raw,
          );
        }
      } catch (_) {
        // 非法 JSON, 继续
      }
    }

    // 2. URL 格式
    if (trimmed.startsWith('http://') || trimmed.startsWith('https://')) {
      try {
        final uri = Uri.parse(trimmed);
        final id = uri.queryParameters['deviceId'] ??
            uri.queryParameters['device_id'] ??
            uri.queryParameters['imei'] ??
            uri.queryParameters['id']; // share.confong.cn/cf?id=xxx
        if (id != null && id.isNotEmpty) {
          // 设备类型推断: confong.cn/cf 默认洗衣机, hair-dryer 路径为吹风机
          String? type;
          final path = uri.path;
          if (path.contains('hair-dryer') || path.contains('hairdryer')) {
            type = 'HAIR_DRIER_MACHINE';
          } else if (path.contains('dry') || path.contains('dryer')) {
            type = 'DRY_MACHINE';
          } else {
            type = uri.queryParameters['type'] ?? 'WASHING_MACHINE';
          }
          return ScannedDevice(deviceId: id, type: type, raw: raw);
        }
      } catch (_) {
        // 非法 URL, 继续
      }
    }

    // 3. 纯 deviceId/IMEI 字符串 (字母数字下划线短横, >=6位)
    if (RegExp(r'^[A-Za-z0-9_-]{6,}$').hasMatch(trimmed)) {
      return ScannedDevice(deviceId: trimmed, raw: raw);
    }

    return null;
  }
}
