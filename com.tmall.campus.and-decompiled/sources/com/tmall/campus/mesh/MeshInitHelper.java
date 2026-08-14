package com.tmall.campus.mesh;

import android.app.Activity;
import android.content.Intent;
import com.alibaba.fastjson.JSON;
import com.mxchip.scanner.MxScan;
import com.mxchip.sdk.mesh.MXMesh;
import com.mxchip.sdk.mesh.bean.MeshState;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.mesh.bean.LocalMeshConfig;
import com.tmall.campus.mesh.bean.LocalMeshConfigMapper;
import com.tmall.campus.mesh.bean.MeshConfig;
import com.tmall.campus.mesh.constant.MeshError;
import com.tmall.campus.utils.ActivityLifecycleCallbacks;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.BaseMapper;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MeshInitHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b&\u0010\fJ5\u0010\t\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\fR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010$¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/mesh/MeshInitHelper;", "", "Lcom/tmall/campus/mesh/bean/MeshConfig;", "serverMeshConfig", "Lkotlin/Function2;", "", "Lcom/tmall/campus/mesh/constant/MeshError;", "", "callback", "initMeshNetwork", "(Lcom/tmall/campus/mesh/bean/MeshConfig;Lkotlin/jvm/functions/Function2;)V", "checkScanNetworkKeyId", "()V", WeexContainerFragment.KEY_CONFIG, "applyMeshConfig", "(Lcom/tmall/campus/mesh/bean/MeshConfig;)V", "registerMeshCallbacks", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "", "currentNetworkKey", "Ljava/lang/String;", "currentAppKey", "", "phoneUnicastAddress", "Ljava/lang/Integer;", "Lcom/tmall/campus/mesh/bean/LocalMeshConfigMapper;", "configMapper$delegate", "Lkotlin/Lazy;", "getConfigMapper", "()Lcom/tmall/campus/mesh/bean/LocalMeshConfigMapper;", "configMapper", "Lcom/tmall/campus/mesh/MeshErrorMapper;", "errorMapper$delegate", "getErrorMapper", "()Lcom/tmall/campus/mesh/MeshErrorMapper;", "errorMapper", "<init>", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMeshInitHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeshInitHelper.kt\ncom/tmall/campus/mesh/MeshInitHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,210:1\n1#2:211\n*E\n"})
public final class MeshInitHelper {

    @Nullable
    public static String currentAppKey;

    @Nullable
    public static String currentNetworkKey;

    @Nullable
    public static Integer phoneUnicastAddress;

    @NotNull
    public static final MeshInitHelper INSTANCE = new MeshInitHelper();

