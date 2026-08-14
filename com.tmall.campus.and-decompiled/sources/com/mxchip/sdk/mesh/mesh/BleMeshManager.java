package com.mxchip.sdk.mesh.mesh;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.content.Context;
import android.os.Build;
import com.kuaishou.weapon.p887p0.C13009t;
import com.mxchip.sdk.mesh.bean.MeshState;
import com.mxchip.sdk.mesh.mesh.data.IRequest;
import com.mxchip.sdk.mesh.mesh.data.IndicateRequest;
import com.mxchip.sdk.mesh.mesh.data.NotifyRequest;
import com.mxchip.sdk.mesh.mesh.data.WriteMeshRequest;
import com.mxchip.sdk.mesh.mesh.data.WriteRequest;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.dinamicx_v4.animation.util.DXAnimationSpecFactory;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BleMeshManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000\u0091\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001V\b\u0001\u0018\u0000 _2\u00020\u0001:\u0001_B\u0017\u0012\u0006\u00109\u001a\u000208\u0012\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b]\u0010^J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010$J'\u0010'\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010$J\u0015\u0010*\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b*\u0010\u0012J\r\u0010+\u001a\u00020\u000b¢\u0006\u0004\b+\u0010,J\u0015\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u00020%¢\u0006\u0004\b2\u00103J\r\u00105\u001a\u000204¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0006¢\u0006\u0004\b7\u0010$R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010>\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010@\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010?R\u0018\u0010A\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010E\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010G\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010I\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010JR\u0016\u0010L\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010JR\u0016\u0010M\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010JR\u0016\u0010N\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010JR\u0016\u0010O\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010JR!\u0010U\u001a\b\u0012\u0004\u0012\u00020-0P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0014\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR2\u0010[\u001a\u001e\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b\u0018\u00010Z\u0012\u0004\u0012\u00020\u0006\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006`"}, m86443d2 = {"Lcom/mxchip/sdk/mesh/mesh/BleMeshManager;", "", "Ljava/lang/Runnable;", C13009t.f54750k, "", DXAnimationSpecFactory.DELAY_MILLIS, "", "postDelayed", "(Ljava/lang/Runnable;J)V", "", "msg", "", "code", "postConnectError", "(Ljava/lang/String;I)V", "Landroid/bluetooth/BluetoothDevice;", "device", "internalConnect", "(Landroid/bluetooth/BluetoothDevice;)V", "Landroid/bluetooth/BluetoothGatt;", "gatt", "Ljava/util/UUID;", "service", DXBindingXConstant.PROPERTY, "requiredProperty", "internalEnableService", "(Landroid/bluetooth/BluetoothGatt;Ljava/util/UUID;Ljava/util/UUID;I)V", "internalDisableService", "getServiceTypeString", "(I)Ljava/lang/String;", "Landroid/bluetooth/BluetoothGattCharacteristic;", "characteristic", "Landroid/bluetooth/BluetoothGattDescriptor;", "getCccd", "(Landroid/bluetooth/BluetoothGattCharacteristic;I)Landroid/bluetooth/BluetoothGattDescriptor;", "scheduleNextRequest", "()V", "", "data", "writing", "(Landroid/bluetooth/BluetoothGatt;Landroid/bluetooth/BluetoothGattCharacteristic;[B)V", "innerCloseGatt", "connect", "getMaximumPacketSize", "()I", "Lcom/mxchip/sdk/mesh/mesh/data/IRequest;", "request", "setOtherService", "(Lcom/mxchip/sdk/mesh/mesh/data/IRequest;)V", "payload", "sendData", "([B)V", "", "isDeviceReady", "()Z", "closeGatt", "Landroid/content/Context;", "mContext", "Landroid/content/Context;", "Lcom/mxchip/sdk/mesh/mesh/BleMeshManagerCallbacks;", "bleMeshManagerCallbacks", "Lcom/mxchip/sdk/mesh/mesh/BleMeshManagerCallbacks;", "mMeshProvisioningDataInCharacteristic", "Landroid/bluetooth/BluetoothGattCharacteristic;", "mMeshProxyDataInCharacteristic", "mBluetoothDevice", "Landroid/bluetooth/BluetoothDevice;", "deviceMac", "Ljava/lang/String;", "mBluetoothGatt", "Landroid/bluetooth/BluetoothGatt;", "currentMtu", "I", "mIsDeviceReady", "Z", "handlerStopConnect", "connected", "isDiscoverServices", "isRequestedMtu", "isWriting", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "requestQueue$delegate", "Lkotlin/Lazy;", "getRequestQueue", "()Ljava/util/concurrent/ConcurrentLinkedQueue;", "requestQueue", "com/mxchip/sdk/mesh/mesh/BleMeshManager$gattCallback$1", "gattCallback", "Lcom/mxchip/sdk/mesh/mesh/BleMeshManager$gattCallback$1;", "Lkotlin/Function1;", "Lkotlin/Pair;", "_rssiResult", "Lkotlin/jvm/functions/Function1;", "<init>", "(Landroid/content/Context;Lcom/mxchip/sdk/mesh/mesh/BleMeshManagerCallbacks;)V", "Companion", "lib-mesh_release"}, m86444k = 1, m86445mv = {1, 8, 0})
@SuppressLint({"MissingPermission"})
public final class BleMeshManager {
    public static final UUID CLIENT_CHARACTERISTIC_CONFIG_DESCRIPTOR_UUID;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final UUID MESH_PROVISIONING_DATA_IN;

    @NotNull
    public static final UUID MESH_PROVISIONING_DATA_OUT;

    @NotNull
    public static final UUID MESH_PROVISIONING_UUID;
    public static final UUID MESH_PROXY_DATA_IN;
    public static final UUID MESH_PROXY_DATA_OUT;

    @NotNull
    public static final UUID MESH_PROXY_UUID;

    @Nullable
    public Function1<? super Pair<String, Integer>, Unit> _rssiResult;

    @NotNull
    public final BleMeshManagerCallbacks bleMeshManagerCallbacks;
    public boolean connected;
    public int currentMtu;
    public String deviceMac;

    @NotNull
    public final BleMeshManager$gattCallback$1 gattCallback;
    public boolean handlerStopConnect;
    public boolean isDiscoverServices;
    public boolean isRequestedMtu;
    public boolean isWriting;

    @Nullable
    public BluetoothDevice mBluetoothDevice;

    @Nullable
    public BluetoothGatt mBluetoothGatt;

    @NotNull
    public final Context mContext;
    public boolean mIsDeviceReady;

    @Nullable
    public BluetoothGattCharacteristic mMeshProvisioningDataInCharacteristic;

    @Nullable
    public BluetoothGattCharacteristic mMeshProxyDataInCharacteristic;

    /* JADX INFO: renamed from: requestQueue$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy requestQueue;

    public BleMeshManager(@NotNull Context mContext, @NotNull BleMeshManagerCallbacks bleMeshManagerCallbacks) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(bleMeshManagerCallbacks, "bleMeshManagerCallbacks");
        this.mContext = mContext;
        this.bleMeshManagerCallbacks = bleMeshManagerCallbacks;
        this.currentMtu = 128;
        this.requestQueue = LazyKt__LazyJVMKt.lazy(new Function0<ConcurrentLinkedQueue<IRequest>>() { // from class: com.mxchip.sdk.mesh.mesh.BleMeshManager$requestQueue$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ConcurrentLinkedQueue<IRequest> invoke() {
                return new ConcurrentLinkedQueue<>();
            }
        });
        this.gattCallback = new BleMeshManager$gattCallback$1(this);
    }

    /* JADX INFO: compiled from: BleMeshManager.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u000e\u0010\u000f\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/mxchip/sdk/mesh/mesh/BleMeshManager$Companion;", "", "()V", "CLIENT_CHARACTERISTIC_CONFIG_DESCRIPTOR_UUID", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "MESH_PROVISIONING_DATA_IN", "MESH_PROVISIONING_DATA_OUT", "MESH_PROVISIONING_UUID", "getMESH_PROVISIONING_UUID", "()Ljava/util/UUID;", "MESH_PROXY_DATA_IN", "MESH_PROXY_DATA_OUT", "MESH_PROXY_UUID", "getMESH_PROXY_UUID", "MTU_SIZE_DEFAULT", "", "MTU_SIZE_MAX", "TAG", "", "lib-mesh_release"}, m86444k = 1, m86445mv = {1, 8, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final UUID getMESH_PROVISIONING_UUID() {
            return BleMeshManager.MESH_PROVISIONING_UUID;
        }

        @NotNull
        public final UUID getMESH_PROXY_UUID() {
            return BleMeshManager.MESH_PROXY_UUID;
        }
    }

    static {
        UUID uuidFromString = UUID.fromString("00001827-0000-1000-8000-00805F9B34FB");
        Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(\"00001827-0000-1000-8000-00805F9B34FB\")");
        MESH_PROVISIONING_UUID = uuidFromString;
        UUID uuidFromString2 = UUID.fromString("00002ADB-0000-1000-8000-00805F9B34FB");
        Intrinsics.checkNotNullExpressionValue(uuidFromString2, "fromString(\"00002ADB-0000-1000-8000-00805F9B34FB\")");
        MESH_PROVISIONING_DATA_IN = uuidFromString2;
        UUID uuidFromString3 = UUID.fromString("00002ADC-0000-1000-8000-00805F9B34FB");
        Intrinsics.checkNotNullExpressionValue(uuidFromString3, "fromString(\"00002ADC-0000-1000-8000-00805F9B34FB\")");
        MESH_PROVISIONING_DATA_OUT = uuidFromString3;
        UUID uuidFromString4 = UUID.fromString("00001828-0000-1000-8000-00805F9B34FB");
        Intrinsics.checkNotNullExpressionValue(uuidFromString4, "fromString(\"00001828-0000-1000-8000-00805F9B34FB\")");
        MESH_PROXY_UUID = uuidFromString4;
        MESH_PROXY_DATA_IN = UUID.fromString("00002ADD-0000-1000-8000-00805F9B34FB");
        MESH_PROXY_DATA_OUT = UUID.fromString("00002ADE-0000-1000-8000-00805F9B34FB");
        CLIENT_CHARACTERISTIC_CONFIG_DESCRIPTOR_UUID = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");
    }

    public final ConcurrentLinkedQueue<IRequest> getRequestQueue() {
        return (ConcurrentLinkedQueue) this.requestQueue.getValue();
    }

    public final void postDelayed(final Runnable r, long delayMillis) {
        new Timer().schedule(new TimerTask() { // from class: com.mxchip.sdk.mesh.mesh.BleMeshManager.postDelayed.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                r.run();
            }
        }, delayMillis);
    }

    public final void connect(@NotNull BluetoothDevice device) {
        Intrinsics.checkNotNullParameter(device, "device");
        this.handlerStopConnect = false;
        this.mBluetoothDevice = device;
        String address = device.getAddress();
        if (address == null) {
            address = "";
        }
        this.deviceMac = address;
        postDelayed(new Runnable() { // from class: com.mxchip.sdk.mesh.mesh.BleMeshManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                BleMeshManager.connect$lambda$0(this.f$0);
            }
        }, 10000L);
        internalConnect(device);
    }

    public static final void connect$lambda$0(BleMeshManager this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.connected || this$0.handlerStopConnect) {
            return;
        }
        this$0.handlerStopConnect = true;
        this$0.postConnectError("connect timeout", MeshState.TIME_OUT.getCode());
    }

    public final void postConnectError(String msg, int code) {
        innerCloseGatt();
        BleMeshManagerCallbacks bleMeshManagerCallbacks = this.bleMeshManagerCallbacks;
        String str = this.deviceMac;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceMac");
            str = null;
        }
        bleMeshManagerCallbacks.onError(str, msg, code);
    }

    public final void internalConnect(BluetoothDevice device) {
        this.connected = false;
        this.isDiscoverServices = false;
        this.isRequestedMtu = false;
        this.isWriting = false;
        this.mIsDeviceReady = false;
        getRequestQueue().clear();
        if (this.mBluetoothGatt != null) {
            MeshLogger.debug("BleMeshManager", "gatt.close()");
            try {
                BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
                if (bluetoothGatt != null) {
                    bluetoothGatt.close();
                }
                this.mBluetoothGatt = null;
                MeshLogger.debug("BleMeshManager", "wait(200)");
                Thread.sleep(200L);
            } catch (Throwable unused) {
            }
        }
        MeshLogger.info("BleMeshManager", "Connecting...");
        this.mBluetoothGatt = device.connectGatt(this.mContext, false, this.gattCallback, 2);
    }

    public final int getMaximumPacketSize() {
        return this.currentMtu - 3;
    }

    public final void internalEnableService(BluetoothGatt gatt, UUID service, UUID property, int requiredProperty) {
        byte[] bArr;
        BluetoothGattService service2 = gatt.getService(service);
        if (service2 == null) {
            MeshLogger.error("BleMeshManager", "Enable " + getServiceTypeString(requiredProperty) + ", service(" + service + ") is null");
            this.isWriting = false;
            return;
        }
        BluetoothGattCharacteristic characteristic = service2.getCharacteristic(property);
        if (characteristic == null) {
            MeshLogger.error("BleMeshManager", "Enable " + getServiceTypeString(requiredProperty) + "(" + property + ") is null");
            this.isWriting = false;
            return;
        }
        BluetoothGattDescriptor cccd = getCccd(characteristic, requiredProperty);
        if (cccd == null) {
            MeshLogger.error("BleMeshManager", "Enable " + getServiceTypeString(requiredProperty) + ", cccd is null");
            this.isWriting = false;
            return;
        }
        gatt.setCharacteristicNotification(characteristic, true);
        MeshLogger.info("BleMeshManager", "Enabling " + getServiceTypeString(requiredProperty) + " for " + property);
        if (requiredProperty == 32) {
            bArr = BluetoothGattDescriptor.ENABLE_INDICATION_VALUE;
        } else {
            bArr = BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            gatt.writeDescriptor(cccd, bArr);
        } else {
            cccd.setValue(bArr);
            gatt.writeDescriptor(cccd);
        }
    }

    public final void internalDisableService(BluetoothGatt gatt, UUID service, UUID property, int requiredProperty) {
        BluetoothGattService service2 = gatt.getService(service);
        if (service2 == null) {
            MeshLogger.error("BleMeshManager", "Disable " + getServiceTypeString(requiredProperty) + ", service(" + service + ") is null");
            this.isWriting = false;
            return;
        }
        BluetoothGattCharacteristic characteristic = service2.getCharacteristic(property);
        if (characteristic == null) {
            MeshLogger.error("BleMeshManager", "Disable " + getServiceTypeString(requiredProperty) + "(" + property + ") is null");
            this.isWriting = false;
            return;
        }
        BluetoothGattDescriptor cccd = getCccd(characteristic, requiredProperty);
        if (cccd == null) {
            MeshLogger.error("BleMeshManager", "Disable " + getServiceTypeString(requiredProperty) + ", cccd is null");
            this.isWriting = false;
            return;
        }
        try {
            gatt.setCharacteristicNotification(characteristic, false);
            MeshLogger.info("BleMeshManager", "Disabling " + getServiceTypeString(requiredProperty) + " for " + property);
            if (Build.VERSION.SDK_INT >= 33) {
                gatt.writeDescriptor(cccd, BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE);
            } else {
                cccd.setValue(BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE);
                gatt.writeDescriptor(cccd);
            }
        } catch (SecurityException e) {
            MeshLogger.error("BleMeshManager", "Disable " + getServiceTypeString(requiredProperty) + " error, " + e.getMessage());
            this.isWriting = false;
        }
    }

    public final String getServiceTypeString(int requiredProperty) {
        return requiredProperty == 32 ? "indicate" : AgooConstants.MESSAGE_NOTIFICATION;
    }

    public final BluetoothGattDescriptor getCccd(BluetoothGattCharacteristic characteristic, int requiredProperty) {
        if (characteristic == null || (requiredProperty & characteristic.getProperties()) == 0) {
            return null;
        }
        return characteristic.getDescriptor(CLIENT_CHARACTERISTIC_CONFIG_DESCRIPTOR_UUID);
    }

    public final void scheduleNextRequest() {
        BluetoothGatt bluetoothGatt;
        BluetoothGattCharacteristic bluetoothGattCharacteristic;
        if (this.isWriting || (bluetoothGatt = this.mBluetoothGatt) == null) {
            return;
        }
        IRequest iRequestPeek = getRequestQueue().peek();
        if (iRequestPeek == null) {
            if (this.mIsDeviceReady) {
                return;
            }
            this.mIsDeviceReady = true;
            BleMeshManagerCallbacks bleMeshManagerCallbacks = this.bleMeshManagerCallbacks;
            String str = this.deviceMac;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceMac");
                str = null;
            }
            bleMeshManagerCallbacks.onDeviceReady(str);
            return;
        }
        this.isWriting = true;
        if (iRequestPeek instanceof NotifyRequest) {
            NotifyRequest notifyRequest = (NotifyRequest) iRequestPeek;
            if (notifyRequest.getIsEnable()) {
                internalEnableService(bluetoothGatt, notifyRequest.getServiceUUID(), notifyRequest.getNotifyUUID(), 16);
                return;
            } else {
                internalDisableService(bluetoothGatt, notifyRequest.getServiceUUID(), notifyRequest.getNotifyUUID(), 16);
                return;
            }
        }
        if (iRequestPeek instanceof IndicateRequest) {
            IndicateRequest indicateRequest = (IndicateRequest) iRequestPeek;
            if (indicateRequest.getIsEnable()) {
                internalEnableService(bluetoothGatt, indicateRequest.getServiceUUID(), indicateRequest.getIndicateUUID(), 32);
                return;
            } else {
                internalDisableService(bluetoothGatt, indicateRequest.getServiceUUID(), indicateRequest.getIndicateUUID(), 32);
                return;
            }
        }
        if (iRequestPeek instanceof WriteMeshRequest) {
            byte[] date = ((WriteMeshRequest) iRequestPeek).getDate();
            if (date[0] == 3) {
                bluetoothGattCharacteristic = this.mMeshProvisioningDataInCharacteristic;
            } else {
                bluetoothGattCharacteristic = this.mMeshProxyDataInCharacteristic;
            }
            if (bluetoothGattCharacteristic == null) {
                MeshLogger.error("BleMeshManager", "writeCharacteristic is null");
                this.isWriting = false;
                return;
            } else {
                writing(bluetoothGatt, bluetoothGattCharacteristic, date);
                return;
            }
        }
        if (iRequestPeek instanceof WriteRequest) {
            WriteRequest writeRequest = (WriteRequest) iRequestPeek;
            BluetoothGattCharacteristic characteristic = bluetoothGatt.getService(writeRequest.getServiceUUID()).getCharacteristic(writeRequest.getWriteUUID());
            if (characteristic == null) {
                MeshLogger.error("BleMeshManager", "writeCharacteristic is null");
                this.isWriting = false;
                return;
            } else {
                writing(bluetoothGatt, characteristic, writeRequest.getData());
                return;
            }
        }
        this.isWriting = false;
        scheduleNextRequest();
    }

    public final void writing(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, byte[] data) {
        if (Build.VERSION.SDK_INT >= 33) {
            gatt.writeCharacteristic(characteristic, data, 1);
        } else {
            characteristic.setValue(data);
            gatt.writeCharacteristic(characteristic);
        }
    }

    public final void setOtherService(@NotNull IRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        getRequestQueue().add(request);
        scheduleNextRequest();
    }

    public final void sendData(@NotNull byte[] payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (!this.mIsDeviceReady) {
            MeshLogger.error("BleMeshManager", "sendData() device not ready");
        } else {
            getRequestQueue().add(new WriteMeshRequest(payload));
            scheduleNextRequest();
        }
    }

    /* JADX INFO: renamed from: isDeviceReady, reason: from getter */
    public final boolean getMIsDeviceReady() {
        return this.mIsDeviceReady;
    }

    public final void closeGatt() {
        this.handlerStopConnect = true;
        innerCloseGatt();
    }

    public final void innerCloseGatt() {
        this.mIsDeviceReady = false;
        this.currentMtu = 128;
        BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
        if (bluetoothGatt != null) {
            bluetoothGatt.close();
        }
        getRequestQueue().clear();
        this.mMeshProvisioningDataInCharacteristic = null;
        this.mMeshProxyDataInCharacteristic = null;
        this.mBluetoothGatt = null;
    }
}
