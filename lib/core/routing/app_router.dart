import 'package:flutter/material.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import 'package:go_router/go_router.dart';

import 'package:kaltsit_campus/features/auth/presentation/pages/login_page.dart';
import 'package:kaltsit_campus/features/auth/presentation/providers/auth_provider.dart';
import 'package:kaltsit_campus/features/device/domain/entities/device.dart';
import 'package:kaltsit_campus/features/device/presentation/pages/device_detail_page.dart';
import 'package:kaltsit_campus/features/home/presentation/pages/home_page.dart';
import 'package:kaltsit_campus/features/notification/presentation/pages/notification_list_page.dart';
import 'package:kaltsit_campus/features/notification/presentation/pages/notification_settings_page.dart';
import 'package:kaltsit_campus/features/order/domain/entities/order.dart';
import 'package:kaltsit_campus/features/order/presentation/pages/order_history_page.dart';
import 'package:kaltsit_campus/features/order/presentation/pages/order_status_page.dart';
import 'package:kaltsit_campus/features/payment/presentation/pages/payment_page.dart';
import 'package:kaltsit_campus/features/scanner/presentation/pages/qr_scanner_page.dart';
import 'package:kaltsit_campus/shared/widgets/placeholder_page.dart';

import 'route_names.dart';

DeviceType _parseDeviceType(String? s) {
  switch (s?.toUpperCase()) {
    case 'DRY_MACHINE':
    case 'DRYER':
      return DeviceType.dryer;
    case 'HAIR_DRIER_MACHINE':
    case 'HAIRDRYER':
    case 'HAIR_DRYER':
      return DeviceType.hairDryer;
    default:
      return DeviceType.washer;
  }
}

/// 应用路由 Provider
final appRouterProvider = Provider<GoRouter>((ref) {
  return GoRouter(
    initialLocation: RouteNames.home,
    debugLogDiagnostics: true,
    routes: [
      GoRoute(path: RouteNames.login, builder: (c, s) => const LoginPage()),
      GoRoute(path: RouteNames.home, builder: (c, s) => const HomePage()),
      GoRoute(path: RouteNames.scanner, builder: (c, s) => const QrScannerPage()),
      GoRoute(
        path: '/laundry/:deviceId',
        builder: (c, s) => DeviceDetailPage(
          deviceId: s.pathParameters['deviceId']!,
          type: _parseDeviceType(s.uri.queryParameters['type']),
        ),
      ),
      GoRoute(
        path: '/hair-dryer/:deviceId',
        builder: (c, s) => DeviceDetailPage(
          deviceId: s.pathParameters['deviceId']!,
          type: DeviceType.hairDryer,
        ),
      ),
      GoRoute(
        path: '/payment/:orderId',
        builder: (c, s) {
          final order = s.extra as Order?;
          if (order == null) {
            return Scaffold(
              appBar: AppBar(title: const Text('错误')),
              body: const Center(child: Text('订单数据缺失')),
            );
          }
          return PaymentPage(order: order);
        },
      ),
      GoRoute(
        path: '/order/:orderId',
        builder: (c, s) {
          final order = s.extra as Order?;
          if (order == null) {
            return Scaffold(
              appBar: AppBar(title: const Text('错误')),
              body: const Center(child: Text('订单数据缺失')),
            );
          }
          return OrderStatusPage(order: order);
        },
      ),
      GoRoute(path: '/orders', builder: (c, s) => const OrderHistoryPage()),
      GoRoute(
        path: '/messages',
        builder: (c, s) => const NotificationListPage(),
      ),
      GoRoute(
        path: '/notifications',
        builder: (c, s) => const NotificationSettingsPage(),
      ),
      GoRoute(
        path: '/placeholder',
        builder: (c, s) =>
            PlaceholderPage(title: s.uri.queryParameters['title'] ?? '功能'),
      ),
    ],
    // 认证守卫
    redirect: (context, state) {
      final auth = ref.read(authProvider);
      final isAuthenticated = auth.valueOrNull != null;
      final isLoading = auth.isLoading;
      final isLoginRoute = state.matchedLocation == RouteNames.login;

      if (isLoading) return null;
      if (!isAuthenticated && !isLoginRoute) return RouteNames.login;
      if (isAuthenticated && isLoginRoute) return RouteNames.home;
      return null;
    },
    errorBuilder: (context, state) => Scaffold(
      appBar: AppBar(title: const Text('页面未找到')),
      body: Center(child: Text('路由错误: ${state.error}')),
    ),
  );
});
