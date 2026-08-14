// coverage:ignore-file
// GENERATED CODE - DO NOT MODIFY BY HAND
// ignore_for_file: type=lint
// ignore_for_file: unused_element, deprecated_member_use, deprecated_member_use_from_same_package, use_function_type_syntax_for_parameters, unnecessary_const, avoid_init_to_null, invalid_override_different_default_values_named, prefer_expression_function_bodies, annotate_overrides, invalid_annotation_target, unnecessary_question_mark

part of 'work_mode.dart';

// **************************************************************************
// FreezedGenerator
// **************************************************************************

T _$identity<T>(T value) => value;

final _privateConstructorUsedError = UnsupportedError(
  'It seems like you constructed your class using `MyClass._()`. This constructor is only meant to be used by freezed and you are not supposed to need it nor use it.\nPlease check the documentation here for more information: https://github.com/rrousselGit/freezed#adding-getters-and-methods-to-our-models',
);

WorkMode _$WorkModeFromJson(Map<String, dynamic> json) {
  return _WorkMode.fromJson(json);
}

/// @nodoc
mixin _$WorkMode {
  /// 模式 key, 如 "102:2"(标准洗)
  @JsonKey(name: 'key')
  String get key => throw _privateConstructorUsedError;

  /// 模式名, 如 "标准洗"
  @JsonKey(name: 'desc')
  String get desc => throw _privateConstructorUsedError;

  /// 价格 (分)
  @JsonKey(name: 'price')
  int get price => throw _privateConstructorUsedError;

  /// 时长 (分钟, 真实模式无此字段, mock 设值用于倒计时)
  int get durationMinutes => throw _privateConstructorUsedError;

  /// Serializes this WorkMode to a JSON map.
  Map<String, dynamic> toJson() => throw _privateConstructorUsedError;

  /// Create a copy of WorkMode
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  $WorkModeCopyWith<WorkMode> get copyWith =>
      throw _privateConstructorUsedError;
}

/// @nodoc
abstract class $WorkModeCopyWith<$Res> {
  factory $WorkModeCopyWith(WorkMode value, $Res Function(WorkMode) then) =
      _$WorkModeCopyWithImpl<$Res, WorkMode>;
  @useResult
  $Res call({
    @JsonKey(name: 'key') String key,
    @JsonKey(name: 'desc') String desc,
    @JsonKey(name: 'price') int price,
    int durationMinutes,
  });
}

/// @nodoc
class _$WorkModeCopyWithImpl<$Res, $Val extends WorkMode>
    implements $WorkModeCopyWith<$Res> {
  _$WorkModeCopyWithImpl(this._value, this._then);

  // ignore: unused_field
  final $Val _value;
  // ignore: unused_field
  final $Res Function($Val) _then;

  /// Create a copy of WorkMode
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? key = null,
    Object? desc = null,
    Object? price = null,
    Object? durationMinutes = null,
  }) {
    return _then(
      _value.copyWith(
            key: null == key
                ? _value.key
                : key // ignore: cast_nullable_to_non_nullable
                      as String,
            desc: null == desc
                ? _value.desc
                : desc // ignore: cast_nullable_to_non_nullable
                      as String,
            price: null == price
                ? _value.price
                : price // ignore: cast_nullable_to_non_nullable
                      as int,
            durationMinutes: null == durationMinutes
                ? _value.durationMinutes
                : durationMinutes // ignore: cast_nullable_to_non_nullable
                      as int,
          )
          as $Val,
    );
  }
}

/// @nodoc
abstract class _$$WorkModeImplCopyWith<$Res>
    implements $WorkModeCopyWith<$Res> {
  factory _$$WorkModeImplCopyWith(
    _$WorkModeImpl value,
    $Res Function(_$WorkModeImpl) then,
  ) = __$$WorkModeImplCopyWithImpl<$Res>;
  @override
  @useResult
  $Res call({
    @JsonKey(name: 'key') String key,
    @JsonKey(name: 'desc') String desc,
    @JsonKey(name: 'price') int price,
    int durationMinutes,
  });
}

