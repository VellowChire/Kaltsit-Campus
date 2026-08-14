package com.mvlock.supriseble.bean;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OpenLockParamer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ4\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\bJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0005\"\u0004\b\u0019\u0010\u001aR\"\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\b\"\u0004\b\u001d\u0010\u001eR\"\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001f\u0010\b\"\u0004\b \u0010\u001e¨\u0006#"}, m86443d2 = {"Lcom/mvlock/supriseble/bean/OpenLockParamer;", "Ljava/io/Serializable;", "", "", "component1", "()Ljava/util/List;", "", "component2", "()Ljava/lang/String;", "component3", "sendLockData", "note", "historyId", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lcom/mvlock/supriseble/bean/OpenLockParamer;", AtomString.ATOM_toString, "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getSendLockData", "setSendLockData", "(Ljava/util/List;)V", "Ljava/lang/String;", "getNote", "setNote", "(Ljava/lang/String;)V", "getHistoryId", "setHistoryId", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "open_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final /* data */ class OpenLockParamer implements Serializable {

    @NotNull
    private String historyId;

    @NotNull
    private String note;

    @NotNull
    private List<Object> sendLockData;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OpenLockParamer copy$default(OpenLockParamer openLockParamer, List list, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = openLockParamer.sendLockData;
        }
        if ((i & 2) != 0) {
            str = openLockParamer.note;
        }
        if ((i & 4) != 0) {
            str2 = openLockParamer.historyId;
        }
        return openLockParamer.copy(list, str, str2);
    }

    @NotNull
    public final List<Object> component1() {
        return this.sendLockData;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHistoryId() {
        return this.historyId;
    }

    @NotNull
    public final OpenLockParamer copy(@NotNull List<Object> sendLockData, @NotNull String note, @NotNull String historyId) {
        Intrinsics.checkNotNullParameter(sendLockData, "sendLockData");
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(historyId, "historyId");
        return new OpenLockParamer(sendLockData, note, historyId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenLockParamer)) {
            return false;
        }
        OpenLockParamer openLockParamer = (OpenLockParamer) other;
        return Intrinsics.areEqual(this.sendLockData, openLockParamer.sendLockData) && Intrinsics.areEqual(this.note, openLockParamer.note) && Intrinsics.areEqual(this.historyId, openLockParamer.historyId);
    }

    public int hashCode() {
        return (((this.sendLockData.hashCode() * 31) + this.note.hashCode()) * 31) + this.historyId.hashCode();
    }

    @NotNull
    public String toString() {
        return "OpenLockParamer(sendLockData=" + this.sendLockData + ", note=" + this.note + ", historyId=" + this.historyId + DinamicTokenizer.TokenRPR;
    }

    public OpenLockParamer(@NotNull List<Object> sendLockData, @NotNull String note, @NotNull String historyId) {
        Intrinsics.checkNotNullParameter(sendLockData, "sendLockData");
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(historyId, "historyId");
        this.sendLockData = sendLockData;
        this.note = note;
        this.historyId = historyId;
    }

    @NotNull
    public final String getHistoryId() {
        return this.historyId;
    }

    @NotNull
    public final String getNote() {
        return this.note;
    }

    @NotNull
    public final List<Object> getSendLockData() {
        return this.sendLockData;
    }

    public final void setHistoryId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.historyId = str;
    }

    public final void setNote(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.note = str;
    }

    public final void setSendLockData(@NotNull List<Object> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sendLockData = list;
    }
}
