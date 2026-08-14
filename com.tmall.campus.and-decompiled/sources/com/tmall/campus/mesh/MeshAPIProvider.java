package com.tmall.campus.mesh;

import android.bluetooth.BluetoothAdapter;
import android.location.LocationManager;
import androidx.core.content.ContextCompat;
import com.alibaba.fastjson.JSON;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.kuaishou.weapon.p887p0.C12995g;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.mesh.bean.LightStatus;
import com.tmall.campus.mesh.bean.MeshConfig;
import com.tmall.campus.mesh.bean.ProvisionDeviceInfo;
import com.tmall.campus.mesh.bean.ProvisionedDeviceInfo;
import com.tmall.campus.mesh.bean.ScannedDeviceInfo;
import com.tmall.campus.mesh.constant.MeshError;
import com.tmall.campus.mesh.constant.MeshLightStatistics;
import com.tmall.campus.mesh.control.DeviceMessageBuilder;
import com.tmall.campus.mesh.control.DeviceMessageSender;
import com.tmall.campus.mesh.plugin.LightStatusJSCallback;
import com.tmall.campus.mesh.plugin.MeshJSBErrorCode;
import com.tmall.campus.mesh.plugin.OperationJSCallback;
import com.tmall.campus.mesh.plugin.ProvisionJSCallback;
import com.tmall.campus.mesh.plugin.ProxyConnectJSCallback;
import com.tmall.campus.mesh.plugin.ScanProvisioningJSCallback;
import com.tmall.campus.utils.AppInfo;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MeshAPIProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 22\u00020\u0001:\u00012B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\bJ\u0016\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J,\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0015J\b\u0010\u0017\u001a\u00020\u0011H\u0002JT\u0010\u0018\u001a\u00020\b2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\b0\u001a2\u0014\u0010\u001c\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\b0\u001a2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u001a2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0 H\u0002J/\u0010!\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020#2\u0006\u0010\t\u001a\u00020%¢\u0006\u0002\u0010&J/\u0010'\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010(\u001a\u00020#2\u0006\u0010\t\u001a\u00020%¢\u0006\u0002\u0010&J3\u0010)\u001a\u00020\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020%¢\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020.2\u0006\u0010\t\u001a\u00020/J\u000e\u00100\u001a\u00020\b2\u0006\u0010\t\u001a\u000201R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, m86443d2 = {"Lcom/tmall/campus/mesh/MeshAPIProvider;", "", "()V", "btAdapter", "Landroid/bluetooth/BluetoothAdapter;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "connectProxy", "", "callback", "Lcom/tmall/campus/mesh/plugin/ProxyConnectJSCallback;", "disconnect", "getLightStatus", AlipayConstant.SSO_ALIPAY_UUID_KEY, "", "Lcom/tmall/campus/mesh/plugin/LightStatusJSCallback;", "hasLocationPermission", "", "importConfig", WeexContainerFragment.KEY_CONFIG, "Lcom/tmall/campus/mesh/bean/MeshConfig;", "Lkotlin/Function2;", "Lcom/tmall/campus/mesh/plugin/MeshJSBErrorCode;", "isLocationEnabled", "sendWithTimeout", "send", "Lkotlin/Function1;", "Lcom/tmall/campus/mesh/MessageCallback;", "onSuccess", "onFailed", "Lcom/tmall/campus/mesh/constant/MeshError;", "onTimeout", "Lkotlin/Function0;", "setBrightness", "groupAdd", "", "brightness", "Lcom/tmall/campus/mesh/plugin/OperationJSCallback;", "(Ljava/lang/String;Ljava/lang/Integer;ILcom/tmall/campus/mesh/plugin/OperationJSCallback;)V", "setColorTemp", "colorTemp", "setOnOff", "isOn", "(Ljava/lang/String;Ljava/lang/Integer;ZLcom/tmall/campus/mesh/plugin/OperationJSCallback;)V", "startProvision", "deviceInfo", "Lcom/tmall/campus/mesh/bean/ProvisionDeviceInfo;", "Lcom/tmall/campus/mesh/plugin/ProvisionJSCallback;", "startScanUnprovisionedDevice", "Lcom/tmall/campus/mesh/plugin/ScanProvisioningJSCallback;", "Companion", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MeshAPIProvider {

    @NotNull
    public final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default(null, 1, null)));

    @Nullable
    public BluetoothAdapter btAdapter = BluetoothAdapter.getDefaultAdapter();

    public final void importConfig(@NotNull MeshConfig config, @Nullable final Function2<? super Boolean, ? super MeshJSBErrorCode, Unit> callback) {
        Intrinsics.checkNotNullParameter(config, "config");
        MeshInitHelper.INSTANCE.initMeshNetwork(config, new Function2<Boolean, MeshError, Unit>() { // from class: com.tmall.campus.mesh.MeshAPIProvider.importConfig.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(Boolean bool, MeshError meshError) {
                invoke(bool.booleanValue(), meshError);
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z, @NotNull MeshError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                if (z) {
                    Function2<Boolean, MeshJSBErrorCode, Unit> function2 = callback;
                    if (function2 != null) {
                        function2.mo86887invoke(Boolean.TRUE, MeshJSBErrorCode.SUCCESS);
                        return;
                    }
                    return;
                }
                Function2<Boolean, MeshJSBErrorCode, Unit> function22 = callback;
                if (function22 != null) {
                    function22.mo86887invoke(Boolean.FALSE, MeshJSBErrorCode.CONFIG_IMPORT_FAILED);
                }
            }
        });
    }

    public final void startScanUnprovisionedDevice(@NotNull final ScanProvisioningJSCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BluetoothAdapter bluetoothAdapter = this.btAdapter;
        if (bluetoothAdapter == null) {
            MeshLogger.INSTANCE.report("scan", 6030, false, "扫描结果", "error=设备不支持蓝牙");
            callback.onScanFailed(MeshJSBErrorCode.DEVICE_NOT_SUPPORT);
            return;
        }
        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled()) {
            MeshLogger.INSTANCE.report("scan", 6030, false, "扫描结果", "error=蓝牙未开启");
            callback.onScanFailed(MeshJSBErrorCode.BLUETOOTH_DISABLED);
        } else if (!hasLocationPermission()) {
            MeshLogger.INSTANCE.report("scan", 6030, false, "扫描结果", "error=缺少定位权限");
            callback.onScanFailed(MeshJSBErrorCode.LOCATION_PERMISSION_DENIED);
        } else if (!isLocationEnabled()) {
            MeshLogger.INSTANCE.report("scan", 6030, false, "扫描结果", "error=位置服务未开启");
            callback.onScanFailed(MeshJSBErrorCode.LOCATION_SERVICE_DISABLED);
        } else {
            DeviceProvisionHelper.INSTANCE.startScanUnprovisionedDevices(new ScanUnProvisionCallback() { // from class: com.tmall.campus.mesh.MeshAPIProvider.startScanUnprovisionedDevice.1
                @Override // com.tmall.campus.mesh.ScanUnProvisionCallback
                public void onDeviceFound(@NotNull ScannedDeviceInfo device) {
                    Intrinsics.checkNotNullParameter(device, "device");
                    callback.onDeviceFound(device);
                }

                @Override // com.tmall.campus.mesh.ScanUnProvisionCallback
                public void onScanFailed(@NotNull MeshError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    MeshLogger.INSTANCE.report("scan", 6030, false, "扫描结果", "count=0", "error=" + error.name());
                    callback.onScanFailed(MeshJSBErrorCode.PROVISIONING_DEVICE_NOT_FOUND);
                }
            });
        }
    }

    public final void startProvision(@NotNull ProvisionDeviceInfo deviceInfo, @NotNull final ProvisionJSCallback callback) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        DeviceProvisionHelper.INSTANCE.provisionDeviceWithNoOOB(deviceInfo, new ProvisionResultCallback() { // from class: com.tmall.campus.mesh.MeshAPIProvider.startProvision.1

            /* JADX INFO: renamed from: com.tmall.campus.mesh.MeshAPIProvider$startProvision$1$WhenMappings */
            /* JADX INFO: compiled from: MeshAPIProvider.kt */
            @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[MeshError.values().length];
                    try {
                        iArr[MeshError.PROVISIONING_DEVICE_NOT_FOUND.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.tmall.campus.mesh.ProvisionResultCallback
            public void onSuccess(@NotNull ProvisionedDeviceInfo provisionedDeviceInfo) {
                Intrinsics.checkNotNullParameter(provisionedDeviceInfo, "provisionedDeviceInfo");
                MeshLogger meshLogger = MeshLogger.INSTANCE;
                String[] strArr = new String[2];
                strArr[0] = "配网";
                StringBuilder sb = new StringBuilder();
                sb.append("uuid=");
                sb.append(provisionedDeviceInfo.getUuid());
                sb.append(",addr=");
                sb.append(provisionedDeviceInfo.getUnicastAddress());
                sb.append(",info=");
                String jSONString = JSON.toJSONString(provisionedDeviceInfo);
                if (jSONString == null) {
                    jSONString = "";
                }
                sb.append(jSONString);
                strArr[1] = sb.toString();
                meshLogger.report("provision", 6040, true, strArr);
                callback.onProvisionSuccess(provisionedDeviceInfo);
                DeviceProvisionHelper.INSTANCE.stopScan();
            }

            @Override // com.tmall.campus.mesh.ProvisionResultCallback
            public void onFailed(@NotNull MeshError error, @NotNull String message) {
                MeshJSBErrorCode meshJSBErrorCode;
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(message, "message");
                if (WhenMappings.$EnumSwitchMapping$0[error.ordinal()] == 1) {
                    meshJSBErrorCode = MeshJSBErrorCode.PROVISIONING_DEVICE_NOT_FOUND;
                } else {
                    meshJSBErrorCode = MeshJSBErrorCode.PROVISIONING_FAILED;
                }
                MeshLogger.INSTANCE.report("provision", 6040, false, "配网", "error=" + error.name() + ' ' + message);
                callback.onProvisionFailed(meshJSBErrorCode);
                DeviceProvisionHelper.INSTANCE.stopScan();
            }
        });
    }

    public final boolean hasLocationPermission() {
        return ContextCompat.checkSelfPermission(AppInfo.INSTANCE.getApplication(), C12995g.f54646g) == 0;
    }

    public final boolean isLocationEnabled() {
        Object systemService = AppInfo.INSTANCE.getApplication().getSystemService("location");
        LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        if (locationManager == null) {
            return false;
        }
        return locationManager.isProviderEnabled(GeocodeSearch.GPS) || locationManager.isProviderEnabled("network");
    }

    public final void connectProxy(@NotNull final ProxyConnectJSCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append("connectProxy 代理节点连接状态: ");
        MeshProxyHelper meshProxyHelper = MeshProxyHelper.INSTANCE;
        sb.append(meshProxyHelper.isConnected());
        Logger.d$default(logger, "MeshAPIProvider", sb.toString(), null, 4, null);
        if (meshProxyHelper.isConnected()) {
            callback.onConnected();
            return;
        }
        BluetoothAdapter bluetoothAdapter = this.btAdapter;
        if (bluetoothAdapter == null) {
            MeshLogger.INSTANCE.report("scan", 6030, false, "扫描结果", "error=设备不支持蓝牙");
            callback.onConnectFailed(MeshJSBErrorCode.DEVICE_NOT_SUPPORT);
            return;
        }
        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled()) {
            MeshLogger.INSTANCE.report("scan", 6030, false, "扫描结果", "error=蓝牙未开启");
            callback.onConnectFailed(MeshJSBErrorCode.BLUETOOTH_DISABLED);
        } else if (!hasLocationPermission()) {
            MeshLogger.INSTANCE.report("scan", 6030, false, "扫描结果", "error=缺少定位权限");
            callback.onConnectFailed(MeshJSBErrorCode.LOCATION_PERMISSION_DENIED);
        } else if (!isLocationEnabled()) {
            MeshLogger.INSTANCE.report("scan", 6030, false, "扫描结果", "error=位置服务未开启");
            callback.onConnectFailed(MeshJSBErrorCode.LOCATION_SERVICE_DISABLED);
        } else {
            meshProxyHelper.scanAndConnectProxy(new ProxyConnectCallback() { // from class: com.tmall.campus.mesh.MeshAPIProvider.connectProxy.1

                /* JADX INFO: renamed from: com.tmall.campus.mesh.MeshAPIProvider$connectProxy$1$WhenMappings */
                /* JADX INFO: compiled from: MeshAPIProvider.kt */
                @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[MeshError.values().length];
                        try {
                            iArr[MeshError.PROVISIONED_DEVICE_NOT_FOUND.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // com.tmall.campus.mesh.ProxyConnectCallback
                public void onConnected() {
                    callback.onConnected();
                }

                @Override // com.tmall.campus.mesh.ProxyConnectCallback
                public void onDisconnected(@NotNull MeshError error) {
                    MeshJSBErrorCode meshJSBErrorCode;
                    Intrinsics.checkNotNullParameter(error, "error");
                    if (WhenMappings.$EnumSwitchMapping$0[error.ordinal()] == 1) {
                        meshJSBErrorCode = MeshJSBErrorCode.PROVISIONED_DEVICE_NOT_FOUND;
                    } else {
                        meshJSBErrorCode = MeshJSBErrorCode.PROXY_CONNECT_FAILED;
                    }
                    MeshLogger.INSTANCE.report("connect", 6020, false, "连接断开", "error=" + error.name());
                    callback.onConnectFailed(meshJSBErrorCode);
                }

                @Override // com.tmall.campus.mesh.ProxyConnectCallback
                public void onScanTimeout() {
                    MeshLogger.INSTANCE.report("scan", 6030, false, "扫描结果", "count=0", "error=扫描代理节点超时");
                    callback.onConnectFailed(MeshJSBErrorCode.PROVISIONED_DEVICE_NOT_FOUND);
                }

                @Override // com.tmall.campus.mesh.ProxyConnectCallback
                public void onConnectTimeout() {
                    MeshLogger.INSTANCE.report("connect", 6020, false, "连接断开", "error=连接超时");
                    callback.onConnectFailed(MeshJSBErrorCode.PROXY_CONNECT_FAILED);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.mesh.MeshAPIProvider$sendWithTimeout$1 */
    /* JADX INFO: compiled from: MeshAPIProvider.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.mesh.MeshAPIProvider$sendWithTimeout$1", m86453f = "MeshAPIProvider.kt", m86454i = {}, m86455l = {208}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nMeshAPIProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeshAPIProvider.kt\ncom/tmall/campus/mesh/MeshAPIProvider$sendWithTimeout$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,387:1\n1#2:388\n*E\n"})
    public static final class C224431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<MeshError, Unit> $onFailed;
        final /* synthetic */ Function1<String, Unit> $onSuccess;
        final /* synthetic */ Function0<Unit> $onTimeout;
        final /* synthetic */ Function1<MessageCallback, Unit> $send;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C224431(Function0<Unit> function0, Function1<? super String, Unit> function1, Function1<? super MeshError, Unit> function12, Function1<? super MessageCallback, Unit> function13, Continuation<? super C224431> continuation) {
            super(2, continuation);
            this.$onTimeout = function0;
            this.$onSuccess = function1;
            this.$onFailed = function12;
            this.$send = function13;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224431(this.$onTimeout, this.$onSuccess, this.$onFailed, this.$send, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224431) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String message;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long control_timeout_ms = MeshLightStatistics.INSTANCE.getCONTROL_TIMEOUT_MS();
                MeshAPIProvider$sendWithTimeout$1$result$1 meshAPIProvider$sendWithTimeout$1$result$1 = new MeshAPIProvider$sendWithTimeout$1$result$1(this.$send, null);
                this.label = 1;
                obj = TimeoutKt.withTimeoutOrNull(control_timeout_ms, meshAPIProvider$sendWithTimeout$1$result$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result result = (Result) obj;
            if (result == null) {
                this.$onTimeout.invoke();
            } else if (Result.m87518isSuccessimpl(result.getValue())) {
                Function1<String, Unit> function1 = this.$onSuccess;
                Object value = result.getValue();
                function1.invoke((String) (Result.m87517isFailureimpl(value) ? null : value));
            } else {
                Throwable thM87514exceptionOrNullimpl = Result.m87514exceptionOrNullimpl(result.getValue());
                if (thM87514exceptionOrNullimpl == null || (message = thM87514exceptionOrNullimpl.getMessage()) == null) {
                    message = "";
                }
                Iterator<MeshError> it = MeshError.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    MeshError next = it.next();
                    if (Intrinsics.areEqual(next.name(), message)) {
                        obj = next;
                        break;
                    }
                }
                MeshError meshError = (MeshError) obj;
                if (meshError == null) {
                    meshError = MeshError.UNKNOWN;
                }
                this.$onFailed.invoke(meshError);
            }
            return Unit.INSTANCE;
        }
    }

    public final void sendWithTimeout(Function1<? super MessageCallback, Unit> send, Function1<? super String, Unit> onSuccess, Function1<? super MeshError, Unit> onFailed, Function0<Unit> onTimeout) {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C224431(onTimeout, onSuccess, onFailed, send, null), 3, null);
    }

    public final void setOnOff(@Nullable final String uuid, @Nullable Integer groupAdd, final boolean isOn, @NotNull final OperationJSCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!MeshProxyHelper.INSTANCE.isConnected()) {
            MeshLogger.INSTANCE.report(Constants.KEY_CONTROL, 6060, false, "开关灯", "error=代理节点未连接");
            callback.onOperationFailed(MeshJSBErrorCode.PROXY_DISCONNECTED);
        } else if (groupAdd != null) {
            DeviceMessageSender.INSTANCE.sendGroupUnAck(groupAdd.intValue(), isOn ? DeviceMessageBuilder.INSTANCE.buildLightOnCommand() : DeviceMessageBuilder.INSTANCE.buildLightOffCommand());
            callback.onOperationSuccess();
        } else {
            if (uuid == null || StringsKt__StringsJVMKt.isBlank(uuid)) {
                return;
            }
            DeviceMessageBuilder deviceMessageBuilder = DeviceMessageBuilder.INSTANCE;
            final String strBuildLightOnCommand = isOn ? deviceMessageBuilder.buildLightOnCommand() : deviceMessageBuilder.buildLightOffCommand();
            sendWithTimeout(new Function1<MessageCallback, Unit>() { // from class: com.tmall.campus.mesh.MeshAPIProvider.setOnOff.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MessageCallback messageCallback) {
                    invoke2(messageCallback);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull MessageCallback cb) {
                    Intrinsics.checkNotNullParameter(cb, "cb");
                    DeviceMessageSender.INSTANCE.sendSet(uuid, strBuildLightOnCommand, cb);
                }
            }, new Function1<String, Unit>() { // from class: com.tmall.campus.mesh.MeshAPIProvider.setOnOff.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable String str) {
                    callback.onOperationSuccess();
                }
            }, new Function1<MeshError, Unit>() { // from class: com.tmall.campus.mesh.MeshAPIProvider.setOnOff.3

                /* JADX INFO: renamed from: com.tmall.campus.mesh.MeshAPIProvider$setOnOff$3$WhenMappings */
                /* JADX INFO: compiled from: MeshAPIProvider.kt */
                @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[MeshError.values().length];
                        try {
                            iArr[MeshError.DISCONNECTED.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MeshError meshError) {
                    invoke2(meshError);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull MeshError error) {
                    MeshJSBErrorCode meshJSBErrorCode;
                    Intrinsics.checkNotNullParameter(error, "error");
                    if (WhenMappings.$EnumSwitchMapping$0[error.ordinal()] == 1) {
                        meshJSBErrorCode = MeshJSBErrorCode.PROXY_DISCONNECTED;
                    } else {
                        meshJSBErrorCode = MeshJSBErrorCode.OPERATION_FAILED;
                    }
                    MeshLogger.INSTANCE.report(Constants.KEY_CONTROL, 6060, false, "开关灯", "uuid=" + uuid + ",isOn=" + isOn + ",error=" + error.name());
                    callback.onOperationFailed(meshJSBErrorCode);
                }
            }, new Function0<Unit>() { // from class: com.tmall.campus.mesh.MeshAPIProvider.setOnOff.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    MeshLogger.INSTANCE.report(Constants.KEY_CONTROL, 6060, false, "开关灯", "uuid=" + uuid + ",isOn=" + isOn + ",error=超时");
                    callback.onOperationFailed(MeshJSBErrorCode.OPERATION_TIMEOUT);
                }
            });
        }
    }

    public final void setBrightness(@Nullable final String uuid, @Nullable Integer groupAdd, final int brightness, @NotNull final OperationJSCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!MeshProxyHelper.INSTANCE.isConnected()) {
            MeshLogger.INSTANCE.report(Constants.KEY_CONTROL, 6060, false, "设置亮度", "error=代理节点未连接");
            callback.onOperationFailed(MeshJSBErrorCode.PROXY_DISCONNECTED);
        } else if (groupAdd != null) {
            DeviceMessageSender.INSTANCE.sendGroupUnAck(groupAdd.intValue(), DeviceMessageBuilder.INSTANCE.buildSetBrightnessCommand(brightness));
            callback.onOperationSuccess();
        } else {
            if (uuid == null || StringsKt__StringsJVMKt.isBlank(uuid)) {
                return;
            }
            sendWithTimeout(new Function1<MessageCallback, Unit>() { // from class: com.tmall.campus.mesh.MeshAPIProvider.setBrightness.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MessageCallback messageCallback) {
                    invoke2(messageCallback);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull MessageCallback cb) {
                    Intrinsics.checkNotNullParameter(cb, "cb");
                    DeviceMessageSender.INSTANCE.sendSet(uuid, DeviceMessageBuilder.INSTANCE.buildSetBrightnessCommand(brightness), cb);
                }
            }, new Function1<String, Unit>() { // from class: com.tmall.campus.mesh.MeshAPIProvider.setBrightness.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable String str) {
                    callback.onOperationSuccess();
                }
            }, new Function1<MeshError, Unit>() { // from class: com.tmall.campus.mesh.MeshAPIProvider.setBrightness.3

                /* JADX INFO: renamed from: com.tmall.campus.mesh.MeshAPIProvider$setBrightness$3$WhenMappings */
                /* JADX INFO: compiled from: MeshAPIProvider.kt */
                @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[MeshError.values().length];
                        try {
                            iArr[MeshError.DISCONNECTED.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MeshError meshError) {
                    invoke2(meshError);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull MeshError error) {
                    MeshJSBErrorCode meshJSBErrorCode;
                    Intrinsics.checkNotNullParameter(error, "error");
                    if (WhenMappings.$EnumSwitchMapping$0[error.ordinal()] == 1) {
                        meshJSBErrorCode = MeshJSBErrorCode.PROXY_DISCONNECTED;
                    } else {
                        meshJSBErrorCode = MeshJSBErrorCode.OPERATION_FAILED;
                    }
                    MeshLogger.INSTANCE.report(Constants.KEY_CONTROL, 6060, false, "设置亮度", "uuid=" + uuid + ",brightness=" + brightness + ",error=" + error.name());
                    callback.onOperationFailed(meshJSBErrorCode);
                }
            }, new Function0<Unit>() { // from class: com.tmall.campus.mesh.MeshAPIProvider.setBrightness.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    MeshLogger.INSTANCE.report(Constants.KEY_CONTROL, 6060, false, "设置亮度", "uuid=" + uuid + ",brightness=" + brightness + ",error=超时");
                    callback.onOperationFailed(MeshJSBErrorCode.OPERATION_TIMEOUT);
                }
            });
        }
    }

    public final void setColorTemp(@Nullable final String uuid, @Nullable Integer groupAdd, final int colorTemp, @NotNull final OperationJSCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!MeshProxyHelper.INSTANCE.isConnected()) {
            MeshLogger.INSTANCE.report(Constants.KEY_CONTROL, 6060, false, "设置色温", "error=代理节点未连接");
            callback.onOperationFailed(MeshJSBErrorCode.PROXY_DISCONNECTED);
        } else if (groupAdd != null) {
            DeviceMessageSender.INSTANCE.sendGroupUnAck(groupAdd.intValue(), DeviceMessageBuilder.INSTANCE.buildSetColorTempCommand(colorTemp));
            callback.onOperationSuccess();
        } else {
            if (uuid == null || StringsKt__StringsJVMKt.isBlank(uuid)) {
                return;
            }
            sendWithTimeout(new Function1<MessageCallback, Unit>() { // from class: com.tmall.campus.mesh.MeshAPIProvider.setColorTemp.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MessageCallback messageCallback) {
                    invoke2(messageCallback);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull MessageCallback cb) {
                    Intrinsics.checkNotNullParameter(cb, "cb");
                    DeviceMessageSender.INSTANCE.sendSet(uuid, DeviceMessageBuilder.INSTANCE.buildSetColorTempCommand(colorTemp), cb);
                }
            }, new Function1<String, Unit>() { // from class: com.tmall.campus.mesh.MeshAPIProvider.setColorTemp.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable String str) {
                    callback.onOperationSuccess();
                }
            }, new Function1<MeshError, Unit>() { // from class: com.tmall.campus.mesh.MeshAPIProvider.setColorTemp.3

                /* JADX INFO: renamed from: com.tmall.campus.mesh.MeshAPIProvider$setColorTemp$3$WhenMappings */
                /* JADX INFO: compiled from: MeshAPIProvider.kt */
                @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[MeshError.values().length];
                        try {
                            iArr[MeshError.DISCONNECTED.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MeshError meshError) {
                    invoke2(meshError);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull MeshError error) {
                    MeshJSBErrorCode meshJSBErrorCode;
                    Intrinsics.checkNotNullParameter(error, "error");
                    if (WhenMappings.$EnumSwitchMapping$0[error.ordinal()] == 1) {
                        meshJSBErrorCode = MeshJSBErrorCode.PROXY_DISCONNECTED;
                    } else {
                        meshJSBErrorCode = MeshJSBErrorCode.OPERATION_FAILED;
                    }
                    MeshLogger.INSTANCE.report(Constants.KEY_CONTROL, 6060, false, "设置色温", "uuid=" + uuid + ",colorTemp=" + colorTemp + ",error=" + error.name());
                    callback.onOperationFailed(meshJSBErrorCode);
                }
            }, new Function0<Unit>() { // from class: com.tmall.campus.mesh.MeshAPIProvider.setColorTemp.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    MeshLogger.INSTANCE.report(Constants.KEY_CONTROL, 6060, false, "设置色温", "uuid=" + uuid + ",colorTemp=" + colorTemp + ",error=超时");
                    callback.onOperationFailed(MeshJSBErrorCode.OPERATION_TIMEOUT);
                }
            });
        }
    }

    public final void getLightStatus(@NotNull final String uuid, @NotNull final LightStatusJSCallback callback) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!MeshProxyHelper.INSTANCE.isConnected()) {
            MeshLogger.INSTANCE.report(Constants.KEY_CONTROL, 6060, false, "获取状态", "uuid=" + uuid + ",error=代理节点未连接");
            callback.onStatusGetFailed(MeshJSBErrorCode.PROXY_DISCONNECTED);
            return;
        }
        sendWithTimeout(new Function1<MessageCallback, Unit>() { // from class: com.tmall.campus.mesh.MeshAPIProvider.getLightStatus.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MessageCallback messageCallback) {
                invoke2(messageCallback);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MessageCallback cb) {
                Intrinsics.checkNotNullParameter(cb, "cb");
                DeviceMessageSender.INSTANCE.sendGet(uuid, DeviceMessageBuilder.INSTANCE.buildGetStatusCommand(), cb);
            }
        }, new Function1<String, Unit>() { // from class: com.tmall.campus.mesh.MeshAPIProvider.getLightStatus.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable String str) {
                if (str != null && !StringsKt__StringsJVMKt.isBlank(str)) {
                    LightStatus lightStatusExtractLightInfo = MeshUtils.INSTANCE.extractLightInfo(str);
                    if (lightStatusExtractLightInfo == null) {
                        MeshLogger.INSTANCE.report(Constants.KEY_CONTROL, 6060, false, "获取状态", "uuid=" + uuid + ",error=解析失败");
                        callback.onStatusGetFailed(MeshJSBErrorCode.OPERATION_FAILED);
                        return;
                    }
                    callback.onStatusGetSuccess(lightStatusExtractLightInfo);
                    return;
                }
                MeshLogger.INSTANCE.report(Constants.KEY_CONTROL, 6060, false, "获取状态", "uuid=" + uuid + ",error=返回为空");
                callback.onStatusGetFailed(MeshJSBErrorCode.OPERATION_FAILED);
            }
        }, new Function1<MeshError, Unit>() { // from class: com.tmall.campus.mesh.MeshAPIProvider.getLightStatus.3

            /* JADX INFO: renamed from: com.tmall.campus.mesh.MeshAPIProvider$getLightStatus$3$WhenMappings */
            /* JADX INFO: compiled from: MeshAPIProvider.kt */
            @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[MeshError.values().length];
                    try {
                        iArr[MeshError.DISCONNECTED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MeshError meshError) {
                invoke2(meshError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MeshError error) {
                MeshJSBErrorCode meshJSBErrorCode;
                Intrinsics.checkNotNullParameter(error, "error");
                if (WhenMappings.$EnumSwitchMapping$0[error.ordinal()] == 1) {
                    meshJSBErrorCode = MeshJSBErrorCode.PROXY_DISCONNECTED;
                } else {
                    meshJSBErrorCode = MeshJSBErrorCode.OPERATION_FAILED;
                }
                MeshLogger.INSTANCE.report(Constants.KEY_CONTROL, 6060, false, "获取状态", "uuid=" + uuid + ",error=" + error.name());
                callback.onStatusGetFailed(meshJSBErrorCode);
            }
        }, new Function0<Unit>() { // from class: com.tmall.campus.mesh.MeshAPIProvider.getLightStatus.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MeshLogger.INSTANCE.report(Constants.KEY_CONTROL, 6060, false, "获取状态", "uuid=" + uuid + ",error=超时");
                callback.onStatusGetFailed(MeshJSBErrorCode.OPERATION_TIMEOUT);
            }
        });
    }

    public final void disconnect() {
        MeshProxyHelper meshProxyHelper = MeshProxyHelper.INSTANCE;
        meshProxyHelper.disconnect();
        Logger.d$default(Logger.INSTANCE, "MeshAPIProvider", "disconnect 代理节点连接状态: " + meshProxyHelper.isConnected(), null, 4, null);
    }
}
