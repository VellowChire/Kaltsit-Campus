// coverage:ignore-file
// GENERATED CODE - DO NOT MODIFY BY HAND
// ignore_for_file: type=lint
// ignore_for_file: unused_element, deprecated_member_use, deprecated_member_use_from_same_package, use_function_type_syntax_for_parameters, unnecessary_const, avoid_init_to_null, invalid_override_different_default_values_named, prefer_expression_function_bodies, annotate_overrides, invalid_annotation_target, unnecessary_question_mark

part of 'device.dart';

// **************************************************************************
// FreezedGenerator
// **************************************************************************

T _$identity<T>(T value) => value;

final _privateConstructorUsedError = UnsupportedError(
  'It seems like you constructed your class using `MyClass._()`. This constructor is only meant to be used by freezed and you are not supposed to need it nor use it.\nPlease check the documentation here for more information: https://github.com/rrousselGit/freezed#adding-getters-and-methods-to-our-models',
);

Device _$DeviceFromJson(Map<String, dynamic> json) {
  return _Device.fromJson(json);
}

/// @nodoc
mixin _$Device {
  @JsonKey(name: 'deviceId')
  String get deviceId => throw _privateConstructorUsedError;
  @JsonKey(name: 'deviceName')
  String? get deviceName => throw _privateConstructorUsedError;
  @JsonKey(name: 'deviceDetailAddress')
  String? get deviceAddress => throw _privateConstructorUsedError;
  DeviceType get type => throw _privateConstructorUsedError;
  DevicePhase get phase => throw _privateConstructorUsedError;
  DeviceOnlineStatus get onlineStatus => throw _privateConstructorUsedError;
  @JsonKey(name: 'buildingName')
  String? get buildingName => throw _privateConstructorUsedError;
  @JsonKey(name: 'floorName')
  String? get floorName => throw _privateConstructorUsedError;

  /// Serializes this Device to a JSON map.
  Map<String, dynamic> toJson() => throw _privateConstructorUsedError;

  /// Create a copy of Device
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  $DeviceCopyWith<Device> get copyWith => throw _privateConstructorUsedError;
}

/// @nodoc
abstract class $DeviceCopyWith<$Res> {
  factory $DeviceCopyWith(Device value, $Res Function(Device) then) =
      _$DeviceCopyWithImpl<$Res, Device>;
  @useResult
  $Res call({
    @JsonKey(name: 'deviceId') String deviceId,
    @JsonKey(name: 'deviceName') String? deviceName,
    @JsonKey(name: 'deviceDetailAddress') String? deviceAddress,
    DeviceType type,
    DevicePhase phase,
    DeviceOnlineStatus onlineStatus,
    @JsonKey(name: 'buildingName') String? buildingName,
    @JsonKey(name: 'floorName') String? floorName,
  });
}

/// @nodoc
class _$DeviceCopyWithImpl<$Res, $Val extends Device>
    implements $DeviceCopyWith<$Res> {
  _$DeviceCopyWithImpl(this._value, this._then);

  // ignore: unused_field
  final $Val _value;
  // ignore: unused_field
  final $Res Function($Val) _then;

  /// Create a copy of Device
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? deviceId = null,
    Object? deviceName = freezed,
    Object? deviceAddress = freezed,
    Object? type = null,
    Object? phase = null,
    Object? onlineStatus = null,
    Object? buildingName = freezed,
    Object? floorName = freezed,
  }) {
    return _then(
      _value.copyWith(
            deviceId: null == deviceId
                ? _value.deviceId
                : deviceId // ignore: cast_nullable_to_non_nullable
                      as String,
            deviceName: freezed == deviceName
                ? _value.deviceName
                : deviceName // ignore: cast_nullable_to_non_nullable
                      as String?,
            deviceAddress: freezed == deviceAddress
                ? _value.deviceAddress
                : deviceAddress // ignore: cast_nullable_to_non_nullable
                      as String?,
            type: null == type
                ? _value.type
                : type // ignore: cast_nullable_to_non_nullable
                      as DeviceType,
            phase: null == phase
                ? _value.phase
                : phase // ignore: cast_nullable_to_non_nullable
                      as DevicePhase,
            onlineStatus: null == onlineStatus
                ? _value.onlineStatus
                : onlineStatus // ignore: cast_nullable_to_non_nullable
                      as DeviceOnlineStatus,
            buildingName: freezed == buildingName
                ? _value.buildingName
                : buildingName // ignore: cast_nullable_to_non_nullable
                      as String?,
            floorName: freezed == floorName
                ? _value.floorName
                : floorName // ignore: cast_nullable_to_non_nullable
                      as String?,
          )
          as $Val,
    );
  }
}

