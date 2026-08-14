package com.mxchip.sdk.mesh.mesh;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.os.Build;
import com.mxchip.sdk.mesh.MXMesh;
import com.mxchip.sdk.mesh.mesh.BleMeshManager;
import com.mxchip.sdk.mesh.mesh.data.IRequest;
import com.mxchip.sdk.mesh.mesh.data.IndicateRequest;
import com.mxchip.sdk.mesh.mesh.data.NotifyRequest;
import com.mxchip.sdk.mesh.mesh.data.WriteMeshRequest;
import com.mxchip.sdk.mesh.util.BleManagerUtils;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BleMeshManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J \u0010\u0011\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J \u0010\u0013\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J \u0010\u0016\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\"\u0010\u0018\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u001b"}, m86443d2 = {"com/mxchip/sdk/mesh/mesh/BleMeshManager$gattCallback$1", "Landroid/bluetooth/BluetoothGattCallback;", "hasNotifyProperty", "", "characteristic", "Landroid/bluetooth/BluetoothGattCharacteristic;", "hasWriteNoResponseProperty", "isRequiredServiceSupported", "gatt", "Landroid/bluetooth/BluetoothGatt;", "onCharacteristicChanged", "", "data", "", "onCharacteristicWrite", "status", "", "onConnectionStateChange", "newState", "onDescriptorWrite", "descriptor", "Landroid/bluetooth/BluetoothGattDescriptor;", "onMtuChanged", "mtu", "onReadRemoteRssi", "rssi", "onServicesDiscovered", "lib-mesh_release"}, m86444k = 1, m86445mv = {1, 8, 0}, m86447xi = 48)
public final class BleMeshManager$gattCallback$1 extends BluetoothGattCallback {
    public final /* synthetic */ BleMeshManager this$0;