    @NotNull
    public static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null)));

    /* JADX INFO: renamed from: configMapper$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy configMapper = LazyKt__LazyJVMKt.lazy(new Function0<LocalMeshConfigMapper>() { // from class: com.tmall.campus.mesh.MeshInitHelper$configMapper$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final LocalMeshConfigMapper invoke() {
            return new LocalMeshConfigMapper();
        }
    });

    /* JADX INFO: renamed from: errorMapper$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy errorMapper = LazyKt__LazyJVMKt.lazy(new Function0<MeshErrorMapper>() { // from class: com.tmall.campus.mesh.MeshInitHelper$errorMapper$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MeshErrorMapper invoke() {
            return new MeshErrorMapper();
        }
    });

    public final LocalMeshConfigMapper getConfigMapper() {
        return (LocalMeshConfigMapper) configMapper.getValue();
    }

    public final MeshErrorMapper getErrorMapper() {
        return (MeshErrorMapper) errorMapper.getValue();
    }

    public final void initMeshNetwork(@Nullable final MeshConfig serverMeshConfig, @Nullable final Function2<? super Boolean, ? super MeshError, Unit> callback) {
        Logger.d$default(Logger.INSTANCE, "MeshInitHelper", "使用服务端传入的 MeshConfig", null, 4, null);
        applyMeshConfig(serverMeshConfig);
        String str = currentNetworkKey;
        if (str == null || str.length() == 0) {
            MeshLogger.INSTANCE.report(WeexContainerFragment.KEY_CONFIG, 6010, false, "导入配置", "error=NetworkKey为空");
            if (callback != null) {
                callback.mo86887invoke(Boolean.FALSE, MeshError.NET_KEY_NOT_EXIST);
                return;
            }
            return;
        }
        String str2 = currentAppKey;
        if (str2 == null || str2.length() == 0) {
            MeshLogger.INSTANCE.report(WeexContainerFragment.KEY_CONFIG, 6010, false, "导入配置", "error=AppKey为空");
            if (callback != null) {
                callback.mo86887invoke(Boolean.FALSE, MeshError.APP_KEY_NOT_EXIST);
                return;
            }
            return;
        }
        final LocalMeshConfig localMeshConfig = null;
        if (serverMeshConfig != null) {
            try {
                localMeshConfig = (LocalMeshConfig) BaseMapper.transform$default(INSTANCE.getConfigMapper(), serverMeshConfig, 0, 2, null);
            } catch (Exception e) {
                Logger.e$default(Logger.INSTANCE, "MeshInitHelper", "initMeshNetwork: " + e.getMessage(), null, 4, null);
                if (callback != null) {
                    callback.mo86887invoke(Boolean.FALSE, MeshError.FAIL);
                }
                MeshLogger.INSTANCE.report(WeexContainerFragment.KEY_CONFIG, 6010, false, "导入配置", "error=" + e.getMessage());
                return;
            }
        }
        MXMesh mXMesh = MXMesh.INSTANCE;
        String jSONString = JSON.toJSONString(localMeshConfig);
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        mXMesh.importMeshNetwork(jSONString, new Function1<MeshState, Unit>() { // from class: com.tmall.campus.mesh.MeshInitHelper.initMeshNetwork.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MeshState meshState) {
                invoke2(meshState);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MeshState importState) {
                String meshId;
                MeshConfig.Provisioner provisioner;
                String meshId2;
                Intrinsics.checkNotNullParameter(importState, "importState");
                Logger logger = Logger.INSTANCE;
                Logger.i$default(logger, "MeshInitHelper", "导入Mesh网络 --> " + importState.getMsg(), null, 4, null);
                boolean z = importState == MeshState.SUCCESS;
                MeshConfig meshConfig = serverMeshConfig;
                if (meshConfig == null || (meshId = meshConfig.getMeshId()) == null) {
                    meshId = "";
                }
                MeshLogger meshLogger = MeshLogger.INSTANCE;
                String[] strArr = new String[3];
                strArr[0] = "导入配置";
                strArr[1] = "meshId=" + meshId;
                StringBuilder sb = new StringBuilder();
                sb.append("jsonString=");
                String jSONString2 = JSON.toJSONString(localMeshConfig);
                sb.append(jSONString2 != null ? jSONString2 : "");
                strArr[2] = sb.toString();
                meshLogger.report(WeexContainerFragment.KEY_CONFIG, 6010, z, strArr);
                if (z) {
                    final String str3 = MeshInitHelper.currentNetworkKey;
                    if (str3 != null) {
                        MXMesh mXMesh2 = MXMesh.INSTANCE;
                        if (mXMesh2.getNetworkKey(str3) == null) {
                            MXMesh.createNetworkKey$default(mXMesh2, str3, null, new Function1<MeshState, Unit>() { // from class: com.tmall.campus.mesh.MeshInitHelper$initMeshNetwork$1$1$1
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
                                public final void invoke2(@NotNull MeshState state) {
                                    Intrinsics.checkNotNullParameter(state, "state");
                                    Logger.d$default(Logger.INSTANCE, "MeshInitHelper", "创建Mesh网络: " + state.getMsg(), null, 4, null);
                                    MXMesh mXMesh3 = MXMesh.INSTANCE;
                                    mXMesh3.setUseNetworkKey(str3);
                                    byte[] networkKeyId = mXMesh3.getNetworkKeyId(str3);
                                    if (networkKeyId != null) {
                                        MxScan.INSTANCE.setUseNetworkKeyId(networkKeyId);
                                    }
                                }
                            }, 2, null);
                        } else {
                            mXMesh2.setUseNetworkKey(str3);
                            byte[] networkKeyId = mXMesh2.getNetworkKeyId(str3);
                            if (networkKeyId != null) {
                                MxScan.INSTANCE.setUseNetworkKeyId(networkKeyId);
                            }
                        }
                    }
                    Integer num = MeshInitHelper.phoneUnicastAddress;
                    if (num != null) {
                        MXMesh.INSTANCE.setProvisionerUnicastAddress(num.intValue());
                    }
                    Logger.d$default(logger, "MeshInitHelper", "设置手机单播地址: 0x" + MeshInitHelper.phoneUnicastAddress, null, 4, null);
                    MeshConfig meshConfig2 = serverMeshConfig;
                    Long longOrNull = (meshConfig2 == null || (meshId2 = meshConfig2.getMeshId()) == null) ? null : StringsKt__StringNumberConversionsKt.toLongOrNull(meshId2);
                    MeshConfig meshConfig3 = serverMeshConfig;
                    String unicastAddress = (meshConfig3 == null || (provisioner = meshConfig3.getProvisioner()) == null) ? null : provisioner.getUnicastAddress();
                    if (longOrNull != null && unicastAddress != null && !StringsKt__StringsJVMKt.isBlank(unicastAddress)) {
                        BuildersKt__Builders_commonKt.launch$default(MeshInitHelper.scope, null, null, new AnonymousClass3(longOrNull, unicastAddress, callback, null), 3, null);
                    } else {
                        Logger.e$default(logger, "MeshInitHelper", "meshId 或 uniAddr 为空，跳过 SEQ 初始化", null, 4, null);
                        MeshInitHelper.INSTANCE.registerMeshCallbacks();
                        Function2<Boolean, MeshError, Unit> function2 = callback;
                        if (function2 != null) {
                            function2.mo86887invoke(Boolean.TRUE, MeshError.SUCCESS);
                        }
                    }
                } else {
                    Function2<Boolean, MeshError, Unit> function22 = callback;
                    if (function22 != null) {
                        function22.mo86887invoke(Boolean.FALSE, (MeshError) BaseMapper.transform$default(MeshInitHelper.INSTANCE.getErrorMapper(), importState, 0, 2, null));
                    }
                }
                Logger.d$default(logger, "MeshInitHelper", "initMeshNetwork: Mesh网络初始化完成", null, 4, null);
            }

            /* JADX INFO: renamed from: com.tmall.campus.mesh.MeshInitHelper$initMeshNetwork$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: MeshInitHelper.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.mesh.MeshInitHelper$initMeshNetwork$1$3", m86453f = "MeshInitHelper.kt", m86454i = {}, m86455l = {103}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Function2<Boolean, MeshError, Unit> $callback;
                final /* synthetic */ Long $meshId;
                final /* synthetic */ String $uniAddr;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public AnonymousClass3(Long l, String str, Function2<? super Boolean, ? super MeshError, Unit> function2, Continuation<? super AnonymousClass3> continuation) {
                    super(2, continuation);
                    this.$meshId = l;
                    this.$uniAddr = str;
                    this.$callback = function2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass3(this.$meshId, this.$uniAddr, this.$callback, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SEQManager sEQManager = SEQManager.INSTANCE;
                        long jLongValue = this.$meshId.longValue();
                        String str = this.$uniAddr;
                        this.label = 1;
                        obj = sEQManager.fetchSeqAndInit(jLongValue, str, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    long jLongValue2 = ((Number) obj).longValue();
                    MXMesh.INSTANCE.setMeshMessageSequence((int) jLongValue2);
                    Logger.d$default(Logger.INSTANCE, "MeshInitHelper", "初始化 SEQ 完成: startSeq=" + jLongValue2, null, 4, null);
                    MeshInitHelper.INSTANCE.registerMeshCallbacks();
                    Function2<Boolean, MeshError, Unit> function2 = this.$callback;
                    if (function2 != null) {
                        function2.mo86887invoke(Boxing.boxBoolean(true), MeshError.SUCCESS);
                    }
                    return Unit.INSTANCE;
                }
            }
        });
    }

    public final void applyMeshConfig(MeshConfig config) {
        MeshConfig.Provisioner provisioner;
        String unicastAddress;
        List<MeshConfig.NetKey> netKeys;
        MeshConfig.NetKey netKey;
        List<MeshConfig.AppKey> appKeys;
        MeshConfig.AppKey appKey;
        List<MeshConfig.NetKey> netKeys2;
        MeshConfig.NetKey netKey2;
        Integer intOrNull = null;
        currentNetworkKey = (config == null || (netKeys2 = config.getNetKeys()) == null || (netKey2 = (MeshConfig.NetKey) CollectionsKt___CollectionsKt.firstOrNull((List) netKeys2)) == null) ? null : netKey2.getKey();
        currentAppKey = (config == null || (netKeys = config.getNetKeys()) == null || (netKey = (MeshConfig.NetKey) CollectionsKt___CollectionsKt.firstOrNull((List) netKeys)) == null || (appKeys = netKey.getAppKeys()) == null || (appKey = (MeshConfig.AppKey) CollectionsKt___CollectionsKt.firstOrNull((List) appKeys)) == null) ? null : appKey.getKey();
        if (config != null && (provisioner = config.getProvisioner()) != null && (unicastAddress = provisioner.getUnicastAddress()) != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(unicastAddress, 16);
        }
        phoneUnicastAddress = intOrNull;
        Logger.d$default(Logger.INSTANCE, "MeshInitHelper", "已应用服务端MeshConfig networkKey=" + currentNetworkKey + " appKey=" + currentAppKey + " phoneUnicastAddress=" + phoneUnicastAddress, null, 4, null);
    }

    public final void registerMeshCallbacks() {
        MXMesh mXMesh = MXMesh.INSTANCE;
        mXMesh.setReceiveMeshMessageCallback(new Function1<Map<String, ? extends Object>, Unit>() { // from class: com.tmall.campus.mesh.MeshInitHelper.registerMeshCallbacks.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Object> map) {
                invoke2(map);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Map<String, ? extends Object> resultMap) {
                Object obj;
                Intrinsics.checkNotNullParameter(resultMap, "resultMap");
                Logger logger = Logger.INSTANCE;
                Logger.d$default(logger, "MeshInitHelper", "===> 收到Mesh消息，所有字段: " + resultMap.keySet(), null, 4, null);
                if (resultMap.containsKey(AlipayConstant.SSO_ALIPAY_UUID_KEY) && resultMap.containsKey("data") && (obj = resultMap.get("data")) != null && (obj instanceof byte[])) {
                    Logger.d$default(logger, "MeshInitHelper", "收到设备数据HEX: " + MeshParserUtils.bytesToHex((byte[]) obj, false), null, 4, null);
                }
            }
        });
        mXMesh.setMeshMessageSequenceUpdatedCallback(50, new Function1<Integer, Unit>() { // from class: com.tmall.campus.mesh.MeshInitHelper.registerMeshCallbacks.2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                Logger.d$default(Logger.INSTANCE, "MeshInitHelper", "Mesh消息序列号更新: " + i, null, 4, null);
                SEQManager.INSTANCE.onSequenceUpdated((long) i);
            }
        });
        mXMesh.setIvIndexUpdatedCallback(new Function1<Integer, Unit>() { // from class: com.tmall.campus.mesh.MeshInitHelper.registerMeshCallbacks.3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                Logger.d$default(Logger.INSTANCE, "MeshInitHelper", "IVIndex更新: " + i, null, 4, null);
            }
        });
        AppInfo.INSTANCE.getApplication().registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() { // from class: com.tmall.campus.mesh.MeshInitHelper.registerMeshCallbacks.4
            @Override // com.tmall.campus.utils.ActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                String name = activity.getClass().getName();
                AppInfo appInfo = AppInfo.INSTANCE;
                if (appInfo.isDebug()) {
                    Intrinsics.checkNotNull(name);
                    if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "CampusWebActivity", false, 2, (Object) null)) {
                        Intent intent = activity.getIntent();
                        String stringExtra = intent != null ? intent.getStringExtra("url") : null;
                        if (stringExtra != null && StringsKt__StringsKt.contains$default((CharSequence) stringExtra, (CharSequence) "campus-dormitory-m", false, 2, (Object) null)) {
                            Logger.d$default(Logger.INSTANCE, "MeshInitHelper", "监听到智能宿舍页面关闭，断开 Mesh 代理节点", null, 4, null);
                            MeshProxyHelper.INSTANCE.disconnect();
                        }
                    }
                }
                appInfo.getApplication().unregisterActivityLifecycleCallbacks(this);
            }
        });
    }

    public final void checkScanNetworkKeyId() {
        String strJoinToString$default;
        String str = currentNetworkKey;
        if (str == null || str.length() == 0) {
            Logger.e$default(Logger.INSTANCE, "MeshInitHelper", "checkScanNetworkKeyId: currentNetworkKey 为空", null, 4, null);
            return;
        }
        byte[] networkKeyId = MXMesh.INSTANCE.getNetworkKeyId(str);
        if (networkKeyId == null || (strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(networkKeyId, (CharSequence) SymbolExpUtil.SYMBOL_COLON, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) new Function1<Byte, CharSequence>() { // from class: com.tmall.campus.mesh.MeshInitHelper$checkScanNetworkKeyId$keyIdHex$1
            @NotNull
            public final CharSequence invoke(byte b) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                return str2;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Byte b) {
                return invoke(b.byteValue());
            }
        }, 30, (Object) null)) == null) {
            strJoinToString$default = "null";
        }
        Logger.d$default(Logger.INSTANCE, "MeshInitHelper", "checkScanNetworkKeyId: networkKey=" + str + " keyIdHex=" + strJoinToString$default, null, 4, null);
    }
}
