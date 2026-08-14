package com.tmall.campus.assistant.session.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SessionClearResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/assistant/session/bean/SessionClearResponse;", "", "success", "", "deletedCount", "", "(Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getDeletedCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/tmall/campus/assistant/session/bean/SessionClearResponse;", "equals", "other", "hashCode", AtomString.ATOM_toString, "", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SessionClearResponse {

    @Nullable
    private final Integer deletedCount;

    @Nullable
    private final Boolean success;

    public static /* synthetic */ SessionClearResponse copy$default(SessionClearResponse sessionClearResponse, Boolean bool, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = sessionClearResponse.success;
        }
        if ((i & 2) != 0) {
            num = sessionClearResponse.deletedCount;
        }
        return sessionClearResponse.copy(bool, num);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getSuccess() {
        return this.success;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getDeletedCount() {
        return this.deletedCount;
    }

    @NotNull
    public final SessionClearResponse copy(@Nullable Boolean success, @Nullable Integer deletedCount) {
        return new SessionClearResponse(success, deletedCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionClearResponse)) {
            return false;
        }
        SessionClearResponse sessionClearResponse = (SessionClearResponse) other;
        return Intrinsics.areEqual(this.success, sessionClearResponse.success) && Intrinsics.areEqual(this.deletedCount, sessionClearResponse.deletedCount);
    }

    public int hashCode() {
        Boolean bool = this.success;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.deletedCount;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SessionClearResponse(success=" + this.success + ", deletedCount=" + this.deletedCount + DinamicTokenizer.TokenRPR;
    }

    public SessionClearResponse(@Nullable Boolean bool, @Nullable Integer num) {
        this.success = bool;
        this.deletedCount = num;
    }

    @Nullable
    public final Integer getDeletedCount() {
        return this.deletedCount;
    }

    @Nullable
    public final Boolean getSuccess() {
        return this.success;
    }
}
