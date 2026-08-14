import 'package:freezed_annotation/freezed_annotation.dart';

part 'device.freezed.dart';
part 'device.g.dart';

/// 设备类型 (逆向自原App WashDeviceType)
enum DeviceType {
  @JsonValue('WASHING_MACHINE') washer,
  @JsonValue('DRY_MACHINE') dryer,
  @JsonValue('HAIR_DRIER_MACHINE') hairDryer,
}

/// 设备运行阶段
enum DevicePhase { idle, running }

/// 设备在线状态
enum DeviceOnlineStatus { online, offline }

/// 设备信息
@freezed
class Device with _$Device {
  const factory Device({
    @JsonKey(name: 'deviceId') required String deviceId,
    @JsonKey(name: 'deviceName') String? deviceName,
    @JsonKey(name: 'deviceDetailAddress') String? deviceAddress,
    @Default(DeviceType.washer) DeviceType type,
    @Default(DevicePhase.idle) DevicePhase phase,
    @Default(DeviceOnlineStatus.online) DeviceOnlineStatus onlineStatus,
    @JsonKey(name: 'buildingName') String? buildingName,
    @JsonKey(name: 'floorName') String? floorName,
  }) = _Device;

  factory Device.fromJson(Map<String, dynamic> json) => _$DeviceFromJson(json);

  const Device._();

  /// 是否空闲可用
  bool get isAvailable =>
      onlineStatus == DeviceOnlineStatus.online && phase == DevicePhase.idle;
}
