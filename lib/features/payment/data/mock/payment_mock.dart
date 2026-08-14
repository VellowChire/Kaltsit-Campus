import 'package:kaltsit_campus/core/constants/api_endpoints.dart';
import 'package:kaltsit_campus/core/network/mock_interceptor.dart';

/// 注册支付相关 Mock 数据
void registerPaymentMocks(MockInterceptor mock) {
  // 收银台咨询: 返回含 paymentMethod 容器的 dinamicx 树 (供 _buildSubmit 解析)
  mock.register(ApiEndpoints.cashierConsult, (data) {
    return <String, dynamic>{
      'container': <String, dynamic>{'data': <dynamic>[]},
      'data': <String, dynamic>{
        'paymentMethod_ALIPAY_BATCH_ESCROW_APP': <String, dynamic>{
          'ref': 'mock_ref',
          'submit': 'true',
          'id': 'ALIPAY_BATCH_ESCROW_APP',
          'tag': 'paymentMethod',
          'type': 'dinamicx\$designpluspurchasepaymentmethod',
          'fields': <String, dynamic>{
            'payOptionId': 'ALIPAY_BATCH_ESCROW_APP',
            'payOptionName': '支付宝支付',
          },
        },
        'paymentMethod_WECHAT_APPLET_SCHEME': <String, dynamic>{
          'ref': 'mock_ref_w',
          'submit': 'true',
          'id': 'WECHAT_APPLET_SCHEME',
          'tag': 'paymentMethod',
          'type': 'dinamicx\$designpluspurchasepaymentmethod',
          'fields': <String, dynamic>{'payOptionId': 'WECHAT_APPLET_SCHEME'},
        },
      },
      'hierarchy': <String, dynamic>{},
      'linkage': <String, dynamic>{},
    };
  });

  // 提交支付: Mock 直接返回 actionParams (真实环境返回支付宝 order string)
  mock.register(ApiEndpoints.submitPay, (data) {
    return <String, dynamic>{
      'responseCode': 'SUCCESS',
      'succeeded': 'true',
      'actionParams':
          'mock_alipay_order_string_extern_token=test&biz_type=trade&trade_no=mock',
    };
  });
}
