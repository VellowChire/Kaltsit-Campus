import 'package:flutter/material.dart';
import 'package:mobile_scanner/mobile_scanner.dart';
import 'package:permission_handler/permission_handler.dart';

import 'package:kaltsit_campus/core/utils/qr_parser.dart';

/// 扫码页 - mobile_scanner + 扫描框 overlay + 手电筒
class QrScannerPage extends StatefulWidget {
  const QrScannerPage({super.key});

  @override
  State<QrScannerPage> createState() => _QrScannerPageState();
}

class _QrScannerPageState extends State<QrScannerPage> with WidgetsBindingObserver {
  late final MobileScannerController _controller;
  bool _processed = false;
  bool _torchOn = false;
  bool _checking = true;
  bool _granted = false;

  @override
  void initState() {
    super.initState();
    WidgetsBinding.instance.addObserver(this);
    _controller = MobileScannerController(
      detectionSpeed: DetectionSpeed.noDuplicates,
    );
    _checkPermission();
  }

  @override
  void didChangeAppLifecycleState(AppLifecycleState state) {
    if (state == AppLifecycleState.resumed && _granted && !_checking) {
      _controller.start().catchError((_) {});
    }
  }

  Future<void> _checkPermission() async {
    var status = await Permission.camera.status;
    if (!status.isGranted) {
      status = await Permission.camera.request();
    }
    if (!mounted) return;
    setState(() {
      _granted = status.isGranted;
      _checking = false;
    });
  }

  void _onDetect(BarcodeCapture capture) {
    if (_processed) return;
    final barcodes = capture.barcodes;
    if (barcodes.isEmpty) return;
    final raw = barcodes.first.rawValue;
    if (raw == null || raw.isEmpty) return;

    setState(() => _processed = true);
    final device = QrParser.parse(raw);
    if (device == null) {
      _toast('无法识别的二维码');
      setState(() => _processed = false);
      return;
    }
    _toast('已识别: ${device.deviceId}');
    Navigator.of(context).pop<ScannedDevice>(device);
  }

  Future<void> _toggleTorch() async {
    try {
      await _controller.toggleTorch();
      if (mounted) setState(() => _torchOn = !_torchOn);
    } catch (_) {}
  }

  void _toast(String msg) {
    ScaffoldMessenger.of(context).showSnackBar(
      SnackBar(content: Text(msg), duration: const Duration(seconds: 1)),
    );
  }

  @override
  void dispose() {
    WidgetsBinding.instance.removeObserver(this);
    _controller.dispose();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Colors.black,
      appBar: AppBar(
        backgroundColor: Colors.transparent,
        foregroundColor: Colors.white,
        elevation: 0,
        title: const Text('扫码'),
        actions: [
          IconButton(
            icon: Icon(_torchOn ? Icons.flash_on : Icons.flash_off),
            onPressed: _toggleTorch,
          ),
        ],
      ),
      body: _buildBody(),
    );
  }

  Widget _buildBody() {
    if (_checking) {
      return const Center(child: CircularProgressIndicator(color: Colors.white));
    }
    if (!_granted) {
      return _buildPermissionDenied();
    }
    return Stack(
      children: [
        MobileScanner(
          controller: _controller,
          onDetect: _onDetect,
          errorBuilder: (context, error) {
            return _buildErrorView(error.toString());
          },
        ),
        _buildOverlay(),
        Positioned(
          bottom: 100,
          left: 0,
          right: 0,
          child: Center(
            child: Text(
              '将设备二维码放入框内即可自动扫描',
              style: TextStyle(
                color: Colors.white.withValues(alpha: 0.9),
                fontSize: 13,
              ),
            ),
          ),
        ),
      ],
    );
  }

  Widget _buildOverlay() {
    return Stack(
      children: [
        ColorFiltered(
          colorFilter: ColorFilter.mode(
            Colors.black.withValues(alpha: 0.5),
            BlendMode.srcOut,
          ),
          child: Stack(
            children: [
              Container(
                decoration: const BoxDecoration(
                  color: Colors.black,
                  backgroundBlendMode: BlendMode.dstOut,
                ),
              ),
              Center(
                child: Container(height: 250, width: 250, color: Colors.red),
              ),
            ],
          ),
        ),
        const Center(
          child: SizedBox(
            height: 250,
            width: 250,
            child: Stack(
              children: [
                Positioned(
                  top: 0, left: 0,
                  child: _Corner(angle: BorderRadius.only(topLeft: Radius.circular(12))),
                ),
                Positioned(
                  top: 0, right: 0,
                  child: _Corner(angle: BorderRadius.only(topRight: Radius.circular(12))),
                ),
                Positioned(
                  bottom: 0, left: 0,
                  child: _Corner(angle: BorderRadius.only(bottomLeft: Radius.circular(12))),
                ),
                Positioned(
                  bottom: 0, right: 0,
                  child: _Corner(angle: BorderRadius.only(bottomRight: Radius.circular(12))),
                ),
              ],
            ),
          ),
        ),
      ],
    );
  }

  Widget _buildPermissionDenied() {
    return Center(
      child: Padding(
        padding: const EdgeInsets.all(32),
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            const Icon(Icons.camera_alt, size: 56, color: Colors.white54),
            const SizedBox(height: 16),
            const Text('需要相机权限才能扫码',
                style: TextStyle(color: Colors.white, fontSize: 16)),
            const SizedBox(height: 24),
            ElevatedButton(onPressed: _checkPermission, child: const Text('重新授权')),
            const SizedBox(height: 8),
            TextButton(onPressed: _openSettings, child: const Text('去系统设置开启')),
            const SizedBox(height: 8),
            TextButton(onPressed: () => Navigator.pop(context), child: const Text('返回')),
          ],
        ),
      ),
    );
  }

  Widget _buildErrorView(String err) {
    return Center(
      child: Padding(
        padding: const EdgeInsets.all(32),
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            const Icon(Icons.error_outline, size: 56, color: Colors.redAccent),
            const SizedBox(height: 16),
            const Text('相机启动失败',
                style: TextStyle(color: Colors.white, fontSize: 16)),
            const SizedBox(height: 8),
            Text(err,
                textAlign: TextAlign.center,
                style: const TextStyle(color: Colors.white54, fontSize: 12)),
            const SizedBox(height: 24),
            ElevatedButton(
              onPressed: () => Navigator.pop(context),
              child: const Text('返回'),
            ),
          ],
        ),
      ),
    );
  }

  Future<void> _openSettings() async {
    await openAppSettings();
  }
}

/// 扫描框四角
class _Corner extends StatelessWidget {
  const _Corner({required this.angle});
  final BorderRadius angle;

  @override
  Widget build(BuildContext context) {
    return Container(
      height: 30,
      width: 30,
      decoration: BoxDecoration(
        border: Border.all(color: Colors.white, width: 3),
        borderRadius: angle,
      ),
    );
  }
}
