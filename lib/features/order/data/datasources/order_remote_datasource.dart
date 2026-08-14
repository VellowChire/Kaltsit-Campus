import 'dart:convert';

import 'package:kaltsit_campus/core/constants/api_endpoints.dart';
import 'package:kaltsit_campus/core/errors/exceptions.dart';
import 'package:kaltsit_campus/core/network/api_client.dart';
import 'package:kaltsit_campus/features/device/domain/entities/add_on.dart';

import '../../domain/entities/order.dart';
import '../../domain/repositories/order_repository.dart';

/// 订单远程数据源 (对齐真实接口)
class OrderRemoteDataSource implements OrderRepository {
  OrderRemoteDataSource(this._client);

  final ApiClient _client;

  /// ServiceType -> 原App字符串 (washDeviceType / serviceItemType 通用)
  String _typeValue(ServiceType t) {
    switch (t) {
      case ServiceType.wash:
        return 'WASHING_MACHINE';
      case ServiceType.dry:
        return 'DRY_MACHINE';
      case ServiceType.hairDry:
        return 'HAIR_DRIER_MACHINE';
    }
  }

  /// 统一调用 MTOP share 接口 (data = {requestType, requestJson})
  Future<Map<String, dynamic>> _invoke({
    required String api,
    required String requestType,
    required Map<String, dynamic> requestJson,
  }) async {
    final res = await _client.invoke<Map<String, dynamic>>(
      api: api,
      data: {
        'requestType': requestType,
        'requestJson': jsonEncode(requestJson),
      },
      fromJson: (d) => d is Map ? Map<String, dynamic>.from(d) : <String, dynamic>{},
    );
    if (!res.success || res.data == null) {
      throw ServerException(code: res.code, message: res.message);
    }
    return res.data!;
  }

  /// 构造 serviceItemDTOList: MAIN 项 + 每个 addOn 的 INCREMENT 项 (调整12 抓包确认结构)
  List<Map<String, dynamic>> _buildServiceItems(
    String workModeId,
    String workModeName,
    String deviceType,
    int mainPriceFen,
    List<AddOnSelection> addOns,
  ) {
    final items = <Map<String, dynamic>>[
      {
        'itemType': 'MAIN',
        'serviceItemId': workModeId,
        'serviceItemName': workModeName,
        'buyAmount': '1',
        'unitPrice': mainPriceFen,
        'linePriceFee': mainPriceFen,
        'serviceItemType': deviceType,
        'washDeviceType': deviceType,
        'attrName': '洗涤模式',
      },
    ];
    for (final a in addOns) {
      items.add({
        'itemType': 'INCREMENT',
        'parentServiceItemId': a.parentServiceItemId,
        'serviceItemId': a.serviceItemId,
        'buyAmount': '1',
        'unitPrice': a.unitPrice,
        'linePriceFee': a.unitPrice,
        'serviceItemType': a.serviceItemType,
        'washDeviceType': a.washDeviceType,
      });
    }
    return items;
  }

