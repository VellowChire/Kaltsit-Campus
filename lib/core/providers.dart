import 'package:dio/dio.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import '../features/auth/data/datasources/auth_remote_datasource.dart';
import '../features/auth/data/repositories/auth_repository_impl.dart';
import '../features/auth/domain/repositories/auth_repository.dart';
import '../features/device/data/datasources/device_remote_datasource.dart';
import '../features/device/data/repositories/device_repository_impl.dart';
import '../features/device/domain/repositories/device_repository.dart';
import '../features/order/data/datasources/order_remote_datasource.dart';
import '../features/order/data/repositories/order_repository_impl.dart';
import '../features/order/domain/repositories/order_repository.dart';
import '../features/payment/data/datasources/payment_remote_datasource.dart';
import '../features/payment/data/repositories/payment_repository_impl.dart';
import '../features/payment/domain/repositories/payment_repository.dart';
import 'network/api_client.dart';
import 'network/dio_client.dart';
import 'network/mock_interceptor.dart';
import 'storage/local_storage.dart';
import 'storage/secure_storage.dart';

/// 核心依赖 Provider (Riverpod 手写, P1+ 可转 riverpod_generator)

final secureStorageProvider = Provider<SecureStorage>((ref) {
  return SecureStorage();
});

final mockInterceptorProvider = Provider<MockInterceptor>((ref) {
  return MockInterceptor();
});

final dioProvider = Provider<Dio>((ref) {
  return createDio(
    secureStorage: ref.read(secureStorageProvider),
    mockInterceptor: ref.read(mockInterceptorProvider),
  );
});

final apiClientProvider = Provider<ApiClient>((ref) {
  return DioApiClient(dio: ref.read(dioProvider));
});

// ============ 认证 ============
final authRemoteDataSourceProvider = Provider<AuthRemoteDataSource>((ref) {
  return AuthRemoteDataSource(ref.read(apiClientProvider));
});

final authRepositoryProvider = Provider<AuthRepository>((ref) {
  return AuthRepositoryImpl(
    remoteDataSource: ref.read(authRemoteDataSourceProvider),
    secureStorage: ref.read(secureStorageProvider),
  );
});

// ============ 设备 ============
final deviceRemoteDataSourceProvider = Provider<DeviceRemoteDataSource>((ref) {
  return DeviceRemoteDataSource(ref.read(apiClientProvider));
});

final deviceRepositoryProvider = Provider<DeviceRepository>((ref) {
  return DeviceRepositoryImpl(ref.read(deviceRemoteDataSourceProvider));
});

// ============ 订单 ============
final orderRemoteDataSourceProvider = Provider<OrderRemoteDataSource>((ref) {
  return OrderRemoteDataSource(ref.read(apiClientProvider));
});

final orderRepositoryProvider = Provider<OrderRepository>((ref) {
  return OrderRepositoryImpl(ref.read(orderRemoteDataSourceProvider));
});

// ============ 支付 ============
final paymentRemoteDataSourceProvider = Provider<PaymentRemoteDataSource>((ref) {
  return PaymentRemoteDataSource(ref.read(apiClientProvider));
});

final paymentRepositoryProvider = Provider<PaymentRepository>((ref) {
  return PaymentRepositoryImpl(ref.read(paymentRemoteDataSourceProvider));
});

final localStorageProvider = FutureProvider<LocalStorage>((ref) async {
  return LocalStorage.create();
});
