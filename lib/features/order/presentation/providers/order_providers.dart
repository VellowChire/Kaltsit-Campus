import 'package:flutter_riverpod/flutter_riverpod.dart';

import 'package:kaltsit_campus/core/providers.dart';
import '../../domain/entities/order.dart';

/// 进行中订单 (status == running)
final inProgressOrdersProvider = FutureProvider<List<Order>>((ref) async {
  final orders = await ref.read(orderRepositoryProvider).listOrders();
  return orders.where((o) => o.status == OrderStatus.running).toList();
});
