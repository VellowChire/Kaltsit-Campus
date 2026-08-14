package com.mxchip.sdk.mesh.mesh;

import com.mxchip.sdk.mesh.MXMesh;
import com.mxchip.sdk.mesh.MeshHandler;
import com.mxchip.sdk.mesh.bean.MeshMsgSender;
import com.mxchip.sdk.mesh.bean.MeshState;
import com.mxchip.sdk.mesh.util.MeshMessageUtil;
import com.mxchip.sdk.nordicmesh.MeshNetwork;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.transport.ConfigProxyStatus;
import com.mxchip.sdk.nordicmesh.transport.MeshMessage;
import com.mxchip.sdk.nordicmesh.transport.ProvisionedMeshNode;
import com.mxchip.sdk.nordicmesh.transport.ProxyConfigFilterStatus;
import com.mxchip.sdk.nordicmesh.transport.VendorModelMessageStatus;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MeshMessageManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, m86443d2 = {"Lcom/mxchip/sdk/mesh/mesh/MeshMessageManager;", "", "", "dst", "Lcom/mxchip/sdk/nordicmesh/transport/MeshMessage;", "message", "", "sendMeshData", "(ILcom/mxchip/sdk/nordicmesh/transport/MeshMessage;)V", "Lcom/mxchip/sdk/nordicmesh/transport/VendorModelMessageStatus;", "decodeMeshData", "(Lcom/mxchip/sdk/nordicmesh/transport/VendorModelMessageStatus;)V", "Lcom/mxchip/sdk/mesh/mesh/NrfMeshRepository;", "mNrfMeshManager", "Lcom/mxchip/sdk/mesh/mesh/NrfMeshRepository;", "<init>", "(Lcom/mxchip/sdk/mesh/mesh/NrfMeshRepository;)V", "Companion", "lib-mesh_release"}, m86444k = 1, m86445mv = {1, 8, 0})
public final class MeshMessageManager {

    @NotNull
    public final NrfMeshRepository mNrfMeshManager;

