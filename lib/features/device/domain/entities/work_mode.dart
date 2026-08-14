import 'package:freezed_annotation/freezed_annotation.dart';

part 'work_mode.freezed.dart';
part 'work_mode.g.dart';

/// 工作模式 (逆向自 device.info 的 deviceWorkingModelDTOS.priceModelList)
@freezed
class WorkMode with _$WorkMode {
  const factory WorkMode({
    /// 模式 key, 如 "102:2"(标准洗)
    @JsonKey(name: 'key') required String key,
    /// 模式名, 如 "标准洗"
    @JsonKey(name: 'desc') required String desc,
    /// 价格 (分)
    @JsonKey(name: 'price') required int price,
    /// 时长 (分钟, 真实模式无此字段, mock 设值用于倒计时)
    @Default(30) int durationMinutes,
  }) = _WorkMode;

  factory WorkMode.fromJson(Map<String, dynamic> json) =>
      _$WorkModeFromJson(json);

  const WorkMode._();

  /// 价格 (元)
  String get priceYuan => (price / 100).toStringAsFixed(2);
}
