// coverage:ignore-file
// GENERATED CODE - DO NOT MODIFY BY HAND
// ignore_for_file: type=lint
// ignore_for_file: unused_element, deprecated_member_use, deprecated_member_use_from_same_package, use_function_type_syntax_for_parameters, unnecessary_const, avoid_init_to_null, invalid_override_different_default_values_named, prefer_expression_function_bodies, annotate_overrides, invalid_annotation_target, unnecessary_question_mark

part of 'user_info.dart';

// **************************************************************************
// FreezedGenerator
// **************************************************************************

T _$identity<T>(T value) => value;

final _privateConstructorUsedError = UnsupportedError(
  'It seems like you constructed your class using `MyClass._()`. This constructor is only meant to be used by freezed and you are not supposed to need it nor use it.\nPlease check the documentation here for more information: https://github.com/rrousselGit/freezed#adding-getters-and-methods-to-our-models',
);

UserInfo _$UserInfoFromJson(Map<String, dynamic> json) {
  return _UserInfo.fromJson(json);
}

/// @nodoc
mixin _$UserInfo {
  @JsonKey(name: 'midNickName')
  String? get midNickName => throw _privateConstructorUsedError;
  @JsonKey(name: 'campusNickName')
  String? get campusNickName => throw _privateConstructorUsedError;
  @JsonKey(name: 'phone')
  String? get phone => throw _privateConstructorUsedError;
  @JsonKey(name: 'avatarUrl')
  String? get avatarUrl => throw _privateConstructorUsedError;
  @JsonKey(name: 'doHaveLogin')
  bool get doHaveLogin => throw _privateConstructorUsedError;
  @JsonKey(name: 'realNameAuthentication')
  bool get realNameAuthentication => throw _privateConstructorUsedError;

  /// Serializes this UserInfo to a JSON map.
  Map<String, dynamic> toJson() => throw _privateConstructorUsedError;

  /// Create a copy of UserInfo
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  $UserInfoCopyWith<UserInfo> get copyWith =>
      throw _privateConstructorUsedError;
}

/// @nodoc
abstract class $UserInfoCopyWith<$Res> {
  factory $UserInfoCopyWith(UserInfo value, $Res Function(UserInfo) then) =
      _$UserInfoCopyWithImpl<$Res, UserInfo>;
  @useResult
  $Res call({
    @JsonKey(name: 'midNickName') String? midNickName,
    @JsonKey(name: 'campusNickName') String? campusNickName,
    @JsonKey(name: 'phone') String? phone,
    @JsonKey(name: 'avatarUrl') String? avatarUrl,
    @JsonKey(name: 'doHaveLogin') bool doHaveLogin,
    @JsonKey(name: 'realNameAuthentication') bool realNameAuthentication,
  });
}

/// @nodoc
class _$UserInfoCopyWithImpl<$Res, $Val extends UserInfo>
    implements $UserInfoCopyWith<$Res> {
  _$UserInfoCopyWithImpl(this._value, this._then);

  // ignore: unused_field
  final $Val _value;
  // ignore: unused_field
  final $Res Function($Val) _then;

  /// Create a copy of UserInfo
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? midNickName = freezed,
    Object? campusNickName = freezed,
    Object? phone = freezed,
    Object? avatarUrl = freezed,
    Object? doHaveLogin = null,
    Object? realNameAuthentication = null,
  }) {
    return _then(
      _value.copyWith(
            midNickName: freezed == midNickName
                ? _value.midNickName
                : midNickName // ignore: cast_nullable_to_non_nullable
                      as String?,
            campusNickName: freezed == campusNickName
                ? _value.campusNickName
                : campusNickName // ignore: cast_nullable_to_non_nullable
                      as String?,
            phone: freezed == phone
                ? _value.phone
                : phone // ignore: cast_nullable_to_non_nullable
                      as String?,
            avatarUrl: freezed == avatarUrl
                ? _value.avatarUrl
                : avatarUrl // ignore: cast_nullable_to_non_nullable
                      as String?,
            doHaveLogin: null == doHaveLogin
                ? _value.doHaveLogin
                : doHaveLogin // ignore: cast_nullable_to_non_nullable
                      as bool,
            realNameAuthentication: null == realNameAuthentication
                ? _value.realNameAuthentication
                : realNameAuthentication // ignore: cast_nullable_to_non_nullable
                      as bool,
          )
          as $Val,
    );
  }
}

/// @nodoc
abstract class _$$UserInfoImplCopyWith<$Res>
    implements $UserInfoCopyWith<$Res> {
  factory _$$UserInfoImplCopyWith(
    _$UserInfoImpl value,
    $Res Function(_$UserInfoImpl) then,
  ) = __$$UserInfoImplCopyWithImpl<$Res>;
  @override
  @useResult
  $Res call({
    @JsonKey(name: 'midNickName') String? midNickName,
    @JsonKey(name: 'campusNickName') String? campusNickName,
    @JsonKey(name: 'phone') String? phone,
    @JsonKey(name: 'avatarUrl') String? avatarUrl,
    @JsonKey(name: 'doHaveLogin') bool doHaveLogin,
    @JsonKey(name: 'realNameAuthentication') bool realNameAuthentication,
  });
}

