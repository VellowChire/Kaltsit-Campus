import 'package:flutter/material.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import 'package:go_router/go_router.dart';

import 'package:kaltsit_campus/core/providers.dart';
import 'package:kaltsit_campus/core/theme/app_colors.dart';
import '../../domain/entities/order.dart';

/// 历史订单页 (点击订单跳详情, 待付款订单可付款)
class OrderHistoryPage extends ConsumerStatefulWidget {
  const OrderHistoryPage({super.key});

  @override
  ConsumerState<OrderHistoryPage> createState() => _OrderHistoryPageState();
}

class _OrderHistoryPageState extends ConsumerState<OrderHistoryPage> {
  List<Order> _orders = [];
  bool _loading = true;
  String? _error;

  @override
  void initState() {
    super.initState();
    _load();
  }

  Future<void> _load() async {
    setState(() {
      _loading = true;
      _error = null;
    });
    try {
      final orders = await ref.read(orderRepositoryProvider).listOrders();
      if (!mounted) return;
      setState(() {
        _orders = orders;
        _loading = false;
      });
    } catch (e) {
      if (!mounted) return;
      setState(() {
        _error = '$e';
        _loading = false;
      });
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('订单')),
      body: RefreshIndicator(
        onRefresh: _load,
        child: _buildBody(),
      ),
    );
  }

  Widget _buildBody() {
    if (_loading) return const Center(child: CircularProgressIndicator());
    if (_error != null) {
      return ListView(children: [
        const SizedBox(height: 120),
        Center(
          child: Column(
            children: [
              Text('加载失败: $_error'),
              const SizedBox(height: 16),
              ElevatedButton(onPressed: _load, child: const Text('重试')),
            ],
          ),
        ),
      ]);
    }
    if (_orders.isEmpty) {
      return const Center(child: Text('暂无订单'));
    }
    return ListView.builder(
      itemCount: _orders.length,
      itemBuilder: (c, i) => _orderCard(_orders[i]),
    );
  }

  Widget _orderCard(Order o) {
    final color = _statusColor(o.status);
    final isPending = o.status == OrderStatus.pending;
    return Card(
      margin: const EdgeInsets.symmetric(horizontal: 16, vertical: 4),
      child: ListTile(
        contentPadding: const EdgeInsets.symmetric(horizontal: 16, vertical: 8),
        title: Row(
          children: [
            Expanded(
              child: Text(
                '${o.deviceName ?? '设备'} · ${o.workModeName ?? ''}',
                style: const TextStyle(fontWeight: FontWeight.w600),
              ),
            ),
            if (isPending)
              Container(
                padding: const EdgeInsets.symmetric(horizontal: 8, vertical: 2),
                decoration: BoxDecoration(
                  color: AppColors.warning.withValues(alpha: 0.1),
                  borderRadius: BorderRadius.circular(8),
                ),
                child: const Text('待付款',
                    style: TextStyle(color: AppColors.warning, fontSize: 11)),
              )
            else
              Container(
                padding: const EdgeInsets.symmetric(horizontal: 8, vertical: 2),
                decoration: BoxDecoration(
                  color: color.withValues(alpha: 0.1),
                  borderRadius: BorderRadius.circular(8),
                ),
                child: Text(_statusText(o.status),
                    style: TextStyle(color: color, fontSize: 11)),
              ),
          ],
        ),
        subtitle: Padding(
          padding: const EdgeInsets.only(top: 4),
          child: Text('${o.createdAt ?? ''}  ¥${o.totalAmountYuan}'),
        ),
        trailing: const Icon(Icons.chevron_right, color: AppColors.textHint),
        onTap: () => context.push('/order/${o.orderId}', extra: o),
      ),
    );
  }

  Color _statusColor(OrderStatus s) {
    return switch (s) {
      OrderStatus.completed => AppColors.success,
      OrderStatus.cancelled => AppColors.deviceOffline,
      OrderStatus.pending => AppColors.warning,
      OrderStatus.running => AppColors.deviceRunning,
    };
  }

  String _statusText(OrderStatus s) {
    return switch (s) {
      OrderStatus.completed => '已完成',
      OrderStatus.cancelled => '已取消',
      OrderStatus.pending => '待付款',
      OrderStatus.running => '运行中',
    };
  }
}
