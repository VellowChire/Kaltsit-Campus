// coverage:ignore-file
// GENERATED CODE - DO NOT MODIFY BY HAND
// ignore_for_file: type=lint
// ignore_for_file: unused_element, deprecated_member_use, deprecated_member_use_from_same_package, use_function_type_syntax_for_parameters, unnecessary_const, avoid_init_to_null, invalid_override_different_default_values_named, prefer_expression_function_bodies, annotate_overrides, invalid_annotation_target, unnecessary_question_mark

part of 'order.dart';

// **************************************************************************
// FreezedGenerator
// **************************************************************************

T _$identity<T>(T value) => value;

final _privateConstructorUsedError = UnsupportedError(
  'It seems like you constructed your class using `MyClass._()`. This constructor is only meant to be used by freezed and you are not supposed to need it nor use it.\nPlease check the documentation here for more information: https://github.com/rrousselGit/freezed#adding-getters-and-methods-to-our-models',
);

Order _$OrderFromJson(Map<String, dynamic> json) {
  return _Order.fromJson(json);
}

/// @nodoc
mixin _$Order {
  @JsonKey(name: 'orderId')
  String get orderId => throw _privateConstructorUsedError;
  @JsonKey(name: 'deviceId')
  String get deviceId => throw _privateConstructorUsedError;
  ServiceType get serviceType => throw _privateConstructorUsedError;
  OrderStatus get status => throw _privateConstructorUsedError;
  @JsonKey(name: 'durationMinutes')
  int get durationMinutes => throw _privateConstructorUsedError;

  /// 总金额 (分)
  @JsonKey(name: 'totalAmountFen')
  int get totalAmountFen => throw _privateConstructorUsedError;
  @JsonKey(name: 'workModeName')
  String? get workModeName => throw _privateConstructorUsedError;
  @JsonKey(name: 'deviceName')
  String? get deviceName => throw _privateConstructorUsedError;
  @JsonKey(name: 'createdAt')
  String? get createdAt => throw _privateConstructorUsedError;
  @JsonKey(name: 'startedAt')
  String? get startedAt => throw _privateConstructorUsedError;

  /// 剩余秒数 (服务端轮询返回)
  @JsonKey(name: 'remainingSeconds')
  int? get remainingSeconds => throw _privateConstructorUsedError;

  /// Serializes this Order to a JSON map.
  Map<String, dynamic> toJson() => throw _privateConstructorUsedError;

  /// Create a copy of Order
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  $OrderCopyWith<Order> get copyWith => throw _privateConstructorUsedError;
}

/// @nodoc
abstract class $OrderCopyWith<$Res> {
  factory $OrderCopyWith(Order value, $Res Function(Order) then) =
      _$OrderCopyWithImpl<$Res, Order>;
  @useResult
  $Res call({
    @JsonKey(name: 'orderId') String orderId,
    @JsonKey(name: 'deviceId') String deviceId,
    ServiceType serviceType,
    OrderStatus status,
    @JsonKey(name: 'durationMinutes') int durationMinutes,
    @JsonKey(name: 'totalAmountFen') int totalAmountFen,
    @JsonKey(name: 'workModeName') String? workModeName,
    @JsonKey(name: 'deviceName') String? deviceName,
    @JsonKey(name: 'createdAt') String? createdAt,
    @JsonKey(name: 'startedAt') String? startedAt,
    @JsonKey(name: 'remainingSeconds') int? remainingSeconds,
  });
}