/// @nodoc
abstract class _$$DeviceImplCopyWith<$Res> implements $DeviceCopyWith<$Res> {
  factory _$$DeviceImplCopyWith(
    _$DeviceImpl value,
    $Res Function(_$DeviceImpl) then,
  ) = __$$DeviceImplCopyWithImpl<$Res>;
  @override
  @useResult
  $Res call({
    @JsonKey(name: 'deviceId') String deviceId,
    @JsonKey(name: 'deviceName') String? deviceName,
    @JsonKey(name: 'deviceDetailAddress') String? deviceAddress,
    DeviceType type,
    DevicePhase phase,
    DeviceOnlineStatus onlineStatus,
    @JsonKey(name: 'buildingName') String? buildingName,
    @JsonKey(name: 'floorName') String? floorName,
  });
}

/// @nodoc
class __$$DeviceImplCopyWithImpl<$Res>
    extends _$DeviceCopyWithImpl<$Res, _$DeviceImpl>
    implements _$$DeviceImplCopyWith<$Res> {
  __$$DeviceImplCopyWithImpl(
    _$DeviceImpl _value,
    $Res Function(_$DeviceImpl) _then,
  ) : super(_value, _then);

  /// Create a copy of Device
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? deviceId = null,
    Object? deviceName = freezed,
    Object? deviceAddress = freezed,
    Object? type = null,
    Object? phase = null,
    Object? onlineStatus = null,
    Object? buildingName = freezed,
    Object? floorName = freezed,
  }) {
    return _then(
      _$DeviceImpl(
        deviceId: null == deviceId
            ? _value.deviceId
            : deviceId // ignore: cast_nullable_to_non_nullable
                  as String,
        deviceName: freezed == deviceName
            ? _value.deviceName
            : deviceName // ignore: cast_nullable_to_non_nullable
                  as String?,
        deviceAddress: freezed == deviceAddress
            ? _value.deviceAddress
            : deviceAddress // ignore: cast_nullable_to_non_nullable
                  as String?,
        type: null == type
            ? _value.type
            : type // ignore: cast_nullable_to_non_nullable
                  as DeviceType,
        phase: null == phase
            ? _value.phase
            : phase // ignore: cast_nullable_to_non_nullable
                  as DevicePhase,
        onlineStatus: null == onlineStatus
            ? _value.onlineStatus
            : onlineStatus // ignore: cast_nullable_to_non_nullable
                  as DeviceOnlineStatus,
        buildingName: freezed == buildingName
            ? _value.buildingName
            : buildingName // ignore: cast_nullable_to_non_nullable
                  as String?,
        floorName: freezed == floorName
            ? _value.floorName
            : floorName // ignore: cast_nullable_to_non_nullable
                  as String?,
      ),
    );
  }
}

/// @nodoc
@JsonSerializable()
class _$DeviceImpl extends _Device {
  const _$DeviceImpl({
    @JsonKey(name: 'deviceId') required this.deviceId,
    @JsonKey(name: 'deviceName') this.deviceName,
    @JsonKey(name: 'deviceDetailAddress') this.deviceAddress,
    this.type = DeviceType.washer,
    this.phase = DevicePhase.idle,
    this.onlineStatus = DeviceOnlineStatus.online,
    @JsonKey(name: 'buildingName') this.buildingName,
    @JsonKey(name: 'floorName') this.floorName,
  }) : super._();

