// coverage:ignore-file
// GENERATED CODE - DO NOT MODIFY BY HAND
// ignore_for_file: type=lint
// ignore_for_file: unused_element, deprecated_member_use, deprecated_member_use_from_same_package, use_function_type_syntax_for_parameters, unnecessary_const, avoid_init_to_null, invalid_override_different_default_values_named, prefer_expression_function_bodies, annotate_overrides, invalid_annotation_target, unnecessary_question_mark

part of 'login_response.dart';

// **************************************************************************
// FreezedGenerator
// **************************************************************************

T _$identity<T>(T value) => value;

final _privateConstructorUsedError = UnsupportedError(
  'It seems like you constructed your class using `MyClass._()`. This constructor is only meant to be used by freezed and you are not supposed to need it nor use it.\nPlease check the documentation here for more information: https://github.com/rrousselGit/freezed#adding-getters-and-methods-to-our-models',
);

LoginResponse _$LoginResponseFromJson(Map<String, dynamic> json) {
  return _LoginResponse.fromJson(json);
}

/// @nodoc
mixin _$LoginResponse {
  @JsonKey(name: 'token')
  TokenModel? get token => throw _privateConstructorUsedError;
  @JsonKey(name: 'user')
  UserInfo? get user => throw _privateConstructorUsedError;

  /// Serializes this LoginResponse to a JSON map.
  Map<String, dynamic> toJson() => throw _privateConstructorUsedError;

  /// Create a copy of LoginResponse
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  $LoginResponseCopyWith<LoginResponse> get copyWith =>
      throw _privateConstructorUsedError;
}

/// @nodoc
abstract class $LoginResponseCopyWith<$Res> {
  factory $LoginResponseCopyWith(
    LoginResponse value,
    $Res Function(LoginResponse) then,
  ) = _$LoginResponseCopyWithImpl<$Res, LoginResponse>;
  @useResult
  $Res call({
    @JsonKey(name: 'token') TokenModel? token,
    @JsonKey(name: 'user') UserInfo? user,
  });

  $TokenModelCopyWith<$Res>? get token;
  $UserInfoCopyWith<$Res>? get user;
}

/// @nodoc
class _$LoginResponseCopyWithImpl<$Res, $Val extends LoginResponse>
    implements $LoginResponseCopyWith<$Res> {
  _$LoginResponseCopyWithImpl(this._value, this._then);

  // ignore: unused_field
  final $Val _value;
  // ignore: unused_field
  final $Res Function($Val) _then;

  /// Create a copy of LoginResponse
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({Object? token = freezed, Object? user = freezed}) {
    return _then(
      _value.copyWith(
            token: freezed == token
                ? _value.token
                : token // ignore: cast_nullable_to_non_nullable
                      as TokenModel?,
            user: freezed == user
                ? _value.user
                : user // ignore: cast_nullable_to_non_nullable
                      as UserInfo?,
          )
          as $Val,
    );
  }

  /// Create a copy of LoginResponse
  /// with the given fields replaced by the non-null parameter values.
  @override
  @pragma('vm:prefer-inline')
  $TokenModelCopyWith<$Res>? get token {
    if (_value.token == null) {
      return null;
    }

    return $TokenModelCopyWith<$Res>(_value.token!, (value) {
      return _then(_value.copyWith(token: value) as $Val);
    });
  }

  /// Create a copy of LoginResponse
  /// with the given fields replaced by the non-null parameter values.
  @override
  @pragma('vm:prefer-inline')
  $UserInfoCopyWith<$Res>? get user {
    if (_value.user == null) {
      return null;
    }

    return $UserInfoCopyWith<$Res>(_value.user!, (value) {
      return _then(_value.copyWith(user: value) as $Val);
    });
  }
}

/// @nodoc
abstract class _$$LoginResponseImplCopyWith<$Res>
    implements $LoginResponseCopyWith<$Res> {
  factory _$$LoginResponseImplCopyWith(
    _$LoginResponseImpl value,
    $Res Function(_$LoginResponseImpl) then,
  ) = __$$LoginResponseImplCopyWithImpl<$Res>;
  @override
  @useResult
  $Res call({
    @JsonKey(name: 'token') TokenModel? token,
    @JsonKey(name: 'user') UserInfo? user,
  });

  @override
  $TokenModelCopyWith<$Res>? get token;
  @override
  $UserInfoCopyWith<$Res>? get user;
}

/// @nodoc
class __$$LoginResponseImplCopyWithImpl<$Res>
    extends _$LoginResponseCopyWithImpl<$Res, _$LoginResponseImpl>
    implements _$$LoginResponseImplCopyWith<$Res> {
  __$$LoginResponseImplCopyWithImpl(
    _$LoginResponseImpl _value,
    $Res Function(_$LoginResponseImpl) _then,
  ) : super(_value, _then);

  /// Create a copy of LoginResponse
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({Object? token = freezed, Object? user = freezed}) {
    return _then(
      _$LoginResponseImpl(
        token: freezed == token
            ? _value.token
            : token // ignore: cast_nullable_to_non_nullable
                  as TokenModel?,
        user: freezed == user
            ? _value.user
            : user // ignore: cast_nullable_to_non_nullable
                  as UserInfo?,
      ),
    );
  }
}