/// @nodoc
class __$$WorkModeImplCopyWithImpl<$Res>
    extends _$WorkModeCopyWithImpl<$Res, _$WorkModeImpl>
    implements _$$WorkModeImplCopyWith<$Res> {
  __$$WorkModeImplCopyWithImpl(
    _$WorkModeImpl _value,
    $Res Function(_$WorkModeImpl) _then,
  ) : super(_value, _then);

  /// Create a copy of WorkMode
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? key = null,
    Object? desc = null,
    Object? price = null,
    Object? durationMinutes = null,
  }) {
    return _then(
      _$WorkModeImpl(
        key: null == key
            ? _value.key
            : key // ignore: cast_nullable_to_non_nullable
                  as String,
        desc: null == desc
            ? _value.desc
            : desc // ignore: cast_nullable_to_non_nullable
                  as String,
        price: null == price
            ? _value.price
            : price // ignore: cast_nullable_to_non_nullable
                  as int,
        durationMinutes: null == durationMinutes
            ? _value.durationMinutes
            : durationMinutes // ignore: cast_nullable_to_non_nullable
                  as int,
      ),
    );
  }
}

/// @nodoc
@JsonSerializable()
class _$WorkModeImpl extends _WorkMode {
  const _$WorkModeImpl({
    @JsonKey(name: 'key') required this.key,
    @JsonKey(name: 'desc') required this.desc,
    @JsonKey(name: 'price') required this.price,
    this.durationMinutes = 30,
  }) : super._();

  factory _$WorkModeImpl.fromJson(Map<String, dynamic> json) =>
      _$$WorkModeImplFromJson(json);

  /// 模式 key, 如 "102:2"(标准洗)
  @override
  @JsonKey(name: 'key')
  final String key;

  /// 模式名, 如 "标准洗"
  @override
  @JsonKey(name: 'desc')
  final String desc;

  /// 价格 (分)
  @override
  @JsonKey(name: 'price')
  final int price;

  /// 时长 (分钟, 真实模式无此字段, mock 设值用于倒计时)
  @override
  @JsonKey()
  final int durationMinutes;

  @override
  String toString() {
    return 'WorkMode(key: $key, desc: $desc, price: $price, durationMinutes: $durationMinutes)';
  }

  @override
  bool operator ==(Object other) {
    return identical(this, other) ||
        (other.runtimeType == runtimeType &&
            other is _$WorkModeImpl &&
            (identical(other.key, key) || other.key == key) &&
            (identical(other.desc, desc) || other.desc == desc) &&
            (identical(other.price, price) || other.price == price) &&
            (identical(other.durationMinutes, durationMinutes) ||
                other.durationMinutes == durationMinutes));
  }

  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  int get hashCode =>
      Object.hash(runtimeType, key, desc, price, durationMinutes);

  /// Create a copy of WorkMode
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  @pragma('vm:prefer-inline')
  _$$WorkModeImplCopyWith<_$WorkModeImpl> get copyWith =>
      __$$WorkModeImplCopyWithImpl<_$WorkModeImpl>(this, _$identity);

  @override
  Map<String, dynamic> toJson() {
    return _$$WorkModeImplToJson(this);
  }
}

abstract class _WorkMode extends WorkMode {
  const factory _WorkMode({
    @JsonKey(name: 'key') required final String key,
    @JsonKey(name: 'desc') required final String desc,
    @JsonKey(name: 'price') required final int price,
    final int durationMinutes,
  }) = _$WorkModeImpl;
  const _WorkMode._() : super._();

  factory _WorkMode.fromJson(Map<String, dynamic> json) =
      _$WorkModeImpl.fromJson;

  /// 模式 key, 如 "102:2"(标准洗)
  @override
  @JsonKey(name: 'key')
  String get key;

  /// 模式名, 如 "标准洗"
  @override
  @JsonKey(name: 'desc')
  String get desc;

  /// 价格 (分)
  @override
  @JsonKey(name: 'price')
  int get price;

  /// 时长 (分钟, 真实模式无此字段, mock 设值用于倒计时)
  @override
  int get durationMinutes;

  /// Create a copy of WorkMode
  /// with the given fields replaced by the non-null parameter values.
  @override
  @JsonKey(includeFromJson: false, includeToJson: false)
  _$$WorkModeImplCopyWith<_$WorkModeImpl> get copyWith =>
      throw _privateConstructorUsedError;
}
