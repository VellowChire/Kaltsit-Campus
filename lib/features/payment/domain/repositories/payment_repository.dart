import '../entities/payment.dart';

/// 支付仓库 (domain 抽象)
abstract class PaymentRepository {
  /// 创建支付 (返回 prepayId/paySign 等支付参数)
  Future<Payment> createPayment({
    required String orderId,
    required int amountFen,
    required PaymentMethod method,
  });

  /// 验证支付结果
  Future<Payment> verifyPayment(String orderId);
}