    public BleMeshManager$gattCallback$1(BleMeshManager bleMeshManager) {
        this.this$0 = bleMeshManager;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onConnectionStateChange(@NotNull final BluetoothGatt gatt, int status, int newState) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        this.this$0.mBluetoothGatt = gatt;
        if (status == 0 && newState == 2) {
            if (this.this$0.handlerStopConnect) {
                this.this$0.innerCloseGatt();
                return;
            }
            if (!this.this$0.connected) {
                this.this$0.connected = true;
                MeshLogger.info("BleMeshManager", "Connected to " + gatt.getDevice().getAddress());
                long j = gatt.getDevice().getBondState() == 12 ? 1600L : 300L;
                MeshLogger.debug("BleMeshManager", "wait(" + j + ")");
                this.this$0.postDelayed(new Runnable() { // from class: com.mxchip.sdk.mesh.mesh.BleMeshManager$gattCallback$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        BleMeshManager$gattCallback$1.onConnectionStateChange$lambda$0(gatt);
                    }
                }, j);
                return;
            }
            MeshLogger.warn("BleMeshManager", "dump duplicate state connected");
            return;
        }
        BleManagerUtils bleManagerUtils = BleManagerUtils.INSTANCE;
        MeshLogger.warn("BleMeshManager", "gatt state: " + bleManagerUtils.parseConnectionError(status) + " ,newState: " + bleManagerUtils.parseNewState(newState) + " , handlerStopConnect: " + this.this$0.handlerStopConnect);
        if (this.this$0.handlerStopConnect) {
            return;
        }
        if (this.this$0.connected) {
            this.this$0.innerCloseGatt();
            BleMeshManagerCallbacks bleMeshManagerCallbacks = this.this$0.bleMeshManagerCallbacks;
            String str = this.this$0.deviceMac;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceMac");
                str = null;
            }
            bleMeshManagerCallbacks.onDeviceDisconnected(str);
            return;
        }
        MeshLogger.info("BleMeshManager", "internal reconnect");
        BleMeshManager bleMeshManager = this.this$0;
        BluetoothDevice bluetoothDevice = bleMeshManager.mBluetoothDevice;
        Intrinsics.checkNotNull(bluetoothDevice);
        bleMeshManager.internalConnect(bluetoothDevice);
    }

    public static final void onConnectionStateChange$lambda$0(BluetoothGatt gatt) {
        Intrinsics.checkNotNullParameter(gatt, "$gatt");
        if (gatt.getDevice().getBondState() != 11) {
            MeshLogger.debug("BleMeshManager", "gatt.discoverServices()");
            gatt.discoverServices();
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onServicesDiscovered(@NotNull BluetoothGatt gatt, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        if (status == 0) {
            if (!this.this$0.isDiscoverServices) {
                this.this$0.isDiscoverServices = true;
                if (!isRequiredServiceSupported(gatt)) {
                    this.this$0.postConnectError("Device is not supported", status);
                    return;
                }
                MeshLogger.info("BleMeshManager", "Primary service found");
                if (this.this$0.isRequestedMtu) {
                    this.this$0.scheduleNextRequest();
                    return;
                } else {
                    gatt.requestMtu(185);
                    return;
                }
            }
            MeshLogger.warn("BleMeshManager", "dump duplicate discover service");
            return;
        }
        this.this$0.postConnectError("discovery service error", status);
    }

    public final boolean hasWriteNoResponseProperty(BluetoothGattCharacteristic characteristic) {
        return (characteristic.getProperties() & 4) != 0;
    }

    public final boolean hasNotifyProperty(BluetoothGattCharacteristic characteristic) {
        return (characteristic.getProperties() & 16) != 0;
    }

    public final boolean isRequiredServiceSupported(BluetoothGatt gatt) {
        BleMeshManager.Companion companion = BleMeshManager.INSTANCE;
        BluetoothGattService service = gatt.getService(companion.getMESH_PROXY_UUID());
        if (service == null) {
            return false;
        }
        this.this$0.mMeshProxyDataInCharacteristic = service.getCharacteristic(BleMeshManager.MESH_PROXY_DATA_IN);
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(BleMeshManager.MESH_PROXY_DATA_OUT);
        BluetoothGattService service2 = gatt.getService(companion.getMESH_PROVISIONING_UUID());
        if (service2 != null) {
            this.this$0.mMeshProvisioningDataInCharacteristic = service2.getCharacteristic(BleMeshManager.MESH_PROVISIONING_DATA_IN);
            this.this$0.getRequestQueue().add(new NotifyRequest(true, companion.getMESH_PROVISIONING_UUID(), BleMeshManager.MESH_PROVISIONING_DATA_OUT));
        }
        ConcurrentLinkedQueue requestQueue = this.this$0.getRequestQueue();
        UUID mesh_proxy_uuid = companion.getMESH_PROXY_UUID();
        UUID MESH_PROXY_DATA_OUT = BleMeshManager.MESH_PROXY_DATA_OUT;
        Intrinsics.checkNotNullExpressionValue(MESH_PROXY_DATA_OUT, "MESH_PROXY_DATA_OUT");
        requestQueue.add(new NotifyRequest(true, mesh_proxy_uuid, MESH_PROXY_DATA_OUT));
        if (this.this$0.mMeshProxyDataInCharacteristic == null || characteristic == null || !hasNotifyProperty(characteristic)) {
            return false;
        }
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.this$0.mMeshProxyDataInCharacteristic;
        Intrinsics.checkNotNull(bluetoothGattCharacteristic);
        return hasWriteNoResponseProperty(bluetoothGattCharacteristic);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicWrite(@NotNull BluetoothGatt gatt, @NotNull BluetoothGattCharacteristic characteristic, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        Intrinsics.checkNotNullParameter(characteristic, "characteristic");
        if (status == 0) {
            MeshLogger.info("BleMeshManager", "Data written to " + characteristic.getUuid());
            IRequest iRequest = (IRequest) this.this$0.getRequestQueue().peek();
            if (iRequest instanceof WriteMeshRequest) {
                BleMeshManagerCallbacks bleMeshManagerCallbacks = this.this$0.bleMeshManagerCallbacks;
                String str = this.this$0.deviceMac;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceMac");
                    str = null;
                }
                bleMeshManagerCallbacks.onDataSent(str, this.this$0.getMaximumPacketSize(), ((WriteMeshRequest) iRequest).getDate());
            }
            this.this$0.getRequestQueue().remove();
            this.this$0.isWriting = false;
            this.this$0.scheduleNextRequest();
            return;
        }
        MeshLogger.error("BleMeshManager", "Data write error " + status);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicChanged(@NotNull BluetoothGatt gatt, @NotNull BluetoothGattCharacteristic characteristic) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        Intrinsics.checkNotNullParameter(characteristic, "characteristic");
        byte[] value = characteristic.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "characteristic.value");
        onCharacteristicChanged(gatt, characteristic, value);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicChanged(@NotNull BluetoothGatt gatt, @NotNull BluetoothGattCharacteristic characteristic, @NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        Intrinsics.checkNotNullParameter(characteristic, "characteristic");
        Intrinsics.checkNotNullParameter(data, "data");
        UUID uuid = characteristic.getUuid();
        if (Intrinsics.areEqual(uuid, BleMeshManager.MESH_PROVISIONING_DATA_OUT) || Intrinsics.areEqual(uuid, BleMeshManager.MESH_PROXY_DATA_OUT)) {
            BleMeshManagerCallbacks bleMeshManagerCallbacks = this.this$0.bleMeshManagerCallbacks;
            String str = this.this$0.deviceMac;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceMac");
                str = null;
            }
            bleMeshManagerCallbacks.onDataReceived(str, this.this$0.currentMtu, data);
            return;
        }
        Function1<Pair<String, byte[]>, Unit> otherMsgCallback$lib_mesh_release = MXMesh.INSTANCE.getOtherMsgCallback$lib_mesh_release();
        if (otherMsgCallback$lib_mesh_release != null) {
            otherMsgCallback$lib_mesh_release.invoke(new Pair<>(uuid.toString(), data));
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onDescriptorWrite(@NotNull BluetoothGatt gatt, @NotNull BluetoothGattDescriptor descriptor, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (status == 0) {
            MeshLogger.debug("BleMeshManager", "Data written to descr. " + descriptor.getUuid());
            if (Intrinsics.areEqual(descriptor.getUuid(), BleMeshManager.CLIENT_CHARACTERISTIC_CONFIG_DESCRIPTOR_UUID)) {
                if (Build.VERSION.SDK_INT >= 33) {
                    IRequest iRequest = (IRequest) this.this$0.getRequestQueue().peek();
                    if (iRequest instanceof NotifyRequest) {
                        if (!((NotifyRequest) iRequest).getIsEnable()) {
                            MeshLogger.info("BleMeshManager", "Notifications disabled");
                        } else {
                            MeshLogger.info("BleMeshManager", "Notifications enabled");
                        }
                    } else if (iRequest instanceof IndicateRequest) {
                        if (!((IndicateRequest) iRequest).getIsEnable()) {
                            MeshLogger.info("BleMeshManager", "Indications disabled");
                        } else {
                            MeshLogger.info("BleMeshManager", "Indications enabled");
                        }
                    }
                } else {
                    byte[] value = descriptor.getValue();
                    if (value != null && value.length == 2 && value[1] == 0) {
                        byte b = value[0];
                        if (b == 0) {
                            MeshLogger.info("BleMeshManager", "Notifications and indications disabled");
                        } else if (b == 1) {
                            MeshLogger.info("BleMeshManager", "Notifications enabled");
                        } else if (b == 2) {
                            MeshLogger.info("BleMeshManager", "Indications enabled");
                        }
                    }
                }
            }
        } else {
            if (!(((IRequest) this.this$0.getRequestQueue().peek()) instanceof IndicateRequest)) {
                MeshLogger.error("BleMeshManager", "onDescriptorWrite() failed, status: " + status);
                BleMeshManagerCallbacks bleMeshManagerCallbacks = this.this$0.bleMeshManagerCallbacks;
                String str = this.this$0.deviceMac;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceMac");
                    str = null;
                }
                bleMeshManagerCallbacks.onError(str, "onDescriptorWrite() failed", status);
                return;
            }
            MeshLogger.warn("BleMeshManager", "onDescriptorWrite() failed, status: " + status);
        }
        this.this$0.getRequestQueue().remove();
        this.this$0.isWriting = false;
        this.this$0.scheduleNextRequest();
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onMtuChanged(@NotNull BluetoothGatt gatt, int mtu, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        if (status == 0) {
            if (!this.this$0.isRequestedMtu) {
                this.this$0.isRequestedMtu = true;
                this.this$0.currentMtu = Math.min(185, mtu);
                MeshLogger.info("BleMeshManager", "mtu applying: " + this.this$0.currentMtu);
                if (this.this$0.isDiscoverServices) {
                    this.this$0.scheduleNextRequest();
                    return;
                } else {
                    MeshLogger.info("BleMeshManager", "mtu changed, discover service not ready");
                    return;
                }
            }
            MeshLogger.warn("BleMeshManager", "dump duplicate discover service");
            return;
        }
        this.this$0.postConnectError("mtu request error", status);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onReadRemoteRssi(@Nullable BluetoothGatt gatt, int rssi, int status) {
        BluetoothDevice device;
        super.onReadRemoteRssi(gatt, rssi, status);
        String str = null;
        if (status == 0) {
            MeshLogger.info("BleMeshManager", "device: " + ((gatt == null || (device = gatt.getDevice()) == null) ? null : device.getAddress()) + ", rssi: " + rssi);
            Function1 function1 = this.this$0._rssiResult;
            if (function1 != null) {
                String str2 = this.this$0.deviceMac;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceMac");
                } else {
                    str = str2;
                }
                function1.invoke(new Pair(str, Integer.valueOf(rssi)));
                return;
            }
            return;
        }
        MeshLogger.error("BleMeshManager", "Failed to read rssi: " + status);
        Function1 function12 = this.this$0._rssiResult;
        if (function12 != null) {
            function12.invoke(null);
        }
    }
}
