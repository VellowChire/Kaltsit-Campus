package com.tmall.campus.community.portrait.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ResidualTimes.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/bean/ResidualTimes;", "", "remainingDayUseTimes", "", "(Ljava/lang/String;)V", "getRemainingDayUseTimes", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ResidualTimes {

    @Nullable
    private final String remainingDayUseTimes;

    public static /* synthetic */ ResidualTimes copy$default(ResidualTimes residualTimes, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = residualTimes.remainingDayUseTimes;
        }
        return residualTimes.copy(str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRemainingDayUseTimes() {
        return this.remainingDayUseTimes;
    }

    @NotNull
    public final ResidualTimes copy(@Nullable String remainingDayUseTimes) {
        return new ResidualTimes(remainingDayUseTimes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ResidualTimes) && Intrinsics.areEqual(this.remainingDayUseTimes, ((ResidualTimes) other).remainingDayUseTimes);
    }

    public int hashCode() {
        String str = this.remainingDayUseTimes;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return "ResidualTimes(remainingDayUseTimes=" + this.remainingDayUseTimes + DinamicTokenizer.TokenRPR;
    }

    public ResidualTimes(@Nullable String str) {
        this.remainingDayUseTimes = str;
    }

    @Nullable
    public final String getRemainingDayUseTimes() {
        return this.remainingDayUseTimes;
    }
}
