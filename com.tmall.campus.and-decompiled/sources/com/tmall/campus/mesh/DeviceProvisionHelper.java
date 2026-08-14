package com.tmall.campus.mesh;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import com.mxchip.scanner.MxScan;
import com.mxchip.scanner.bean.MxBluetoothDevice;
import com.mxchip.scanner.callback.MxScanListener;
import com.mxchip.sdk.mesh.MXMesh;
import com.mxchip.sdk.mesh.bean.MeshState;
import com.mxchip.sdk.nordicmesh.transport.ProvisionedMeshNode;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.mesh.bean.ProvisionDeviceInfo;
import com.tmall.campus.mesh.bean.ProvisionedDeviceInfo;
import com.tmall.campus.mesh.bean.ScannedDeviceInfo;
import com.tmall.campus.mesh.constant.MeshError;
import com.tmall.campus.mesh.constant.MeshLightStatistics;
import com.tmall.campus.utils.BaseMapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DeviceProvisionHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b!\u0010\bJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\bJ+\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00040\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/mesh/DeviceProvisionHelper;", "", "Lcom/tmall/campus/mesh/ScanUnProvisionCallback;", "callback", "", "startScanUnprovisionedDevices", "(Lcom/tmall/campus/mesh/ScanUnProvisionCallback;)V", "stopScan", "()V", "Lcom/tmall/campus/mesh/bean/ProvisionDeviceInfo;", "deviceInfo", "Lcom/tmall/campus/mesh/ProvisionResultCallback;", "provisionDeviceWithNoOOB", "(Lcom/tmall/campus/mesh/bean/ProvisionDeviceInfo;Lcom/tmall/campus/mesh/ProvisionResultCallback;)V", "cancelScanTimeout", "", AlipayConstant.SSO_ALIPAY_UUID_KEY, "Lkotlin/Function1;", "Lcom/mxchip/sdk/mesh/bean/MeshState;", "sendProvisionSuccessNotification", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lcom/mxchip/scanner/callback/MxScanListener;", "scanProvisionListener", "Lcom/mxchip/scanner/callback/MxScanListener;", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "scanTimeoutRunnable", "Ljava/lang/Runnable;", "Lcom/tmall/campus/mesh/MeshErrorMapper;", "errorMapper", "Lcom/tmall/campus/mesh/MeshErrorMapper;", "<init>", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SuppressLint({"MissingPermission"})
@SourceDebugExtension({"SMAP\nDeviceProvisionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceProvisionHelper.kt\ncom/tmall/campus/mesh/DeviceProvisionHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,248:1\n1#2:249\n*E\n"})
public final class DeviceProvisionHelper {

    @Nullable
    public static MxScanListener scanProvisionListener;

    @Nullable
    public static Runnable scanTimeoutRunnable;

    @NotNull
    public static final DeviceProvisionHelper INSTANCE = new DeviceProvisionHelper();

    @NotNull
    public static final Handler mainHandler = new Handler(Looper.getMainLooper());

    @NotNull
    public static final MeshErrorMapper errorMapper = new MeshErrorMapper();