  /// 真实下单三步流程 (CDP 抓包确认):
  /// 1. render.execute (RENDER_ORDER) 算价 -> totalAmount
  /// 2. uuid.get (OUT_UUID_SEQUENCE_GET) -> isvOrderId
  /// 3. create.execute (CREATE_ORDER) -> bizOrderId
  @override
  Future<Order> createOrder({
    required String deviceId,
    required String workModeId,
    required ServiceType serviceType,
    required int durationMinutes,
    required int totalAmountFen,
    String? workModeName,
    String? deviceName,
    List<AddOnSelection> addOns = const [],
  }) async {
    final deviceType = _typeValue(serviceType);
    final items = _buildServiceItems(workModeId, workModeName ?? '', deviceType, totalAmountFen, addOns);

    // 1. 渲染算价 (拿到服务端确认的 totalAmount)
    final renderResp = await _invoke(
      api: ApiEndpoints.orderRenderExecute,
      requestType: 'RENDER_ORDER',
      requestJson: {
        'isv': 'CAMPUS',
        'businessType': 'WASH_AND_CARE',
        'orderTypeCode': 'SERVICE_ORDER',
        'resNo': deviceId,
        'serviceItemDTOList': items,
        'campusAreaCode': 500167,
        'paymentChannel': 'TMXY_APP',
        'deviceType': deviceType,
        'modelType': 'FIXED_TIME_CHARGE',
        'promotionDetailDTOList': <dynamic>[],
      },
    );
    // render 响应: data.response.actualPayAmount (分, 字符串)
    final response = (renderResp['response'] as Map?) ?? {};
    final serverTotalAmount =
        int.tryParse('${response['actualPayAmount'] ?? totalAmountFen}') ??
        totalAmountFen;

    // 2. 获取下单序列号 isvOrderId
    final uuidResp = await _invoke(
      api: ApiEndpoints.orderUuidGet,
      requestType: 'OUT_UUID_SEQUENCE_GET',
      requestJson: {
        'isv': 'CAMPUS',
        'businessType': 'WASH_AND_CARE',
        'sequenceType': 'ORDER_CREATE_OUT_ID_SEQUENCE',
      },
    );
    // uuid 响应: data.data.response (字符串)
    final uuidData = (uuidResp['data'] as Map?) ?? {};
    final isvOrderId = int.tryParse('${uuidData['response'] ?? 0}') ?? 0;

    // 3. 创建订单
    final createResp = await _invoke(
      api: ApiEndpoints.createOrder,
      requestType: 'CREATE_ORDER',
      requestJson: {
        'isv': 'CAMPUS',
        'businessType': 'WASH_AND_CARE',
        'orderTypeCode': 'SERVICE_ORDER',
        'paymentChannel': 'TMXY_APP',
        'resNo': deviceId,
        'deviceId': '',
        'isvOrderId': isvOrderId,
        'discountAmount': 0,
        'totalAmount': serverTotalAmount,
        'paymentAmount': serverTotalAmount,
        'serviceItemDTOList': items,
        'promotionDetailDTOList': <dynamic>[],
        'modelType': 'FIXED_TIME_CHARGE',
        'campusAreaCode': 500167,
      },
    );
    // create 响应: data.orderParamDto.bizOrderId
    final orderParam = (createResp['orderParamDto'] as Map?) ?? {};
    final bizOrderId = '${orderParam['bizOrderId'] ?? orderParam['bizOrderIdStr'] ?? ''}';
    if (bizOrderId.isEmpty) {
      throw ServerException(code: 'NO_BIZ_ORDER_ID', message: '建单未返回 bizOrderId');
    }
    final amountYuanStr = '${orderParam['actualPaymentAmountYuan'] ?? ''}';
    final realAmountFen = (double.tryParse(amountYuanStr) ?? serverTotalAmount / 100) * 100 ~/ 1;

    return Order(
      orderId: bizOrderId,
      deviceId: deviceId,
      serviceType: serviceType,
      status: OrderStatus.pending,
      durationMinutes: durationMinutes,
      totalAmountFen: realAmountFen > 0 ? realAmountFen : serverTotalAmount,
      workModeName: workModeName,
      deviceName: orderParam['deviceName'] as String? ?? deviceName,
      createdAt: orderParam['isvOrderCreateTime'] as String?,
    );
  }

  @override
  Future<Order> getOrderStatus(String orderId) async {
    final res = await _client.invoke<Map<String, dynamic>>(
      api: ApiEndpoints.orderStatus,
      data: {'orderId': orderId},
      fromJson: (d) => d is Map ? Map<String, dynamic>.from(d) : <String, dynamic>{},
    );
    if (!res.success || res.data == null) {
      throw ServerException(code: res.code, message: res.message);
    }
    return Order.fromJson(res.data!);
  }

