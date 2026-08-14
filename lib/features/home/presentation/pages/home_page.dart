import 'package:flutter/material.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import 'package:go_router/go_router.dart';

import 'package:kaltsit_campus/core/constants/app_constants.dart';
import 'package:kaltsit_campus/core/routing/route_names.dart';
import 'package:kaltsit_campus/core/theme/app_colors.dart';
import 'package:kaltsit_campus/core/utils/qr_parser.dart';
import 'package:kaltsit_campus/features/order/domain/entities/order.dart';
import 'package:kaltsit_campus/features/order/presentation/pages/order_history_page.dart';
import 'package:kaltsit_campus/features/order/presentation/providers/order_providers.dart';
import 'package:kaltsit_campus/features/profile/presentation/pages/profile_page.dart';

/// 首页 - 底部导航 shell (首页/订单/我的)
class HomePage extends ConsumerStatefulWidget {
  const HomePage({super.key});

  @override
  ConsumerState<HomePage> createState() => _HomePageState();
}

class _HomePageState extends ConsumerState<HomePage> {
  int _index = 0;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: IndexedStack(
        index: _index,
        children: const [
          _HomeTab(),
          OrderHistoryPage(),
          ProfilePage(),
        ],
      ),
      bottomNavigationBar: BottomNavigationBar(
        currentIndex: _index,
        onTap: (i) => setState(() => _index = i),
        items: const [
          BottomNavigationBarItem(icon: Icon(Icons.home), label: '首页'),
          BottomNavigationBarItem(icon: Icon(Icons.receipt_long), label: '订单'),
          BottomNavigationBarItem(icon: Icon(Icons.person), label: '我的'),
        ],
      ),
    );
  }
}

/// 首页 Tab - 3x5 布局: 扫码2x2 + 洗烘/吹风 + 进行中订单 + 留白
class _HomeTab extends ConsumerWidget {
  const _HomeTab();

  @override
  Widget build(BuildContext context, WidgetRef ref) {
    return Scaffold(
      appBar: AppBar(
        title: const Text(AppConstants.appName),
        actions: [
          IconButton(
            icon: const Icon(Icons.notifications_none),
            tooltip: '通知消息',
            onPressed: () => context.push(RouteNames.messages),
          ),
        ],
      ),
      body: Padding(
        padding: const EdgeInsets.all(16),
        child: Column(
          children: [
            // 行1-2: 扫码2x2 (左) + 洗烘/吹风正方形 (右)
            Expanded(
              flex: 3,
              child: Row(
                children: [
                  Expanded(flex: 1, child: _ScannerBigCard(onTap: () => _scan(context))),
                  const SizedBox(width: 8),
                  Expanded(
                    flex: 1,
                    child: Column(
                      children: [
                        Expanded(
                          child: Center(
                            child: AspectRatio(
                              aspectRatio: 1,
                              child: _FeatureCard(
                                title: '洗烘',
                                icon: Icons.local_laundry_service,
                                color: AppColors.accent,
                                onTap: () => _scan(context),
                              ),
                            ),
                          ),
                        ),
                        const SizedBox(height: 8),
                        Expanded(
                          child: Center(
                            child: AspectRatio(
                              aspectRatio: 1,
                              child: _FeatureCard(
                                title: '吹风',
                                icon: Icons.air,
                                color: Colors.blue,
                                onTap: () => _scan(context),
                              ),
                            ),
                          ),
                        ),
                      ],
                    ),
                  ),
                ],
              ),
            ),
            const SizedBox(height: 8),
            // 行3-4: 进行中订单
            const Expanded(
              flex: 2,
              child: _InProgressOrdersSection(),
            ),
            const SizedBox(height: 8),
            // 行5: 留白
            const Expanded(flex: 1, child: SizedBox()),
          ],
        ),
      ),
    );
  }

  Future<void> _scan(BuildContext context) async {
    final result = await context.push<ScannedDevice>(RouteNames.scanner);
    if (result == null || !context.mounted) return;
    final deviceId = result.deviceId;
    final t = (result.type ?? '').toLowerCase();
    if (t.contains('hair')) {
      await context.push('/hair-dryer/$deviceId');
    } else {
      await context.push('/laundry/$deviceId?type=${result.type ?? 'WASHING_MACHINE'}');
    }
  }
}

