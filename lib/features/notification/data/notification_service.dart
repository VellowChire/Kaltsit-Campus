import 'package:flutter_local_notifications/flutter_local_notifications.dart';

/// 通知服务 - 本地通知 (flutter_local_notifications)
///
/// 真实推送(服务端在设备完成时推送)需对接极光/个推SDK, 留后续.
/// 当前用本地通知模拟"完成通知"(OrderStatusPage 倒计时到0触发).
class NotificationService {
  NotificationService._();
  static final NotificationService instance = NotificationService._();

  final FlutterLocalNotificationsPlugin _plugin =
      FlutterLocalNotificationsPlugin();
  bool _initialized = false;

  /// 订单完成渠道
  static const AndroidNotificationChannel channelOrderComplete =
      AndroidNotificationChannel(
    'order_complete',
    '订单完成通知',
    description: '洗衣/烘干/吹风完成时通知',
    importance: Importance.high,
  );

  /// 支付状态渠道
  static const AndroidNotificationChannel channelPayment =
      AndroidNotificationChannel(
    'payment_update',
    '支付状态通知',
    description: '支付成功或退款通知',
    importance: Importance.defaultImportance,
  );

  /// 初始化 (App 启动时调用)
  Future<void> initialize() async {
    if (_initialized) return;
    try {
      const androidInit = AndroidInitializationSettings('@mipmap/ic_launcher');
      const initSettings = InitializationSettings(android: androidInit);
      await _plugin.initialize(initSettings);
      final android = _plugin
          .resolvePlatformSpecificImplementation<
              AndroidFlutterLocalNotificationsPlugin>();
      await android?.createNotificationChannel(channelOrderComplete);
      await android?.createNotificationChannel(channelPayment);
      _initialized = true;
    } catch (_) {
      // 平台插件不可用 (测试环境/桌面) 时忽略
    }
  }

  /// 请求通知权限 (Android 13+)
  Future<void> requestPermission() async {
    try {
      final android = _plugin
          .resolvePlatformSpecificImplementation<
              AndroidFlutterLocalNotificationsPlugin>();
      await android?.requestNotificationsPermission();
    } catch (_) {
      // 平台不可用时忽略
    }
  }

  /// 订单完成通知
  Future<void> showOrderComplete({
    required String orderId,
    String deviceName = '设备',
  }) async {
    await _plugin.show(
      orderId.hashCode,
      '服务已完成',
      '$deviceName 已完成, 请及时取走',
      NotificationDetails(
        android: AndroidNotificationDetails(
          channelOrderComplete.id,
          channelOrderComplete.name,
          channelDescription: channelOrderComplete.description,
          importance: Importance.high,
          priority: Priority.high,
          icon: '@mipmap/ic_launcher',
        ),
      ),
    );
  }

  /// 支付成功通知
  Future<void> showPaymentSuccess(String orderId) async {
    await _plugin.show(
      orderId.hashCode + 1,
      '支付成功',
      '订单已支付, 即将开始服务',
      NotificationDetails(
        android: AndroidNotificationDetails(
          channelPayment.id,
          channelPayment.name,
          channelDescription: channelPayment.description,
          importance: Importance.defaultImportance,
          icon: '@mipmap/ic_launcher',
        ),
      ),
    );
  }
}