/// @nodoc
class _$OrderCopyWithImpl<$Res, $Val extends Order>
    implements $OrderCopyWith<$Res> {
  _$OrderCopyWithImpl(this._value, this._then);

  // ignore: unused_field
  final $Val _value;
  // ignore: unused_field
  final $Res Function($Val) _then;

  /// Create a copy of Order
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? orderId = null,
    Object? deviceId = null,
    Object? serviceType = null,
    Object? status = null,
    Object? durationMinutes = null,
    Object? totalAmountFen = null,
    Object? workModeName = freezed,
    Object? deviceName = freezed,
    Object? createdAt = freezed,
    Object? startedAt = freezed,
    Object? remainingSeconds = freezed,
  }) {
    return _then(
      _value.copyWith(
            orderId: null == orderId
                ? _value.orderId
                : orderId // ignore: cast_nullable_to_non_nullable
                      as String,
            deviceId: null == deviceId
                ? _value.deviceId
                : deviceId // ignore: cast_nullable_to_non_nullable
                      as String,
            serviceType: null == serviceType
                ? _value.serviceType
                : serviceType // ignore: cast_nullable_to_non_nullable
                      as ServiceType,
            status: null == status
                ? _value.status
                : status // ignore: cast_nullable_to_non_nullable
                      as OrderStatus,
            durationMinutes: null == durationMinutes
                ? _value.durationMinutes
                : durationMinutes // ignore: cast_nullable_to_non_nullable
                      as int,
            totalAmountFen: null == totalAmountFen
                ? _value.totalAmountFen
                : totalAmountFen // ignore: cast_nullable_to_non_nullable
                      as int,
            workModeName: freezed == workModeName
                ? _value.workModeName
                : workModeName // ignore: cast_nullable_to_non_nullable
                      as String?,
            deviceName: freezed == deviceName
                ? _value.deviceName
                : deviceName // ignore: cast_nullable_to_non_nullable
                      as String?,
            createdAt: freezed == createdAt
                ? _value.createdAt
                : createdAt // ignore: cast_nullable_to_non_nullable
                      as String?,
            startedAt: freezed == startedAt
                ? _value.startedAt
                : startedAt // ignore: cast_nullable_to_non_nullable
                      as String?,
            remainingSeconds: freezed == remainingSeconds
                ? _value.remainingSeconds
                : remainingSeconds // ignore: cast_nullable_to_non_nullable
                      as int?,
          )
          as $Val,
    );
  }
}

/// @nodoc
abstract class _$$OrderImplCopyWith<$Res> implements $OrderCopyWith<$Res> {
  factory _$$OrderImplCopyWith(
    _$OrderImpl value,
    $Res Function(_$OrderImpl) then,
  ) = __$$OrderImplCopyWithImpl<$Res>;
  @override
  @useResult
  $Res call({
    @JsonKey(name: 'orderId') String orderId,
    @JsonKey(name: 'deviceId') String deviceId,
    ServiceType serviceType,
    OrderStatus status,
    @JsonKey(name: 'durationMinutes') int durationMinutes,
    @JsonKey(name: 'totalAmountFen') int totalAmountFen,
    @JsonKey(name: 'workModeName') String? workModeName,
    @JsonKey(name: 'deviceName') String? deviceName,
    @JsonKey(name: 'createdAt') String? createdAt,
    @JsonKey(name: 'startedAt') String? startedAt,
    @JsonKey(name: 'remainingSeconds') int? remainingSeconds,
  });
}