/// @nodoc
@JsonSerializable()
class _$LoginResponseImpl implements _LoginResponse {
  const _$LoginResponseImpl({
    @JsonKey(name: 'token') this.token,
    @JsonKey(name: 'user') this.user,
  });

  factory _$LoginResponseImpl.fromJson(Map<String, dynamic> json) =>
      _$$LoginResponseImplFromJson(json);

  @override
  @JsonKey(name: 'token')
  final TokenModel? token;
  @override
  @JsonKey(name: 'user')
  final UserInfo? user;

  @override
  String toString() {
    return 'LoginResponse(token: $token, user: $user)';
  }

  @override
  bool operator ==(Object other) {
    return identical(this, other) ||
        (other.runtimeType == runtimeType &&
            other is _$LoginResponseImpl &&
            (identical(other.token, token) || other.token == token) &&
            (identical(other.user, user) || other.user == user));
  }

  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  int get hashCode => Object.hash(runtimeType, token, user);

  /// Create a copy of LoginResponse
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  @pragma('vm:prefer-inline')
  _$$LoginResponseImplCopyWith<_$LoginResponseImpl> get copyWith =>
      __$$LoginResponseImplCopyWithImpl<_$LoginResponseImpl>(this, _$identity);

  @override
  Map<String, dynamic> toJson() {
    return _$$LoginResponseImplToJson(this);
  }
}

abstract class _LoginResponse implements LoginResponse {
  const factory _LoginResponse({
    @JsonKey(name: 'token') final TokenModel? token,
    @JsonKey(name: 'user') final UserInfo? user,
  }) = _$LoginResponseImpl;

  factory _LoginResponse.fromJson(Map<String, dynamic> json) =
      _$LoginResponseImpl.fromJson;

  @override
  @JsonKey(name: 'token')
  TokenModel? get token;
  @override
  @JsonKey(name: 'user')
  UserInfo? get user;

  /// Create a copy of LoginResponse
  /// with the given fields replaced by the non-null parameter values.
  @override
  @JsonKey(includeFromJson: false, includeToJson: false)
  _$$LoginResponseImplCopyWith<_$LoginResponseImpl> get copyWith =>
      throw _privateConstructorUsedError;
}

SendCodeResult _$SendCodeResultFromJson(Map<String, dynamic> json) {
  return _SendCodeResult.fromJson(json);
}

/// @nodoc
mixin _$SendCodeResult {
  @JsonKey(name: 'success')
  bool get success => throw _privateConstructorUsedError;
  @JsonKey(name: 'expireSeconds')
  int get expireSeconds => throw _privateConstructorUsedError;

  /// 仅 Mock 模式返回验证码, 方便测试登录 (真实环境不返回)
  @JsonKey(name: 'mockCode')
  String? get mockCode => throw _privateConstructorUsedError;

  /// Serializes this SendCodeResult to a JSON map.
  Map<String, dynamic> toJson() => throw _privateConstructorUsedError;

  /// Create a copy of SendCodeResult
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  $SendCodeResultCopyWith<SendCodeResult> get copyWith =>
      throw _privateConstructorUsedError;
}

/// @nodoc
abstract class $SendCodeResultCopyWith<$Res> {
  factory $SendCodeResultCopyWith(
    SendCodeResult value,
    $Res Function(SendCodeResult) then,
  ) = _$SendCodeResultCopyWithImpl<$Res, SendCodeResult>;
  @useResult
  $Res call({
    @JsonKey(name: 'success') bool success,
    @JsonKey(name: 'expireSeconds') int expireSeconds,
    @JsonKey(name: 'mockCode') String? mockCode,
  });
}

/// @nodoc
class _$SendCodeResultCopyWithImpl<$Res, $Val extends SendCodeResult>
    implements $SendCodeResultCopyWith<$Res> {
  _$SendCodeResultCopyWithImpl(this._value, this._then);

  // ignore: unused_field
  final $Val _value;
  // ignore: unused_field
  final $Res Function($Val) _then;

  /// Create a copy of SendCodeResult
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? success = null,
    Object? expireSeconds = null,
    Object? mockCode = freezed,
  }) {
    return _then(
      _value.copyWith(
            success: null == success
                ? _value.success
                : success // ignore: cast_nullable_to_non_nullable
                      as bool,
            expireSeconds: null == expireSeconds
                ? _value.expireSeconds
                : expireSeconds // ignore: cast_nullable_to_non_nullable
                      as int,
            mockCode: freezed == mockCode
                ? _value.mockCode
                : mockCode // ignore: cast_nullable_to_non_nullable
                      as String?,
          )
          as $Val,
    );
  }
}

