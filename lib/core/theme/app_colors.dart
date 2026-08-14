import 'package:flutter/material.dart';

/// 应用主题色
class AppColors {
  AppColors._();

  /// 品牌主色 - 天猫红
  static const Color primary = Color(0xFFFF2D4C);
  static const Color primaryDark = Color(0xFFE0243F);
  static const Color primaryLight = Color(0xFFFFE8EC);

  /// 强调色 - 活力橙(洗烘/吹风)
  static const Color accent = Color(0xFFFF6B35);

  /// 背景
  static const Color background = Color(0xFFF5F6F8);
  static const Color surface = Colors.white;
  static const Color cardBackground = Colors.white;

  /// 文本
  static const Color textPrimary = Color(0xFF1A1A1A);
  static const Color textSecondary = Color(0xFF666666);
  static const Color textHint = Color(0xFF999999);

  /// 功能色
  static const Color success = Color(0xFF4CAF50);
  static const Color warning = Color(0xFFFFA726);
  static const Color error = Color(0xFFF44336);
  static const Color info = Color(0xFF2196F3);

  /// 设备状态色
  static const Color deviceIdle = Color(0xFF4CAF50); // 空闲(绿)
  static const Color deviceRunning = Color(0xFFFF6B35); // 运行中(橙)
  static const Color deviceFault = Color(0xFFF44336); // 故障(红)
  static const Color deviceOffline = Color(0xFF9E9E9E); // 离线(灰)

  /// 分隔线
  static const Color divider = Color(0xFFEEEEEE);
}
