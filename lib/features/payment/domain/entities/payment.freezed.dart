// coverage:ignore-file
// GENERATED CODE - DO NOT MODIFY BY HAND
// ignore_for_file: type=lint
// ignore_for_file: unused_element, deprecated_member_use, deprecated_member_use_from_same_package, use_function_type_syntax_for_parameters, unnecessary_const, avoid_init_to_null, invalid_override_different_default_values_named, prefer_expression_function_bodies, annotate_overrides, invalid_annotation_target, unnecessary_question_mark

part of 'payment.dart';

// **************************************************************************
// FreezedGenerator
// **************************************************************************

T _$identity<T>(T value) => value;

final _privateConstructorUsedError = UnsupportedError(
  'It seems like you constructed your class using `MyClass._()`. This constructor is only meant to be used by freezed and you are not supposed to need it nor use it.\nPlease check the documentation here for more information: https://github.com/rrousselGit/freezed#adding-getters-and-methods-to-our-models',
);

Payment _$PaymentFromJson(Map<String, dynamic> json) {
  return _Payment.fromJson(json);
}

/// @nodoc
mixin _$Payment {
  @JsonKey(name: 'orderId')
  String get orderId => throw _privateConstructorUsedError;

  /// 金额 (分)
  @JsonKey(name: 'amountFen')
  int get amountFen => throw _privateConstructorUsedError;
  PaymentMethod get method => throw _privateConstructorUsedError;
  PaymentStatus get status => throw _privateConstructorUsedError;

  /// 微信 prepayId
  @JsonKey(name: 'prepayId')
  String? get prepayId => throw _privateConstructorUsedError;

  /// 支付宝订单签名串
  @JsonKey(name: 'paySign')
  String? get paySign => throw _privateConstructorUsedError;

  /// 支付宝 order string / 微信支付参数 (submitPay 返回的 actionParams)
  @JsonKey(name: 'actionParams')
  String? get actionParams => throw _privateConstructorUsedError;

  /// Serializes this Payment to a JSON map.
  Map<String, dynamic> toJson() => throw _privateConstructorUsedError;

  /// Create a copy of Payment
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  $PaymentCopyWith<Payment> get copyWith => throw _privateConstructorUsedError;
}

/// @nodoc
abstract class $PaymentCopyWith<$Res> {
  factory $PaymentCopyWith(Payment value, $Res Function(Payment) then) =
      _$PaymentCopyWithImpl<$Res, Payment>;
  @useResult
  $Res call({
    @JsonKey(name: 'orderId') String orderId,
    @JsonKey(name: 'amountFen') int amountFen,
    PaymentMethod method,
    PaymentStatus status,
    @JsonKey(name: 'prepayId') String? prepayId,
    @JsonKey(name: 'paySign') String? paySign,
    @JsonKey(name: 'actionParams') String? actionParams,
  });
}

/// @nodoc
class _$PaymentCopyWithImpl<$Res, $Val extends Payment>
    implements $PaymentCopyWith<$Res> {
  _$PaymentCopyWithImpl(this._value, this._then);

  // ignore: unused_field
  final $Val _value;
  // ignore: unused_field
  final $Res Function($Val) _then;

  /// Create a copy of Payment
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? orderId = null,
    Object? amountFen = null,
    Object? method = null,
    Object? status = null,
    Object? prepayId = freezed,
    Object? paySign = freezed,
    Object? actionParams = freezed,
  }) {
    return _then(
      _value.copyWith(
            orderId: null == orderId
                ? _value.orderId
                : orderId // ignore: cast_nullable_to_non_nullable
                      as String,
            amountFen: null == amountFen
                ? _value.amountFen
                : amountFen // ignore: cast_nullable_to_non_nullable
                      as int,
            method: null == method
                ? _value.method
                : method // ignore: cast_nullable_to_non_nullable
                      as PaymentMethod,
            status: null == status
                ? _value.status
                : status // ignore: cast_nullable_to_non_nullable
                      as PaymentStatus,
            prepayId: freezed == prepayId
                ? _value.prepayId
                : prepayId // ignore: cast_nullable_to_non_nullable
                      as String?,
            paySign: freezed == paySign
                ? _value.paySign
                : paySign // ignore: cast_nullable_to_non_nullable
                      as String?,
            actionParams: freezed == actionParams
                ? _value.actionParams
                : actionParams // ignore: cast_nullable_to_non_nullable
                      as String?,
          )
          as $Val,
    );
  }
}

/// @nodoc
abstract class _$$PaymentImplCopyWith<$Res> implements $PaymentCopyWith<$Res> {
  factory _$$PaymentImplCopyWith(
    _$PaymentImpl value,
    $Res Function(_$PaymentImpl) then,
  ) = __$$PaymentImplCopyWithImpl<$Res>;
  @override
  @useResult
  $Res call({
    @JsonKey(name: 'orderId') String orderId,
    @JsonKey(name: 'amountFen') int amountFen,
    PaymentMethod method,
    PaymentStatus status,
    @JsonKey(name: 'prepayId') String? prepayId,
    @JsonKey(name: 'paySign') String? paySign,
    @JsonKey(name: 'actionParams') String? actionParams,
  });
}

