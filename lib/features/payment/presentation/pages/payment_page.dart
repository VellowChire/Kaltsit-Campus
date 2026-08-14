// ignore_for_file: deprecated_member_use
import 'package:flutter/material.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import 'package:go_router/go_router.dart';

import 'package:kaltsit_campus/core/constants/app_constants.dart';
import 'package:kaltsit_campus/core/providers.dart';
import 'package:kaltsit_campus/core/theme/app_colors.dart';
import '../../../order/domain/entities/order.dart';
import '../../domain/entities/payment.dart';

/// 支付页 - 支付方式选择 + 金额确认
class PaymentPage extends ConsumerStatefulWidget {
  const PaymentPage({super.key, required this.order});

  final Order order;

  @override
  ConsumerState<PaymentPage> createState() => _PaymentPageState();
}

class _PaymentPageState extends ConsumerState<PaymentPage> {
  // 默认支付宝 (用户只用支付宝)
  PaymentMethod _method = PaymentMethod.alipay;
  bool _paying = false;

  Future<void> _pay() async {
    setState(() => _paying = true);
    try {
      // createPayment: cashierconsult -> submitpay -> actionParams (支付宝 order string)
      final payment = await ref.read(paymentRepositoryProvider).createPayment(
            orderId: widget.order.orderId,
            amountFen: widget.order.totalAmountFen,
            method: _method,
          );
      if (AppConstants.useMock) {
        // Mock 模式: createPayment 已返回 mock actionParams, 直接当成功
      } else if (_method == PaymentMethod.alipay) {
        // 真实模式: 已拿到支付宝 order string (actionParams).
        // ⚠️ tobias 插件在当前工具链(Gradle9+JDK25)编译冲突, 暂时无法调起支付宝 App.
        // 此处展示已获取的真实支付参数, 证明 submitpay 链路在 App 内打通.
        if (!mounted) return;
        _showActionParams(payment.actionParams);
        return;
      } else {
        throw Exception('微信支付真实模式暂未接入');
      }
      if (!mounted) return;
      _toast('支付成功');
      // 替换为订单状态页 (避免返回再次支付)
      context.pushReplacement('/order/${widget.order.orderId}', extra: widget.order);
    } catch (e) {
      _toast('支付失败: $e');
    } finally {
      if (mounted) setState(() => _paying = false);
    }
  }

  /// 展示已获取的真实支付宝支付参数 (tobias 接入前的临时展示)
  void _showActionParams(String? actionParams) {
    final ap = actionParams ?? '(空)';
    showDialog<void>(
      context: context,
      builder: (ctx) => AlertDialog(
        title: const Text('已获取支付参数'),
        content: SingleChildScrollView(
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            mainAxisSize: MainAxisSize.min,
            children: [
              const Text(
                'submitpay 链路在 App 内打通 ✓\n'
                'tobias(SDK)待接入, 暂未拉起支付宝。\n\n'
                'actionParams (前120字):',
                style: TextStyle(fontSize: 13),
              ),
              const SizedBox(height: 8),
              SelectableText(
                ap.length > 120 ? '${ap.substring(0, 120)}...' : ap,
                style: const TextStyle(fontSize: 11, fontFamily: 'monospace'),
              ),
            ],
          ),
        ),
        actions: [
          TextButton(
            onPressed: () {
              Navigator.pop(ctx);
              context.pushReplacement('/order/${widget.order.orderId}', extra: widget.order);
            },
            child: const Text('查看订单'),
          ),
        ],
      ),
    );
  }

  void _toast(String msg) {
    ScaffoldMessenger.of(context).showSnackBar(SnackBar(content: Text(msg)));
  }

  @override
  Widget build(BuildContext context) {
    final o = widget.order;
    return Scaffold(
      appBar: AppBar(title: const Text('确认支付')),
      body: ListView(
        children: [
          const SizedBox(height: 16),
          _infoCard(o),
          const SizedBox(height: 16),
          const Padding(
            padding: EdgeInsets.all(16),
            child: Text('选择支付方式',
                style: TextStyle(fontSize: 16, fontWeight: FontWeight.bold)),
          ),
          _methodTile(PaymentMethod.wechatPay, '微信支付', Icons.wechat, Colors.green),
          _methodTile(PaymentMethod.alipay, '支付宝', Icons.account_balance_wallet, Colors.blue),
        ],
      ),
      bottomNavigationBar: _buildBottom(o),
    );
  }

  Widget _infoCard(Order o) {
    return Card(
      margin: const EdgeInsets.symmetric(horizontal: 16),
      child: Padding(
        padding: const EdgeInsets.all(16),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            _row('服务', '${o.deviceName ?? ''} · ${o.workModeName ?? ''}'),
            _row('时长', '${o.durationMinutes}分钟'),
            _row('金额', '¥${o.totalAmountYuan}'),
          ],
        ),
      ),
    );
  }

  Widget _row(String label, String value) {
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

  Widget _methodTile(PaymentMethod m, String name, IconData icon, Color color) {
    return Card(
      margin: const EdgeInsets.symmetric(horizontal: 16, vertical: 4),
      child: ListTile(
        leading: Icon(icon, color: color),
        title: Text(name),
        trailing: Radio<PaymentMethod>(
          value: m,
          groupValue: _method,
          onChanged: (PaymentMethod? v) {
            if (v != null) setState(() => _method = v);
          },
        ),
        onTap: () => setState(() => _method = m),
      ),
    );
  }

  Widget _buildBottom(Order o) {
    return SafeArea(
      child: Container(
        padding: const EdgeInsets.all(16),
        decoration: const BoxDecoration(
          color: Colors.white,
          border: Border(top: BorderSide(color: AppColors.divider)),
        ),
        child: Row(
          children: [
            Expanded(
              child: Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                mainAxisSize: MainAxisSize.min,
                children: [
                  const Text('需支付', style: TextStyle(fontSize: 12, color: AppColors.textSecondary)),
                  Text(
                    '¥${o.totalAmountYuan}',
                    style: const TextStyle(
                      fontSize: 20,
                      fontWeight: FontWeight.bold,
                      color: AppColors.primary,
                    ),
                  ),
                ],
              ),
            ),
            Expanded(
              child: ElevatedButton(
                onPressed: _paying ? null : _pay,
                child: _paying
                    ? const SizedBox(
                        width: 20,
                        height: 20,
                        child: CircularProgressIndicator(strokeWidth: 2, color: Colors.white),
                      )
                    : Text('立即支付 ¥${o.totalAmountYuan}'),
              ),
            ),
          ],
        ),
      ),
    );
  }
}
