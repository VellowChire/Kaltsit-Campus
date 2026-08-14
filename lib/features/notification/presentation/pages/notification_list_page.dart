import 'package:flutter/material.dart';
import 'package:go_router/go_router.dart';

import 'package:kaltsit_campus/core/theme/app_colors.dart';

/// 通知消息列表页 (顶栏右上角入口)
/// 真实推送消息历史需服务端, 当前为占位 mock 消息
class NotificationListPage extends StatelessWidget {
  const NotificationListPage({super.key});

  @override
  Widget build(BuildContext context) {
    const messages = <_Message>[
      _Message(
        title: '订单完成',
        body: '您的洗衣机服务已完成, 请及时取走衣物',
        time: '刚刚',
        icon: Icons.local_laundry_service,
        color: AppColors.success,
      ),
      _Message(
        title: '支付成功',
        body: '订单已支付, 即将开始服务',
        time: '1小时前',
        icon: Icons.payment,
        color: AppColors.primary,
      ),
      _Message(
        title: '余额提醒',
        body: '您的账户余额不足, 请及时充值',
        time: '昨天',
        icon: Icons.account_balance_wallet,
        color: AppColors.warning,
      ),
    ];

    return Scaffold(
      appBar: AppBar(
        title: const Text('通知消息'),
        actions: [
          IconButton(
            icon: const Icon(Icons.settings),
            tooltip: '通知设置',
            onPressed: () => context.push('/notifications'),
          ),
        ],
      ),
      body: messages.isEmpty
          ? const Center(child: Text('暂无通知'))
          : ListView.separated(
              itemCount: messages.length,
              separatorBuilder: (_, _) => const Divider(height: 1),
              itemBuilder: (c, i) => _MessageTile(msg: messages[i]),
            ),
    );
  }
}

class _Message {
  final String title;
  final String body;
  final String time;
  final IconData icon;
  final Color color;
  const _Message({
    required this.title,
    required this.body,
    required this.time,
    required this.icon,
    required this.color,
  });
}

class _MessageTile extends StatelessWidget {
  const _MessageTile({required this.msg});
  final _Message msg;

  @override
  Widget build(BuildContext context) {
    return ListTile(
      leading: CircleAvatar(
        backgroundColor: msg.color.withValues(alpha: 0.1),
        child: Icon(msg.icon, color: msg.color, size: 20),
      ),
      title: Text(msg.title, style: const TextStyle(fontWeight: FontWeight.w600)),
      subtitle: Text(msg.body, maxLines: 2, overflow: TextOverflow.ellipsis),
      trailing: Text(msg.time, style: const TextStyle(color: AppColors.textHint, fontSize: 12)),
    );
  }
}
