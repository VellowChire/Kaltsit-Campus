import '../entities/order.dart';
import 'package:kaltsit_campus/features/device/domain/entities/add_on.dart';

/// 订单仓库 (domain 抽象)
abstract class OrderRepository {
  /// 创建订单
  Future<Order> createOrder({
    required String deviceId,
    required String workModeId,
    required ServiceType serviceType,
    required int durationMinutes,
    required int totalAmountFen,
    String? workModeName,
    String? deviceName,
    List<AddOnSelection> addOns = const [],
  });

  /// 查询订单状态
  Future<Order> getOrderStatus(String orderId);

  /// 历史订单列表
  Future<List<Order>> listOrders();

  /// 取消订单
  Future<void> cancelOrder(String orderId);
}