/// @nodoc
class __$$OrderImplCopyWithImpl<$Res>
    extends _$OrderCopyWithImpl<$Res, _$OrderImpl>
    implements _$$OrderImplCopyWith<$Res> {
  __$$OrderImplCopyWithImpl(
    _$OrderImpl _value,
    $Res Function(_$OrderImpl) _then,
  ) : super(_value, _then);

  /// Create a copy of Order
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? orderId = null,
    Object? deviceId = null,
    Object? serviceType = null,
    Object? status = null,
    Object? durationMinutes = null,
    Object? totalAmountFen = null,
    Object? workModeName = freezed,
    Object? deviceName = freezed,
    Object? createdAt = freezed,
    Object? startedAt = freezed,
    Object? remainingSeconds = freezed,
  }) {
    return _then(
      _$OrderImpl(
        orderId: null == orderId
            ? _value.orderId
            : orderId // ignore: cast_nullable_to_non_nullable
                  as String,
        deviceId: null == deviceId
            ? _value.deviceId
            : deviceId // ignore: cast_nullable_to_non_nullable
                  as String,
        serviceType: null == serviceType
            ? _value.serviceType
            : serviceType // ignore: cast_nullable_to_non_nullable
                  as ServiceType,
        status: null == status
            ? _value.status
            : status // ignore: cast_nullable_to_non_nullable
                  as OrderStatus,
        durationMinutes: null == durationMinutes
            ? _value.durationMinutes
            : durationMinutes // ignore: cast_nullable_to_non_nullable
                  as int,
        totalAmountFen: null == totalAmountFen
            ? _value.totalAmountFen
            : totalAmountFen // ignore: cast_nullable_to_non_nullable
                  as int,
        workModeName: freezed == workModeName
            ? _value.workModeName
            : workModeName // ignore: cast_nullable_to_non_nullable
                  as String?,
        deviceName: freezed == deviceName
            ? _value.deviceName
            : deviceName // ignore: cast_nullable_to_non_nullable
                  as String?,
        createdAt: freezed == createdAt
            ? _value.createdAt
            : createdAt // ignore: cast_nullable_to_non_nullable
                  as String?,
        startedAt: freezed == startedAt
            ? _value.startedAt
            : startedAt // ignore: cast_nullable_to_non_nullable
                  as String?,
        remainingSeconds: freezed == remainingSeconds
            ? _value.remainingSeconds
            : remainingSeconds // ignore: cast_nullable_to_non_nullable
                  as int?,
      ),
    );
  }
}

/// @nodoc
@JsonSerializable()
class _$OrderImpl extends _Order {
  const _$OrderImpl({
    @JsonKey(name: 'orderId') required this.orderId,
    @JsonKey(name: 'deviceId') required this.deviceId,
    this.serviceType = ServiceType.wash,
    this.status = OrderStatus.pending,
    @JsonKey(name: 'durationMinutes') required this.durationMinutes,
    @JsonKey(name: 'totalAmountFen') required this.totalAmountFen,
    @JsonKey(name: 'workModeName') this.workModeName,
    @JsonKey(name: 'deviceName') this.deviceName,
    @JsonKey(name: 'createdAt') this.createdAt,
    @JsonKey(name: 'startedAt') this.startedAt,
    @JsonKey(name: 'remainingSeconds') this.remainingSeconds,
  }) : super._();

  factory _$OrderImpl.fromJson(Map<String, dynamic> json) =>
      _$$OrderImplFromJson(json);

  @override
  @JsonKey(name: 'orderId')
  final String orderId;
  @override
  @JsonKey(name: 'deviceId')
  final String deviceId;
  @override
  @JsonKey()
  final ServiceType serviceType;
  @override
  @JsonKey()
  final OrderStatus status;
  @override
  @JsonKey(name: 'durationMinutes')
  final int durationMinutes;

  /// 总金额 (分)
  @override
  @JsonKey(name: 'totalAmountFen')
  final int totalAmountFen;
  @override
  @JsonKey(name: 'workModeName')
  final String? workModeName;
  @override
  @JsonKey(name: 'deviceName')
  final String? deviceName;
  @override
  @JsonKey(name: 'createdAt')
  final String? createdAt;
  @override
  @JsonKey(name: 'startedAt')
  final String? startedAt;

  /// 剩余秒数 (服务端轮询返回)
  @override
  @JsonKey(name: 'remainingSeconds')
  final int? remainingSeconds;

  @override
  String toString() {
    return 'Order(orderId: $orderId, deviceId: $deviceId, serviceType: $serviceType, status: $status, durationMinutes: $durationMinutes, totalAmountFen: $totalAmountFen, workModeName: $workModeName, deviceName: $deviceName, createdAt: $createdAt, startedAt: $startedAt, remainingSeconds: $remainingSeconds)';
  }