  @override
  Future<List<Order>> listOrders() async {
    final requestJson = jsonEncode({
      'pageNum': 1,
      'pageSize': 20,
      'businessType': 'WASH_AND_CARE',
      'isv': 'CAMPUS',
    });
    final res = await _client.invoke<Map<String, dynamic>>(
      api: ApiEndpoints.userOrderList,
      data: {
        'requestType': 'USER_ORDER_LIST',
        'requestJson': requestJson,
      },
      fromJson: (d) => d is Map ? Map<String, dynamic>.from(d) : <String, dynamic>{},
    );
    if (!res.success || res.data == null) {
      throw ServerException(code: res.code, message: res.message);
    }
    // 真实结构: mtop.data.data.orderListResponses (字段名与 Order 实体不同, 手动映射)
    // mock 结构: mtop.data.orders (字段名与 Order 实体一致, 走 Order.fromJson)
    final dataLevel1 = (res.data!['data'] as Map?) ?? <String, dynamic>{};
    final orders = (dataLevel1['orderListResponses'] as List?) ??
        (res.data!['orders'] as List?) ??
        const [];
    return orders
        .map((e) => e is Map
            ? _orderFromListMap(e as Map<String, dynamic>)
            : Order.fromJson(e as Map<String, dynamic>))
        .toList();
  }

  /// 真实订单列表项 -> Order (字段名映射 + 状态推断)
  Order _orderFromListMap(Map<String, dynamic> o) {
    // 金额: 真实是 totalAmountYuan 字符串 (元), 如 "1.84"
    final amountYuanStr = (o['totalAmountYuan'] ?? o['actualPaymentAmountYuan'])
        ?.toString();
    final amountFen =
        amountYuanStr == null ? 0 : (double.tryParse(amountYuanStr) ?? 0) * 100 ~/ 1;
    final status = _mapOrderStatus(
      o['payStatusEnum']?.toString(),
      o['orderDetailStatus']?.toString(),
    );
    // deviceId: 真实订单用 isvResNo (设备业务码, 如 730004902)
    return Order(
      orderId: (o['bizOrderIdStr'] ?? o['bizOrderId'] ?? '').toString(),
      deviceId: (o['isvResNo'] ?? o['deviceId'] ?? '').toString(),
      serviceType: ServiceType.wash,
      status: status,
      durationMinutes: 35,
      totalAmountFen: amountFen,
      workModeName: o['workModeName'] as String?,
      deviceName: o['deviceName'] as String?,
      createdAt: (o['gmtCreate'] ?? o['isvOrderCreateTime']) as String?,
    );
  }

  /// 真实 payStatusEnum/orderDetailStatus -> OrderStatus (实测仅 CLOSED 一种, 其余按字段名推断)
  OrderStatus _mapOrderStatus(String? payStatusEnum, String? detailStatus) {
    final ps = (payStatusEnum ?? '').toUpperCase();
    if (ps.contains('WAIT') || ps.contains('UNPAID') || ps == 'WAIT_BUYER_PAY') {
      return OrderStatus.pending;
    }
    if (ps == 'TRADE_SUCCESS' && (detailStatus ?? '').toUpperCase().contains('FULFIL')) {
      return OrderStatus.running;
    }
    if (ps == 'CLOSED' || ps == 'TRADE_CLOSED') {
      // CLOSED + fulfilStatus ERROR_COMPLETE(异常完结) 视为完成; 真实运行为 completed
      return OrderStatus.completed;
    }
    if (ps == 'CANCELLED' || (detailStatus ?? '').toUpperCase().contains('CANCEL')) {
      return OrderStatus.cancelled;
    }
    if (ps == 'TRADE_SUCCESS') {
      return OrderStatus.completed;
    }
    return OrderStatus.pending;
  }

  @override
  Future<void> cancelOrder(String orderId) async {
    final res = await _client.invoke<Map<String, dynamic>>(
      api: ApiEndpoints.cancelOrder,
      data: {'orderId': orderId},
      fromJson: (d) => d is Map ? Map<String, dynamic>.from(d) : <String, dynamic>{},
    );
    if (!res.success) {
      throw ServerException(code: res.code, message: res.message);
    }
  }
}
