import 'package:freezed_annotation/freezed_annotation.dart';

part 'order.freezed.dart';
part 'order.g.dart';

/// 服务类型
enum ServiceType { wash, dry, hairDry }

/// 订单状态 (简化自原App OrderDetailStatus 15种)
enum OrderStatus { pending, running, completed, cancelled }

/// 订单
@freezed
class Order with _$Order {
  const factory Order({
    @JsonKey(name: 'orderId') required String orderId,
    @JsonKey(name: 'deviceId') required String deviceId,
    @Default(ServiceType.wash) ServiceType serviceType,
    @Default(OrderStatus.pending) OrderStatus status,
    @JsonKey(name: 'durationMinutes') required int durationMinutes,
    /// 总金额 (分)
    @JsonKey(name: 'totalAmountFen') required int totalAmountFen,
    @JsonKey(name: 'workModeName') String? workModeName,
    @JsonKey(name: 'deviceName') String? deviceName,
    @JsonKey(name: 'createdAt') String? createdAt,
    @JsonKey(name: 'startedAt') String? startedAt,
    /// 剩余秒数 (服务端轮询返回)
    @JsonKey(name: 'remainingSeconds') int? remainingSeconds,
  }) = _Order;

  factory Order.fromJson(Map<String, dynamic> json) => _$OrderFromJson(json);

  const Order._();

  /// 总金额 (元)
  String get totalAmountYuan => (totalAmountFen / 100).toStringAsFixed(2);
}