/// @nodoc
class __$$PaymentImplCopyWithImpl<$Res>
    extends _$PaymentCopyWithImpl<$Res, _$PaymentImpl>
    implements _$$PaymentImplCopyWith<$Res> {
  __$$PaymentImplCopyWithImpl(
    _$PaymentImpl _value,
    $Res Function(_$PaymentImpl) _then,
  ) : super(_value, _then);

  /// Create a copy of Payment
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? orderId = null,
    Object? amountFen = null,
    Object? method = null,
    Object? status = null,
    Object? prepayId = freezed,
    Object? paySign = freezed,
    Object? actionParams = freezed,
  }) {
    return _then(
      _$PaymentImpl(
        orderId: null == orderId
            ? _value.orderId
            : orderId // ignore: cast_nullable_to_non_nullable
                  as String,
        amountFen: null == amountFen
            ? _value.amountFen
            : amountFen // ignore: cast_nullable_to_non_nullable
                  as int,
        method: null == method
            ? _value.method
            : method // ignore: cast_nullable_to_non_nullable
                  as PaymentMethod,
        status: null == status
            ? _value.status
            : status // ignore: cast_nullable_to_non_nullable
                  as PaymentStatus,
        prepayId: freezed == prepayId
            ? _value.prepayId
            : prepayId // ignore: cast_nullable_to_non_nullable
                  as String?,
        paySign: freezed == paySign
            ? _value.paySign
            : paySign // ignore: cast_nullable_to_non_nullable
                  as String?,
        actionParams: freezed == actionParams
            ? _value.actionParams
            : actionParams // ignore: cast_nullable_to_non_nullable
                  as String?,
      ),
    );
  }
}

/// @nodoc
@JsonSerializable()
class _$PaymentImpl extends _Payment {
  const _$PaymentImpl({
    @JsonKey(name: 'orderId') required this.orderId,
    @JsonKey(name: 'amountFen') required this.amountFen,
    this.method = PaymentMethod.wechatPay,
    this.status = PaymentStatus.pending,
    @JsonKey(name: 'prepayId') this.prepayId,
    @JsonKey(name: 'paySign') this.paySign,
    @JsonKey(name: 'actionParams') this.actionParams,
  }) : super._();

  factory _$PaymentImpl.fromJson(Map<String, dynamic> json) =>
      _$$PaymentImplFromJson(json);

  @override
  @JsonKey(name: 'orderId')
  final String orderId;

  /// 金额 (分)
  @override
  @JsonKey(name: 'amountFen')
  final int amountFen;
  @override
  @JsonKey()
  final PaymentMethod method;
  @override
  @JsonKey()
  final PaymentStatus status;

  /// 微信 prepayId
  @override
  @JsonKey(name: 'prepayId')
  final String? prepayId;

  /// 支付宝订单签名串
  @override
  @JsonKey(name: 'paySign')
  final String? paySign;

  /// 支付宝 order string / 微信支付参数 (submitPay 返回的 actionParams)
  @override
  @JsonKey(name: 'actionParams')
  final String? actionParams;

  @override
  String toString() {
    return 'Payment(orderId: $orderId, amountFen: $amountFen, method: $method, status: $status, prepayId: $prepayId, paySign: $paySign, actionParams: $actionParams)';
  }

  @override
  bool operator ==(Object other) {
    return identical(this, other) ||
        (other.runtimeType == runtimeType &&
            other is _$PaymentImpl &&
            (identical(other.orderId, orderId) || other.orderId == orderId) &&
            (identical(other.amountFen, amountFen) ||
                other.amountFen == amountFen) &&
            (identical(other.method, method) || other.method == method) &&
            (identical(other.status, status) || other.status == status) &&
            (identical(other.prepayId, prepayId) ||
                other.prepayId == prepayId) &&
            (identical(other.paySign, paySign) || other.paySign == paySign) &&
            (identical(other.actionParams, actionParams) ||
                other.actionParams == actionParams));
  }

  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  int get hashCode => Object.hash(
    runtimeType,
    orderId,
    amountFen,
    method,
    status,
    prepayId,
    paySign,
    actionParams,
  );

  /// Create a copy of Payment
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  @pragma('vm:prefer-inline')
  _$$PaymentImplCopyWith<_$PaymentImpl> get copyWith =>
      __$$PaymentImplCopyWithImpl<_$PaymentImpl>(this, _$identity);

  @override
  Map<String, dynamic> toJson() {
    return _$$PaymentImplToJson(this);
  }
}

abstract class _Payment extends Payment {
  const factory _Payment({
    @JsonKey(name: 'orderId') required final String orderId,
    @JsonKey(name: 'amountFen') required final int amountFen,
    final PaymentMethod method,
    final PaymentStatus status,
    @JsonKey(name: 'prepayId') final String? prepayId,
    @JsonKey(name: 'paySign') final String? paySign,
    @JsonKey(name: 'actionParams') final String? actionParams,
  }) = _$PaymentImpl;
  const _Payment._() : super._();

  factory _Payment.fromJson(Map<String, dynamic> json) = _$PaymentImpl.fromJson;

  @override
  @JsonKey(name: 'orderId')
  String get orderId;

  /// 金额 (分)
  @override
  @JsonKey(name: 'amountFen')
  int get amountFen;
  @override
  PaymentMethod get method;
  @override
  PaymentStatus get status;

  /// 微信 prepayId
  @override
  @JsonKey(name: 'prepayId')
  String? get prepayId;

  /// 支付宝订单签名串
  @override
  @JsonKey(name: 'paySign')
  String? get paySign;

  /// 支付宝 order string / 微信支付参数 (submitPay 返回的 actionParams)
  @override
  @JsonKey(name: 'actionParams')
  String? get actionParams;

  /// Create a copy of Payment
  /// with the given fields replaced by the non-null parameter values.
  @override
  @JsonKey(includeFromJson: false, includeToJson: false)
  _$$PaymentImplCopyWith<_$PaymentImpl> get copyWith =>
      throw _privateConstructorUsedError;
}
