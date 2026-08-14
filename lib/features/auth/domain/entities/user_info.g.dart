// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'user_info.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

_$UserInfoImpl _$$UserInfoImplFromJson(Map<String, dynamic> json) =>
    _$UserInfoImpl(
      midNickName: json['midNickName'] as String?,
      campusNickName: json['campusNickName'] as String?,
      phone: json['phone'] as String?,
      avatarUrl: json['avatarUrl'] as String?,
      doHaveLogin: json['doHaveLogin'] as bool? ?? false,
      realNameAuthentication: json['realNameAuthentication'] as bool? ?? false,
    );

Map<String, dynamic> _$$UserInfoImplToJson(_$UserInfoImpl instance) =>
    <String, dynamic>{
      'midNickName': instance.midNickName,
      'campusNickName': instance.campusNickName,
      'phone': instance.phone,
      'avatarUrl': instance.avatarUrl,
      'doHaveLogin': instance.doHaveLogin,
      'realNameAuthentication': instance.realNameAuthentication,
    };
