/// 加购 (increment) 相关数据模型 - 逆向自 device.info 的 incrementPriceModelList
///
/// 真实结构: 每个 main mode 的 priceModel 带 incrementPriceModelList (加购分类),
/// 分两类:
///   - fluid 加购 (洗衣液/消毒液, isFluidDispenserMode=true): 多档可选, 有 fluidDispenserSelectConfig 指定默认档
///   - simple 加购 (杀菌等, isFluidDispenserMode=false): 单选, 自带 price, 无档位
/// 当前仅 fluid 加购参与 UI 与下单 (simple 如杀菌在这台设备 isOpen=false, 跳过).
library;

/// 加购档位 (一个可选的量, 如 "1份(10g) ¥0.99")
class AddOnOption {
  const AddOnOption({
    required this.key,
    required this.desc,
    required this.priceFen,
  });

  /// 档位 key, 如 "XLJYQ1:10"
  final String key;

  /// 档位名, 如 "1份(10g)"
  final String desc;

  /// 价格 (分)
  final int priceFen;

  /// 价格 (元)
  String get priceYuan => (priceFen / 100).toStringAsFixed(2);
}

/// 加购分类 (如 "洗衣液", 含多个档位)
class AddOnGroup {
  const AddOnGroup({
    required this.key,
    required this.desc,
    required this.serviceItemType,
    required this.washDeviceType,
    required this.tiers,
    this.defaultTierKey,
    this.defaultSelect = false,
  });

  /// 分类 key, 如 "XLJYQ1"
  final String key;

  /// 分类名, 如 "洗衣液"
  final String desc;

  /// 下单时 INCREMENT 项的 serviceItemType, 如 "LAUNDRY_DETERGENT"
  final String serviceItemType;

  /// 下单时 INCREMENT 项的 washDeviceType, 如 "FLUID_DISPENSER"
  final String washDeviceType;

  /// 可选档位
  final List<AddOnOption> tiers;

  /// 默认档位 key (fluidDispenserSelectConfig.defaultKey)
  final String? defaultTierKey;

  /// 是否默认选中 (fluidDispenserSelectConfig.defaultSelect)
  final bool defaultSelect;

  /// 默认选中的档位 (defaultSelect 时取 defaultTierKey 对应的档位)
  AddOnOption? get defaultTier {
    if (!defaultSelect || defaultTierKey == null) return null;
    for (final t in tiers) {
      if (t.key == defaultTierKey) return t;
    }
    return null;
  }
}

/// 传给 createOrder 的选中加购 (已展开为 INCREMENT 项所需字段)
class AddOnSelection {
  const AddOnSelection({
    required this.parentServiceItemId,
    required this.serviceItemId,
    required this.unitPrice,
    required this.serviceItemType,
    required this.washDeviceType,
    required this.attrName,
  });

  /// 主模式 key, 如 "102:2" (INCREMENT 项的 parentServiceItemId)
  final String parentServiceItemId;

  /// 档位 key, 如 "XLJYQ1:10" (INCREMENT 项的 serviceItemId)
  final String serviceItemId;

  /// 单价 (分)
  final int unitPrice;

  /// 如 "LAUNDRY_DETERGENT" / "DISINFECTANT"
  final String serviceItemType;

  /// 如 "FLUID_DISPENSER"
  final String washDeviceType;

  /// 如 "洗衣液" (attrName)
  final String attrName;
}

/// 加购分类 desc -> serviceItemType (调整12 抓包确认)
String serviceItemTypeForAddOn(String desc) {
  if (desc.contains('洗衣液')) return 'LAUNDRY_DETERGENT';
  if (desc.contains('消毒液')) return 'DISINFECTANT';
  if (desc.contains('杀菌')) return 'STERILIZE';
  return 'LAUNDRY_DETERGENT'; // 兜底
}
