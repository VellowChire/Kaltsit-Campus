import 'package:kaltsit_campus/core/constants/api_endpoints.dart';
import 'package:kaltsit_campus/core/network/mock_interceptor.dart';
import 'dart:convert';

/// 注册订单相关 Mock 数据 (对齐真实接口入参/出参结构)
void registerOrderMocks(MockInterceptor mock) {
  // 渲染算价 (RENDER_ORDER) -> data.response.actualPayAmount
  mock.register(ApiEndpoints.orderRenderExecute, (data) {
    int price = 184;
    String workModeName = '标准洗';
    try {
      final rj = jsonDecode(data['requestJson'] as String? ?? '{}') as Map;
      final items = rj['serviceItemDTOList'] as List?;
      if (items != null && items.isNotEmpty) {
        final item = items[0] as Map;
        workModeName = item['serviceItemName']?.toString() ?? workModeName;
        price = (item['unitPrice'] as num?)?.toInt() ?? price;
      }
    } catch (_) {}
    return <String, dynamic>{
      'response': <String, dynamic>{
        'actualPayAmount': '$price',
        'relationshipId': '10197',
        'totalAmount': '$price',
      },
    };
  });

  // 下单序列号 (OUT_UUID_SEQUENCE_GET) -> data.data.response
  mock.register(ApiEndpoints.orderUuidGet, (data) {
    final isvOrderId = DateTime.now().millisecondsSinceEpoch ~/ 1000;
    return <String, dynamic>{
      'data': <String, dynamic>{'response': '$isvOrderId'},
    };
  });

  // 创建订单 (CREATE_ORDER) -> data.orderParamDto.bizOrderId
  mock.register(ApiEndpoints.createOrder, (data) {
    String deviceId = '730004902';
    int price = 184;
    String workModeName = '标准洗';
    try {
      final rj = jsonDecode(data['requestJson'] as String? ?? '{}') as Map;
      deviceId = rj['resNo']?.toString() ?? deviceId;
      price = (rj['totalAmount'] as num?)?.toInt() ?? price;
      final items = rj['serviceItemDTOList'] as List?;
      if (items != null && items.isNotEmpty) {
        workModeName = (items[0] as Map)['serviceItemName']?.toString() ?? workModeName;
      }
    } catch (_) {}
    final orderId = 'mock_${DateTime.now().millisecondsSinceEpoch}';
    return <String, dynamic>{
      'orderParamDto': <String, dynamic>{
        'bizOrderId': orderId,
        'bizOrderIdStr': orderId,
        'actualPaymentAmountYuan': (price / 100).toStringAsFixed(2),
        'deviceName': '丹景园2栋1楼24号',
        'deviceId': deviceId,
        'isvOrderCreateTime': _now(),
        'fulfilStatus': 'WAIT_FULFIL',
      },
    };
  });

  // 查询订单状态
  mock.register(ApiEndpoints.orderStatus, (data) {
    final orderId = data['orderId'] as String? ?? 'mock_0';
    return <String, dynamic>{
      'orderId': orderId,
      'deviceId': '867391085166069',
      'serviceType': 'wash',
      'status': 'running',
      'durationMinutes': 35,
      'totalAmountFen': 184,
      'workModeName': '标准洗',
      'deviceName': '丹景园2栋1楼24号',
      'remainingSeconds': 1680,
    };
  });

  // 历史订单列表
  mock.register(ApiEndpoints.userOrderList, (data) {
    return <String, dynamic>{
      'orders': <Map<String, dynamic>>[
        {
          'orderId': 'mock_running',
          'deviceId': '867391085166069',
          'serviceType': 'wash',
          'status': 'running',
          'durationMinutes': 35,
          'totalAmountFen': 184,
          'workModeName': '标准洗',
          'deviceName': '丹景园2栋1楼24号',
          'createdAt': _now(),
          'remainingSeconds': 1680,
        },
        {
          'orderId': 'mock_pending',
          'deviceId': '867391085166069',
          'serviceType': 'wash',
          'status': 'pending',
          'durationMinutes': 35,
          'totalAmountFen': 184,
          'workModeName': '标准洗',
          'deviceName': '丹景园2栋1楼24号',
          'createdAt': _now(),
        },
        {
          'orderId': 'mock_done',
          'deviceId': '867391085166069',
          'serviceType': 'wash',
          'status': 'completed',
          'durationMinutes': 35,
          'totalAmountFen': 184,
          'workModeName': '标准洗',
          'deviceName': '丹景园2栋1楼24号',
          'createdAt': '2026-07-19 14:30',
        },
        {
          'orderId': 'mock_cancelled',
          'deviceId': '867391085166069',
          'serviceType': 'wash',
          'status': 'cancelled',
          'durationMinutes': 60,
          'totalAmountFen': 276,
          'workModeName': '大件洗(60min)',
          'deviceName': '丹景园2栋1楼24号',
          'createdAt': '2026-07-17 09:00',
        },
      ],
    };
  });

  // 取消订单
  mock.register(ApiEndpoints.cancelOrder, (data) {
    return <String, dynamic>{'success': true};
  });
}

String _now() {
  final d = DateTime.now();
  return '${d.year}-${d.month.toString().padLeft(2, '0')}-${d.day.toString().padLeft(2, '0')} '
      '${d.hour.toString().padLeft(2, '0')}:${d.minute.toString().padLeft(2, '0')}';
}