  factory _$DeviceImpl.fromJson(Map<String, dynamic> json) =>
      _$$DeviceImplFromJson(json);

  @override
  @JsonKey(name: 'deviceId')
  final String deviceId;
  @override
  @JsonKey(name: 'deviceName')
  final String? deviceName;
  @override
  @JsonKey(name: 'deviceDetailAddress')
  final String? deviceAddress;
  @override
  @JsonKey()
  final DeviceType type;
  @override
  @JsonKey()
  final DevicePhase phase;
  @override
  @JsonKey()
  final DeviceOnlineStatus onlineStatus;
  @override
  @JsonKey(name: 'buildingName')
  final String? buildingName;
  @override
  @JsonKey(name: 'floorName')
  final String? floorName;

  @override
  String toString() {
    return 'Device(deviceId: $deviceId, deviceName: $deviceName, deviceAddress: $deviceAddress, type: $type, phase: $phase, onlineStatus: $onlineStatus, buildingName: $buildingName, floorName: $floorName)';
  }

  @override
  bool operator ==(Object other) {
    return identical(this, other) ||
        (other.runtimeType == runtimeType &&
            other is _$DeviceImpl &&
            (identical(other.deviceId, deviceId) ||
                other.deviceId == deviceId) &&
            (identical(other.deviceName, deviceName) ||
                other.deviceName == deviceName) &&
            (identical(other.deviceAddress, deviceAddress) ||
                other.deviceAddress == deviceAddress) &&
            (identical(other.type, type) || other.type == type) &&
            (identical(other.phase, phase) || other.phase == phase) &&
            (identical(other.onlineStatus, onlineStatus) ||
                other.onlineStatus == onlineStatus) &&
            (identical(other.buildingName, buildingName) ||
                other.buildingName == buildingName) &&
            (identical(other.floorName, floorName) ||
                other.floorName == floorName));
  }

  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  int get hashCode => Object.hash(
    runtimeType,
    deviceId,
    deviceName,
    deviceAddress,
    type,
    phase,
    onlineStatus,
    buildingName,
    floorName,
  );

  /// Create a copy of Device
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  @pragma('vm:prefer-inline')
  _$$DeviceImplCopyWith<_$DeviceImpl> get copyWith =>
      __$$DeviceImplCopyWithImpl<_$DeviceImpl>(this, _$identity);

  @override
  Map<String, dynamic> toJson() {
    return _$$DeviceImplToJson(this);
  }
}

abstract class _Device extends Device {
  const factory _Device({
    @JsonKey(name: 'deviceId') required final String deviceId,
    @JsonKey(name: 'deviceName') final String? deviceName,
    @JsonKey(name: 'deviceDetailAddress') final String? deviceAddress,
    final DeviceType type,
    final DevicePhase phase,
    final DeviceOnlineStatus onlineStatus,
    @JsonKey(name: 'buildingName') final String? buildingName,
    @JsonKey(name: 'floorName') final String? floorName,
  }) = _$DeviceImpl;
  const _Device._() : super._();

  factory _Device.fromJson(Map<String, dynamic> json) = _$DeviceImpl.fromJson;

  @override
  @JsonKey(name: 'deviceId')
  String get deviceId;
  @override
  @JsonKey(name: 'deviceName')
  String? get deviceName;
  @override
  @JsonKey(name: 'deviceDetailAddress')
  String? get deviceAddress;
  @override
  DeviceType get type;
  @override
  DevicePhase get phase;
  @override
  DeviceOnlineStatus get onlineStatus;
  @override
  @JsonKey(name: 'buildingName')
  String? get buildingName;
  @override
  @JsonKey(name: 'floorName')
  String? get floorName;

  /// Create a copy of Device
  /// with the given fields replaced by the non-null parameter values.
  @override
  @JsonKey(includeFromJson: false, includeToJson: false)
  _$$DeviceImplCopyWith<_$DeviceImpl> get copyWith =>
      throw _privateConstructorUsedError;
}
