import '../../domain/entities/device.dart';
import '../../domain/entities/work_mode.dart';
import '../../domain/entities/add_on.dart';
import '../../domain/repositories/device_repository.dart';
import '../datasources/device_remote_datasource.dart';

/// 设备仓库实现
class DeviceRepositoryImpl implements DeviceRepository {
  DeviceRepositoryImpl(this._remote);

  final DeviceRemoteDataSource _remote;

  @override
  Future<({Device device, List<WorkMode> modes, Map<String, List<AddOnGroup>> addOnsByMode})>
      getDeviceDetail(
    String deviceCode,
    DeviceType type,
  ) =>
      _remote.getDeviceDetail(deviceCode, type);
}
