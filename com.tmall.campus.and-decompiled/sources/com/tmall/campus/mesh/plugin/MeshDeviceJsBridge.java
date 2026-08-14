package com.tmall.campus.mesh.plugin;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.alibaba.fastjson.JSON;
import com.mxchip.sdk.mesh.MXMesh;
import com.mxchip.sdk.nordicmesh.transport.ProvisionedMeshNode;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.mesh.DeviceProvisionHelper;
import com.tmall.campus.mesh.MeshAPIProvider;
import com.tmall.campus.mesh.MeshProxyHelper;
import com.tmall.campus.mesh.bean.LightStatus;
import com.tmall.campus.mesh.bean.MeshConfig;
import com.tmall.campus.mesh.bean.ProvisionDeviceInfo;
import com.tmall.campus.mesh.bean.ProvisionedDeviceInfo;
import com.tmall.campus.mesh.bean.ScannedDeviceInfo;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: MeshDeviceJsBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u001c\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J&\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u001c\u0010\u000e\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u001c\u0010\u000f\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010\u0010\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u001c\u0010\u0011\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u001c\u0010\u0012\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u001c\u0010\u0013\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u001c\u0010\u0014\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010\u0015\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/mesh/plugin/MeshDeviceJsBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", "connectProxy", "", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "deleteNode", "params", "", "disconnect", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "action", "getLightStatus", "importConfig", "scanUnProvisionedDevice", "setBrightness", "setColorTemp", "setOnOff", "startProvision", "stopScan", "Companion", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MeshDeviceJsBridge extends WVApiPlugin {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (action != null) {
            switch (action.hashCode()) {
                case -2126551788:
                    if (action.equals("importMeshConfig")) {
                        importConfig(params, callback);
                        return true;
                    }
                    break;
                case -901463405:
                    if (action.equals("startProvision")) {
                        startProvision(params, callback);
                        return true;
                    }
                    break;
                case -774656107:
                    if (action.equals("setColorTemp")) {
                        setColorTemp(params, callback);
                        return true;
                    }
                    break;
                case 530405532:
                    if (action.equals("disconnect")) {
                        disconnect(callback);
                        return true;
                    }
                    break;
                case 1124545107:
                    if (action.equals("setBrightness")) {
                        setBrightness(params, callback);
                        return true;
                    }
                    break;
                case 1140428658:
                    if (action.equals("getLightStatus")) {
                        getLightStatus(params, callback);
                        return true;
                    }
                    break;
                case 1385274484:
                    if (action.equals("scanUnprovisionedDevice")) {
                        scanUnProvisionedDevice(callback);
                        return true;
                    }
                    break;
                case 1400580046:
                    if (action.equals("setOnOff")) {
                        setOnOff(params, callback);
                        return true;
                    }
                    break;
                case 1714778527:
                    if (action.equals("stopScan")) {
                        stopScan(callback);
                        return true;
                    }
                    break;
                case 1764416077:
                    if (action.equals("deleteNode")) {
                        deleteNode(params, callback);
                        return true;
                    }
                    break;
                case 1900110756:
                    if (action.equals("connectProxy")) {
                        connectProxy(callback);
                        return true;
                    }
                    break;
            }
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError$default(callback, "the method: " + action + " is not supported!", null, null, 6, null);
        return true;
    }

    /* JADX INFO: renamed from: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$importConfig$1 */
    /* JADX INFO: compiled from: MeshDeviceJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$importConfig$1", m86453f = "MeshDeviceJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224751(String str, WVCallBackContext wVCallBackContext, Continuation<? super C224751> continuation) {
            super(2, continuation);
            this.$params = str;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224751(this.$params, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            MeshConfig meshConfig;
            String key;
            MeshConfig.NetKey netKey;
            List<MeshConfig.AppKey> appKeys;
            MeshConfig.AppKey appKey;
            MeshConfig.NetKey netKey2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$params;
            if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
                return Unit.INSTANCE;
            }
            try {
                meshConfig = (MeshConfig) JSON.parseObject(this.$params, MeshConfig.class);
                List<MeshConfig.NetKey> netKeys = meshConfig.getNetKeys();
                key = (netKeys == null || (netKey2 = (MeshConfig.NetKey) CollectionsKt___CollectionsKt.firstOrNull((List) netKeys)) == null) ? null : netKey2.getKey();
            } catch (Exception unused) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
            }
            if (key != null && !StringsKt__StringsJVMKt.isBlank(key)) {
                List<MeshConfig.NetKey> netKeys2 = meshConfig.getNetKeys();
                String key2 = (netKeys2 == null || (netKey = (MeshConfig.NetKey) CollectionsKt___CollectionsKt.firstOrNull((List) netKeys2)) == null || (appKeys = netKey.getAppKeys()) == null || (appKey = (MeshConfig.AppKey) CollectionsKt___CollectionsKt.firstOrNull((List) appKeys)) == null) ? null : appKey.getKey();
                if (key2 != null && !StringsKt__StringsJVMKt.isBlank(key2)) {
                    MeshConfig.Provisioner provisioner = meshConfig.getProvisioner();
                    String unicastAddress = provisioner != null ? provisioner.getUnicastAddress() : null;
                    if (unicastAddress != null && !StringsKt__StringsJVMKt.isBlank(unicastAddress)) {
                        MeshAPIProvider meshAPIProvider = new MeshAPIProvider();
                        Intrinsics.checkNotNull(meshConfig);
                        final WVCallBackContext wVCallBackContext = this.$callback;
                        meshAPIProvider.importConfig(meshConfig, new Function2<Boolean, MeshJSBErrorCode, Unit>() { // from class: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge.importConfig.1.1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: invoke */
                            public /* bridge */ /* synthetic */ Unit mo86887invoke(Boolean bool, MeshJSBErrorCode meshJSBErrorCode) {
                                invoke(bool.booleanValue(), meshJSBErrorCode);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(boolean z, @NotNull MeshJSBErrorCode error) {
                                Intrinsics.checkNotNullParameter(error, "error");
                                if (z) {
                                    WindVaneExtensionsKt.safeSuccess(wVCallBackContext, (JSONObject) null);
                                } else {
                                    WindVaneExtensionsKt.safeError$default(wVCallBackContext, "HY_FAILED", null, error.name(), 2, null);
                                }
                            }
                        });
                        return Unit.INSTANCE;
                    }
                    WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
                    return Unit.INSTANCE;
                }
                WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
                return Unit.INSTANCE;
            }
            WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
            return Unit.INSTANCE;
        }
    }

    public final void importConfig(String params, WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getIO(), null, new C224751(params, callback, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$scanUnProvisionedDevice$1 */
    /* JADX INFO: compiled from: MeshDeviceJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$scanUnProvisionedDevice$1", m86453f = "MeshDeviceJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        int label;
        final /* synthetic */ MeshDeviceJsBridge this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224761(WVCallBackContext wVCallBackContext, MeshDeviceJsBridge meshDeviceJsBridge, Continuation<? super C224761> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
            this.this$0 = meshDeviceJsBridge;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224761(this.$callback, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224761) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MeshAPIProvider meshAPIProvider = new MeshAPIProvider();
            final MeshDeviceJsBridge meshDeviceJsBridge = this.this$0;
            final WVCallBackContext wVCallBackContext = this.$callback;
            meshAPIProvider.startScanUnprovisionedDevice(new ScanProvisioningJSCallback() { // from class: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge.scanUnProvisionedDevice.1.1
                @Override // com.tmall.campus.mesh.plugin.ScanProvisioningJSCallback
                public void onDeviceFound(@NotNull ScannedDeviceInfo device) {
                    Intrinsics.checkNotNullParameter(device, "device");
                    ((WVApiPlugin) meshDeviceJsBridge).mWebView.fireEvent("WV.Event.MeshDeviceJsBridge.scanUnprovisionedDevice", JSON.toJSONString(device));
                }

                @Override // com.tmall.campus.mesh.plugin.ScanProvisioningJSCallback
                public void onScanFailed(@NotNull MeshJSBErrorCode error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    WindVaneExtensionsKt.safeError$default(wVCallBackContext, "HY_FAILED", null, error.name(), 2, null);
                }
            });
            WindVaneExtensionsKt.safeSuccess(this.$callback, (JSONObject) null);
            return Unit.INSTANCE;
        }
    }

    public final void scanUnProvisionedDevice(WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getIO(), null, new C224761(callback, this, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$stopScan$1 */
    /* JADX INFO: compiled from: MeshDeviceJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$stopScan$1", m86453f = "MeshDeviceJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224811 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224811(WVCallBackContext wVCallBackContext, Continuation<? super C224811> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224811(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224811) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DeviceProvisionHelper.INSTANCE.stopScan();
            WindVaneExtensionsKt.safeSuccess(this.$callback, (JSONObject) null);
            return Unit.INSTANCE;
        }
    }

    private final void stopScan(WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getIO(), null, new C224811(callback, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$startProvision$1 */
    /* JADX INFO: compiled from: MeshDeviceJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$startProvision$1", m86453f = "MeshDeviceJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224801(String str, WVCallBackContext wVCallBackContext, Continuation<? super C224801> continuation) {
            super(2, continuation);
            this.$params = str;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224801(this.$params, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224801) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$params;
            if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
                return Unit.INSTANCE;
            }
            try {
                ProvisionDeviceInfo provisionDeviceInfo = (ProvisionDeviceInfo) JSON.parseObject(this.$params, ProvisionDeviceInfo.class);
                MeshAPIProvider meshAPIProvider = new MeshAPIProvider();
                Intrinsics.checkNotNull(provisionDeviceInfo);
                final WVCallBackContext wVCallBackContext = this.$callback;
                meshAPIProvider.startProvision(provisionDeviceInfo, new ProvisionJSCallback() { // from class: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge.startProvision.1.1
                    @Override // com.tmall.campus.mesh.plugin.ProvisionJSCallback
                    public void onProvisionSuccess(@NotNull ProvisionedDeviceInfo provisionedDeviceInfo) {
                        Intrinsics.checkNotNullParameter(provisionedDeviceInfo, "provisionedDeviceInfo");
                        WindVaneExtensionsKt.safeSuccess(wVCallBackContext, new JSONObject(JSON.toJSONString(provisionedDeviceInfo)));
                    }

                    @Override // com.tmall.campus.mesh.plugin.ProvisionJSCallback
                    public void onProvisionFailed(@NotNull MeshJSBErrorCode error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        WindVaneExtensionsKt.safeError$default(wVCallBackContext, "HY_FAILED", null, error.name(), 2, null);
                    }
                });
            } catch (Exception unused) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
            }
            return Unit.INSTANCE;
        }
    }

    public final void startProvision(String params, WVCallBackContext callback) {
        MeshAddress.DEFAULT_UNICASET_ADDRESS = 1;
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getIO(), null, new C224801(params, callback, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$connectProxy$1 */
    /* JADX INFO: compiled from: MeshDeviceJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$connectProxy$1", m86453f = "MeshDeviceJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224711 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224711(WVCallBackContext wVCallBackContext, Continuation<? super C224711> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224711(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224711) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MeshAPIProvider meshAPIProvider = new MeshAPIProvider();
            final WVCallBackContext wVCallBackContext = this.$callback;
            meshAPIProvider.connectProxy(new ProxyConnectJSCallback() { // from class: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge.connectProxy.1.1
                @Override // com.tmall.campus.mesh.plugin.ProxyConnectJSCallback
                public void onConnected() {
                    WindVaneExtensionsKt.safeSuccess(wVCallBackContext, (JSONObject) null);
                }

                @Override // com.tmall.campus.mesh.plugin.ProxyConnectJSCallback
                public void onConnectFailed(@NotNull MeshJSBErrorCode error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    WindVaneExtensionsKt.safeError$default(wVCallBackContext, "HY_FAILED", null, error.name(), 2, null);
                }
            });
            return Unit.INSTANCE;
        }
    }

    public final void connectProxy(WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getIO(), null, new C224711(callback, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$setOnOff$1 */
    /* JADX INFO: compiled from: MeshDeviceJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$setOnOff$1", m86453f = "MeshDeviceJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nMeshDeviceJsBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeshDeviceJsBridge.kt\ncom/tmall/campus/mesh/plugin/MeshDeviceJsBridge$setOnOff$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,365:1\n1#2:366\n*E\n"})
    public static final class C224791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224791(String str, WVCallBackContext wVCallBackContext, Continuation<? super C224791> continuation) {
            super(2, continuation);
            this.$params = str;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224791(this.$params, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224791) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            boolean zOptBoolean;
            String strOptString;
            Integer intOrNull;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$params;
            if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
                return Unit.INSTANCE;
            }
            try {
                JSONObject jSONObject = new JSONObject(this.$params);
                zOptBoolean = jSONObject.optBoolean(DAttrConstant.VIEW_EVENT_FLAG);
                strOptString = jSONObject.optString(AlipayConstant.SSO_ALIPAY_UUID_KEY);
                Intrinsics.checkNotNull(strOptString);
                if (!(!StringsKt__StringsJVMKt.isBlank(strOptString))) {
                    strOptString = null;
                }
                String strOptString2 = jSONObject.optString("groupAdd");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strOptString2, 16);
            } catch (Exception unused) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
            }
            if ((strOptString == null || StringsKt__StringsJVMKt.isBlank(strOptString)) && intOrNull == null) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
                return Unit.INSTANCE;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final WVCallBackContext wVCallBackContext = this.$callback;
            final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$setOnOff$1$disconnectListener$1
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
                    if (atomicBoolean.compareAndSet(false, true)) {
                        WindVaneExtensionsKt.safeError$default(wVCallBackContext, "HY_FAILED", null, null, 6, null);
                    }
                }
            };
            MeshProxyHelper.INSTANCE.addDisconnectListener(function0);
            MeshAPIProvider meshAPIProvider = new MeshAPIProvider();
            final WVCallBackContext wVCallBackContext2 = this.$callback;
            meshAPIProvider.setOnOff(strOptString, intOrNull, zOptBoolean, new OperationJSCallback() { // from class: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge.setOnOff.1.1
                @Override // com.tmall.campus.mesh.plugin.OperationJSCallback
                public void onOperationSuccess() {
                    if (atomicBoolean.compareAndSet(false, true)) {
                        MeshProxyHelper.INSTANCE.removeDisconnectListener(function0);
                        WindVaneExtensionsKt.safeSuccess(wVCallBackContext2, (JSONObject) null);
                    }
                }

                @Override // com.tmall.campus.mesh.plugin.OperationJSCallback
                public void onOperationFailed(@NotNull MeshJSBErrorCode error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    if (atomicBoolean.compareAndSet(false, true)) {
                        MeshProxyHelper.INSTANCE.removeDisconnectListener(function0);
                        WindVaneExtensionsKt.safeError$default(wVCallBackContext2, "HY_FAILED", null, error.name(), 2, null);
                    }
                }
            });
            return Unit.INSTANCE;
        }
    }

    public final void setOnOff(String params, WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getIO(), null, new C224791(params, callback, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$setBrightness$1 */
    /* JADX INFO: compiled from: MeshDeviceJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$setBrightness$1", m86453f = "MeshDeviceJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nMeshDeviceJsBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeshDeviceJsBridge.kt\ncom/tmall/campus/mesh/plugin/MeshDeviceJsBridge$setBrightness$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,365:1\n1#2:366\n*E\n"})
    public static final class C224771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224771(String str, WVCallBackContext wVCallBackContext, Continuation<? super C224771> continuation) {
            super(2, continuation);
            this.$params = str;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224771(this.$params, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224771) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String strOptString;
            String strOptString2;
            Integer intOrNull;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$params;
            if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
                return Unit.INSTANCE;
            }
            try {
                JSONObject jSONObject = new JSONObject(this.$params);
                strOptString = jSONObject.optString("brightness");
                strOptString2 = jSONObject.optString(AlipayConstant.SSO_ALIPAY_UUID_KEY);
                Intrinsics.checkNotNull(strOptString2);
                if (!(!StringsKt__StringsJVMKt.isBlank(strOptString2))) {
                    strOptString2 = null;
                }
                String strOptString3 = jSONObject.optString("groupAdd");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strOptString3, 16);
            } catch (Exception unused) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
            }
            if ((strOptString2 == null || StringsKt__StringsJVMKt.isBlank(strOptString2)) && intOrNull == null) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
                return Unit.INSTANCE;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final WVCallBackContext wVCallBackContext = this.$callback;
            final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$setBrightness$1$disconnectListener$1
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
                    if (atomicBoolean.compareAndSet(false, true)) {
                        WindVaneExtensionsKt.safeError$default(wVCallBackContext, "HY_FAILED", null, null, 6, null);
                    }
                }
            };
            MeshProxyHelper.INSTANCE.addDisconnectListener(function0);
            MeshAPIProvider meshAPIProvider = new MeshAPIProvider();
            Intrinsics.checkNotNull(strOptString);
            int i = Integer.parseInt(strOptString);
            final WVCallBackContext wVCallBackContext2 = this.$callback;
            meshAPIProvider.setBrightness(strOptString2, intOrNull, i, new OperationJSCallback() { // from class: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge.setBrightness.1.1
                @Override // com.tmall.campus.mesh.plugin.OperationJSCallback
                public void onOperationSuccess() {
                    if (atomicBoolean.compareAndSet(false, true)) {
                        MeshProxyHelper.INSTANCE.removeDisconnectListener(function0);
                        WindVaneExtensionsKt.safeSuccess(wVCallBackContext2, (JSONObject) null);
                    }
                }

                @Override // com.tmall.campus.mesh.plugin.OperationJSCallback
                public void onOperationFailed(@NotNull MeshJSBErrorCode error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    if (atomicBoolean.compareAndSet(false, true)) {
                        MeshProxyHelper.INSTANCE.removeDisconnectListener(function0);
                        WindVaneExtensionsKt.safeError$default(wVCallBackContext2, "HY_FAILED", null, error.name(), 2, null);
                    }
                }
            });
            return Unit.INSTANCE;
        }
    }

    public final void setBrightness(String params, WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, null, null, new C224771(params, callback, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$setColorTemp$1 */
    /* JADX INFO: compiled from: MeshDeviceJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$setColorTemp$1", m86453f = "MeshDeviceJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nMeshDeviceJsBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeshDeviceJsBridge.kt\ncom/tmall/campus/mesh/plugin/MeshDeviceJsBridge$setColorTemp$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,365:1\n1#2:366\n*E\n"})
    public static final class C224781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224781(String str, WVCallBackContext wVCallBackContext, Continuation<? super C224781> continuation) {
            super(2, continuation);
            this.$params = str;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224781(this.$params, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224781) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String strOptString;
            String strOptString2;
            Integer intOrNull;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$params;
            if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
                return Unit.INSTANCE;
            }
            try {
                JSONObject jSONObject = new JSONObject(this.$params);
                strOptString = jSONObject.optString("colorTemp");
                strOptString2 = jSONObject.optString(AlipayConstant.SSO_ALIPAY_UUID_KEY);
                Intrinsics.checkNotNull(strOptString2);
                if (!(!StringsKt__StringsJVMKt.isBlank(strOptString2))) {
                    strOptString2 = null;
                }
                String strOptString3 = jSONObject.optString("groupAdd");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strOptString3, 16);
            } catch (Exception unused) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
            }
            if ((strOptString2 == null || StringsKt__StringsJVMKt.isBlank(strOptString2)) && intOrNull == null) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
                return Unit.INSTANCE;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final WVCallBackContext wVCallBackContext = this.$callback;
            final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$setColorTemp$1$disconnectListener$1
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
                    if (atomicBoolean.compareAndSet(false, true)) {
                        WindVaneExtensionsKt.safeError$default(wVCallBackContext, "HY_FAILED", null, null, 6, null);
                    }
                }
            };
            MeshProxyHelper.INSTANCE.addDisconnectListener(function0);
            MeshAPIProvider meshAPIProvider = new MeshAPIProvider();
            Intrinsics.checkNotNull(strOptString);
            int i = Integer.parseInt(strOptString);
            final WVCallBackContext wVCallBackContext2 = this.$callback;
            meshAPIProvider.setColorTemp(strOptString2, intOrNull, i, new OperationJSCallback() { // from class: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge.setColorTemp.1.1
                @Override // com.tmall.campus.mesh.plugin.OperationJSCallback
                public void onOperationSuccess() {
                    if (atomicBoolean.compareAndSet(false, true)) {
                        MeshProxyHelper.INSTANCE.removeDisconnectListener(function0);
                        WindVaneExtensionsKt.safeSuccess(wVCallBackContext2, (JSONObject) null);
                    }
                }

                @Override // com.tmall.campus.mesh.plugin.OperationJSCallback
                public void onOperationFailed(@NotNull MeshJSBErrorCode error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    if (atomicBoolean.compareAndSet(false, true)) {
                        MeshProxyHelper.INSTANCE.removeDisconnectListener(function0);
                        WindVaneExtensionsKt.safeError$default(wVCallBackContext2, "HY_FAILED", null, error.name(), 2, null);
                    }
                }
            });
            return Unit.INSTANCE;
        }
    }

    public final void setColorTemp(String params, WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, null, null, new C224781(params, callback, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$getLightStatus$1 */
    /* JADX INFO: compiled from: MeshDeviceJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$getLightStatus$1", m86453f = "MeshDeviceJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224741 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224741(String str, WVCallBackContext wVCallBackContext, Continuation<? super C224741> continuation) {
            super(2, continuation);
            this.$params = str;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224741(this.$params, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224741) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$params;
            if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
                return Unit.INSTANCE;
            }
            try {
                String strOptString = new JSONObject(this.$params).optString(AlipayConstant.SSO_ALIPAY_UUID_KEY);
                MeshAPIProvider meshAPIProvider = new MeshAPIProvider();
                Intrinsics.checkNotNull(strOptString);
                final WVCallBackContext wVCallBackContext = this.$callback;
                meshAPIProvider.getLightStatus(strOptString, new LightStatusJSCallback() { // from class: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge.getLightStatus.1.1
                    @Override // com.tmall.campus.mesh.plugin.LightStatusJSCallback
                    public void onStatusGetSuccess(@NotNull LightStatus lightStatus) {
                        Intrinsics.checkNotNullParameter(lightStatus, "lightStatus");
                        WindVaneExtensionsKt.safeSuccess(wVCallBackContext, new JSONObject(JSON.toJSONString(lightStatus)));
                    }

                    @Override // com.tmall.campus.mesh.plugin.LightStatusJSCallback
                    public void onStatusGetFailed(@NotNull MeshJSBErrorCode error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        WindVaneExtensionsKt.safeError$default(wVCallBackContext, "HY_FAILED", null, error.name(), 2, null);
                    }
                });
            } catch (Exception unused) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
            }
            return Unit.INSTANCE;
        }
    }

    public final void getLightStatus(String params, WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, null, null, new C224741(params, callback, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$deleteNode$1 */
    /* JADX INFO: compiled from: MeshDeviceJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$deleteNode$1", m86453f = "MeshDeviceJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224721 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224721(String str, WVCallBackContext wVCallBackContext, Continuation<? super C224721> continuation) {
            super(2, continuation);
            this.$params = str;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224721(this.$params, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224721) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String strOptString;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$params;
            if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
                return Unit.INSTANCE;
            }
            try {
                strOptString = new JSONObject(this.$params).optString(AlipayConstant.SSO_ALIPAY_UUID_KEY);
            } catch (Exception unused) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
            }
            if (strOptString != null && !StringsKt__StringsJVMKt.isBlank(strOptString)) {
                MXMesh mXMesh = MXMesh.INSTANCE;
                Intrinsics.checkNotNull(strOptString);
                ProvisionedMeshNode node = mXMesh.getNode(strOptString);
                if (node != null) {
                    boolean zDeleteNode = mXMesh.deleteNode(node);
                    Logger.d$default(Logger.INSTANCE, "MeshDeviceJsBridge", "deleteNode: uuid=" + strOptString + " deleted=" + zDeleteNode, null, 4, null);
                    WindVaneExtensionsKt.safeSuccess(this.$callback, (JSONObject) null);
                } else {
                    Logger.d$default(Logger.INSTANCE, "MeshDeviceJsBridge", "deleteNode: 节点不存在 uuid=" + strOptString, null, 4, null);
                    WindVaneExtensionsKt.safeSuccess(this.$callback, (JSONObject) null);
                }
                return Unit.INSTANCE;
            }
            WindVaneExtensionsKt.safeError$default(this.$callback, "HY_PARAM_ERR", null, null, 6, null);
            return Unit.INSTANCE;
        }
    }

    public final void deleteNode(String params, WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getIO(), null, new C224721(params, callback, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$disconnect$1 */
    /* JADX INFO: compiled from: MeshDeviceJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.mesh.plugin.MeshDeviceJsBridge$disconnect$1", m86453f = "MeshDeviceJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224731 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224731(WVCallBackContext wVCallBackContext, Continuation<? super C224731> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224731(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224731) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            new MeshAPIProvider().disconnect();
            WindVaneExtensionsKt.safeSuccess(this.$callback, (JSONObject) null);
            return Unit.INSTANCE;
        }
    }

    private final void disconnect(WVCallBackContext callback) {
        Logger.d$default(Logger.INSTANCE, "MeshDeviceJsBridge", "disconnect: 断开连接", null, 4, null);
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, null, null, new C224731(callback, null), 3, null);
        }
    }
}
