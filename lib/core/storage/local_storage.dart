import 'package:shared_preferences/shared_preferences.dart';

/// 本地偏好存储 - 非敏感配置
class LocalStorage {
  LocalStorage(this._prefs);

  final SharedPreferences _prefs;

  static Future<LocalStorage> create() async {
    final prefs = await SharedPreferences.getInstance();
    return LocalStorage(prefs);
  }

  // ============ Keys ============
  static const _kCampusAreaCode = 'campus_area_code';
  static const _kNotificationEnabled = 'notification_enabled';
  static const _kLastDeviceImei = 'last_device_imei';

  // ============ 校区 ============
  String? getCampusAreaCode() => _prefs.getString(_kCampusAreaCode);
  Future<void> saveCampusAreaCode(String code) =>
      _prefs.setString(_kCampusAreaCode, code);

  // ============ 通知开关 ============
  bool isNotificationEnabled() => _prefs.getBool(_kNotificationEnabled) ?? true;
  Future<void> setNotificationEnabled(bool enabled) =>
      _prefs.setBool(_kNotificationEnabled, enabled);

  // ============ 最近扫码设备 ============
  String? getLastDeviceImei() => _prefs.getString(_kLastDeviceImei);
  Future<void> saveLastDeviceImei(String imei) =>
      _prefs.setString(_kLastDeviceImei, imei);
}
