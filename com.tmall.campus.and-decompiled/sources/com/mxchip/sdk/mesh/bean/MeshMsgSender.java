package com.mxchip.sdk.mesh.bean;

import com.mxchip.sdk.nordicmesh.transport.MeshMessage;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MeshMsgSender.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0012\b\u0080\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012(\u0010!\u001a$\u0012\u0004\u0012\u00020\u001e\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001f\u0012\u0004\u0012\u00020 \u0018\u00010\u001d\u0012\u0006\u0010(\u001a\u00020'\u0012\b\b\u0002\u0010.\u001a\u00020\t\u0012\b\b\u0002\u00103\u001a\u00020\t\u0012\b\b\u0002\u00105\u001a\u00020\t¢\u0006\u0004\b7\u00108J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0004\"\u0004\b\u001b\u0010\u001cRD\u0010!\u001a$\u0012\u0004\u0012\u00020\u001e\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001f\u0012\u0004\u0012\u00020 \u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010.\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b.\u00100\"\u0004\b1\u00102R\"\u00103\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010/\u001a\u0004\b3\u00100\"\u0004\b4\u00102R\"\u00105\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010/\u001a\u0004\b5\u00100\"\u0004\b6\u00102¨\u00069"}, m86443d2 = {"Lcom/mxchip/sdk/mesh/bean/MeshMsgSender;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "dst", "I", "getDst", "setDst", "(I)V", "Lcom/mxchip/sdk/nordicmesh/transport/MeshMessage;", "message", "Lcom/mxchip/sdk/nordicmesh/transport/MeshMessage;", "getMessage", "()Lcom/mxchip/sdk/nordicmesh/transport/MeshMessage;", "setMessage", "(Lcom/mxchip/sdk/nordicmesh/transport/MeshMessage;)V", "key", "Ljava/lang/String;", "getKey", "setKey", "(Ljava/lang/String;)V", "Lkotlin/Function2;", "Lcom/mxchip/sdk/mesh/bean/MeshState;", "", "", "callback", "Lkotlin/jvm/functions/Function2;", "getCallback", "()Lkotlin/jvm/functions/Function2;", "setCallback", "(Lkotlin/jvm/functions/Function2;)V", "", "timeoutMillis", "J", "getTimeoutMillis", "()J", "setTimeoutMillis", "(J)V", "isTimeout", "Z", "()Z", "setTimeout", "(Z)V", TLogEventConst.PARAM_IS_RETRY, "setRetry", "isAutoRemoveCallback", "setAutoRemoveCallback", "<init>", "(ILcom/mxchip/sdk/nordicmesh/transport/MeshMessage;Ljava/lang/String;Lkotlin/jvm/functions/Function2;JZZZ)V", "lib-mesh_release"}, m86444k = 1, m86445mv = {1, 8, 0})
public final /* data */ class MeshMsgSender {

    @Nullable
    public Function2<? super MeshState, ? super Map<String, ? extends Object>, Unit> callback;
    public int dst;
    public boolean isAutoRemoveCallback;
    public boolean isRetry;
    public boolean isTimeout;

    @NotNull
    public String key;

    @NotNull
    public MeshMessage message;
    public long timeoutMillis;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MeshMsgSender)) {
            return false;
        }
        MeshMsgSender meshMsgSender = (MeshMsgSender) other;
        return this.dst == meshMsgSender.dst && Intrinsics.areEqual(this.message, meshMsgSender.message) && Intrinsics.areEqual(this.key, meshMsgSender.key) && Intrinsics.areEqual(this.callback, meshMsgSender.callback) && this.timeoutMillis == meshMsgSender.timeoutMillis && this.isTimeout == meshMsgSender.isTimeout && this.isRetry == meshMsgSender.isRetry && this.isAutoRemoveCallback == meshMsgSender.isAutoRemoveCallback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.dst) * 31) + this.message.hashCode()) * 31) + this.key.hashCode()) * 31;
        Function2<? super MeshState, ? super Map<String, ? extends Object>, Unit> function2 = this.callback;
        int iHashCode2 = (((iHashCode + (function2 == null ? 0 : function2.hashCode())) * 31) + Long.hashCode(this.timeoutMillis)) * 31;
        boolean z = this.isTimeout;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode2 + r1) * 31;
        boolean z2 = this.isRetry;
        ?? r12 = z2;
        if (z2) {
            r12 = 1;
        }
        int i2 = (i + r12) * 31;
        boolean z3 = this.isAutoRemoveCallback;
        return i2 + (z3 ? 1 : z3);
    }

    @NotNull
    public String toString() {
        return "MeshMsgSender(dst=" + this.dst + ", message=" + this.message + ", key=" + this.key + ", callback=" + this.callback + ", timeoutMillis=" + this.timeoutMillis + ", isTimeout=" + this.isTimeout + ", isRetry=" + this.isRetry + ", isAutoRemoveCallback=" + this.isAutoRemoveCallback + ")";
    }

    public MeshMsgSender(int i, @NotNull MeshMessage message, @NotNull String key, @Nullable Function2<? super MeshState, ? super Map<String, ? extends Object>, Unit> function2, long j, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(key, "key");
        this.dst = i;
        this.message = message;
        this.key = key;
        this.callback = function2;
        this.timeoutMillis = j;
        this.isTimeout = z;
        this.isRetry = z2;
        this.isAutoRemoveCallback = z3;
    }

    public /* synthetic */ MeshMsgSender(int i, MeshMessage meshMessage, String str, Function2 function2, long j, boolean z, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, meshMessage, str, function2, j, (i2 & 32) != 0 ? true : z, (i2 & 64) != 0 ? true : z2, (i2 & 128) != 0 ? true : z3);
    }

    public final int getDst() {
        return this.dst;
    }

    @NotNull
    public final MeshMessage getMessage() {
        return this.message;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @Nullable
    public final Function2<MeshState, Map<String, ? extends Object>, Unit> getCallback() {
        return this.callback;
    }

    public final long getTimeoutMillis() {
        return this.timeoutMillis;
    }

    /* JADX INFO: renamed from: isTimeout, reason: from getter */
    public final boolean getIsTimeout() {
        return this.isTimeout;
    }

    /* JADX INFO: renamed from: isRetry, reason: from getter */
    public final boolean getIsRetry() {
        return this.isRetry;
    }

    public final void setRetry(boolean z) {
        this.isRetry = z;
    }

    /* JADX INFO: renamed from: isAutoRemoveCallback, reason: from getter */
    public final boolean getIsAutoRemoveCallback() {
        return this.isAutoRemoveCallback;
    }
}
