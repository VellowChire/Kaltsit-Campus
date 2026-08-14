import 'dart:convert';

import 'package:kaltsit_campus/core/constants/api_endpoints.dart';
import 'package:kaltsit_campus/core/network/mock_interceptor.dart';

/// 注册设备相关 Mock 数据 (对齐真实 device.info 响应结构)
void registerDeviceMocks(MockInterceptor mock) {
  // 设备信息 (真实结构: data.data.deviceResponse + deviceWorkingModelDTOS)
  mock.register(ApiEndpoints.deviceInfo, (data) {
    final requestJsonStr = data['requestJson'] as String? ?? '{}';
    // 从 requestJson 提取 resNo (设备码)
    String deviceCode = '730004902';
    try {
      final rj = jsonDecode(requestJsonStr) as Map<String, dynamic>;
      if (rj['resNo'] != null) deviceCode = rj['resNo'].toString();
    } catch (_) {}

    return <String, dynamic>{
      'code': '0',
      'data': <String, dynamic>{
        'deviceResponse': <String, dynamic>{
          'deviceId': '865947071205',
          'deviceCode': deviceCode,
          'deviceName': '松林园2栋1楼24号',
          'deviceType': 'WASHING_MACHINE',
          'onlineStatus': 'ONLINE',
          'runningStatus': 'IDLE',
          'deviceModel': 'CAMPUS-Panasonic_GT_10kg',
          'modelType': 'FIXED_TIME_CHARGE',
          // 真实结构: 模式嵌在 deviceResponse.deviceWorkingModelDTOS (非顶层),
          // 且 price/isOpen 都是字符串
          'deviceWorkingModelDTOS': <Map<String, dynamic>>[
            {
              'attrId': '102',
              'attrName': '洗涤模式',
          'priceModelList': <Map<String, dynamic>>[
            {
              'key': '102:2', 'desc': '标准洗', 'price': '184', 'priceYuan': '1.84',
              'isOpen': 'true', 'isFluidDispenserMode': 'false',
              'incrementPriceModelList': <Map<String, dynamic>>[
                {
                  'key': 'XLJYQ1', 'desc': '洗衣液', 'isFluidDispenserMode': 'true',
                  'fluidDispenserSelectConfig': {'defaultKey': 'XLJYQ1:10', 'defaultSelect': 'true', 'nonCancelable': 'false'},
                  'incrementPriceModelList': <Map<String, dynamic>>[
                    {'key': 'XLJYQ1:10', 'desc': '1份(10g)', 'price': '99', 'priceYuan': '0.99', 'isOpen': 'true', 'defaultWorkMode': 'true'},
                    {'key': 'XLJYQ1:20', 'desc': '2份(20g)', 'price': '179', 'priceYuan': '1.79', 'isOpen': 'true'},
                    {'key': 'XLJYQ1:30', 'desc': '3份(30g)', 'price': '269', 'priceYuan': '2.69', 'isOpen': 'true'},
                  ],
                },
                {
                  'key': 'XLJYQ2', 'desc': '消毒液', 'isFluidDispenserMode': 'true',
                  'fluidDispenserSelectConfig': {'defaultKey': 'XLJYQ2:10', 'defaultSelect': 'true', 'nonCancelable': 'false'},
                  'incrementPriceModelList': <Map<String, dynamic>>[
                    {'key': 'XLJYQ2:10', 'desc': '1份(10g)', 'price': '99', 'priceYuan': '0.99', 'isOpen': 'true', 'defaultWorkMode': 'true'},
                    {'key': 'XLJYQ2:20', 'desc': '2份(20g)', 'price': '179', 'priceYuan': '1.79', 'isOpen': 'true'},
                    {'key': 'XLJYQ2:30', 'desc': '3份(30g)', 'price': '269', 'priceYuan': '2.69', 'isOpen': 'true'},
                  ],
                },
              ],
            },
            {'key': '102:3', 'desc': '大件洗(60min)', 'price': '276', 'priceYuan': '2.76', 'isOpen': 'true', 'isFluidDispenserMode': 'false'},
            {'key': '102:5', 'desc': '单脱水', 'price': '46', 'priceYuan': '0.46', 'isOpen': 'true', 'isFluidDispenserMode': 'false'},
            {'key': '102:12', 'desc': '桶自洁', 'price': '50', 'priceYuan': '0.50', 'isOpen': 'true', 'isFluidDispenserMode': 'false'},
          ],
            },
          ],
        },
        'buildingName': '松林园2栋',
        'campusAreaName': '成都理工大学-洗护',
        'campusAreaId': 500167,
      },
    };
  });
}
