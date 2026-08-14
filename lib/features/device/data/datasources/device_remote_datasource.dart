import 'dart:convert';

import 'package:kaltsit_campus/core/constants/api_endpoints.dart';
import 'package:kaltsit_campus/core/errors/exceptions.dart';
import 'package:kaltsit_campus/core/network/api_client.dart';

import '../../domain/entities/device.dart';
import '../../domain/entities/work_mode.dart';
import '../../domain/entities/add_on.dart';

/// 设备远程数据源 (对齐真实 device.info 接口)
///
/// 真实请求结构 (Frida hook 确认):
///   api = mtop.tmall.campus.share.applet.general.device.info
///   data = {
///     "requestType": "DEVICE_INFO_GET",
///     "requestJson": "{\"isv\":\"CAMPUS\",\"businessType\":\"WASH_AND_CARE\",
///                      \"resNo\":\"<设备码>\",\"needAutoSendCoupon\":true,
///                      \"paymentChannel\":\"TMXY_APP\"}"
///   }
/// 响应: {data:{code, data:{deviceResponse, deviceWorkingModelDTOS, ...}}}
///
/// device.info 单次响应同时含设备信息 (deviceResponse) 与工作模式
/// (deviceWorkingModelDTOS.priceModelList), 这里一次调用取全, 避免详情页
/// 两次同参请求在签名代理的 frida getSign 步骤串行化导致超时。
class DeviceRemoteDataSource {
  DeviceRemoteDataSource(this._client);

  final ApiClient _client;

  /// 一次 device.info 调用, 同时返回设备信息 + 工作模式 + 加购(按模式 key 索引)
  Future<({Device device, List<WorkMode> modes, Map<String, List<AddOnGroup>> addOnsByMode})>
      getDeviceDetail(
    String deviceCode,
    DeviceType type,
  ) async {
    final requestJson = jsonEncode({
      'isv': 'CAMPUS',
      'businessType': 'WASH_AND_CARE',
      'resNo': deviceCode,
      'needAutoSendCoupon': true,
      'paymentChannel': 'TMXY_APP',
    });
    final res = await _client.invoke<Map<String, dynamic>>(
      api: ApiEndpoints.deviceInfo,
      data: {
        'requestType': 'DEVICE_INFO_GET',
        'requestJson': requestJson,
      },
      fromJson: (d) => d is Map ? Map<String, dynamic>.from(d) : <String, dynamic>{},
    );
    if (!res.success || res.data == null) {
      throw ServerException(code: res.code, message: res.message);
    }
    // 真实响应嵌套: data.data.deviceResponse + deviceWorkingModelDTOS
    final inner =
        (res.data!['data'] as Map?)?.cast<String, dynamic>() ?? <String, dynamic>{};
    final deviceResp = (inner['deviceResponse'] as Map?) ?? {};

    final device = Device(
      deviceId: deviceResp['deviceId'] as String? ?? deviceCode,
      deviceName: deviceResp['deviceName'] as String?,
      deviceAddress: _buildAddress(inner),
      type: type,
      phase: _parsePhase(deviceResp['runningStatus'] as String?),
      onlineStatus: _parseOnline(deviceResp['onlineStatus'] as String?),
      buildingName: inner['buildingName'] as String?,
      floorName: null,
    );

    // 真实响应: 模式在 deviceResponse.deviceWorkingModelDTOS (非顶层), 兼容 mock 顶层
    final modeSrc =
        (deviceResp['deviceWorkingModelDTOS'] ?? inner['deviceWorkingModelDTOS'])
                as List? ??
            [];
    final modes = <WorkMode>[];
    final addOnsByMode = <String, List<AddOnGroup>>{};
    for (final attr in modeSrc) {
      final attrMap = attr as Map;
      final priceModels = (attrMap['priceModelList'] as List?) ?? [];
      for (final pm in priceModels) {
        final pmMap = pm as Map;
        // isOpen 真实是字符串 "true" (非布尔); price 真实是字符串 "184"
        if (_truthy(pmMap['isOpen'])) {
          final modeKey = pmMap['key'] as String? ?? '';
          modes.add(WorkMode(
            key: modeKey,
            desc: pmMap['desc'] as String? ?? '',
            price: _parsePrice(pmMap['price']),
            durationMinutes: _durationFor(pmMap['desc'] as String?),
          ));
          final groups = _parseAddOns(pmMap['incrementPriceModelList'] as List<dynamic>?);
          if (groups.isNotEmpty) addOnsByMode[modeKey] = groups;
        }
      }
    }
    return (device: device, modes: modes, addOnsByMode: addOnsByMode);
  }

