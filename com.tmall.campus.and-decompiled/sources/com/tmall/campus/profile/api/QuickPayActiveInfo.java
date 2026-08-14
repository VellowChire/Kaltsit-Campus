package com.tmall.campus.profile.api;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QuickPayActiveInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/profile/api/QuickPayActiveInfo;", "", "quickPayActivated", "", "(Ljava/lang/Boolean;)V", "getQuickPayActivated", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "copy", "(Ljava/lang/Boolean;)Lcom/tmall/campus/profile/api/QuickPayActiveInfo;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class QuickPayActiveInfo {

    @Nullable
    private final Boolean quickPayActivated;

    public static /* synthetic */ QuickPayActiveInfo copy$default(QuickPayActiveInfo quickPayActiveInfo, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = quickPayActiveInfo.quickPayActivated;
        }
        return quickPayActiveInfo.copy(bool);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getQuickPayActivated() {
        return this.quickPayActivated;
    }

    @NotNull
    public final QuickPayActiveInfo copy(@Nullable Boolean quickPayActivated) {
        return new QuickPayActiveInfo(quickPayActivated);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof QuickPayActiveInfo) && Intrinsics.areEqual(this.quickPayActivated, ((QuickPayActiveInfo) other).quickPayActivated);
    }

    public int hashCode() {
        Boolean bool = this.quickPayActivated;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    @NotNull
    public String toString() {
        return "QuickPayActiveInfo(quickPayActivated=" + this.quickPayActivated + DinamicTokenizer.TokenRPR;
    }

    public QuickPayActiveInfo(@Nullable Boolean bool) {
        this.quickPayActivated = bool;
    }

    @Nullable
    public final Boolean getQuickPayActivated() {
        return this.quickPayActivated;
    }
}
