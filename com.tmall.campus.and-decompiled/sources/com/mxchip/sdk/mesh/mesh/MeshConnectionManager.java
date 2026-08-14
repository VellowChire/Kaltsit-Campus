package com.mxchip.sdk.mesh.mesh;

import android.bluetooth.BluetoothDevice;
import com.mxchip.sdk.mesh.MXMesh;
import com.mxchip.sdk.mesh.bean.MeshState;
import com.mxchip.sdk.mesh.bean.provision.ProvisionerProgress;
import com.mxchip.sdk.mesh.mesh.data.IRequest;
import com.mxchip.sdk.nordicmesh.MeshNetwork;
import com.mxchip.sdk.nordicmesh.NetworkKey;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState;
import com.mxchip.sdk.nordicmesh.utils.AuthenticationOOBMethods;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MeshConnectionManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u000f\b\u0000\u0018\u0000 >2\u00020\u0001:\u0001>B\u000f\u0012\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b<\u0010=J\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u001d\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J=\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\n\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00040\u0013¢\u0006\u0004\b\u0015\u0010\u0016JE\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\n\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00040\u0013¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b\"\u0010#J#\u0010$\u001a\u00020\u00042\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u000f¢\u0006\u0004\b'\u0010(J\u001d\u0010+\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R3\u00105\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\t008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104RG\u00108\u001a.\u0012\u0004\u0012\u00020\u0002\u0012$\u0012\"\u0012\u0004\u0012\u00020\n\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00040\u0013008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b7\u00104R'\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u00102\u001a\u0004\b:\u00104¨\u0006?"}, m86443d2 = {"Lcom/mxchip/sdk/mesh/mesh/MeshConnectionManager;", "", "", AlipayConstant.SSO_ALIPAY_UUID_KEY, "", "destroyProvisioningData", "(Ljava/lang/String;)V", "Landroid/bluetooth/BluetoothDevice;", "bluetoothDevice", "Lkotlin/Function1;", "Lcom/mxchip/sdk/mesh/bean/MeshState;", "callback", "connect", "(Landroid/bluetooth/BluetoothDevice;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "disConnect", "", "unicastAddress", "setUnprovisionedNodeUnicastAddress", "(Ljava/lang/String;I)V", "Lkotlin/Function2;", "", "identifyNode", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "Lcom/mxchip/sdk/nordicmesh/utils/AuthenticationOOBMethods;", "authMethod", "startProvisioning", "(Ljava/lang/String;Lcom/mxchip/sdk/nordicmesh/utils/AuthenticationOOBMethods;Lkotlin/jvm/functions/Function2;)V", "Lcom/mxchip/sdk/nordicmesh/MeshNetwork;", "getMeshNetwork", "()Lcom/mxchip/sdk/nordicmesh/MeshNetwork;", "", "isConnectedToProxy", "()Z", "Lcom/mxchip/sdk/nordicmesh/NetworkKey;", "getCurrentNetworkKey", "()Lcom/mxchip/sdk/nordicmesh/NetworkKey;", "setIvIndexUpdatedCallback", "(Lkotlin/jvm/functions/Function1;)V", "ivIndex", "setIvIndex", "(I)V", "Lcom/mxchip/sdk/mesh/mesh/data/IRequest;", "iRequest", "setOtherService", "(Ljava/lang/String;Lcom/mxchip/sdk/mesh/mesh/data/IRequest;)V", "Lcom/mxchip/sdk/mesh/mesh/NrfMeshRepository;", "mNrfMeshManager", "Lcom/mxchip/sdk/mesh/mesh/NrfMeshRepository;", "", "mSingleConnectCallback$delegate", "Lkotlin/Lazy;", "getMSingleConnectCallback", "()Ljava/util/Map;", "mSingleConnectCallback", "mProvisioningStatesCallback$delegate", "getMProvisioningStatesCallback", "mProvisioningStatesCallback", "unprovisionedNodeUnicastAddressMap$delegate", "getUnprovisionedNodeUnicastAddressMap", "unprovisionedNodeUnicastAddressMap", "<init>", "(Lcom/mxchip/sdk/mesh/mesh/NrfMeshRepository;)V", "Companion", "lib-mesh_release"}, m86444k = 1, m86445mv = {1, 8, 0})
public final class MeshConnectionManager {

    @NotNull
    public final NrfMeshRepository mNrfMeshManager;

    /* JADX INFO: renamed from: mProvisioningStatesCallback$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mProvisioningStatesCallback;

    /* JADX INFO: renamed from: mSingleConnectCallback$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mSingleConnectCallback;

    /* JADX INFO: renamed from: unprovisionedNodeUnicastAddressMap$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy unprovisionedNodeUnicastAddressMap;

    public MeshConnectionManager(@NotNull NrfMeshRepository mNrfMeshManager) {
        Intrinsics.checkNotNullParameter(mNrfMeshManager, "mNrfMeshManager");
        this.mNrfMeshManager = mNrfMeshManager;
        this.mSingleConnectCallback = LazyKt__LazyJVMKt.lazy(new Function0<Map<String, Function1<? super MeshState, ? extends Unit>>>() { // from class: com.mxchip.sdk.mesh.mesh.MeshConnectionManager$mSingleConnectCallback$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Map<String, Function1<? super MeshState, ? extends Unit>> invoke() {
                return new LinkedHashMap();
            }
        });
        this.mProvisioningStatesCallback = LazyKt__LazyJVMKt.lazy(new Function0<Map<String, Function2<? super MeshState, ? super Map<String, ? extends Object>, ? extends Unit>>>() { // from class: com.mxchip.sdk.mesh.mesh.MeshConnectionManager$mProvisioningStatesCallback$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Map<String, Function2<? super MeshState, ? super Map<String, ? extends Object>, ? extends Unit>> invoke() {
                return new LinkedHashMap();
            }
        });
        this.unprovisionedNodeUnicastAddressMap = LazyKt__LazyJVMKt.lazy(new Function0<Map<String, Integer>>() { // from class: com.mxchip.sdk.mesh.mesh.MeshConnectionManager$unprovisionedNodeUnicastAddressMap$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Map<String, Integer> invoke() {
                return new LinkedHashMap();
            }
        });
        mNrfMeshManager.setConnectionStateCallback(new Function2<String, MeshState, Unit>() { // from class: com.mxchip.sdk.mesh.mesh.MeshConnectionManager.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(String str, MeshState meshState) {
                invoke2(str, meshState);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String uuid, @NotNull MeshState callback) {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                Intrinsics.checkNotNullParameter(callback, "callback");
                MeshLogger.info("MeshConnectionManager", "connectionState: " + callback.getMsg());
                if (MeshConnectionManager.this.getMSingleConnectCallback().containsKey(uuid)) {
                    Function1 function1 = (Function1) MeshConnectionManager.this.getMSingleConnectCallback().get(uuid);
                    if (function1 != null) {
                        function1.invoke(callback);
                        return;
                    }
                    return;
                }
                Function1<MeshState, Unit> connectStateCallback$lib_mesh_release = MXMesh.INSTANCE.getConnectStateCallback$lib_mesh_release();
                if (connectStateCallback$lib_mesh_release != null) {
                    connectStateCallback$lib_mesh_release.invoke(callback);
                }
            }
        });
        mNrfMeshManager.setProvisioningStateCallback(new Function2<String, ProvisionerProgress, Unit>() { // from class: com.mxchip.sdk.mesh.mesh.MeshConnectionManager.2

            /* JADX INFO: renamed from: com.mxchip.sdk.mesh.mesh.MeshConnectionManager$2$WhenMappings */
            /* JADX INFO: compiled from: MeshConnectionManager.kt */
            @Metadata(m86444k = 3, m86445mv = {1, 8, 0}, m86447xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[ProvisioningState.States.values().length];
                    try {
                        iArr[ProvisioningState.States.PROVISIONING_INVITE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[ProvisioningState.States.PROVISIONING_CAPABILITIES.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[ProvisioningState.States.PROVISIONING_COMPLETE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[ProvisioningState.States.PROVISIONING_AUTHENTICATION_STATIC_OOB_WAITING.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[ProvisioningState.States.PROVISIONING_CONFIRMATION_RECEIVED.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[ProvisioningState.States.PROVISIONING_RANDOM_RECEIVED.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    try {
                        iArr[ProvisioningState.States.PROVISIONING_FAILED.ordinal()] = 7;
                    } catch (NoSuchFieldError unused7) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(String str, ProvisionerProgress provisionerProgress) {
                invoke2(str, provisionerProgress);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String uuid, @NotNull ProvisionerProgress provisionerProgress) {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                Intrinsics.checkNotNullParameter(provisionerProgress, "provisionerProgress");
                Function2 function2 = (Function2) MeshConnectionManager.this.getMProvisioningStatesCallback().get(uuid);
                if (function2 != null) {
                    MeshConnectionManager meshConnectionManager = MeshConnectionManager.this;
                    switch (WhenMappings.$EnumSwitchMapping$0[provisionerProgress.getState().ordinal()]) {
                        case 1:
                            MeshLogger.info("MeshConnectionManager", "sending provisioning invite...");
                            break;
                        case 2:
                            MeshLogger.info("MeshConnectionManager", "provisioning capabilities received...");
                            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new MeshConnectionManager$2$1$1(provisionerProgress, function2, uuid, null), 3, null);
                            break;
                        case 3:
                            MeshLogger.info("MeshConnectionManager", "provisioning complete received...");
                            meshConnectionManager.destroyProvisioningData(uuid);
                            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new MeshConnectionManager$2$1$2(function2, uuid, null), 3, null);
                            break;
                        case 4:
                            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new MeshConnectionManager$2$1$3(meshConnectionManager.mNrfMeshManager.generateConfirmationKey(uuid), function2, uuid, null), 3, null);
                            break;
                        case 5:
                            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to(AlipayConstant.SSO_ALIPAY_UUID_KEY, uuid));
                            byte[] data = provisionerProgress.getData();
                            if (data != null) {
                                String dt = MeshParserUtils.bytesToHex(data, false);
                                MeshLogger.info("MeshConnectionManager", "provisioning confirmation received: " + dt);
                                Intrinsics.checkNotNullExpressionValue(dt, "dt");
                                mapMutableMapOf.put("data", dt);
                            }
                            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new MeshConnectionManager$2$1$5(function2, mapMutableMapOf, null), 3, null);
                            break;
                        case 6:
                            Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to(AlipayConstant.SSO_ALIPAY_UUID_KEY, uuid));
                            byte[] data2 = provisionerProgress.getData();
                            if (data2 != null) {
                                String dt2 = MeshParserUtils.bytesToHex(data2, false);
                                MeshLogger.info("MeshConnectionManager", "provisioning random received: " + dt2);
                                Intrinsics.checkNotNullExpressionValue(dt2, "dt");
                                mapMutableMapOf2.put("data", dt2);
                            }
                            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new MeshConnectionManager$2$1$7(function2, mapMutableMapOf2, null), 3, null);
                            break;
                        case 7:
                            MeshLogger.info("MeshConnectionManager", "Provisioning failed received...");
                            function2.mo86887invoke(MeshState.FAIL, null);
                            break;
                        default:
                            MeshLogger.info("MeshConnectionManager", "provisionerProgress: " + provisionerProgress.getState());
                            break;
                    }
                }
            }
        });
    }

    public final Map<String, Function1<MeshState, Unit>> getMSingleConnectCallback() {
        return (Map) this.mSingleConnectCallback.getValue();
    }

    public final Map<String, Function2<MeshState, Map<String, ? extends Object>, Unit>> getMProvisioningStatesCallback() {
        return (Map) this.mProvisioningStatesCallback.getValue();
    }

    public final Map<String, Integer> getUnprovisionedNodeUnicastAddressMap() {
        return (Map) this.unprovisionedNodeUnicastAddressMap.getValue();
    }

    public final void destroyProvisioningData(@Nullable String uuid) {
        if (uuid == null || uuid.length() == 0) {
            getMProvisioningStatesCallback().clear();
            getMSingleConnectCallback().clear();
            getUnprovisionedNodeUnicastAddressMap().clear();
        } else {
            String upperCase = uuid.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            getMProvisioningStatesCallback().remove(upperCase);
            getMSingleConnectCallback().remove(upperCase);
            getUnprovisionedNodeUnicastAddressMap().remove(upperCase);
        }
        this.mNrfMeshManager.clearProvisioningCache(uuid);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void connect(@NotNull BluetoothDevice bluetoothDevice, @Nullable String uuid, @Nullable Function1<? super MeshState, Unit> callback) {
        Intrinsics.checkNotNullParameter(bluetoothDevice, "bluetoothDevice");
        if (uuid == null || uuid.length() == 0) {
            getMSingleConnectCallback().clear();
        } else if (callback != 0) {
            Map<String, Function1<MeshState, Unit>> mSingleConnectCallback = getMSingleConnectCallback();
            String upperCase = uuid.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            mSingleConnectCallback.put(upperCase, callback);
        }
        this.mNrfMeshManager.connect(bluetoothDevice, uuid);
    }

    public final void disConnect(@Nullable String uuid) {
        if (uuid == null || uuid.length() == 0) {
            getMSingleConnectCallback().clear();
        } else {
            Map<String, Function1<MeshState, Unit>> mSingleConnectCallback = getMSingleConnectCallback();
            String upperCase = uuid.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            mSingleConnectCallback.remove(upperCase);
        }
        this.mNrfMeshManager.disconnect(uuid);
    }

    public final void setUnprovisionedNodeUnicastAddress(@NotNull String uuid, int unicastAddress) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Integer numValueOf = Integer.valueOf(unicastAddress);
        Map<String, Integer> unprovisionedNodeUnicastAddressMap = getUnprovisionedNodeUnicastAddressMap();
        String upperCase = uuid.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        unprovisionedNodeUnicastAddressMap.put(upperCase, numValueOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void identifyNode(@NotNull String uuid, @NotNull Function2<? super MeshState, ? super Map<String, ? extends Object>, Unit> callback) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MeshLogger.info("MeshConnectionManager", "identifyNode()");
        if (getCurrentNetworkKey() == null) {
            callback.mo86887invoke(MeshState.NET_KEY_NOT_EXIST, null);
            return;
        }
        String upperCase = uuid.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        if (upperCase.length() == 0) {
            callback.mo86887invoke(MeshState.UUID_EMPTY, null);
        } else {
            getMProvisioningStatesCallback().put(upperCase, callback);
            this.mNrfMeshManager.identifyNode(upperCase);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void startProvisioning(@NotNull String uuid, @NotNull AuthenticationOOBMethods authMethod, @NotNull Function2<? super MeshState, ? super Map<String, ? extends Object>, Unit> callback) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(authMethod, "authMethod");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MeshLogger.info("MeshConnectionManager", "startProvisioning()");
        if (getMeshNetwork() == null) {
            callback.mo86887invoke(MeshState.NOT_INIT, null);
            return;
        }
        String upperCase = uuid.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        if (upperCase.length() == 0) {
            callback.mo86887invoke(MeshState.UUID_EMPTY, null);
            return;
        }
        Integer num = getUnprovisionedNodeUnicastAddressMap().get(upperCase);
        if (num == null) {
            callback.mo86887invoke(MeshState.PROVISIONING_UNICAST_ADDRESS_IS_NULL, null);
        } else {
            getMProvisioningStatesCallback().put(upperCase, callback);
            this.mNrfMeshManager.startProvisioning(upperCase, num.intValue(), authMethod);
        }
    }

    @Nullable
    public final MeshNetwork getMeshNetwork() {
        return this.mNrfMeshManager.getMMeshNetwork();
    }

    public final boolean isConnectedToProxy() {
        return this.mNrfMeshManager.isConnectedToProxy();
    }

    @Nullable
    public final NetworkKey getCurrentNetworkKey() {
        MeshNetwork meshNetwork = getMeshNetwork();
        if (meshNetwork != null) {
            return meshNetwork.getPrimaryNetworkKey();
        }
        return null;
    }

    public final void setIvIndexUpdatedCallback(@Nullable Function1<? super Integer, Unit> callback) {
        this.mNrfMeshManager.setIvIndexUpdatedCallback(callback);
    }

    public final void setIvIndex(int ivIndex) {
        this.mNrfMeshManager.setIvIndex(ivIndex);
    }

    public final void setOtherService(@NotNull String uuid, @NotNull IRequest iRequest) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(iRequest, "iRequest");
        this.mNrfMeshManager.setOtherService(uuid, iRequest);
    }
}