/// 进行中订单区
class _InProgressOrdersSection extends ConsumerWidget {
  const _InProgressOrdersSection();

  @override
  Widget build(BuildContext context, WidgetRef ref) {
    final async = ref.watch(inProgressOrdersProvider);
    return async.when(
      loading: () => const Center(child: CircularProgressIndicator(strokeWidth: 2)),
      error: (e, _) => const Center(
        child: Text('加载失败', style: TextStyle(color: Colors.grey, fontSize: 13)),
      ),
      data: (orders) {
        if (orders.isEmpty) {
          return const Center(
            child: Text('暂无进行中订单', style: TextStyle(color: Colors.grey, fontSize: 13)),
          );
        }
        return ListView.separated(
          itemCount: orders.length,
          separatorBuilder: (_, _) => const SizedBox(height: 8),
          itemBuilder: (c, i) => _OrderMiniCard(order: orders[i]),
        );
      },
    );
  }
}

/// 进行中订单小卡片
class _OrderMiniCard extends StatelessWidget {
  const _OrderMiniCard({required this.order});

  final Order order;

  @override
  Widget build(BuildContext context) {
    return Card(
      child: ListTile(
        dense: true,
        contentPadding: const EdgeInsets.symmetric(horizontal: 12, vertical: 4),
        leading: const Icon(Icons.local_laundry_service,
            color: AppColors.deviceRunning, size: 22),
        title: Text(
          '${order.deviceName ?? '设备'} · ${order.workModeName ?? ''}',
          style: const TextStyle(fontSize: 13, fontWeight: FontWeight.w600),
        ),
        trailing: Container(
          padding: const EdgeInsets.symmetric(horizontal: 6, vertical: 2),
          decoration: BoxDecoration(
            color: AppColors.deviceRunning.withValues(alpha: 0.1),
            borderRadius: BorderRadius.circular(6),
          ),
          child: const Text('运行中',
              style: TextStyle(color: AppColors.deviceRunning, fontSize: 10)),
        ),
        onTap: () => context.push('/order/${order.orderId}', extra: order),
      ),
    );
  }
}

/// 扫码大入口卡片 (2x2)
class _ScannerBigCard extends StatelessWidget {
  const _ScannerBigCard({required this.onTap});

  final VoidCallback onTap;

  @override
  Widget build(BuildContext context) {
    return Card(
      color: AppColors.primary,
      elevation: 0,
      shape: RoundedRectangleBorder(borderRadius: BorderRadius.circular(16)),
      child: InkWell(
        borderRadius: BorderRadius.circular(16),
        onTap: onTap,
        child: Padding(
          padding: const EdgeInsets.all(24),
          child: Column(
            mainAxisAlignment: MainAxisAlignment.center,
            children: [
              const Icon(Icons.qr_code_scanner, size: 56, color: Colors.white),
              const SizedBox(height: 12),
              const Text(
                '扫码使用设备',
                style: TextStyle(
                  color: Colors.white,
                  fontSize: 18,
                  fontWeight: FontWeight.bold,
                ),
              ),
              const SizedBox(height: 4),
              Text(
                '扫描洗衣机/烘干机/吹风机二维码',
                style: TextStyle(
                  color: Colors.white.withValues(alpha: 0.85),
                  fontSize: 13,
                ),
              ),
            ],
          ),
        ),
      ),
    );
  }
}

/// 功能小卡片
class _FeatureCard extends StatelessWidget {
  const _FeatureCard({
    required this.title,
    required this.icon,
    required this.color,
    required this.onTap,
  });

  final String title;
  final IconData icon;
  final Color color;
  final VoidCallback onTap;

  @override
  Widget build(BuildContext context) {
    return Card(
      elevation: 0,
      shape: RoundedRectangleBorder(borderRadius: BorderRadius.circular(16)),
      child: InkWell(
        borderRadius: BorderRadius.circular(16),
        onTap: onTap,
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            Icon(icon, size: 48, color: color),
            const SizedBox(height: 8),
            Text(title, style: const TextStyle(fontSize: 16, fontWeight: FontWeight.w600)),
          ],
        ),
      ),
    );
  }
}
