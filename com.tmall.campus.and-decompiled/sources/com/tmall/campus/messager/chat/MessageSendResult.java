package com.tmall.campus.messager.chat;

import com.alibaba.dingpaas.aim.AIMMessage;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MessageSendResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/MessageSendResult;", "", "Lcom/alibaba/dingpaas/aim/AIMMessage;", "component1", "()Lcom/alibaba/dingpaas/aim/AIMMessage;", "Lcom/tmall/campus/messager/chat/bean/ErrorMessageInfo;", "component2", "()Lcom/tmall/campus/messager/chat/bean/ErrorMessageInfo;", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "message", "Lcom/alibaba/dingpaas/aim/AIMMessage;", "getMessage", "errorMessageInfo", "Lcom/tmall/campus/messager/chat/bean/ErrorMessageInfo;", "getErrorMessageInfo", "<init>", "(Lcom/alibaba/dingpaas/aim/AIMMessage;Lcom/tmall/campus/messager/chat/bean/ErrorMessageInfo;)V", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final /* data */ class MessageSendResult {

    @Nullable
    public final ErrorMessageInfo errorMessageInfo;

    @Nullable
    public final AIMMessage message;

    /* JADX WARN: Multi-variable type inference failed */
    public MessageSendResult() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AIMMessage getMessage() {
        return this.message;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ErrorMessageInfo getErrorMessageInfo() {
        return this.errorMessageInfo;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageSendResult)) {
            return false;
        }
        MessageSendResult messageSendResult = (MessageSendResult) other;
        return Intrinsics.areEqual(this.message, messageSendResult.message) && Intrinsics.areEqual(this.errorMessageInfo, messageSendResult.errorMessageInfo);
    }

    public int hashCode() {
        AIMMessage aIMMessage = this.message;
        int iHashCode = (aIMMessage == null ? 0 : aIMMessage.hashCode()) * 31;
        ErrorMessageInfo errorMessageInfo = this.errorMessageInfo;
        return iHashCode + (errorMessageInfo != null ? errorMessageInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessageSendResult(message=" + this.message + ", errorMessageInfo=" + this.errorMessageInfo + DinamicTokenizer.TokenRPR;
    }

    public MessageSendResult(@Nullable AIMMessage aIMMessage, @Nullable ErrorMessageInfo errorMessageInfo) {
        this.message = aIMMessage;
        this.errorMessageInfo = errorMessageInfo;
    }

    public /* synthetic */ MessageSendResult(AIMMessage aIMMessage, ErrorMessageInfo errorMessageInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : aIMMessage, (i & 2) != 0 ? null : errorMessageInfo);
    }

    @Nullable
    public final ErrorMessageInfo getErrorMessageInfo() {
        return this.errorMessageInfo;
    }

    @Nullable
    public final AIMMessage getMessage() {
        return this.message;
    }
}
