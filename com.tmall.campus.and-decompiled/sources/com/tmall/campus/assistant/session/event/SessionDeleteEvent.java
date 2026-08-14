package com.tmall.campus.assistant.session.event;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SessionDeleteEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\f\u001a\u00020\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0004¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/assistant/session/event/SessionDeleteEvent;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "isClear", "Z", "()Z", "deleteId", "Ljava/lang/String;", "getDeleteId", "<init>", "(ZLjava/lang/String;)V", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final /* data */ class SessionDeleteEvent {

    @Nullable
    public final String deleteId;
    public final boolean isClear;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionDeleteEvent)) {
            return false;
        }
        SessionDeleteEvent sessionDeleteEvent = (SessionDeleteEvent) other;
        return this.isClear == sessionDeleteEvent.isClear && Intrinsics.areEqual(this.deleteId, sessionDeleteEvent.deleteId);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isClear) * 31;
        String str = this.deleteId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "SessionDeleteEvent(isClear=" + this.isClear + ", deleteId=" + this.deleteId + DinamicTokenizer.TokenRPR;
    }

    public SessionDeleteEvent(boolean z, @Nullable String str) {
        this.isClear = z;
        this.deleteId = str;
    }

    @Nullable
    public final String getDeleteId() {
        return this.deleteId;
    }

    /* JADX INFO: renamed from: isClear, reason: from getter */
    public final boolean getIsClear() {
        return this.isClear;
    }
}
