// ignore_for_file: deprecated_member_use
import 'package:flutter/material.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';

import 'package:kaltsit_campus/core/providers.dart';
import 'package:kaltsit_campus/core/theme/app_colors.dart';
import 'package:kaltsit_campus/features/notification/data/notification_service.dart';

/// 通知设置页
class NotificationSettingsPage extends ConsumerStatefulWidget {
  const NotificationSettingsPage({super.key});

  @override
  ConsumerState<NotificationSettingsPage> createState() =>
      _NotificationSettingsPageState();
}

class _NotificationSettingsPageState
    extends ConsumerState<NotificationSettingsPage> {
  bool _enabled = true;
  bool _loading = true;

  @override
  void initState() {
    super.initState();
    _init();
  }

  Future<void> _init() async {
    try {
      final ls = await ref.read(localStorageProvider.future);
      if (!mounted) return;
      setState(() {
        _enabled = ls.isNotificationEnabled();
        _loading = false;
      });
    } catch (_) {
      if (!mounted) return;
      setState(() => _loading = false);
    }
  }

  Future<void> _toggle(bool v) async {
    setState(() => _enabled = v);
    try {
      final ls = await ref.read(localStorageProvider.future);
      await ls.setNotificationEnabled(v);
    } catch (_) {}
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('通知设置')),
      body: _loading
          ? const Center(child: CircularProgressIndicator())
          : ListView(
              children: [
                SwitchListTile(
                  title: const Text('接收完成通知'),
                  subtitle: const Text('洗衣/烘干/吹风完成时通知'),
                  value: _enabled,
                  onChanged: _toggle,
                ),
                const Divider(),
                ListTile(
                  leading: const Icon(Icons.notifications_active,
                      color: AppColors.primary),
                  title: const Text('测试通知'),
                  subtitle: const Text('发送一条测试通知'),
                  onTap: () => NotificationService.instance.showOrderComplete(
                    orderId: 'test',
                    deviceName: '测试设备',
                  ),
                ),
                const Padding(
                  padding: EdgeInsets.all(16),
                  child: Text(
                    '说明: 当前为本地通知模拟. 真实推送(设备完成时服务端推送)需对接极光/个推SDK.',
                    style: TextStyle(fontSize: 12, color: AppColors.textHint),
                  ),
                ),
              ],
            ),
    );
  }
}
