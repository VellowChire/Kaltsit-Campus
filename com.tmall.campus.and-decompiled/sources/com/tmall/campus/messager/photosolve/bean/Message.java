package com.tmall.campus.messager.photosolve.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PhotoSolveStreamResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/messager/photosolve/bean/Message;", "", "content", "", "Lcom/tmall/campus/messager/photosolve/bean/Content;", "role", "", "(Ljava/util/List;Ljava/lang/String;)V", "getContent", "()Ljava/util/List;", "getRole", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class Message {

    @Nullable
    private final List<Content> content;

    @Nullable
    private final String role;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Message copy$default(Message message, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = message.content;
        }
        if ((i & 2) != 0) {
            str = message.role;
        }
        return message.copy(list, str);
    }

    @Nullable
    public final List<Content> component1() {
        return this.content;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    @NotNull
    public final Message copy(@Nullable List<Content> content, @Nullable String role) {
        return new Message(content, role);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Message)) {
            return false;
        }
        Message message = (Message) other;
        return Intrinsics.areEqual(this.content, message.content) && Intrinsics.areEqual(this.role, message.role);
    }

    public int hashCode() {
        List<Content> list = this.content;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.role;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Message(content=" + this.content + ", role=" + this.role + DinamicTokenizer.TokenRPR;
    }

    public Message(@Nullable List<Content> list, @Nullable String str) {
        this.content = list;
        this.role = str;
    }

    @Nullable
    public final List<Content> getContent() {
        return this.content;
    }

    @Nullable
    public final String getRole() {
        return this.role;
    }
}
