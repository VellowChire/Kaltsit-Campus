package com.mxchip.sdk.mesh.mesh;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import com.mxchip.sdk.mesh.bean.MeshState;
import com.mxchip.sdk.mesh.bean.provision.ProvisionerProgress;
import com.mxchip.sdk.mesh.mesh.data.IRequest;
import com.mxchip.sdk.nordicmesh.IvIndex;
import com.mxchip.sdk.nordicmesh.MeshManagerApi;
import com.mxchip.sdk.nordicmesh.MeshManagerCallbacks;
import com.mxchip.sdk.nordicmesh.MeshNetwork;
import com.mxchip.sdk.nordicmesh.MeshProvisioningStatusCallbacks;
import com.mxchip.sdk.nordicmesh.MeshStatusCallbacks;
import com.mxchip.sdk.nordicmesh.NodeKey;
import com.mxchip.sdk.nordicmesh.Provisioner;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState;
import com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedMeshNode;
import com.mxchip.sdk.nordicmesh.transport.MeshMessage;
import com.mxchip.sdk.nordicmesh.transport.ProvisionedMeshNode;
import com.mxchip.sdk.nordicmesh.utils.AuthenticationOOBMethods;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NrfMeshRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0000\u0018\u0000 \u007f2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u007fB\u000f\u0012\u0006\u0010c\u001a\u00020b¢\u0006\u0004\b}\u0010~J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\u00072\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015JE\u0010\u001c\u001a\u00020\u000726\u0010\u001b\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00070\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00072\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\u0004\b\u001f\u0010\u0015J'\u0010!\u001a\u00020\u00072\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00070\u0016¢\u0006\u0004\b!\u0010\u001dJ\u001f\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b&\u0010\tJ\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b*\u0010\tJ%\u0010.\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u00122\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b2\u0010\tJ'\u00107\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00122\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J'\u00109\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00122\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b9\u00108J\u0017\u0010:\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u0005H\u0016¢\u0006\u0004\b:\u0010\tJ\u0017\u0010;\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u0005H\u0016¢\u0006\u0004\b;\u0010\tJ'\u0010>\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u0012H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\u00072\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u001f\u0010E\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020D2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\bE\u0010FJ\u001f\u0010G\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\u00072\u0006\u0010K\u001a\u00020\u0012H\u0016¢\u0006\u0004\bL\u0010MJ\u0015\u0010N\u001a\u00020\u00072\u0006\u0010K\u001a\u00020\u0012¢\u0006\u0004\bN\u0010MJ)\u0010R\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020D2\u0006\u0010P\u001a\u00020O2\b\u0010Q\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\bR\u0010SJ'\u0010T\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010P\u001a\u00020O2\u0006\u0010Q\u001a\u000205H\u0016¢\u0006\u0004\bT\u0010UJ'\u0010V\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010P\u001a\u00020O2\u0006\u0010Q\u001a\u000205H\u0016¢\u0006\u0004\bV\u0010WJ\u001f\u0010Z\u001a\u00020\u00072\u0006\u0010X\u001a\u00020\u00122\u0006\u0010Y\u001a\u00020\u001eH\u0016¢\u0006\u0004\bZ\u0010[J\u001d\u0010]\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020\u00122\u0006\u0010<\u001a\u00020\u001e¢\u0006\u0004\b]\u0010[J\u001d\u0010`\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010_\u001a\u00020^¢\u0006\u0004\b`\u0010aR\u0014\u0010c\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR(\u0010f\u001a\u0004\u0018\u00010@2\b\u0010e\u001a\u0004\u0018\u00010@8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u0014\u0010k\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR7\u0010s\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0mj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n`n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR7\u0010v\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050mj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bt\u0010p\u001a\u0004\bu\u0010rR$\u0010w\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR*\u0010y\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR$\u0010{\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010xR*\u0010|\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010z¨\u0006\u0080\u0001"}, m86443d2 = {"Lcom/mxchip/sdk/mesh/mesh/NrfMeshRepository;", "Lcom/mxchip/sdk/nordicmesh/MeshManagerCallbacks;", "Lcom/mxchip/sdk/mesh/mesh/BleMeshManagerCallbacks;", "Lcom/mxchip/sdk/nordicmesh/MeshProvisioningStatusCallbacks;", "Lcom/mxchip/sdk/nordicmesh/MeshStatusCallbacks;", "", AlipayConstant.SSO_ALIPAY_UUID_KEY, "", "internalDisConnect", "(Ljava/lang/String;)V", "Lcom/mxchip/sdk/mesh/mesh/BleMeshManager;", "getProxyBleMeshManager", "()Lcom/mxchip/sdk/mesh/mesh/BleMeshManager;", "Lcom/mxchip/sdk/nordicmesh/transport/ProvisionedMeshNode;", "meshNode", "updateProvisionedNodeList", "(Lcom/mxchip/sdk/nordicmesh/transport/ProvisionedMeshNode;)V", "Lkotlin/Function1;", "", "callback", "setIvIndexUpdatedCallback", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "Lcom/mxchip/sdk/mesh/bean/MeshState;", "meshState", "cb", "setConnectionStateCallback", "(Lkotlin/jvm/functions/Function2;)V", "Lcom/mxchip/sdk/nordicmesh/transport/MeshMessage;", "setMeshMessageCallback", "Lcom/mxchip/sdk/mesh/bean/provision/ProvisionerProgress;", "setProvisioningStateCallback", "Landroid/bluetooth/BluetoothDevice;", "bluetoothDevice", "connect", "(Landroid/bluetooth/BluetoothDevice;Ljava/lang/String;)V", "disconnect", "", "isConnectedToProxy", "()Z", "identifyNode", "unicastAddress", "Lcom/mxchip/sdk/nordicmesh/utils/AuthenticationOOBMethods;", "authMethod", "startProvisioning", "(Ljava/lang/String;ILcom/mxchip/sdk/nordicmesh/utils/AuthenticationOOBMethods;)V", "generateConfirmationKey", "(Ljava/lang/String;)Ljava/lang/String;", "clearProvisioningCache", "deviceMac", "mtu", "", "pdu", "onDataReceived", "(Ljava/lang/String;I[B)V", "onDataSent", "onDeviceDisconnected", "onDeviceReady", "message", "errorCode", MessageID.onError, "(Ljava/lang/String;Ljava/lang/String;I)V", "Lcom/mxchip/sdk/nordicmesh/MeshNetwork;", "meshNetwork", "onNetworkLoaded", "(Lcom/mxchip/sdk/nordicmesh/MeshNetwork;)V", "Lcom/mxchip/sdk/nordicmesh/provisionerstates/UnprovisionedMeshNode;", "sendProvisioningPdu", "(Lcom/mxchip/sdk/nordicmesh/provisionerstates/UnprovisionedMeshNode;[B)V", "onMeshPduCreated", "(Ljava/lang/String;[B)V", "getMtu", "(Ljava/lang/String;)I", "ivIndex", "ivIndexChanged", "(I)V", "setIvIndex", "Lcom/mxchip/sdk/nordicmesh/provisionerstates/ProvisioningState$States;", "state", "data", "onProvisioningStateChanged", "(Lcom/mxchip/sdk/nordicmesh/provisionerstates/UnprovisionedMeshNode;Lcom/mxchip/sdk/nordicmesh/provisionerstates/ProvisioningState$States;[B)V", "onProvisioningFailed", "(Ljava/lang/String;Lcom/mxchip/sdk/nordicmesh/provisionerstates/ProvisioningState$States;[B)V", "onProvisioningCompleted", "(Lcom/mxchip/sdk/nordicmesh/transport/ProvisionedMeshNode;Lcom/mxchip/sdk/nordicmesh/provisionerstates/ProvisioningState$States;[B)V", "src", "meshMessage", "onMeshMessageReceived", "(ILcom/mxchip/sdk/nordicmesh/transport/MeshMessage;)V", "dst", "createMeshPdu", "Lcom/mxchip/sdk/mesh/mesh/data/IRequest;", "iRequest", "setOtherService", "(Ljava/lang/String;Lcom/mxchip/sdk/mesh/mesh/data/IRequest;)V", "Landroid/content/Context;", "mContext", "Landroid/content/Context;", "<set-?>", "mMeshNetwork", "Lcom/mxchip/sdk/nordicmesh/MeshNetwork;", "getMMeshNetwork", "()Lcom/mxchip/sdk/nordicmesh/MeshNetwork;", "Lcom/mxchip/sdk/nordicmesh/MeshManagerApi;", "meshManagerApi", "Lcom/mxchip/sdk/nordicmesh/MeshManagerApi;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "bleMeshManagerMap$delegate", "Lkotlin/Lazy;", "getBleMeshManagerMap", "()Ljava/util/HashMap;", "bleMeshManagerMap", "tempMacUUIDMap$delegate", "getTempMacUUIDMap", "tempMacUUIDMap", "ivIndexUpdatedCallback", "Lkotlin/jvm/functions/Function1;", "connectStateCallback", "Lkotlin/jvm/functions/Function2;", "meshMessageCallback", "provisioningStateCallback", "<init>", "(Landroid/content/Context;)V", "Companion", "lib-mesh_release"}, m86444k = 1, m86445mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nNrfMeshRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NrfMeshRepository.kt\ncom/mxchip/sdk/mesh/mesh/NrfMeshRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,419:1\n1855#2,2:420\n533#2,6:422\n533#2,6:428\n533#2,6:434\n*S KotlinDebug\n*F\n+ 1 NrfMeshRepository.kt\ncom/mxchip/sdk/mesh/mesh/NrfMeshRepository\n*L\n100#1:420,2\n124#1:422,6\n264#1:428,6\n278#1:434,6\n*E\n"})
public final class NrfMeshRepository implements MeshManagerCallbacks, BleMeshManagerCallbacks, MeshProvisioningStatusCallbacks, MeshStatusCallbacks {

    /* JADX INFO: renamed from: bleMeshManagerMap$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy bleMeshManagerMap;

    @Nullable
    public Function2<? super String, ? super MeshState, Unit> connectStateCallback;

    @Nullable
    public Function1<? super Integer, Unit> ivIndexUpdatedCallback;

    @NotNull
    public final Context mContext;

    @Nullable
    public MeshNetwork mMeshNetwork;

    @NotNull
    public final MeshManagerApi meshManagerApi;

    @Nullable
    public Function1<? super MeshMessage, Unit> meshMessageCallback;

    @Nullable
    public Function2<? super String, ? super ProvisionerProgress, Unit> provisioningStateCallback;

    /* JADX INFO: renamed from: tempMacUUIDMap$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tempMacUUIDMap;

    public NrfMeshRepository(@NotNull Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        MeshManagerApi meshManagerApi = new MeshManagerApi(mContext);
        this.meshManagerApi = meshManagerApi;
        this.bleMeshManagerMap = LazyKt__LazyJVMKt.lazy(new Function0<HashMap<String, BleMeshManager>>() { // from class: com.mxchip.sdk.mesh.mesh.NrfMeshRepository$bleMeshManagerMap$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final HashMap<String, BleMeshManager> invoke() {
                return new HashMap<>();
            }
        });
        this.tempMacUUIDMap = LazyKt__LazyJVMKt.lazy(new Function0<HashMap<String, String>>() { // from class: com.mxchip.sdk.mesh.mesh.NrfMeshRepository$tempMacUUIDMap$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final HashMap<String, String> invoke() {
                return new HashMap<>();
            }
        });
        meshManagerApi.setMeshManagerCallbacks(this);
        meshManagerApi.setProvisioningStatusCallbacks(this);
        meshManagerApi.setMeshStatusCallbacks(this);
        meshManagerApi.loadMeshNetwork();
    }

    @Nullable
    public final MeshNetwork getMMeshNetwork() {
        return this.mMeshNetwork;
    }

    public final HashMap<String, BleMeshManager> getBleMeshManagerMap() {
        return (HashMap) this.bleMeshManagerMap.getValue();
    }

    public final HashMap<String, String> getTempMacUUIDMap() {
        return (HashMap) this.tempMacUUIDMap.getValue();
    }

    public final void setIvIndexUpdatedCallback(@Nullable Function1<? super Integer, Unit> callback) {
        this.ivIndexUpdatedCallback = callback;
    }

    public final void setConnectionStateCallback(@NotNull Function2<? super String, ? super MeshState, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.connectStateCallback = cb;
    }

    public final void setMeshMessageCallback(@NotNull Function1<? super MeshMessage, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.meshMessageCallback = cb;
    }

    public final void setProvisioningStateCallback(@NotNull Function2<? super String, ? super ProvisionerProgress, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.provisioningStateCallback = cb;
    }

    public final void connect(@NotNull BluetoothDevice bluetoothDevice, @Nullable String uuid) throws InterruptedException {
        String upperCase;
        Intrinsics.checkNotNullParameter(bluetoothDevice, "bluetoothDevice");
        String deviceMac = bluetoothDevice.getAddress();
        MeshLogger.info("NrfMeshRepository", "connect() uuid: " + uuid);
        if (uuid == null || uuid.length() == 0) {
            upperCase = "PROXY";
        } else {
            upperCase = uuid.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        }
        BleMeshManager bleMeshManager = getBleMeshManagerMap().get(upperCase);
        if (bleMeshManager != null) {
            MeshLogger.info("NrfMeshRepository", "release old connected");
            bleMeshManager.closeGatt();
            Thread.sleep(500L);
        }
        HashMap<String, String> tempMacUUIDMap = getTempMacUUIDMap();
        Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
        tempMacUUIDMap.put(deviceMac, upperCase);
        BleMeshManager bleMeshManager2 = new BleMeshManager(this.mContext, this);
        getBleMeshManagerMap().put(upperCase, bleMeshManager2);
        bleMeshManager2.connect(bluetoothDevice);
    }

    public final void disconnect(@Nullable String uuid) {
        if (uuid == null || uuid.length() == 0) {
            ArrayList arrayList = new ArrayList();
            Collection<BleMeshManager> collectionValues = getBleMeshManagerMap().values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "bleMeshManagerMap.values");
            arrayList.addAll(collectionValues);
            getBleMeshManagerMap().clear();
            getTempMacUUIDMap().clear();
            MeshLogger.info("NrfMeshRepository", "disconnect() release all connections: " + arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((BleMeshManager) it.next()).closeGatt();
            }
            arrayList.clear();
            return;
        }
        MeshLogger.info("NrfMeshRepository", "disconnect() uuid: " + uuid);
        internalDisConnect(uuid);
    }

    public final void internalDisConnect(String uuid) {
        String upperCase = uuid.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        BleMeshManager bleMeshManager = getBleMeshManagerMap().get(upperCase);
        getBleMeshManagerMap().remove(upperCase);
        if (bleMeshManager != null) {
            bleMeshManager.closeGatt();
        }
    }

    public final boolean isConnectedToProxy() {
        return getProxyBleMeshManager() != null;
    }

    public final BleMeshManager getProxyBleMeshManager() {
        Object objPrevious;
        BleMeshManager bleMeshManager = getBleMeshManagerMap().get("PROXY");
        if (bleMeshManager != null && bleMeshManager.getMIsDeviceReady()) {
            return getBleMeshManagerMap().get("PROXY");
        }
        ArrayList arrayList = new ArrayList();
        Collection<BleMeshManager> collectionValues = getBleMeshManagerMap().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "bleMeshManagerMap.values");
        arrayList.addAll(collectionValues);
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            if (((BleMeshManager) objPrevious).getMIsDeviceReady()) {
                break;
            }
        }
        return (BleMeshManager) objPrevious;
    }

    public final void identifyNode(@NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.meshManagerApi.identifyNode(UUID.fromString(uuid));
    }

    public final void startProvisioning(@NotNull String uuid, int unicastAddress, @NotNull AuthenticationOOBMethods authMethod) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(authMethod, "authMethod");
        this.meshManagerApi.startProvisioning(uuid, unicastAddress, authMethod);
    }

    @NotNull
    public final String generateConfirmationKey(@NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        String strGenerateConfirmationKey = this.meshManagerApi.generateConfirmationKey(uuid);
        Intrinsics.checkNotNullExpressionValue(strGenerateConfirmationKey, "meshManagerApi.generateConfirmationKey(uuid)");
        return strGenerateConfirmationKey;
    }

    public final void clearProvisioningCache(@Nullable String uuid) {
        if (uuid == null || uuid.length() == 0) {
            this.meshManagerApi.clearMeshProvisioningHandler();
        } else {
            this.meshManagerApi.removeMeshProvisioningHandler(uuid);
        }
    }

    @Override // com.mxchip.sdk.mesh.mesh.BleMeshManagerCallbacks
    public void onDataReceived(@NotNull String deviceMac, int mtu, @NotNull byte[] pdu) {
        Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
        Intrinsics.checkNotNullParameter(pdu, "pdu");
        String str = getTempMacUUIDMap().get(deviceMac);
        if (str == null) {
            str = "";
        }
        this.meshManagerApi.handleNotifications(str, mtu, pdu);
    }

    @Override // com.mxchip.sdk.mesh.mesh.BleMeshManagerCallbacks
    public void onDataSent(@NotNull String deviceMac, int mtu, @NotNull byte[] pdu) {
        Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
        Intrinsics.checkNotNullParameter(pdu, "pdu");
        MeshLogger.debug("NrfMeshRepository", "onDataSent()");
        this.meshManagerApi.handleWriteCallbacks(getTempMacUUIDMap().get(deviceMac), mtu, pdu);
    }

    @Override // com.mxchip.sdk.mesh.mesh.BleMeshManagerCallbacks
    public void onDeviceDisconnected(@NotNull String deviceMac) {
        Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
        String str = getTempMacUUIDMap().get(deviceMac);
        if (str == null) {
            str = "";
        }
        MeshLogger.info("NrfMeshRepository", "onDeviceDisconnected() uuid: " + str);
        if (str.length() > 0) {
            internalDisConnect(str);
        }
        Function2<? super String, ? super MeshState, Unit> function2 = this.connectStateCallback;
        if (function2 != null) {
            function2.mo86887invoke(str, MeshState.DISCONNECTED);
        }
    }

    @Override // com.mxchip.sdk.mesh.mesh.BleMeshManagerCallbacks
    public void onDeviceReady(@NotNull String deviceMac) {
        Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
        String str = getTempMacUUIDMap().get(deviceMac);
        if (str == null) {
            str = "";
        }
        MeshLogger.info("NrfMeshRepository", "onDeviceReady() mac: " + deviceMac + " ,uuid: " + str);
        Function2<? super String, ? super MeshState, Unit> function2 = this.connectStateCallback;
        if (function2 != null) {
            function2.mo86887invoke(str, MeshState.SUCCESS);
        }
    }

    @Override // com.mxchip.sdk.mesh.mesh.BleMeshManagerCallbacks
    public void onError(@NotNull String deviceMac, @NotNull String message, int errorCode) {
        Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
        Intrinsics.checkNotNullParameter(message, "message");
        String str = getTempMacUUIDMap().get(deviceMac);
        if (str == null) {
            str = "";
        }
        MeshLogger.error("NrfMeshRepository", "onError() code: " + errorCode + ", msg: " + message + ",  mac: " + deviceMac + " ,uuid: " + str);
        Function2<? super String, ? super MeshState, Unit> function2 = this.connectStateCallback;
        if (function2 != null) {
            function2.mo86887invoke(str, MeshState.FAIL);
        }
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshManagerCallbacks
    public void onNetworkLoaded(@NotNull MeshNetwork meshNetwork) {
        List provisioners;
        Intrinsics.checkNotNullParameter(meshNetwork, "meshNetwork");
        MeshLogger.info("NrfMeshRepository", "onNetworkLoaded()");
        this.mMeshNetwork = meshNetwork;
        if (meshNetwork == null || meshNetwork.isProvisionerSelected() || (provisioners = meshNetwork.getProvisioners()) == null) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(provisioners, "provisioners");
        if (!provisioners.isEmpty()) {
            Provisioner provisioner = (Provisioner) provisioners.get(0);
            provisioner.setLastSelected(true);
            MeshNetwork meshNetwork2 = this.mMeshNetwork;
            if (meshNetwork2 != null) {
                meshNetwork2.selectProvisioner(provisioner);
            }
        }
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshManagerCallbacks
    public void sendProvisioningPdu(@NotNull UnprovisionedMeshNode meshNode, @NotNull byte[] pdu) {
        Intrinsics.checkNotNullParameter(meshNode, "meshNode");
        Intrinsics.checkNotNullParameter(pdu, "pdu");
        String string = meshNode.getDeviceUuid().toString();
        Intrinsics.checkNotNullExpressionValue(string, "meshNode.deviceUuid.toString()");
        String upperCase = string.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        BleMeshManager bleMeshManager = getBleMeshManagerMap().get(upperCase);
        if (bleMeshManager == null) {
            MeshLogger.error("NrfMeshRepository", "sendProvisioningPdu() bleMeshManager is null,uuid: " + upperCase);
            Function2<? super String, ? super ProvisionerProgress, Unit> function2 = this.provisioningStateCallback;
            if (function2 != null) {
                function2.mo86887invoke(upperCase, new ProvisionerProgress(ProvisioningState.States.PROVISIONING_FAILED, null, 2, null));
                return;
            }
            return;
        }
        bleMeshManager.sendData(pdu);
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshManagerCallbacks
    public void onMeshPduCreated(@NotNull String uuid, @NotNull byte[] pdu) {
        Object objPrevious;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(pdu, "pdu");
        HashMap<String, BleMeshManager> bleMeshManagerMap = getBleMeshManagerMap();
        String upperCase = uuid.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        BleMeshManager bleMeshManager = bleMeshManagerMap.get(upperCase);
        if (bleMeshManager == null && (bleMeshManager = getBleMeshManagerMap().get("PROXY")) == null) {
            Intrinsics.checkNotNullExpressionValue(getBleMeshManagerMap().values(), "bleMeshManagerMap.values");
            if (!r0.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Collection<BleMeshManager> collectionValues = getBleMeshManagerMap().values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "bleMeshManagerMap.values");
                arrayList.addAll(collectionValues);
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    } else {
                        objPrevious = listIterator.previous();
                        if (((BleMeshManager) objPrevious).getMIsDeviceReady()) {
                            break;
                        }
                    }
                }
                bleMeshManager = (BleMeshManager) objPrevious;
            }
        }
        if (bleMeshManager != null) {
            bleMeshManager.sendData(pdu);
        }
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshManagerCallbacks
    public int getMtu(@NotNull String uuid) {
        Object objPrevious;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        HashMap<String, BleMeshManager> bleMeshManagerMap = getBleMeshManagerMap();
        String upperCase = uuid.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        BleMeshManager bleMeshManager = bleMeshManagerMap.get(upperCase);
        if (bleMeshManager == null && (bleMeshManager = getBleMeshManagerMap().get("PROXY")) == null) {
            Intrinsics.checkNotNullExpressionValue(getBleMeshManagerMap().values(), "bleMeshManagerMap.values");
            if (!r0.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Collection<BleMeshManager> collectionValues = getBleMeshManagerMap().values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "bleMeshManagerMap.values");
                arrayList.addAll(collectionValues);
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    if (((BleMeshManager) objPrevious).getMIsDeviceReady()) {
                        break;
                    }
                }
                bleMeshManager = (BleMeshManager) objPrevious;
            }
        }
        if (bleMeshManager != null) {
            return bleMeshManager.getMaximumPacketSize();
        }
        return 125;
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshManagerCallbacks
    public void ivIndexChanged(int ivIndex) {
        Function1<? super Integer, Unit> function1 = this.ivIndexUpdatedCallback;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(ivIndex));
        }
    }

    public final void setIvIndex(int ivIndex) {
        MeshNetwork meshNetwork = this.mMeshNetwork;
        if (meshNetwork != null) {
            if (ivIndex > meshNetwork.getIvIndex().getIvIndex()) {
                meshNetwork.setIvIndex(new IvIndex(ivIndex, false, Calendar.getInstance()));
                MeshLogger.info("NrfMeshRepository", "ivIndex applying: " + meshNetwork.getIvIndex().getIvIndex());
                return;
            }
            MeshLogger.info("NrfMeshRepository", "ivIndex applying: " + meshNetwork.getIvIndex().getIvIndex() + " is not greater than " + ivIndex);
        }
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshProvisioningStatusCallbacks
    public void onProvisioningStateChanged(@NotNull UnprovisionedMeshNode meshNode, @NotNull ProvisioningState.States state, @Nullable byte[] data) {
        Intrinsics.checkNotNullParameter(meshNode, "meshNode");
        Intrinsics.checkNotNullParameter(state, "state");
        String string = meshNode.getDeviceUuid().toString();
        Intrinsics.checkNotNullExpressionValue(string, "meshNode.deviceUuid.toString()");
        String upperCase = string.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        ProvisioningState.States provisioningState = ProvisioningState.States.fromStatusCode(state.getState());
        Function2<? super String, ? super ProvisionerProgress, Unit> function2 = this.provisioningStateCallback;
        if (function2 != null) {
            Intrinsics.checkNotNullExpressionValue(provisioningState, "provisioningState");
            function2.mo86887invoke(upperCase, new ProvisionerProgress(provisioningState, data));
        }
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshProvisioningStatusCallbacks
    public void onProvisioningFailed(@NotNull String uuid, @NotNull ProvisioningState.States state, @NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(data, "data");
        String upperCase = uuid.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        Function2<? super String, ? super ProvisionerProgress, Unit> function2 = this.provisioningStateCallback;
        if (function2 != null) {
            ProvisioningState.States statesFromStatusCode = ProvisioningState.States.fromStatusCode(state.getState());
            Intrinsics.checkNotNullExpressionValue(statesFromStatusCode, "fromStatusCode(state.state)");
            function2.mo86887invoke(upperCase, new ProvisionerProgress(statesFromStatusCode, data));
        }
    }

    public final void updateProvisionedNodeList(ProvisionedMeshNode meshNode) {
        MeshNetwork meshNetwork = this.mMeshNetwork;
        Intrinsics.checkNotNull(meshNetwork);
        ProvisionedMeshNode node = meshNetwork.getNode(meshNode.getUuid());
        if (node == null) {
            MeshNetwork meshNetwork2 = this.mMeshNetwork;
            Intrinsics.checkNotNull(meshNetwork2);
            meshNetwork2.importProvisionedMeshNode(CollectionsKt__CollectionsJVMKt.listOf(meshNode), CollectionsKt__CollectionsKt.emptyList());
        } else {
            node.setMeshUuid(meshNode.getMeshUuid());
            node.setUnicastAddress(meshNode.getUnicastAddress());
            node.setDeviceKey(meshNode.getDeviceKey());
            node.setElements(meshNode.getElements());
            node.setAddedNetKeys(meshNode.getAddedNetKeys());
            node.setAddedAppKeys(meshNode.getAddedAppKeys());
        }
        MeshNetwork meshNetwork3 = this.mMeshNetwork;
        Intrinsics.checkNotNull(meshNetwork3);
        meshNetwork3.getSequenceNumbers().put(meshNode.getUnicastAddress(), meshNode.getSequenceNumber());
        if (meshNode.isSecurelyProvisioned()) {
            return;
        }
        for (NodeKey nodeKey : meshNode.getAddedNetKeys()) {
            MeshNetwork meshNetwork4 = this.mMeshNetwork;
            Intrinsics.checkNotNull(meshNetwork4);
            meshNetwork4.getNetKey(nodeKey.getIndex()).markAsInsecure();
        }
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshProvisioningStatusCallbacks
    public void onProvisioningCompleted(@NotNull ProvisionedMeshNode meshNode, @NotNull ProvisioningState.States state, @NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(meshNode, "meshNode");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(data, "data");
        updateProvisionedNodeList(meshNode);
        String uuid = meshNode.getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "meshNode.uuid");
        String upperCase = uuid.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        this.meshManagerApi.removeMeshProvisioningHandler(upperCase);
        Function2<? super String, ? super ProvisionerProgress, Unit> function2 = this.provisioningStateCallback;
        if (function2 != null) {
            ProvisioningState.States statesFromStatusCode = ProvisioningState.States.fromStatusCode(state.getState());
            Intrinsics.checkNotNullExpressionValue(statesFromStatusCode, "fromStatusCode(state.state)");
            function2.mo86887invoke(upperCase, new ProvisionerProgress(statesFromStatusCode, data));
        }
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshStatusCallbacks
    public void onMeshMessageReceived(int src, @NotNull MeshMessage meshMessage) {
        Intrinsics.checkNotNullParameter(meshMessage, "meshMessage");
        Function1<? super MeshMessage, Unit> function1 = this.meshMessageCallback;
        if (function1 != null) {
            function1.invoke(meshMessage);
        }
    }

    public final void createMeshPdu(int dst, @NotNull MeshMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.meshManagerApi.createMeshPdu(dst, message);
    }

    public final void setOtherService(@NotNull String uuid, @NotNull IRequest iRequest) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(iRequest, "iRequest");
        HashMap<String, BleMeshManager> bleMeshManagerMap = getBleMeshManagerMap();
        String upperCase = uuid.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        BleMeshManager bleMeshManager = bleMeshManagerMap.get(upperCase);
        if (bleMeshManager != null) {
            bleMeshManager.setOtherService(iRequest);
        }
    }
}
