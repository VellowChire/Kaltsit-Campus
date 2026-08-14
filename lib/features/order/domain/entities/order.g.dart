// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'order.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

_$OrderImpl _$$OrderImplFromJson(Map<String, dynamic> json) => _$OrderImpl(
  orderId: json['orderId'] as String,
  deviceId: json['deviceId'] as String,
  serviceType:
      $enumDecodeNullable(_$ServiceTypeEnumMap, json['serviceType']) ??
      ServiceType.wash,
  status:
      $enumDecodeNullable(_$OrderStatusEnumMap, json['status']) ??
      OrderStatus.pending,
  durationMinutes: (json['durationMinutes'] as num).toInt(),
  totalAmountFen: (json['totalAmountFen'] as num).toInt(),
  workModeName: json['workModeName'] as String?,
  deviceName: json['deviceName'] as String?,
  createdAt: json['createdAt'] as String?,
  startedAt: json['startedAt'] as String?,
  remainingSeconds: (json['remainingSeconds'] as num?)?.toInt(),
);

Map<String, dynamic> _$$OrderImplToJson(_$OrderImpl instance) =>
    <String, dynamic>{
      'orderId': instance.orderId,
      'deviceId': instance.deviceId,
      'serviceType': _$ServiceTypeEnumMap[instance.serviceType]!,
      'status': _$OrderStatusEnumMap[instance.status]!,
      'durationMinutes': instance.durationMinutes,
      'totalAmountFen': instance.totalAmountFen,
      'workModeName': instance.workModeName,
      'deviceName': instance.deviceName,
      'createdAt': instance.createdAt,
      'startedAt': instance.startedAt,
      'remainingSeconds': instance.remainingSeconds,
    };

const _$ServiceTypeEnumMap = {
  ServiceType.wash: 'wash',
  ServiceType.dry: 'dry',
  ServiceType.hairDry: 'hairDry',
};

const _$OrderStatusEnumMap = {
  OrderStatus.pending: 'pending',
  OrderStatus.running: 'running',
  OrderStatus.completed: 'completed',
  OrderStatus.cancelled: 'cancelled',
};
