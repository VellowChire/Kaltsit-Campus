// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'work_mode.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

_$WorkModeImpl _$$WorkModeImplFromJson(Map<String, dynamic> json) =>
    _$WorkModeImpl(
      key: json['key'] as String,
      desc: json['desc'] as String,
      price: (json['price'] as num).toInt(),
      durationMinutes: (json['durationMinutes'] as num?)?.toInt() ?? 30,
    );

Map<String, dynamic> _$$WorkModeImplToJson(_$WorkModeImpl instance) =>
    <String, dynamic>{
      'key': instance.key,
      'desc': instance.desc,
      'price': instance.price,
      'durationMinutes': instance.durationMinutes,
    };
