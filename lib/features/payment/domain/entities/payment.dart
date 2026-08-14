import 'package:freezed_annotation/freezed_annotation.dart';

part 'payment.freezed.dart';
part 'payment.g.dart';

/// 支付方式
enum PaymentMethod { wechatPay, alipay }

/// 支付状态
enum PaymentStatus { pending, paid, failed }

/// 支付信息
@freezed
class Payment with _$Payment {
  const factory Payment({
    @JsonKey(name: 'orderId') required String orderId,
    /// 金额 (分)
    @JsonKey(name: 'amountFen') required int amountFen,
    @Default(PaymentMethod.wechatPay) PaymentMethod method,
    @Default(PaymentStatus.pending) PaymentStatus status,
    /// 微信 prepayId
    @JsonKey(name: 'prepayId') String? prepayId,
    /// 支付宝订单签名串
    @JsonKey(name: 'paySign') String? paySign,
    /// 支付宝 order string / 微信支付参数 (submitPay 返回的 actionParams)
    @JsonKey(name: 'actionParams') String? actionParams,
  }) = _Payment;

  factory Payment.fromJson(Map<String, dynamic> json) =>
      _$PaymentFromJson(json);

  const Payment._();

  /// 金额 (元)
  String get amountYuan => (amountFen / 100).toStringAsFixed(2);
}
