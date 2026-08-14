import 'dart:async';

import 'package:flutter/material.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import 'package:go_router/go_router.dart';

import 'package:kaltsit_campus/core/providers.dart';
import 'package:kaltsit_campus/core/theme/app_colors.dart';
import 'package:kaltsit_campus/features/notification/data/notification_service.dart';
import '../../domain/entities/order.dart';

/// 订单状态页 - 待付款/运行中(倒计时)/已完成/已取消
class OrderStatusPage extends ConsumerStatefulWidget {
  const OrderStatusPage({super.key, required this.order});

  final Order order;

  @override
  ConsumerState<OrderStatusPage> createState() => _OrderStatusPageState();
}

class _OrderStatusPageState extends ConsumerState<OrderStatusPage> {
  late OrderStatus _status;
  late int _remaining;
  late final int _total;
  Timer? _timer;

  @override
  void initState() {
    super.initState();
    _status = widget.order.status;
    _total = widget.order.durationMinutes * 60;
    _remaining = widget.order.remainingSeconds ?? _total;
    if (_status == OrderStatus.running) {
      if (_remaining <= 0) {
        _status = OrderStatus.completed;
      } else {
        _startTimer();
      }
    }
  }

  void _startTimer() {
    _timer = Timer.periodic(const Duration(seconds: 1), (t) {
      if (!mounted) {
        t.cancel();
        return;
      }
      setState(() {
        if (_remaining > 0) {
          _remaining--;
        } else {
          _status = OrderStatus.completed;
          t.cancel();
          NotificationService.instance.showOrderComplete(
            orderId: widget.order.orderId,
            deviceName: widget.order.deviceName ?? '设备',
          );
        }
      });
    });
  }

  @override
  void dispose() {
    _timer?.cancel();
    super.dispose();
  }

  String _fmt(int s) {
    final m = s ~/ 60;
    final sec = s % 60;
    return '${m.toString().padLeft(2, '0')}:${sec.toString().padLeft(2, '0')}';
  }

  Future<void> _cancel() async {
    try {
      await ref.read(orderRepositoryProvider).cancelOrder(widget.order.orderId);
      if (!mounted) return;
      setState(() => _status = OrderStatus.cancelled);
      _timer?.cancel();
      _toast('订单已取消');
    } catch (e) {
      _toast('取消失败: $e');
    }
  }

  void _toast(String msg) {
    ScaffoldMessenger.of(context).showSnackBar(SnackBar(content: Text(msg)));
  }

  @override
  Widget build(BuildContext context) {
    final isPending = _status == OrderStatus.pending;
    final isRunning = _status == OrderStatus.running;
    final progress = _total == 0 ? 0.0 : 1.0 - (_remaining / _total);

    return Scaffold(
      appBar: AppBar(title: const Text('订单详情')),
      body: Center(
        child: Padding(
          padding: const EdgeInsets.all(24),
          child: Column(
            mainAxisAlignment: MainAxisAlignment.center,
            children: [
              _statusIcon(),
              const SizedBox(height: 16),
              Text(_statusText(), style: const TextStyle(fontSize: 20, fontWeight: FontWeight.bold)),
              if (isRunning) ...[
                const SizedBox(height: 24),
                Text(_fmt(_remaining), style: const TextStyle(fontSize: 48, fontWeight: FontWeight.bold)),
                const SizedBox(height: 8),
                const Text('剩余时间 (分:秒)', style: TextStyle(color: AppColors.textSecondary)),
                const SizedBox(height: 24),
                LinearProgressIndicator(value: progress),
              ],
              const SizedBox(height: 24),
              _infoRow('订单号', widget.order.orderId),
              _infoRow('设备', widget.order.deviceName ?? '-'),
              _infoRow('模式', widget.order.workModeName ?? '-'),
              _infoRow('时长', '${widget.order.durationMinutes}分钟'),
              _infoRow('金额', '¥${widget.order.totalAmountYuan}'),
              const SizedBox(height: 32),
              if (isPending)
                ElevatedButton(
                  onPressed: () => context.push('/payment/${widget.order.orderId}', extra: widget.order),
                  child: const Text('立即付款'),
                ),
              if (isRunning)
                OutlinedButton(onPressed: _cancel, child: const Text('提前结束')),
            ],
          ),
        ),
      ),
    );
  }

  Widget _statusIcon() {
    final icon = switch (_status) {
      OrderStatus.completed => Icons.check_circle,
      OrderStatus.cancelled => Icons.cancel,
      OrderStatus.pending => Icons.payment,
      OrderStatus.running => Icons.local_laundry_service,
    };
    final color = switch (_status) {
      OrderStatus.completed => AppColors.success,
      OrderStatus.cancelled => AppColors.deviceOffline,
      OrderStatus.pending => AppColors.warning,
      OrderStatus.running => AppColors.primary,
    };
    return Icon(icon, size: 72, color: color);
  }

  String _statusText() {
    return switch (_status) {
      OrderStatus.completed => '已完成',
      OrderStatus.cancelled => '已取消',
      OrderStatus.pending => '待付款',
      OrderStatus.running => '运行中',
    };
  }

  Widget _infoRow(String label, String value) {
    return Padding(
      padding: const EdgeInsets.symmetric(vertical: 4),
      child: Row(
        mainAxisAlignment: MainAxisAlignment.spaceBetween,
        children: [
          Text(label, style: const TextStyle(color: AppColors.textSecondary)),
          Text(value),
        ],
      ),
    );
  }
}