  @override
  bool operator ==(Object other) {
    return identical(this, other) ||
        (other.runtimeType == runtimeType &&
            other is _$OrderImpl &&
            (identical(other.orderId, orderId) || other.orderId == orderId) &&
            (identical(other.deviceId, deviceId) ||
                other.deviceId == deviceId) &&
            (identical(other.serviceType, serviceType) ||
                other.serviceType == serviceType) &&
            (identical(other.status, status) || other.status == status) &&
            (identical(other.durationMinutes, durationMinutes) ||
                other.durationMinutes == durationMinutes) &&
            (identical(other.totalAmountFen, totalAmountFen) ||
                other.totalAmountFen == totalAmountFen) &&
            (identical(other.workModeName, workModeName) ||
                other.workModeName == workModeName) &&
            (identical(other.deviceName, deviceName) ||
                other.deviceName == deviceName) &&
            (identical(other.createdAt, createdAt) ||
                other.createdAt == createdAt) &&
            (identical(other.startedAt, startedAt) ||
                other.startedAt == startedAt) &&
            (identical(other.remainingSeconds, remainingSeconds) ||
                other.remainingSeconds == remainingSeconds));
  }

  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  int get hashCode => Object.hash(
    runtimeType,
    orderId,
    deviceId,
    serviceType,
    status,
    durationMinutes,
    totalAmountFen,
    workModeName,
    deviceName,
    createdAt,
    startedAt,
    remainingSeconds,
  );

  /// Create a copy of Order
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  @pragma('vm:prefer-inline')
  _$$OrderImplCopyWith<_$OrderImpl> get copyWith =>
      __$$OrderImplCopyWithImpl<_$OrderImpl>(this, _$identity);

  @override
  Map<String, dynamic> toJson() {
    return _$$OrderImplToJson(this);
  }
}

abstract class _Order extends Order {
  const factory _Order({
    @JsonKey(name: 'orderId') required final String orderId,
    @JsonKey(name: 'deviceId') required final String deviceId,
    final ServiceType serviceType,
    final OrderStatus status,
    @JsonKey(name: 'durationMinutes') required final int durationMinutes,
    @JsonKey(name: 'totalAmountFen') required final int totalAmountFen,
    @JsonKey(name: 'workModeName') final String? workModeName,
    @JsonKey(name: 'deviceName') final String? deviceName,
    @JsonKey(name: 'createdAt') final String? createdAt,
    @JsonKey(name: 'startedAt') final String? startedAt,
    @JsonKey(name: 'remainingSeconds') final int? remainingSeconds,
  }) = _$OrderImpl;
  const _Order._() : super._();

  factory _Order.fromJson(Map<String, dynamic> json) = _$OrderImpl.fromJson;

  @override
  @JsonKey(name: 'orderId')
  String get orderId;
  @override
  @JsonKey(name: 'deviceId')
  String get deviceId;
  @override
  ServiceType get serviceType;
  @override
  OrderStatus get status;
  @override
  @JsonKey(name: 'durationMinutes')
  int get durationMinutes;

  /// 总金额 (分)
  @override
  @JsonKey(name: 'totalAmountFen')
  int get totalAmountFen;
  @override
  @JsonKey(name: 'workModeName')
  String? get workModeName;
  @override
  @JsonKey(name: 'deviceName')
  String? get deviceName;
  @override
  @JsonKey(name: 'createdAt')
  String? get createdAt;
  @override
  @JsonKey(name: 'startedAt')
  String? get startedAt;

  /// 剩余秒数 (服务端轮询返回)
  @override
  @JsonKey(name: 'remainingSeconds')
  int? get remainingSeconds;

  /// Create a copy of Order
  /// with the given fields replaced by the non-null parameter values.
  @override
  @JsonKey(includeFromJson: false, includeToJson: false)
  _$$OrderImplCopyWith<_$OrderImpl> get copyWith =>
      throw _privateConstructorUsedError;
}