/// @nodoc
class __$$UserInfoImplCopyWithImpl<$Res>
    extends _$UserInfoCopyWithImpl<$Res, _$UserInfoImpl>
    implements _$$UserInfoImplCopyWith<$Res> {
  __$$UserInfoImplCopyWithImpl(
    _$UserInfoImpl _value,
    $Res Function(_$UserInfoImpl) _then,
  ) : super(_value, _then);

  /// Create a copy of UserInfo
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? midNickName = freezed,
    Object? campusNickName = freezed,
    Object? phone = freezed,
    Object? avatarUrl = freezed,
    Object? doHaveLogin = null,
    Object? realNameAuthentication = null,
  }) {
    return _then(
      _$UserInfoImpl(
        midNickName: freezed == midNickName
            ? _value.midNickName
            : midNickName // ignore: cast_nullable_to_non_nullable
                  as String?,
        campusNickName: freezed == campusNickName
            ? _value.campusNickName
            : campusNickName // ignore: cast_nullable_to_non_nullable
                  as String?,
        phone: freezed == phone
            ? _value.phone
            : phone // ignore: cast_nullable_to_non_nullable
                  as String?,
        avatarUrl: freezed == avatarUrl
            ? _value.avatarUrl
            : avatarUrl // ignore: cast_nullable_to_non_nullable
                  as String?,
        doHaveLogin: null == doHaveLogin
            ? _value.doHaveLogin
            : doHaveLogin // ignore: cast_nullable_to_non_nullable
                  as bool,
        realNameAuthentication: null == realNameAuthentication
            ? _value.realNameAuthentication
            : realNameAuthentication // ignore: cast_nullable_to_non_nullable
                  as bool,
      ),
    );
  }
}

/// @nodoc
@JsonSerializable()
class _$UserInfoImpl implements _UserInfo {
  const _$UserInfoImpl({
    @JsonKey(name: 'midNickName') this.midNickName,
    @JsonKey(name: 'campusNickName') this.campusNickName,
    @JsonKey(name: 'phone') this.phone,
    @JsonKey(name: 'avatarUrl') this.avatarUrl,
    @JsonKey(name: 'doHaveLogin') this.doHaveLogin = false,
    @JsonKey(name: 'realNameAuthentication')
    this.realNameAuthentication = false,
  });

  factory _$UserInfoImpl.fromJson(Map<String, dynamic> json) =>
      _$$UserInfoImplFromJson(json);

  @override
  @JsonKey(name: 'midNickName')
  final String? midNickName;
  @override
  @JsonKey(name: 'campusNickName')
  final String? campusNickName;
  @override
  @JsonKey(name: 'phone')
  final String? phone;
  @override
  @JsonKey(name: 'avatarUrl')
  final String? avatarUrl;
  @override
  @JsonKey(name: 'doHaveLogin')
  final bool doHaveLogin;
  @override
  @JsonKey(name: 'realNameAuthentication')
  final bool realNameAuthentication;

  @override
  String toString() {
    return 'UserInfo(midNickName: $midNickName, campusNickName: $campusNickName, phone: $phone, avatarUrl: $avatarUrl, doHaveLogin: $doHaveLogin, realNameAuthentication: $realNameAuthentication)';
  }

  @override
  bool operator ==(Object other) {
    return identical(this, other) ||
        (other.runtimeType == runtimeType &&
            other is _$UserInfoImpl &&
            (identical(other.midNickName, midNickName) ||
                other.midNickName == midNickName) &&
            (identical(other.campusNickName, campusNickName) ||
                other.campusNickName == campusNickName) &&
            (identical(other.phone, phone) || other.phone == phone) &&
            (identical(other.avatarUrl, avatarUrl) ||
                other.avatarUrl == avatarUrl) &&
            (identical(other.doHaveLogin, doHaveLogin) ||
                other.doHaveLogin == doHaveLogin) &&
            (identical(other.realNameAuthentication, realNameAuthentication) ||
                other.realNameAuthentication == realNameAuthentication));
  }

  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  int get hashCode => Object.hash(
    runtimeType,
    midNickName,
    campusNickName,
    phone,
    avatarUrl,
    doHaveLogin,
    realNameAuthentication,
  );

  /// Create a copy of UserInfo
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  @pragma('vm:prefer-inline')
  _$$UserInfoImplCopyWith<_$UserInfoImpl> get copyWith =>
      __$$UserInfoImplCopyWithImpl<_$UserInfoImpl>(this, _$identity);

  @override
  Map<String, dynamic> toJson() {
    return _$$UserInfoImplToJson(this);
  }
}

abstract class _UserInfo implements UserInfo {
  const factory _UserInfo({
    @JsonKey(name: 'midNickName') final String? midNickName,
    @JsonKey(name: 'campusNickName') final String? campusNickName,
    @JsonKey(name: 'phone') final String? phone,
    @JsonKey(name: 'avatarUrl') final String? avatarUrl,
    @JsonKey(name: 'doHaveLogin') final bool doHaveLogin,
    @JsonKey(name: 'realNameAuthentication') final bool realNameAuthentication,
  }) = _$UserInfoImpl;

  factory _UserInfo.fromJson(Map<String, dynamic> json) =
      _$UserInfoImpl.fromJson;

  @override
  @JsonKey(name: 'midNickName')
  String? get midNickName;
  @override
  @JsonKey(name: 'campusNickName')
  String? get campusNickName;
  @override
  @JsonKey(name: 'phone')
  String? get phone;
  @override
  @JsonKey(name: 'avatarUrl')
  String? get avatarUrl;
  @override
  @JsonKey(name: 'doHaveLogin')
  bool get doHaveLogin;
  @override
  @JsonKey(name: 'realNameAuthentication')
  bool get realNameAuthentication;

  /// Create a copy of UserInfo
  /// with the given fields replaced by the non-null parameter values.
  @override
  @JsonKey(includeFromJson: false, includeToJson: false)
  _$$UserInfoImplCopyWith<_$UserInfoImpl> get copyWith =>
      throw _privateConstructorUsedError;
}
