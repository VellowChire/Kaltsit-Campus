package com.tmall.campus.messager.chat.bean;

import com.alibaba.dingpaas.aim.AIMMessage;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MessageLoadResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/bean/MessageLoadResult;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "Lcom/alibaba/dingpaas/aim/AIMMessage;", "messageList", "Ljava/util/List;", "getMessageList", "()Ljava/util/List;", ProtocolConst.KEY_HAS_MORE, "Z", "getHasMore", "()Z", "<init>", "(Ljava/util/List;Z)V", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final /* data */ class MessageLoadResult {
    public final boolean hasMore;

    @NotNull
    public final List<AIMMessage> messageList;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageLoadResult)) {
            return false;
        }
        MessageLoadResult messageLoadResult = (MessageLoadResult) other;
        return Intrinsics.areEqual(this.messageList, messageLoadResult.messageList) && this.hasMore == messageLoadResult.hasMore;
    }

    public int hashCode() {
        return (this.messageList.hashCode() * 31) + Boolean.hashCode(this.hasMore);
    }

    @NotNull
    public String toString() {
        return "MessageLoadResult(messageList=" + this.messageList + ", hasMore=" + this.hasMore + DinamicTokenizer.TokenRPR;
    }

    public MessageLoadResult(@NotNull List<AIMMessage> messageList, boolean z) {
        Intrinsics.checkNotNullParameter(messageList, "messageList");
        this.messageList = messageList;
        this.hasMore = z;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    @NotNull
    public final List<AIMMessage> getMessageList() {
        return this.messageList;
    }
}
