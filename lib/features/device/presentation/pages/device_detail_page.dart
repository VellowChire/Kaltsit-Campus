import 'package:flutter/material.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import 'package:go_router/go_router.dart';

import 'package:kaltsit_campus/core/providers.dart';
import 'package:kaltsit_campus/core/theme/app_colors.dart';
import '../../domain/entities/device.dart';
import '../../domain/entities/work_mode.dart';
import '../../domain/entities/add_on.dart';
import 'package:kaltsit_campus/features/order/domain/entities/order.dart';

/// 设备详情页 (洗衣机/烘干机/吹风机通用)
class DeviceDetailPage extends ConsumerStatefulWidget {
  const DeviceDetailPage({super.key, required this.deviceId, required this.type});

  final String deviceId;
  final DeviceType type;

  @override
  ConsumerState<DeviceDetailPage> createState() => _DeviceDetailPageState();
}

class _DeviceDetailPageState extends ConsumerState<DeviceDetailPage> {
  Device? _device;
  List<WorkMode> _modes = [];
  WorkMode? _selected;
  bool _loading = true;
  String? _error;

  /// 按模式 key 索引的加购分类 (来自 device.info 的 incrementPriceModelList)
  Map<String, List<AddOnGroup>> _addOnsByMode = {};
  /// 当前选中模式的加购选择: group key -> 选中的档位 (null = 不添加)
  Map<String, AddOnOption?> _addOnSelections = {};

  @override
  void initState() {
    super.initState();
    _load();
  }

  Future<void> _load() async {
    setState(() {
      _loading = true;
      _error = null;
    });
    try {
      final repo = ref.read(deviceRepositoryProvider);
      final detail = await repo.getDeviceDetail(widget.deviceId, widget.type);
      if (!mounted) return;
      setState(() {
        _device = detail.device;
        _modes = detail.modes;
        _addOnsByMode = detail.addOnsByMode;
        _selected = detail.modes.isNotEmpty ? detail.modes.first : null;
        _initAddOnSelections();
        _loading = false;
      });
    } catch (e) {
      if (!mounted) return;
      setState(() {
        _error = '$e';
        _loading = false;
      });
    }
  }

  /// 根据选中模式重置加购选择为默认 (defaultSelect -> defaultTier, 否则 null)
  void _initAddOnSelections() {
    final groups = _selected == null ? <AddOnGroup>[] : (_addOnsByMode[_selected!.key] ?? []);
    final sel = <String, AddOnOption?>{};
    for (final g in groups) {
      sel[g.key] = g.defaultTier;
    }
    _addOnSelections = sel;
  }

  void _selectMode(WorkMode m) {
    setState(() {
      _selected = m;
      _initAddOnSelections();
    });
  }

  void _selectAddOn(String groupKey, AddOnOption? option) {
    setState(() => _addOnSelections[groupKey] = option);
  }

  /// 当前总价 (分) = 选中模式价 + 选中加购价
  int get _totalFen {
    var total = _selected?.price ?? 0;
    for (final opt in _addOnSelections.values) {
      total += opt?.priceFen ?? 0;
    }
    return total;
  }

  String get _totalYuan => (_totalFen / 100).toStringAsFixed(2);

  String _title() {
    switch (widget.type) {
      case DeviceType.dryer:
        return '烘干机';
      case DeviceType.hairDryer:
        return '吹风机';
      default:
        return '洗衣机';
    }
  }

  ServiceType _serviceType() {
    switch (widget.type) {
      case DeviceType.dryer:
        return ServiceType.dry;
      case DeviceType.hairDryer:
        return ServiceType.hairDry;
      default:
        return ServiceType.wash;
    }
  }

  void _toast(String msg) {
    ScaffoldMessenger.of(context).showSnackBar(SnackBar(content: Text(msg)));
  }

