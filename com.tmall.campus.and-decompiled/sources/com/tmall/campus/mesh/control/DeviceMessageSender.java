package com.tmall.campus.mesh.control;

import com.mxchip.sdk.mesh.MXMesh;
import com.mxchip.sdk.mesh.bean.MeshState;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.mesh.MeshErrorMapper;
import com.tmall.campus.mesh.MessageCallback;
import com.tmall.campus.mesh.constant.MeshError;
import com.tmall.campus.utils.BaseMapper;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DeviceMessageSender.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ%\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\tJ\u001d\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0012\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/mesh/control/DeviceMessageSender;", "", "", AlipayConstant.SSO_ALIPAY_UUID_KEY, "hex", "Lcom/tmall/campus/mesh/MessageCallback;", "callback", "", "sendSet", "(Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/mesh/MessageCallback;)V", "sendGet", "", "groupAdd", "sendGroupUnAck", "(ILjava/lang/String;)V", "opcode", "sendMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/mesh/MessageCallback;)V", "sendGroupMessage", "(ILjava/lang/String;Ljava/lang/String;)V", "Lcom/tmall/campus/mesh/MeshErrorMapper;", "errorMapper", "Lcom/tmall/campus/mesh/MeshErrorMapper;", "<init>", "()V", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class DeviceMessageSender {

    @NotNull
    public static final DeviceMessageSender INSTANCE = new DeviceMessageSender();

    @NotNull
    public static final MeshErrorMapper errorMapper = new MeshErrorMapper();

    public final void sendSet(@NotNull String uuid, @NotNull String hex, @NotNull MessageCallback callback) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(hex, "hex");
        Intrinsics.checkNotNullParameter(callback, "callback");
        sendMessage(uuid, hex, AgooConstants.ACK_BODY_NULL, callback);
    }

    public final void sendGet(@NotNull String uuid, @NotNull String hex, @NotNull MessageCallback callback) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(hex, "hex");
        Intrinsics.checkNotNullParameter(callback, "callback");
        sendMessage(uuid, hex, "10", callback);
    }

    public final void sendGroupUnAck(int groupAdd, @NotNull String hex) {
        Intrinsics.checkNotNullParameter(hex, "hex");
        sendGroupMessage(groupAdd, AgooConstants.ACK_PACK_NULL, hex);
    }

    public final void sendMessage(@NotNull final String uuid, @NotNull String hex, @NotNull String opcode, @NotNull final MessageCallback callback) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(hex, "hex");
        Intrinsics.checkNotNullParameter(opcode, "opcode");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Logger.d$default(Logger.INSTANCE, "MeshMessageHelper", "sendMessage: uuid=" + uuid + ", opcode=" + opcode + ", hex=" + hex, null, 4, null);
        MXMesh.INSTANCE.sendDeviceMessage(uuid, 0, opcode, hex, (4064 & 16) != 0 ? null : new Function2<MeshState, Map<String, ? extends Object>, Unit>() { // from class: com.tmall.campus.mesh.control.DeviceMessageSender.sendMessage.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                String strBytesToHex;
                Intrinsics.checkNotNullParameter(meshState, "meshState");
                if (meshState == MeshState.SUCCESS) {
                    if (map != null && map.containsKey("data")) {
                        Object obj = map.get("data");
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.ByteArray");
                        strBytesToHex = MeshParserUtils.bytesToHex((byte[]) obj, false);
                    } else {
                        strBytesToHex = "";
                    }
                    Logger.d$default(Logger.INSTANCE, "MeshMessageHelper", "sendMessage success: uuid=" + uuid + ", response=" + strBytesToHex, null, 4, null);
                    callback.onSuccess(strBytesToHex);
                    return;
                }
                Logger.e$default(Logger.INSTANCE, "MeshMessageHelper", "sendMessage failed: uuid=" + uuid + ", error=" + meshState.getMsg(), null, 4, null);
                callback.onFailed((MeshError) BaseMapper.transform$default(DeviceMessageSender.errorMapper, meshState, 0, 2, null));
            }
        }, (4064 & 32) != 0 ? false : false, (4064 & 64) != 0 ? false : false, (4064 & 128) != 0 ? 3000L : 0L, (4064 & 256) != 0 ? null : null, (4064 & 512) != 0 ? null : null, (4064 & 1024) != 0, (4064 & 2048) != 0 ? false : false);
    }

    public final void sendGroupMessage(int groupAdd, @NotNull String opcode, @NotNull String hex) {
        Intrinsics.checkNotNullParameter(opcode, "opcode");
        Intrinsics.checkNotNullParameter(hex, "hex");
        MXMesh.INSTANCE.sendGroupMessage(groupAdd, opcode, hex, 2);
    }
}
