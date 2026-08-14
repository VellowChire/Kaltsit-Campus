import 'dart:convert';

import 'package:kaltsit_campus/core/constants/api_endpoints.dart';
import 'package:kaltsit_campus/core/errors/exceptions.dart';
import 'package:kaltsit_campus/core/network/api_client.dart';

import '../../domain/entities/payment.dart';

/// 支付远程数据源 (阿里 Cashier ultron 协议)
///
/// 真实流程 (CDP 抓包确认):
/// 1. postcashierconsult(bizOrderId) - 收银台 dinamicx 容器树
///    响应 data.data.paymentMethod_{PAYOPTIONID} 是选中支付方式的容器 (含 ref/id/fields)
/// 2. submitpay - 从容器树取所有 paymentMethod 容器, 包成 submit 提交 - 返回 actionParams (支付宝 order string)
class PaymentRemoteDataSource {
  PaymentRemoteDataSource(this._client);

  final ApiClient _client;

  /// 支付方式 -> 原App payOptionId
  String _payOptionId(PaymentMethod m) {
    switch (m) {
      case PaymentMethod.alipay:
        return 'ALIPAY_BATCH_ESCROW_APP';
      case PaymentMethod.wechatPay:
        return 'WECHAT_APPLET_SCHEME';
    }
  }

  /// 收银台咨询: 拿到 dinamicx 容器树 (含 paymentMethod 容器)
  Future<Map<String, dynamic>> _cashierConsult(String bizOrderId) async {
    final data = jsonEncode({
      'payEntrance': 'TMXY_APP',
      'deviceExtParams': jsonEncode({
        'alipaySDKInfo': jsonEncode({
          'pa': '(com.tmall.campus.and;5.5.2)',
          'utdid': 'YOUR_UTDID',
        }),
        'sptCashier': '3.1.5',
      }),
      'cashierMode': 'POST_STANDARD_MULTI_PAY_SYSTEM',
      'bizOrderIds': '["$bizOrderId"]',
      'returnUrl': 'https://www.taobao.com',
    });
    final res = await _client.invoke<Map<String, dynamic>>(
      api: ApiEndpoints.cashierConsult,
      data: jsonDecode(data) as Map<String, dynamic>,
      fromJson: (d) => d is Map ? Map<String, dynamic>.from(d) : <String, dynamic>{},
    );
    if (!res.success || res.data == null) {
      throw ServerException(code: res.code, message: res.message);
    }
    return res.data!;
  }

  /// 从 cashierconsult 响应构造 submitpay 的 {submit, params}
  ///
  /// 真实结构 (探针确认): consultResp = mtop.data = {
  ///   container, data:{paymentMethod_* 容器, postCashier_*, ...},
  ///   endpoint, hierarchy, linkage, reload
  /// }
  /// paymentMethod_* 容器在 consultResp['data']; endpoint/hierarchy/linkage 在 consultResp 顶层.
  /// 所有 paymentMethod 容器都设 submit=true (真实抓包: 全部支付方式都 submit=true).
  Map<String, String> _buildSubmit(Map<String, dynamic> consultResp, PaymentMethod method) {
    final dd = Map<String, dynamic>.from(
        (consultResp['data'] as Map?) ?? <String, dynamic>{});
    final payOptionId = _payOptionId(method);
    // 取所有 paymentMethod_* 容器 (不含 paymentMethodContainer_*), 都设 submit=true
    final dataMap = <String, dynamic>{};
    dd.forEach((k, v) {
      if (k.startsWith('paymentMethod_') && v is Map) {
        final cont = Map<String, dynamic>.from(v);
        cont['submit'] = 'true';
        dataMap[k] = cont;
      }
    });
    if (!dataMap.containsKey('paymentMethod_$payOptionId')) {
      throw ServerException(
        code: 'NO_PAY_METHOD',
        message: '收银台未返回支付方式 $payOptionId',
      );
    }
    final obj = <String, dynamic>{
      'endpoint':
          consultResp['endpoint'] ?? <String, dynamic>{'protocolVersion': '3.0', 'ultronage': 'true'},
      'data': dataMap,
      'hierarchy': consultResp['hierarchy'] ?? <String, dynamic>{},
      'linkage': consultResp['linkage'] ?? <String, dynamic>{},
    };
    final s = jsonEncode(obj);
    // submit 与 params 完全相同 (CDP 抓包确认)
    return {'submit': s, 'params': s};
  }

  /// 提交支付 -> 返回 actionParams (支付宝 order string)
  Future<String> _submitPay(String bizOrderId, Map<String, String> submit) async {
    final res = await _client.invoke<Map<String, dynamic>>(
      api: ApiEndpoints.submitPay,
      data: submit,
      fromJson: (d) => d is Map ? Map<String, dynamic>.from(d) : <String, dynamic>{},
    );
    if (!res.success || res.data == null) {
      throw ServerException(code: res.code, message: res.message);
    }
    return _extractActionParams(res.data!);
  }

  /// submitpay 响应结构复杂, 递归找 actionParams / trade_no / paySign
  String _extractActionParams(Map<String, dynamic> node) {
    String? found;
    void walk(dynamic n) {
      if (found != null) return;
      if (n is Map) {
        for (final e in n.entries) {
          if ((e.key == 'actionParams' || e.key == 'tradeNo' || e.key == 'paySign') &&
              e.value is String &&
              (e.value as String).isNotEmpty) {
            found = e.value as String;
            return;
          }
          walk(e.value);
        }
      } else if (n is List) {
        for (final e in n) {
          walk(e);
        }
      }
    }
    walk(node);
    if (found == null) {
      throw ServerException(
        code: 'NO_ACTION_PARAMS',
        message: 'submitpay 未返回 actionParams: ${jsonEncode(node).substring(0, 200)}',
      );
    }
    return found!;
  }

  /// 创建支付 (cashierconsult -> submitpay -> actionParams)
  Future<Payment> createPayment({
    required String orderId,
    required int amountFen,
    required PaymentMethod method,
  }) async {
    // 1. 收银台咨询
    final consultResp = await _cashierConsult(orderId);
    // 2. 构造 submit/params 并提交
    final submit = _buildSubmit(consultResp, method);
    final actionParams = await _submitPay(orderId, submit);
    return Payment(
      orderId: orderId,
      amountFen: amountFen,
      method: method,
      status: PaymentStatus.pending,
      actionParams: actionParams,
    );
  }

  Future<Payment> verifyPayment(String orderId) async {
    // 支付宝/微信 SDK 回调后, 查询订单支付状态
    // 暂用 order.list 查 (真实 verifyPayment 接口待抓)
    throw ServerException(code: 'TODO', message: 'verifyPayment 待实现');
  }
}
