import 'package:flutter_riverpod/flutter_riverpod.dart';

import 'package:kaltsit_campus/core/constants/app_constants.dart';
import 'package:kaltsit_campus/core/providers.dart';
import '../../domain/entities/user_info.dart';

/// 认证状态管理
class AuthNotifier extends AsyncNotifier<UserInfo?> {
  @override
  Future<UserInfo?> build() async {
    // 真实模式: 鉴权由签名代理复用原版 App 的会话(sid/uid 实时从 Frida 读)完成,
    // 本 App 无需也无真实登录入口(原 App 走淘宝 SSO), 直接进入已登录态.
    // Mock 模式: 走 SecureStorage 保存的 token.
    if (!AppConstants.useMock) {
      return const UserInfo(campusNickName: 'Kaltsit', doHaveLogin: true);
    }
    return ref.read(authRepositoryProvider).getCurrentUser();
  }

  /// 验证码登录
  Future<void> login(String phone, String code) async {
    state = const AsyncLoading();
    state = await AsyncValue.guard(() async {
      final res = await ref.read(authRepositoryProvider).login(phone, code);
      return res.user;
    });
  }

  /// 登出
  Future<void> logout() async {
    // 真实模式: 鉴权寄生在原版 App 会话上 (原 App 走淘宝 SSO, 本 App 无真实登录入口),
    // 登出无意义且会卡死在登录页 (短信接口是 Mock 专用的假 API, 真实网关不存在),
    // 故保持已登录态, 由 UI 层提示.
    if (!AppConstants.useMock) return;
    await ref.read(authRepositoryProvider).logout();
    state = const AsyncData(null);
  }
}

final authProvider =
    AsyncNotifierProvider<AuthNotifier, UserInfo?>(AuthNotifier.new);
