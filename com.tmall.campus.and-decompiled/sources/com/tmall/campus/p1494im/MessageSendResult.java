package com.tmall.campus.p1494im;

import com.alibaba.dingpaas.aim.AIMMessage;
import com.alibaba.dingpaas.base.DPSError;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MessageSendResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0004¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/im/MessageSendResult;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/alibaba/dingpaas/aim/AIMMessage;", "message", "Lcom/alibaba/dingpaas/aim/AIMMessage;", "getMessage", "()Lcom/alibaba/dingpaas/aim/AIMMessage;", "Lcom/alibaba/dingpaas/base/DPSError;", "error", "Lcom/alibaba/dingpaas/base/DPSError;", "getError", "()Lcom/alibaba/dingpaas/base/DPSError;", "localTraceId", "Ljava/lang/String;", "getLocalTraceId", "<init>", "(Lcom/alibaba/dingpaas/aim/AIMMessage;Lcom/alibaba/dingpaas/base/DPSError;Ljava/lang/String;)V", "campus_im_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final /* data */ class MessageSendResult {

    @Nullable
    public final DPSError error;

    @Nullable
    public final String localTraceId;

    @Nullable
    public final AIMMessage message;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageSendResult)) {
            return false;
        }
        MessageSendResult messageSendResult = (MessageSendResult) other;
        return Intrinsics.areEqual(this.message, messageSendResult.message) && Intrinsics.areEqual(this.error, messageSendResult.error) && Intrinsics.areEqual(this.localTraceId, messageSendResult.localTraceId);
    }

    public int hashCode() {
        AIMMessage aIMMessage = this.message;
        int iHashCode = (aIMMessage == null ? 0 : aIMMessage.hashCode()) * 31;
        DPSError dPSError = this.error;
        int iHashCode2 = (iHashCode + (dPSError == null ? 0 : dPSError.hashCode())) * 31;
        String str = this.localTraceId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessageSendResult(message=" + this.message + ", error=" + this.error + ", localTraceId=" + this.localTraceId + DinamicTokenizer.TokenRPR;
    }

    public MessageSendResult(@Nullable AIMMessage aIMMessage, @Nullable DPSError dPSError, @Nullable String str) {
        this.message = aIMMessage;
        this.error = dPSError;
        this.localTraceId = str;
    }

    @Nullable
    public final DPSError getError() {
        return this.error;
    }

    @Nullable
    public final String getLocalTraceId() {
        return this.localTraceId;
    }

    @Nullable
    public final AIMMessage getMessage() {
        return this.message;
    }
}
