import '../../domain/entities/payment.dart';
import '../../domain/repositories/payment_repository.dart';
import '../datasources/payment_remote_datasource.dart';

/// 支付仓库实现
class PaymentRepositoryImpl implements PaymentRepository {
  PaymentRepositoryImpl(this._remote);

  final PaymentRemoteDataSource _remote;

  @override
  Future<Payment> createPayment({
    required String orderId,
    required int amountFen,
    required PaymentMethod method,
  }) =>
      _remote.createPayment(orderId: orderId, amountFen: amountFen, method: method);

  @override
  Future<Payment> verifyPayment(String orderId) => _remote.verifyPayment(orderId);
}