  Future<void> _onPay() async {
    final m = _selected;
    if (m == null) return;
    try {
      // 构造选中加购 (跳过 null/不添加)
      final addOns = <AddOnSelection>[];
      for (final g in _addOnsByMode[m.key] ?? <AddOnGroup>[]) {
        final sel = _addOnSelections[g.key];
        if (sel != null) {
          addOns.add(AddOnSelection(
            parentServiceItemId: m.key,
            serviceItemId: sel.key,
            unitPrice: sel.priceFen,
            serviceItemType: g.serviceItemType,
            washDeviceType: g.washDeviceType,
            attrName: g.desc,
          ));
        }
      }
      // createOrder: render.execute 算含加购的全价, create.execute 建单
      final order = await ref.read(orderRepositoryProvider).createOrder(
            deviceId: widget.deviceId,
            workModeId: m.key,
            serviceType: _serviceType(),
            durationMinutes: m.durationMinutes,
            totalAmountFen: m.price,
            workModeName: m.desc,
            deviceName: _device?.deviceName,
            addOns: addOns,
          );
      if (!mounted) return;
      await context.push('/payment/${order.orderId}', extra: order);
    } catch (e) {
      _toast('创建订单失败: $e');
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: Text(_title())),
      body: _buildBody(),
      bottomNavigationBar: _selected == null ? const SizedBox.shrink() : _buildBottom(),
    );
  }

  Widget _buildBody() {
    if (_loading) {
      return const Center(child: CircularProgressIndicator());
    }
    if (_error != null) {
      return Center(
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            Text('加载失败: $_error'),
            const SizedBox(height: 16),
            ElevatedButton(onPressed: _load, child: const Text('重试')),
          ],
        ),
      );
    }
    return ListView(
      children: [
        _buildDeviceCard(),
        const Padding(
          padding: EdgeInsets.all(16),
          child: Text('选择模式', style: TextStyle(fontSize: 16, fontWeight: FontWeight.bold)),
        ),
        ..._modes.map(_buildModeItem),
        if (_selected != null) ..._buildAddOnSection(),
        const SizedBox(height: 80),
      ],
    );
  }

  Widget _buildDeviceCard() {
    final d = _device!;
    return Card(
      margin: const EdgeInsets.all(16),
      child: Padding(
        padding: const EdgeInsets.all(16),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Row(
              children: [
                Expanded(
                  child: Text(
                    d.deviceName ?? '设备',
                    style: const TextStyle(fontSize: 18, fontWeight: FontWeight.bold),
                  ),
                ),
                _statusChip(d),
              ],
            ),
            const SizedBox(height: 8),
            Text(
              d.deviceAddress ?? '',
              style: const TextStyle(color: AppColors.textSecondary),
            ),
          ],
        ),
      ),
    );
  }

  Widget _statusChip(Device d) {
    final available = d.isAvailable;
    final color = available ? AppColors.deviceIdle : AppColors.deviceRunning;
    return Container(
      padding: const EdgeInsets.symmetric(horizontal: 8, vertical: 4),
      decoration: BoxDecoration(
        color: color.withValues(alpha: 0.1),
        borderRadius: BorderRadius.circular(12),
      ),
      child: Text(
        available ? '空闲' : '运行中',
        style: TextStyle(color: color, fontSize: 12),
      ),
    );
  }

  Widget _buildModeItem(WorkMode m) {
    final selected = _selected?.key == m.key;
    return Card(
      margin: const EdgeInsets.symmetric(horizontal: 16, vertical: 4),
      color: selected ? AppColors.primaryLight : null,
      child: ListTile(
        title: Text(
          m.desc,
          style: TextStyle(fontWeight: selected ? FontWeight.bold : FontWeight.normal),
        ),
        subtitle: Text('${m.durationMinutes}分钟  ¥${m.priceYuan}'),
        trailing: selected ? const Icon(Icons.check_circle, color: AppColors.primary) : null,
        onTap: () => _selectMode(m),
      ),
    );
  }

  /// 加购区 (仅选中模式有加购时显示)
  List<Widget> _buildAddOnSection() {
    final groups = _addOnsByMode[_selected!.key] ?? <AddOnGroup>[];
    if (groups.isEmpty) return const [];
    return [
      const Padding(
        padding: EdgeInsets.fromLTRB(16, 8, 16, 8),
        child: Text('加购', style: TextStyle(fontSize: 16, fontWeight: FontWeight.bold)),
      ),
      for (final g in groups) _buildAddOnGroup(g),
    ];
  }

  Widget _buildAddOnGroup(AddOnGroup g) {
    final selected = _addOnSelections[g.key];
    return Card(
      margin: const EdgeInsets.symmetric(horizontal: 16, vertical: 4),
      child: Padding(
        padding: const EdgeInsets.all(12),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Row(
              children: [
                Text(g.desc, style: const TextStyle(fontWeight: FontWeight.w600)),
                const Spacer(),
                if (selected != null)
                  Text('+¥${selected.priceYuan}',
                      style: const TextStyle(color: AppColors.primary, fontWeight: FontWeight.w600)),
              ],
            ),
            const SizedBox(height: 8),
            Wrap(
              spacing: 8,
              runSpacing: 8,
              children: [
                _addOnChip('不添加', selected == null, () => _selectAddOn(g.key, null)),
                for (final t in g.tiers)
                  _addOnChip(
                    '${t.desc} ¥${t.priceYuan}',
                    selected?.key == t.key,
                    () => _selectAddOn(g.key, t),
                  ),
              ],
            ),
          ],
        ),
      ),
    );
  }

  Widget _addOnChip(String label, bool selected, VoidCallback onTap) {
    return ChoiceChip(
      label: Text(label),
      selected: selected,
      onSelected: (_) => onTap(),
      selectedColor: AppColors.primaryLight,
      labelStyle: TextStyle(
        color: selected ? AppColors.primary : AppColors.textSecondary,
        fontWeight: selected ? FontWeight.w600 : FontWeight.normal,
      ),
    );
  }

  Widget _buildBottom() {
    return SafeArea(
      child: Container(
        padding: const EdgeInsets.all(16),
        decoration: const BoxDecoration(
          color: Colors.white,
          border: Border(top: BorderSide(color: AppColors.divider)),
        ),
        child: Row(
          children: [
            Expanded(
              child: Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                mainAxisSize: MainAxisSize.min,
                children: [
                  const Text('预计费用', style: TextStyle(fontSize: 12, color: AppColors.textSecondary)),
                  Text(
                    '¥$_totalYuan',
                    style: const TextStyle(
                      fontSize: 20,
                      fontWeight: FontWeight.bold,
                      color: AppColors.primary,
                    ),
                  ),
                ],
              ),
            ),
            Expanded(
              child: ElevatedButton(
                onPressed: _onPay,
                child: Text('支付并启动 ¥$_totalYuan'),
              ),
            ),
          ],
        ),
      ),
    );
  }
}
