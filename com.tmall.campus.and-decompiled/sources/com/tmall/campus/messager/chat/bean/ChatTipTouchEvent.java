package com.tmall.campus.messager.chat.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.JSON;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ChatTipTouchEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001dJ\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/bean/ChatTipTouchEvent;", "", ChannelProtocol.SessionId, "", RemoteMessageConst.MSGID, "value", "Lcom/tmall/campus/messager/chat/bean/Action;", "bizType", "havanaId", "(Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/messager/chat/bean/Action;Ljava/lang/String;Ljava/lang/String;)V", "getBizType", "()Ljava/lang/String;", "getHavanaId", "getMsgId", "getSessionId", "getValue", "()Lcom/tmall/campus/messager/chat/bean/Action;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toEventMap", "", AtomString.ATOM_toString, "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ChatTipTouchEvent {

    @Nullable
    private final String bizType;

    @Nullable
    private final String havanaId;

    @Nullable
    private final String msgId;

    @Nullable
    private final String sessionId;

    @Nullable
    private final Action value;

    public static /* synthetic */ ChatTipTouchEvent copy$default(ChatTipTouchEvent chatTipTouchEvent, String str, String str2, Action action, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = chatTipTouchEvent.sessionId;
        }
        if ((i & 2) != 0) {
            str2 = chatTipTouchEvent.msgId;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            action = chatTipTouchEvent.value;
        }
        Action action2 = action;
        if ((i & 8) != 0) {
            str3 = chatTipTouchEvent.bizType;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            str4 = chatTipTouchEvent.havanaId;
        }
        return chatTipTouchEvent.copy(str, str5, action2, str6, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMsgId() {
        return this.msgId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Action getValue() {
        return this.value;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBizType() {
        return this.bizType;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHavanaId() {
        return this.havanaId;
    }

    @NotNull
    public final ChatTipTouchEvent copy(@Nullable String sessionId, @Nullable String msgId, @Nullable Action value, @Nullable String bizType, @Nullable String havanaId) {
        return new ChatTipTouchEvent(sessionId, msgId, value, bizType, havanaId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatTipTouchEvent)) {
            return false;
        }
        ChatTipTouchEvent chatTipTouchEvent = (ChatTipTouchEvent) other;
        return Intrinsics.areEqual(this.sessionId, chatTipTouchEvent.sessionId) && Intrinsics.areEqual(this.msgId, chatTipTouchEvent.msgId) && Intrinsics.areEqual(this.value, chatTipTouchEvent.value) && Intrinsics.areEqual(this.bizType, chatTipTouchEvent.bizType) && Intrinsics.areEqual(this.havanaId, chatTipTouchEvent.havanaId);
    }

    public int hashCode() {
        String str = this.sessionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.msgId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Action action = this.value;
        int iHashCode3 = (iHashCode2 + (action == null ? 0 : action.hashCode())) * 31;
        String str3 = this.bizType;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.havanaId;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ChatTipTouchEvent(sessionId=" + this.sessionId + ", msgId=" + this.msgId + ", value=" + this.value + ", bizType=" + this.bizType + ", havanaId=" + this.havanaId + DinamicTokenizer.TokenRPR;
    }

    public ChatTipTouchEvent(@Nullable String str, @Nullable String str2, @Nullable Action action, @Nullable String str3, @Nullable String str4) {
        this.sessionId = str;
        this.msgId = str2;
        this.value = action;
        this.bizType = str3;
        this.havanaId = str4;
    }

    @Nullable
    public final String getSessionId() {
        return this.sessionId;
    }

    @Nullable
    public final String getMsgId() {
        return this.msgId;
    }

    @Nullable
    public final Action getValue() {
        return this.value;
    }

    @Nullable
    public final String getBizType() {
        return this.bizType;
    }

    @Nullable
    public final String getHavanaId() {
        return this.havanaId;
    }

    @NotNull
    public final Map<String, String> toEventMap() {
        return MapsKt__MapsKt.mapOf(TuplesKt.m86450to(ChannelProtocol.SessionId, this.sessionId), TuplesKt.m86450to(RemoteMessageConst.MSGID, this.msgId), TuplesKt.m86450to("value", JSON.toJSONString(this.value)), TuplesKt.m86450to("bizType", this.bizType), TuplesKt.m86450to("havanaId", this.havanaId));
    }
}
