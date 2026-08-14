package com.tmall.campus.members.orderstatus;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RecheckStateInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/members/orderstatus/RecheckStateInfo;", "", "state", "", "retry", "", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getRetry", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getState", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/tmall/campus/members/orderstatus/RecheckStateInfo;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class RecheckStateInfo {

    @Nullable
    private final Integer retry;

    @Nullable
    private final String state;

    public static /* synthetic */ RecheckStateInfo copy$default(RecheckStateInfo recheckStateInfo, String str, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recheckStateInfo.state;
        }
        if ((i & 2) != 0) {
            num = recheckStateInfo.retry;
        }
        return recheckStateInfo.copy(str, num);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getState() {
        return this.state;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getRetry() {
        return this.retry;
    }

    @NotNull
    public final RecheckStateInfo copy(@Nullable String state, @Nullable Integer retry) {
        return new RecheckStateInfo(state, retry);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecheckStateInfo)) {
            return false;
        }
        RecheckStateInfo recheckStateInfo = (RecheckStateInfo) other;
        return Intrinsics.areEqual(this.state, recheckStateInfo.state) && Intrinsics.areEqual(this.retry, recheckStateInfo.retry);
    }

    public int hashCode() {
        String str = this.state;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.retry;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecheckStateInfo(state=" + this.state + ", retry=" + this.retry + DinamicTokenizer.TokenRPR;
    }

    public RecheckStateInfo(@Nullable String str, @Nullable Integer num) {
        this.state = str;
        this.retry = num;
    }

    @Nullable
    public final Integer getRetry() {
        return this.retry;
    }

    @Nullable
    public final String getState() {
        return this.state;
    }
}