    public MeshMessageManager(@NotNull NrfMeshRepository mNrfMeshManager) {
        Intrinsics.checkNotNullParameter(mNrfMeshManager, "mNrfMeshManager");
        this.mNrfMeshManager = mNrfMeshManager;
        mNrfMeshManager.setMeshMessageCallback(new Function1<MeshMessage, Unit>() { // from class: com.mxchip.sdk.mesh.mesh.MeshMessageManager.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MeshMessage meshMessage) {
                invoke2(meshMessage);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MeshMessage meshMsg) {
                Function2<MeshState, Map<String, ? extends Object>, Unit> callback;
                Function2<MeshState, Map<String, ? extends Object>, Unit> callback2;
                Function2<MeshState, Map<String, ? extends Object>, Unit> callback3;
                Intrinsics.checkNotNullParameter(meshMsg, "meshMsg");
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%02X", Arrays.copyOf(new Object[]{Integer.valueOf(meshMsg.getOpCode())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                String address = MeshAddress.formatAddress(meshMsg.getSrc());
                MeshLogger.info("MeshMessageManager", "opcode: " + str + ",src: " + address + ",dst: " + MeshAddress.formatAddress(meshMsg.getDst()));
                if (meshMsg instanceof VendorModelMessageStatus) {
                    MeshMessageManager.this.decodeMeshData((VendorModelMessageStatus) meshMsg);
                    return;
                }
                if (meshMsg instanceof ConfigProxyStatus) {
                    String str2 = str + "_" + address;
                    MeshHandler meshHandler = MeshHandler.INSTANCE;
                    MeshMsgSender meshMsgSender = meshHandler.getMeshMsgSender(str2);
                    if (meshMsgSender == null || (callback3 = meshMsgSender.getCallback()) == null) {
                        return;
                    }
                    meshHandler.removeRunnable(str2);
                    if (((ConfigProxyStatus) meshMsg).isProxyFeatureEnabled()) {
                        callback3.mo86887invoke(MeshState.SUCCESS, null);
                        return;
                    } else {
                        callback3.mo86887invoke(MeshState.DEVICE_NOT_SUPPORTED, null);
                        return;
                    }
                }
                if (meshMsg instanceof ProxyConfigFilterStatus) {
                    String str3 = str + "_0000";
                    MeshHandler meshHandler2 = MeshHandler.INSTANCE;
                    MeshMsgSender meshMsgSender2 = meshHandler2.getMeshMsgSender(str3);
                    if (meshMsgSender2 == null || (callback2 = meshMsgSender2.getCallback()) == null) {
                        return;
                    }
                    meshHandler2.removeRunnable(str3);
                    callback2.mo86887invoke(MeshState.SUCCESS, null);
                    return;
                }
                String str4 = str + "_" + address;
                MeshHandler meshHandler3 = MeshHandler.INSTANCE;
                MeshMsgSender meshMsgSender3 = meshHandler3.getMeshMsgSender(str4);
                if (meshMsgSender3 == null || (callback = meshMsgSender3.getCallback()) == null) {
                    return;
                }
                meshHandler3.removeRunnable(str4);
                callback.mo86887invoke(MeshState.SUCCESS, null);
            }
        });
    }

    public final void sendMeshData(int dst, @NotNull MeshMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        MeshLogger.info("MeshMessageManager", "sendMeshData()");
        this.mNrfMeshManager.createMeshPdu(dst, message);
    }

    public final void decodeMeshData(VendorModelMessageStatus message) {
        String uuid;
        int src = message.getSrc();
        MeshNetwork mMeshNetwork = this.mNrfMeshManager.getMMeshNetwork();
        ProvisionedMeshNode node = mMeshNetwork != null ? mMeshNetwork.getNode(Integer.valueOf(src)) : null;
        if (node == null || (uuid = node.getUuid()) == null) {
            return;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String upperCase = uuid.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
        if (upperCase == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(AlipayConstant.SSO_ALIPAY_UUID_KEY, upperCase);
        map.put("element_index", Integer.valueOf(node.getElementIndexByAddress(src)));
        int length = message.getParameters().length - 1;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(message.getParameters()[0])}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        MeshLogger.info("MeshMessageManager", "tid: " + str + ",dataMap: " + map);
        if (length > 0) {
            byte[] bArr = new byte[length];
            System.arraycopy(message.getParameters(), 1, bArr, 0, message.getParameters().length - 1);
            map.put("data", bArr);
        }
        String strGenerateCallbackKey$lib_mesh_release = MeshMessageUtil.INSTANCE.generateCallbackKey$lib_mesh_release(str, upperCase);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C169561(MeshHandler.INSTANCE.getMeshMsgSender(strGenerateCallbackKey$lib_mesh_release), map, strGenerateCallbackKey$lib_mesh_release, null), 3, null);
    }

    /* JADX INFO: renamed from: com.mxchip.sdk.mesh.mesh.MeshMessageManager$decodeMeshData$1 */
    /* JADX INFO: compiled from: MeshMessageManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 8, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.mxchip.sdk.mesh.mesh.MeshMessageManager$decodeMeshData$1", m86453f = "MeshMessageManager.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C169561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ MeshMsgSender $msgSender;
        final /* synthetic */ HashMap<String, Object> $resultMap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C169561(MeshMsgSender meshMsgSender, HashMap<String, Object> map, String str, Continuation<? super C169561> continuation) {
            super(2, continuation);
            this.$msgSender = meshMsgSender;
            this.$resultMap = map;
            this.$key = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C169561(this.$msgSender, this.$resultMap, this.$key, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C169561) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MeshMsgSender meshMsgSender = this.$msgSender;
            if ((meshMsgSender != null ? meshMsgSender.getCallback() : null) == null) {
                Function1<Map<String, ? extends Object>, Unit> meshMsgCallback$lib_mesh_release = MXMesh.INSTANCE.getMeshMsgCallback$lib_mesh_release();
                if (meshMsgCallback$lib_mesh_release != null) {
                    meshMsgCallback$lib_mesh_release.invoke(this.$resultMap);
                }
            } else {
                if (this.$msgSender.getIsAutoRemoveCallback()) {
                    MeshHandler.INSTANCE.removeRunnable(this.$key);
                }
                Function2<MeshState, Map<String, ? extends Object>, Unit> callback = this.$msgSender.getCallback();
                if (callback != null) {
                    callback.mo86887invoke(MeshState.SUCCESS, this.$resultMap);
                }
            }
            return Unit.INSTANCE;
        }
    }
}
