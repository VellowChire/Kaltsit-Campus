import '../../domain/entities/order.dart';
import '../../domain/repositories/order_repository.dart';
import 'package:kaltsit_campus/features/device/domain/entities/add_on.dart';
import '../datasources/order_remote_datasource.dart';

/// 订单仓库实现 (直接代理 DataSource)
class OrderRepositoryImpl implements OrderRepository {
  OrderRepositoryImpl(this._remote);

  final OrderRemoteDataSource _remote;

  @override
  Future<Order> createOrder({
    required String deviceId,
    required String workModeId,
    required ServiceType serviceType,
    required int durationMinutes,
    required int totalAmountFen,
    String? workModeName,
    String? deviceName,
    List<AddOnSelection> addOns = const [],
  }) =>
      _remote.createOrder(
        deviceId: deviceId,
        workModeId: workModeId,
        serviceType: serviceType,
        durationMinutes: durationMinutes,
        totalAmountFen: totalAmountFen,
        workModeName: workModeName,
        deviceName: deviceName,
        addOns: addOns,
      );

  @override
  Future<Order> getOrderStatus(String orderId) => _remote.getOrderStatus(orderId);

  @override
  Future<List<Order>> listOrders() => _remote.listOrders();

  @override
  Future<void> cancelOrder(String orderId) => _remote.cancelOrder(orderId);
}
