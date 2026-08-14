package com.tmall.campus.assistant.session.history.bean;

import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.assistant.session.apiservice.AISessionInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIHistoryItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B9\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b \u0010!J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0007¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/assistant/session/history/bean/HistoryItem;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "id", "Ljava/lang/String;", "getId", "title", "getTitle", "time", AtomString.ATOM_EXT_getTime, "", "timestamp", "J", "getTimestamp", "()J", "Lcom/tmall/campus/assistant/session/apiservice/AISessionInfo;", LiveConfigKey.ORIGIN, "Lcom/tmall/campus/assistant/session/apiservice/AISessionInfo;", "getOrigin", "()Lcom/tmall/campus/assistant/session/apiservice/AISessionInfo;", "type", "I", "getType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLcom/tmall/campus/assistant/session/apiservice/AISessionInfo;I)V", "Companion", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final /* data */ class HistoryItem {

    @NotNull
    public final String id;

    @NotNull
    public final AISessionInfo origin;

    @NotNull
    public final String time;
    public final long timestamp;

    @NotNull
    public final String title;
    public final int type;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HistoryItem)) {
            return false;
        }
        HistoryItem historyItem = (HistoryItem) other;
        return Intrinsics.areEqual(this.id, historyItem.id) && Intrinsics.areEqual(this.title, historyItem.title) && Intrinsics.areEqual(this.time, historyItem.time) && this.timestamp == historyItem.timestamp && Intrinsics.areEqual(this.origin, historyItem.origin) && this.type == historyItem.type;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.time.hashCode()) * 31) + Long.hashCode(this.timestamp)) * 31) + this.origin.hashCode()) * 31) + Integer.hashCode(this.type);
    }

    @NotNull
    public String toString() {
        return "HistoryItem(id=" + this.id + ", title=" + this.title + ", time=" + this.time + ", timestamp=" + this.timestamp + ", origin=" + this.origin + ", type=" + this.type + DinamicTokenizer.TokenRPR;
    }

    public HistoryItem(@NotNull String id, @NotNull String title, @NotNull String time, long j, @NotNull AISessionInfo origin, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.id = id;
        this.title = title;
        this.time = time;
        this.timestamp = j;
        this.origin = origin;
        this.type = i;
    }

    public /* synthetic */ HistoryItem(String str, String str2, String str3, long j, AISessionInfo aISessionInfo, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, j, aISessionInfo, (i2 & 32) != 0 ? 1 : i);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTime() {
        return this.time;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final AISessionInfo getOrigin() {
        return this.origin;
    }
}
