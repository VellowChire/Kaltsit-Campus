// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'login_response.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

_$LoginResponseImpl _$$LoginResponseImplFromJson(Map<String, dynamic> json) =>
    _$LoginResponseImpl(
      token: json['token'] == null
          ? null
          : TokenModel.fromJson(json['token'] as Map<String, dynamic>),
      user: json['user'] == null
          ? null
          : UserInfo.fromJson(json['user'] as Map<String, dynamic>),
    );

Map<String, dynamic> _$$LoginResponseImplToJson(_$LoginResponseImpl instance) =>
    <String, dynamic>{'token': instance.token, 'user': instance.user};

_$SendCodeResultImpl _$$SendCodeResultImplFromJson(Map<String, dynamic> json) =>
    _$SendCodeResultImpl(
      success: json['success'] as bool? ?? false,
      expireSeconds: (json['expireSeconds'] as num?)?.toInt() ?? 60,
      mockCode: json['mockCode'] as String?,
    );

Map<String, dynamic> _$$SendCodeResultImplToJson(
  _$SendCodeResultImpl instance,
) => <String, dynamic>{
  'success': instance.success,
  'expireSeconds': instance.expireSeconds,
  'mockCode': instance.mockCode,
};