  /// 解析一个 main mode 的 incrementPriceModelList -> 加购分类
  /// 仅处理 fluid 加购 (洗衣液/消毒液, isFluidDispenserMode=true); simple 加购暂跳过
  List<AddOnGroup> _parseAddOns(List<dynamic>? incList) {
    if (incList == null) return const [];
    final groups = <AddOnGroup>[];
    for (final cat in incList) {
      final c = cat as Map;
      final isFluid = (c['isFluidDispenserMode']?.toString()) == 'true';
      if (!isFluid) continue; // simple 加购 (如杀菌) 兜底跳过
      final desc = (c['desc'] as String?) ?? '';
      final cfg = c['fluidDispenserSelectConfig'] as Map?;
      final tiers = <AddOnOption>[];
      for (final t in (c['incrementPriceModelList'] as List?) ?? []) {
        final tm = t as Map;
        if (_truthy(tm['isOpen'])) {
          tiers.add(AddOnOption(
            key: (tm['key'] as String?) ?? '',
            desc: (tm['desc'] as String?) ?? '',
            priceFen: _parsePrice(tm['price']),
          ));
        }
      }
      if (tiers.isEmpty) continue;
      groups.add(AddOnGroup(
        key: (c['key'] as String?) ?? '',
        desc: desc,
        serviceItemType: serviceItemTypeForAddOn(desc),
        washDeviceType: 'FLUID_DISPENSER',
        tiers: tiers,
        defaultTierKey: cfg?['defaultKey'] as String?,
        defaultSelect: (cfg?['defaultSelect']?.toString()) == 'true',
      ));
    }
    return groups;
  }

  /// 字符串/布尔兼容的真值判断 (真实接口 isOpen 为 "true" 字符串)
  bool _truthy(dynamic v) => v == true || v == 'true';

  /// 价格解析 (真实接口 price 为字符串 "184")
  int _parsePrice(dynamic v) {
    if (v is num) return v.toInt();
    if (v is String) return int.tryParse(v) ?? 0;
    return 0;
  }

  /// 地址拼接: 优先 deviceName, 否则 校区-楼栋
  String? _buildAddress(Map<String, dynamic> inner) {
    final area = inner['campusAreaName'] as String?;
    final bld = inner['buildingName'] as String?;
    final deviceResp = inner['deviceResponse'] as Map<String, dynamic>?;
    final name = deviceResp?['deviceName'] as String?;
    if (name != null) return name;
    return [area, bld].whereType<String>().join(' ');
  }

  DevicePhase _parsePhase(String? s) =>
      s?.toUpperCase() == 'RUNNING' ? DevicePhase.running : DevicePhase.idle;

  DeviceOnlineStatus _parseOnline(String? s) =>
      s?.toUpperCase() == 'OFFLINE'
          ? DeviceOnlineStatus.offline
          : DeviceOnlineStatus.online;

  /// 模式名 -> 预计时长 (真实响应无时长字段, 按模式名推断)
  int _durationFor(String? desc) {
    if (desc == null) return 30;
    if (desc.contains('60')) return 60;
    if (desc.contains('标准')) return 35;
    if (desc.contains('脱水')) return 10;
    if (desc.contains('桶自洁')) return 5;
    return 30;
  }
}