/// @nodoc
abstract class _$$SendCodeResultImplCopyWith<$Res>
    implements $SendCodeResultCopyWith<$Res> {
  factory _$$SendCodeResultImplCopyWith(
    _$SendCodeResultImpl value,
    $Res Function(_$SendCodeResultImpl) then,
  ) = __$$SendCodeResultImplCopyWithImpl<$Res>;
  @override
  @useResult
  $Res call({
    @JsonKey(name: 'success') bool success,
    @JsonKey(name: 'expireSeconds') int expireSeconds,
    @JsonKey(name: 'mockCode') String? mockCode,
  });
}

/// @nodoc
class __$$SendCodeResultImplCopyWithImpl<$Res>
    extends _$SendCodeResultCopyWithImpl<$Res, _$SendCodeResultImpl>
    implements _$$SendCodeResultImplCopyWith<$Res> {
  __$$SendCodeResultImplCopyWithImpl(
    _$SendCodeResultImpl _value,
    $Res Function(_$SendCodeResultImpl) _then,
  ) : super(_value, _then);

  /// Create a copy of SendCodeResult
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? success = null,
    Object? expireSeconds = null,
    Object? mockCode = freezed,
  }) {
    return _then(
      _$SendCodeResultImpl(
        success: null == success
            ? _value.success
            : success // ignore: cast_nullable_to_non_nullable
                  as bool,
        expireSeconds: null == expireSeconds
            ? _value.expireSeconds
            : expireSeconds // ignore: cast_nullable_to_non_nullable
                  as int,
        mockCode: freezed == mockCode
            ? _value.mockCode
            : mockCode // ignore: cast_nullable_to_non_nullable
                  as String?,
      ),
    );
  }
}

/// @nodoc
@JsonSerializable()
class _$SendCodeResultImpl implements _SendCodeResult {
  const _$SendCodeResultImpl({
    @JsonKey(name: 'success') this.success = false,
    @JsonKey(name: 'expireSeconds') this.expireSeconds = 60,
    @JsonKey(name: 'mockCode') this.mockCode,
  });

  factory _$SendCodeResultImpl.fromJson(Map<String, dynamic> json) =>
      _$$SendCodeResultImplFromJson(json);

  @override
  @JsonKey(name: 'success')
  final bool success;
  @override
  @JsonKey(name: 'expireSeconds')
  final int expireSeconds;

  /// 仅 Mock 模式返回验证码, 方便测试登录 (真实环境不返回)
  @override
  @JsonKey(name: 'mockCode')
  final String? mockCode;

  @override
  String toString() {
    return 'SendCodeResult(success: $success, expireSeconds: $expireSeconds, mockCode: $mockCode)';
  }

  @override
  bool operator ==(Object other) {
    return identical(this, other) ||
        (other.runtimeType == runtimeType &&
            other is _$SendCodeResultImpl &&
            (identical(other.success, success) || other.success == success) &&
            (identical(other.expireSeconds, expireSeconds) ||
                other.expireSeconds == expireSeconds) &&
            (identical(other.mockCode, mockCode) ||
                other.mockCode == mockCode));
  }

  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  int get hashCode =>
      Object.hash(runtimeType, success, expireSeconds, mockCode);

  /// Create a copy of SendCodeResult
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  @pragma('vm:prefer-inline')
  _$$SendCodeResultImplCopyWith<_$SendCodeResultImpl> get copyWith =>
      __$$SendCodeResultImplCopyWithImpl<_$SendCodeResultImpl>(
        this,
        _$identity,
      );

  @override
  Map<String, dynamic> toJson() {
    return _$$SendCodeResultImplToJson(this);
  }
}

abstract class _SendCodeResult implements SendCodeResult {
  const factory _SendCodeResult({
    @JsonKey(name: 'success') final bool success,
    @JsonKey(name: 'expireSeconds') final int expireSeconds,
    @JsonKey(name: 'mockCode') final String? mockCode,
  }) = _$SendCodeResultImpl;

  factory _SendCodeResult.fromJson(Map<String, dynamic> json) =
      _$SendCodeResultImpl.fromJson;

  @override
  @JsonKey(name: 'success')
  bool get success;
  @override
  @JsonKey(name: 'expireSeconds')
  int get expireSeconds;

  /// 仅 Mock 模式返回验证码, 方便测试登录 (真实环境不返回)
  @override
  @JsonKey(name: 'mockCode')
  String? get mockCode;

  /// Create a copy of SendCodeResult
  /// with the given fields replaced by the non-null parameter values.
  @override
  @JsonKey(includeFromJson: false, includeToJson: false)
  _$$SendCodeResultImplCopyWith<_$SendCodeResultImpl> get copyWith =>
      throw _privateConstructorUsedError;
}
