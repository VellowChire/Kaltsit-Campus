import 'package:flutter/material.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import 'package:go_router/go_router.dart';

import 'package:kaltsit_campus/core/constants/app_constants.dart';
import 'package:kaltsit_campus/core/theme/app_colors.dart';
import 'package:kaltsit_campus/features/auth/presentation/providers/auth_provider.dart';

/// 我的页
class ProfilePage extends ConsumerWidget {
  const ProfilePage({super.key});

  @override
  Widget build(BuildContext context, WidgetRef ref) {
    final auth = ref.watch(authProvider);
    final user = auth.valueOrNull;

    return Scaffold(
      appBar: AppBar(title: const Text('我的')),
      body: ListView(
        children: [
          // 用户信息头
          Container(
            padding: const EdgeInsets.all(24),
            color: AppColors.primary,
            child: Row(
              children: [
                const CircleAvatar(
                  radius: 28,
                  backgroundColor: Colors.white,
                  child: Icon(Icons.person, size: 32, color: AppColors.primary),
                ),
                const SizedBox(width: 16),
                Expanded(
                  child: Column(
                    crossAxisAlignment: CrossAxisAlignment.start,
                    children: [
                      Text(
                        user?.campusNickName ?? user?.midNickName ?? '校园用户',
                        style: const TextStyle(
                          fontSize: 18,
                          fontWeight: FontWeight.bold,
                          color: Colors.white,
                        ),
                      ),
                      const SizedBox(height: 4),
                      Text(
                        user?.phone ?? '',
                        style: TextStyle(
                          color: Colors.white.withValues(alpha: 0.9),
                          fontSize: 14,
                        ),
                      ),
                    ],
                  ),
                ),
              ],
            ),
          ),
          const SizedBox(height: 8),
          _menuItem(context, Icons.qr_code, '会员码', onTap: () => _push(context, '会员码')),
          const Divider(height: 1),
          _menuItem(context, Icons.verified_user, '学生认证', onTap: () => _push(context, '学生认证')),
          const Divider(height: 1),
          _menuItem(context, Icons.school, '我的校区', onTap: () => _push(context, '我的校区')),
          const Divider(height: 1),
          _menuItem(context, Icons.lock_outline, '账户与安全', onTap: () => _push(context, '账户与安全')),
          const Divider(height: 1),
          _menuItem(context, Icons.system_update, '检查更新', onTap: () => _checkUpdate(context)),
          const Divider(height: 1),
          _menuItem(context, Icons.logout, '退出登录', color: AppColors.error, onTap: () => _logout(context, ref)),
          const SizedBox(height: 32),
          const Center(
            child: Text(
              '${AppConstants.appName} v1.0.0',
              style: TextStyle(color: AppColors.textHint, fontSize: 12),
            ),
          ),
          const SizedBox(height: 16),
        ],
      ),
    );
  }

  Widget _menuItem(
    BuildContext context,
    IconData icon,
    String title, {
    Color? color,
    VoidCallback? onTap,
  }) {
    return ListTile(
      leading: Icon(icon, color: color ?? AppColors.textSecondary),
      title: Text(title, style: TextStyle(color: color)),
      trailing: const Icon(Icons.chevron_right, color: AppColors.textHint),
      onTap: onTap,
    );
  }

  void _push(BuildContext context, String title) {
    context.push('/placeholder?title=$title');
  }

  void _checkUpdate(BuildContext context) {
    ScaffoldMessenger.of(context).showSnackBar(
      const SnackBar(content: Text('当前已是最新版本'), duration: Duration(seconds: 1)),
    );
  }

  Future<void> _logout(BuildContext context, WidgetRef ref) async {
    if (!AppConstants.useMock) {
      // 真实模式复用原版 App 登录态, 无独立登录入口, 不允许登出 (否则会卡在假登录页)
      ScaffoldMessenger.of(context).showSnackBar(
        const SnackBar(
          content: Text('真实模式复用原版 App 登录态, 暂不支持登出'),
          duration: Duration(seconds: 2),
        ),
      );
      return;
    }
    await ref.read(authProvider.notifier).logout();
  }
}
