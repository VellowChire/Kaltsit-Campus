// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'device.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

_$DeviceImpl _$$DeviceImplFromJson(Map<String, dynamic> json) => _$DeviceImpl(
  deviceId: json['deviceId'] as String,
  deviceName: json['deviceName'] as String?,
  deviceAddress: json['deviceDetailAddress'] as String?,
  type:
      $enumDecodeNullable(_$DeviceTypeEnumMap, json['type']) ??
      DeviceType.washer,
  phase:
      $enumDecodeNullable(_$DevicePhaseEnumMap, json['phase']) ??
      DevicePhase.idle,
  onlineStatus:
      $enumDecodeNullable(_$DeviceOnlineStatusEnumMap, json['onlineStatus']) ??
      DeviceOnlineStatus.online,
  buildingName: json['buildingName'] as String?,
  floorName: json['floorName'] as String?,
);

Map<String, dynamic> _$$DeviceImplToJson(_$DeviceImpl instance) =>
    <String, dynamic>{
      'deviceId': instance.deviceId,
      'deviceName': instance.deviceName,
      'deviceDetailAddress': instance.deviceAddress,
      'type': _$DeviceTypeEnumMap[instance.type]!,
      'phase': _$DevicePhaseEnumMap[instance.phase]!,
      'onlineStatus': _$DeviceOnlineStatusEnumMap[instance.onlineStatus]!,
      'buildingName': instance.buildingName,
      'floorName': instance.floorName,
    };

const _$DeviceTypeEnumMap = {
  DeviceType.washer: 'WASHING_MACHINE',
  DeviceType.dryer: 'DRY_MACHINE',
  DeviceType.hairDryer: 'HAIR_DRIER_MACHINE',
};

const _$DevicePhaseEnumMap = {
  DevicePhase.idle: 'idle',
  DevicePhase.running: 'running',
};

const _$DeviceOnlineStatusEnumMap = {
  DeviceOnlineStatus.online: 'online',
  DeviceOnlineStatus.offline: 'offline',
};