    public final void startScanUnprovisionedDevices(@NotNull final ScanUnProvisionCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        MxScanListener mxScanListener = new MxScanListener() { // from class: com.tmall.campus.mesh.DeviceProvisionHelper.startScanUnprovisionedDevices.1
            @Override // com.mxchip.scanner.callback.MxScanListener
            public void onScanResultReceived(@NotNull MxBluetoothDevice mxBluetoothDevice) {
                Intrinsics.checkNotNullParameter(mxBluetoothDevice, "mxBluetoothDevice");
                String uuid = mxBluetoothDevice.getUuid();
                if (uuid != null) {
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    ScanUnProvisionCallback scanUnProvisionCallback = callback;
                    Logger.d$default(Logger.INSTANCE, "MeshProvisionHelper", "发现未配网设备: " + uuid + ", 名称: " + mxBluetoothDevice.getName() + " mac: " + mxBluetoothDevice.getAddress(), null, 4, null);
                    booleanRef2.element = true;
                    Locale locale = Locale.ROOT;
                    String upperCase = uuid.toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    String name = mxBluetoothDevice.getName();
                    if (name == null) {
                        name = "";
                    } else {
                        Intrinsics.checkNotNull(name);
                    }
                    String upperCase2 = mxBluetoothDevice.getAddress().toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                    scanUnProvisionCallback.onDeviceFound(new ScannedDeviceInfo(upperCase, name, upperCase2));
                }
            }
        };
        scanProvisionListener = mxScanListener;
        MxScan.INSTANCE.addScanDataListener(mxScanListener);
        MxScan mxScan = MxScan.INSTANCE;
        mxScan.startScan(CollectionsKt__CollectionsJVMKt.listOf(mxScan.getSERVICE_MESH_PROVISIONING()));
        Runnable runnable = new Runnable() { // from class: com.tmall.campus.mesh.DeviceProvisionHelper$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                DeviceProvisionHelper.startScanUnprovisionedDevices$lambda$1(booleanRef, callback);
            }
        };
        scanTimeoutRunnable = runnable;
        mainHandler.postDelayed(runnable, MeshLightStatistics.INSTANCE.getMESH_SCAN_TIME_OUT());
    }

    public static final void startScanUnprovisionedDevices$lambda$1(Ref.BooleanRef hasFoundDevice, ScanUnProvisionCallback callback) {
        Intrinsics.checkNotNullParameter(hasFoundDevice, "$hasFoundDevice");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Logger.d$default(Logger.INSTANCE, "MeshProvisionHelper", "扫描超时（" + MeshLightStatistics.INSTANCE.getMESH_SCAN_TIME_OUT() + "ms），强制停止扫描，hasFoundDevice=" + hasFoundDevice.element, null, 4, null);
        INSTANCE.stopScan();
        if (hasFoundDevice.element) {
            return;
        }
        callback.onScanFailed(MeshError.PROVISIONING_DEVICE_NOT_FOUND);
    }

    public final void cancelScanTimeout() {
        Runnable runnable = scanTimeoutRunnable;
        if (runnable != null) {
            mainHandler.removeCallbacks(runnable);
        }
        scanTimeoutRunnable = null;
    }

    public final void stopScan() {
        cancelScanTimeout();
        MxScan mxScan = MxScan.INSTANCE;
        mxScan.stopScan();
        MxScanListener mxScanListener = scanProvisionListener;
        if (mxScanListener != null) {
            mxScan.removeScanDataListener(mxScanListener);
        }
        scanProvisionListener = null;
        MXMesh mXMesh = MXMesh.INSTANCE;
        MXMesh.destroyProvisioningData$default(mXMesh, null, 1, null);
        MXMesh.disConnect$default(mXMesh, null, 1, null);
        Logger.d$default(Logger.INSTANCE, "MeshProvisionHelper", "停止扫描", null, 4, null);
    }

    public final void provisionDeviceWithNoOOB(@NotNull final ProvisionDeviceInfo deviceInfo, @NotNull final ProvisionResultCallback callback) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String uuid = deviceInfo.getUuid();
        if (uuid == null || StringsKt__StringsJVMKt.isBlank(uuid)) {
            MeshError meshError = MeshError.PROVISION_EMPTY_UUID;
            callback.onFailed(meshError, meshError.getMessage());
            return;
        }
        String unicastAddress = deviceInfo.getUnicastAddress();
        Integer intOrNull = unicastAddress != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(unicastAddress, 16) : null;
        if (intOrNull == null) {
            MeshError meshError2 = MeshError.PROVISIONING_UNICAST_ADDRESS_IS_NULL;
            callback.onFailed(meshError2, meshError2.getMessage());
            return;
        }
        if (intOrNull.intValue() < 1 || intOrNull.intValue() > 32767) {
            MeshError meshError3 = MeshError.PROVISIONING_UNICAST_ADDRESS_INVALID;
            callback.onFailed(meshError3, meshError3.getMessage());
            return;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        final BluetoothDevice remoteDevice = defaultAdapter != null ? defaultAdapter.getRemoteDevice(deviceInfo.getMacAddress()) : null;
        if (remoteDevice == null) {
            Logger.e$default(Logger.INSTANCE, "MeshProvisionHelper", "根据MAC地址获取BluetoothDevice失败: " + deviceInfo.getMacAddress(), null, 4, null);
            MeshError meshError4 = MeshError.PROVISIONING_GET_DEVICE_FAILED;
            callback.onFailed(meshError4, meshError4.getMessage());
            return;
        }
        Logger.d$default(Logger.INSTANCE, "MeshProvisionHelper", "开始配网设备: " + uuid + "，单播地址: 0x" + Integer.toHexString(intOrNull.intValue()), null, 4, null);
        MXMesh.INSTANCE.setUnprovisionedNodeUnicastAddress(uuid, intOrNull.intValue(), new Function1<MeshState, Unit>() { // from class: com.tmall.campus.mesh.DeviceProvisionHelper.provisionDeviceWithNoOOB.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MeshState meshState) {
                invoke2(meshState);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MeshState setState) {
                Intrinsics.checkNotNullParameter(setState, "setState");
                if (setState == MeshState.SUCCESS) {
                    Logger.d$default(Logger.INSTANCE, "MeshProvisionHelper", "设置单播地址成功，开始 No OOB 配网", null, 4, null);
                    MXMesh mXMesh = MXMesh.INSTANCE;
                    BluetoothDevice bluetoothDevice = remoteDevice;
                    final String str = uuid;
                    final ProvisionResultCallback provisionResultCallback = callback;
                    final ProvisionDeviceInfo provisionDeviceInfo = deviceInfo;
                    mXMesh.startPairByNoOOB(bluetoothDevice, str, new Function1<MeshState, Unit>() { // from class: com.tmall.campus.mesh.DeviceProvisionHelper.provisionDeviceWithNoOOB.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MeshState meshState) {
                            invoke2(meshState);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MeshState pairState) {
                            Intrinsics.checkNotNullParameter(pairState, "pairState");
                            if (pairState == MeshState.SUCCESS) {
                                Logger.d$default(Logger.INSTANCE, "MeshProvisionHelper", "设备配网成功: " + str, null, 4, null);
                                DeviceProvisionHelper deviceProvisionHelper = DeviceProvisionHelper.INSTANCE;
                                final String str2 = str;
                                final ProvisionDeviceInfo provisionDeviceInfo2 = provisionDeviceInfo;
                                final ProvisionResultCallback provisionResultCallback2 = provisionResultCallback;
                                deviceProvisionHelper.sendProvisionSuccessNotification(str2, new Function1<MeshState, Unit>() { // from class: com.tmall.campus.mesh.DeviceProvisionHelper.provisionDeviceWithNoOOB.1.1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(MeshState meshState) {
                                        invoke2(meshState);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull MeshState notifyState) {
                                        Intrinsics.checkNotNullParameter(notifyState, "notifyState");
                                        MXMesh.INSTANCE.destroyProvisioningData(str2);
                                        ArrayList arrayList = null;
                                        if (notifyState == MeshState.SUCCESS) {
                                            MeshUtils meshUtils = MeshUtils.INSTANCE;
                                            String str3 = str2;
                                            List<String> groupAdds = provisionDeviceInfo2.getGroupAdds();
                                            if (groupAdds != null) {
                                                ArrayList arrayList2 = new ArrayList();
                                                for (String str4 : groupAdds) {
                                                    Integer intOrNull2 = str4 != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(str4, 16) : null;
                                                    if (intOrNull2 != null) {
                                                        arrayList2.add(intOrNull2);
                                                    }
                                                }
                                                arrayList = arrayList2;
                                            }
                                            final String str5 = str2;
                                            final ProvisionResultCallback provisionResultCallback3 = provisionResultCallback2;
                                            final ProvisionDeviceInfo provisionDeviceInfo3 = provisionDeviceInfo2;
                                            meshUtils.subscribeGroups(str3, arrayList, new MessageCallback() { // from class: com.tmall.campus.mesh.DeviceProvisionHelper.provisionDeviceWithNoOOB.1.1.1.2
                                                @Override // com.tmall.campus.mesh.MessageCallback
                                                public void onSuccess(@Nullable String response) {
                                                    Unit unit;
                                                    Logger.d$default(Logger.INSTANCE, "MeshProvisionHelper", "onSuccess: 组播地址订阅成功 " + response, null, 4, null);
                                                    ProvisionedMeshNode node = MXMesh.INSTANCE.getNode(str5);
                                                    if (node != null) {
                                                        ProvisionDeviceInfo provisionDeviceInfo4 = provisionDeviceInfo3;
                                                        ProvisionResultCallback provisionResultCallback4 = provisionResultCallback3;
                                                        String uuid2 = node.getUuid();
                                                        Intrinsics.checkNotNullExpressionValue(uuid2, "getUuid(...)");
                                                        String upperCase = uuid2.toUpperCase(Locale.ROOT);
                                                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                                        String name = provisionDeviceInfo4.getName();
                                                        String macAddress = provisionDeviceInfo4.getMacAddress();
                                                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                                        String str6 = String.format("%04X", Arrays.copyOf(new Object[]{Integer.valueOf(node.getUnicastAddress())}, 1));
                                                        Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                                                        provisionResultCallback4.onSuccess(new ProvisionedDeviceInfo(upperCase, name, str6, macAddress, MeshParserUtils.bytesToHex(node.getDeviceKey(), false)));
                                                        unit = Unit.INSTANCE;
                                                    } else {
                                                        unit = null;
                                                    }
                                                    if (unit == null) {
                                                        ProvisionResultCallback provisionResultCallback5 = provisionResultCallback3;
                                                        MeshError meshError5 = MeshError.FAIL;
                                                        provisionResultCallback5.onFailed(meshError5, meshError5.getMessage());
                                                    }
                                                }

                                                @Override // com.tmall.campus.mesh.MessageCallback
                                                public void onFailed(@NotNull MeshError error) {
                                                    Intrinsics.checkNotNullParameter(error, "error");
                                                    Logger.d$default(Logger.INSTANCE, "MeshProvisionHelper", "onFailed: 组播地址订阅失败 " + error, null, 4, null);
                                                    provisionResultCallback3.onFailed(error, error.getMessage());
                                                }
                                            });
                                            return;
                                        }
                                        Logger.w$default(Logger.INSTANCE, "MeshProvisionHelper", "配网成功但通知发送失败，设备: " + str2, null, 4, null);
                                        MeshError meshError5 = (MeshError) BaseMapper.transform$default(DeviceProvisionHelper.errorMapper, notifyState, 0, 2, null);
                                        provisionResultCallback2.onFailed(meshError5, meshError5.getMessage());
                                    }
                                });
                                return;
                            }
                            Logger.e$default(Logger.INSTANCE, "MeshProvisionHelper", "设备配网失败: " + str + "，错误: " + pairState.getMsg(), null, 4, null);
                            MXMesh.INSTANCE.destroyProvisioningData(str);
                            MeshError meshError5 = (MeshError) BaseMapper.transform$default(DeviceProvisionHelper.errorMapper, pairState, 0, 2, null);
                            provisionResultCallback.onFailed(meshError5, meshError5.getMessage());
                        }
                    });
                    return;
                }
                Logger.e$default(Logger.INSTANCE, "MeshProvisionHelper", "设置单播地址失败，设备: " + uuid + "，错误: " + setState.getMsg(), null, 4, null);
                MeshError meshError5 = (MeshError) BaseMapper.transform$default(DeviceProvisionHelper.errorMapper, setState, 0, 2, null);
                callback.onFailed(meshError5, meshError5.getMessage());
            }
        });
    }

    public final void sendProvisionSuccessNotification(final String uuid, final Function1<? super MeshState, Unit> callback) {
        MXMesh.INSTANCE.sendDeviceMessage(uuid, 0, AgooConstants.ACK_BODY_NULL, "1800", (4064 & 16) != 0 ? null : new Function2<MeshState, Map<String, ? extends Object>, Unit>() { // from class: com.tmall.campus.mesh.DeviceProvisionHelper.sendProvisionSuccessNotification.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(MeshState meshState, Map<String, ? extends Object> map) {
                invoke2(meshState, map);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MeshState meshState, @Nullable Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(meshState, "meshState");
                MeshState meshState2 = MeshState.SUCCESS;
                if (meshState == meshState2) {
                    Logger.d$default(Logger.INSTANCE, "MeshProvisionHelper", "配网成功通知已发送至设备: " + uuid, null, 4, null);
                    callback.invoke(meshState2);
                    return;
                }
                Logger.e$default(Logger.INSTANCE, "MeshProvisionHelper", "配网成功通知发送失败，设备: " + uuid + "，错误: " + meshState.getMsg(), null, 4, null);
                callback.invoke(meshState);
            }
        }, (4064 & 32) != 0 ? false : false, (4064 & 64) != 0 ? false : false, (4064 & 128) != 0 ? 3000L : 0L, (4064 & 256) != 0 ? null : null, (4064 & 512) != 0 ? null : null, (4064 & 1024) != 0, (4064 & 2048) != 0 ? false : false);
    }
}
