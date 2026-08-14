import '../entities/device.dart';
import '../entities/work_mode.dart';
import '../entities/add_on.dart';

/// 设备仓库 (domain 抽象)
abstract class DeviceRepository {
  /// 查询设备详情 (设备信息 + 工作模式 + 加购)
  ///
  /// 真实 device.info 单次响应同时含 deviceResponse、deviceWorkingModelDTOS
  /// 和 incrementPriceModelList, 一次调用即可取全, 避免重复请求在签名代理的 frida getSign 步骤串行化。
  Future<({Device device, List<WorkMode> modes, Map<String, List<AddOnGroup>> addOnsByMode})>
      getDeviceDetail(
    String deviceCode,
    DeviceType type,
  );
}
