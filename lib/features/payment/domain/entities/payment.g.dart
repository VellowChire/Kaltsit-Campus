// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'payment.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

_$PaymentImpl _$$PaymentImplFromJson(Map<String, dynamic> json) =>
    _$PaymentImpl(
      orderId: json['orderId'] as String,
      amountFen: (json['amountFen'] as num).toInt(),
      method:
          $enumDecodeNullable(_$PaymentMethodEnumMap, json['method']) ??
          PaymentMethod.wechatPay,
      status:
          $enumDecodeNullable(_$PaymentStatusEnumMap, json['status']) ??
          PaymentStatus.pending,
      prepayId: json['prepayId'] as String?,
      paySign: json['paySign'] as String?,
      actionParams: json['actionParams'] as String?,
    );

Map<String, dynamic> _$$PaymentImplToJson(_$PaymentImpl instance) =>
    <String, dynamic>{
      'orderId': instance.orderId,
      'amountFen': instance.amountFen,
      'method': _$PaymentMethodEnumMap[instance.method]!,
      'status': _$PaymentStatusEnumMap[instance.status]!,
      'prepayId': instance.prepayId,
      'paySign': instance.paySign,
      'actionParams': instance.actionParams,
    };

const _$PaymentMethodEnumMap = {
  PaymentMethod.wechatPay: 'wechatPay',
  PaymentMethod.alipay: 'alipay',
};

const _$PaymentStatusEnumMap = {
  PaymentStatus.pending: 'pending',
  PaymentStatus.paid: 'paid',
  PaymentStatus.failed: 'failed',
};
