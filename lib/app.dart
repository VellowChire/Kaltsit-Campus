import 'package:flutter/material.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import 'package:go_router/go_router.dart';

import 'core/constants/app_constants.dart';
import 'core/providers.dart';
import 'core/routing/app_router.dart';
import 'core/theme/app_theme.dart';
import 'features/auth/data/mock/auth_mock.dart';
import 'features/auth/presentation/providers/auth_provider.dart';
import 'features/device/data/mock/device_mock.dart';
import 'features/notification/data/notification_service.dart';
import 'features/order/data/mock/order_mock.dart';
import 'features/payment/data/mock/payment_mock.dart';

/// App 根 Widget
class KaltsitCampusApp extends ConsumerStatefulWidget {
  const KaltsitCampusApp({super.key});

  @override
  ConsumerState<KaltsitCampusApp> createState() => _KaltsitCampusAppState();
}

class _KaltsitCampusAppState extends ConsumerState<KaltsitCampusApp> {
  late final GoRouter _router;

  @override
  void initState() {
    super.initState();
    // 注册各 feature Mock 数据
    registerAuthMocks(ref.read(mockInterceptorProvider));
    registerDeviceMocks(ref.read(mockInterceptorProvider));
    registerOrderMocks(ref.read(mockInterceptorProvider));
    registerPaymentMocks(ref.read(mockInterceptorProvider));
    // 初始化本地通知
    NotificationService.instance.initialize();
    NotificationService.instance.requestPermission();
    _router = ref.read(appRouterProvider);
    // auth 状态变化时刷新路由 (触发 redirect 守卫)
    ref.listenManual(authProvider, (_, _) {
      _router.refresh();
    });
  }

  @override
  Widget build(BuildContext context) {
    return MaterialApp.router(
      title: AppConstants.appName,
      debugShowCheckedModeBanner: false,
      theme: AppTheme.light,
      routerConfig: _router,
    );
  }
}
