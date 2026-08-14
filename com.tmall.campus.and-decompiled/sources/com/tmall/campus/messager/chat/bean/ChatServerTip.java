package com.tmall.campus.messager.chat.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ChatMessageInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/bean/ChatServerTip;", "", "actions", "", "Lcom/tmall/campus/messager/chat/bean/Action;", "msg", "", "(Ljava/util/List;Ljava/lang/String;)V", "getActions", "()Ljava/util/List;", "getMsg", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ChatServerTip {

    @Nullable
    private final List<Action> actions;

    @Nullable
    private final String msg;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChatServerTip copy$default(ChatServerTip chatServerTip, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = chatServerTip.actions;
        }
        if ((i & 2) != 0) {
            str = chatServerTip.msg;
        }
        return chatServerTip.copy(list, str);
    }

    @Nullable
    public final List<Action> component1() {
        return this.actions;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    @NotNull
    public final ChatServerTip copy(@Nullable List<Action> actions, @Nullable String msg) {
        return new ChatServerTip(actions, msg);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatServerTip)) {
            return false;
        }
        ChatServerTip chatServerTip = (ChatServerTip) other;
        return Intrinsics.areEqual(this.actions, chatServerTip.actions) && Intrinsics.areEqual(this.msg, chatServerTip.msg);
    }

    public int hashCode() {
        List<Action> list = this.actions;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.msg;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ChatServerTip(actions=" + this.actions + ", msg=" + this.msg + DinamicTokenizer.TokenRPR;
    }

    public ChatServerTip(@Nullable List<Action> list, @Nullable String str) {
        this.actions = list;
        this.msg = str;
    }

    @Nullable
    public final List<Action> getActions() {
        return this.actions;
    }

    @Nullable
    public final String getMsg() {
        return this.msg;
    }
}
