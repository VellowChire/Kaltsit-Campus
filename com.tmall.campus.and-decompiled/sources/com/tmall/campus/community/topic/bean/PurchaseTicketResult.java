package com.tmall.campus.community.topic.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PurchaseTicketResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J>\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/community/topic/bean/PurchaseTicketResult;", "", "success", "", "pointTicketBoughtNum", "", "totalTicketLeft", "cycleTicketLeft", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCycleTicketLeft", "()Ljava/lang/String;", "getPointTicketBoughtNum", "getSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTotalTicketLeft", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/community/topic/bean/PurchaseTicketResult;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PurchaseTicketResult {

    @Nullable
    private final String cycleTicketLeft;

    @Nullable
    private final String pointTicketBoughtNum;

    @Nullable
    private final Boolean success;

    @Nullable
    private final String totalTicketLeft;

    public static /* synthetic */ PurchaseTicketResult copy$default(PurchaseTicketResult purchaseTicketResult, Boolean bool, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = purchaseTicketResult.success;
        }
        if ((i & 2) != 0) {
            str = purchaseTicketResult.pointTicketBoughtNum;
        }
        if ((i & 4) != 0) {
            str2 = purchaseTicketResult.totalTicketLeft;
        }
        if ((i & 8) != 0) {
            str3 = purchaseTicketResult.cycleTicketLeft;
        }
        return purchaseTicketResult.copy(bool, str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getSuccess() {
        return this.success;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPointTicketBoughtNum() {
        return this.pointTicketBoughtNum;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTotalTicketLeft() {
        return this.totalTicketLeft;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCycleTicketLeft() {
        return this.cycleTicketLeft;
    }

    @NotNull
    public final PurchaseTicketResult copy(@Nullable Boolean success, @Nullable String pointTicketBoughtNum, @Nullable String totalTicketLeft, @Nullable String cycleTicketLeft) {
        return new PurchaseTicketResult(success, pointTicketBoughtNum, totalTicketLeft, cycleTicketLeft);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseTicketResult)) {
            return false;
        }
        PurchaseTicketResult purchaseTicketResult = (PurchaseTicketResult) other;
        return Intrinsics.areEqual(this.success, purchaseTicketResult.success) && Intrinsics.areEqual(this.pointTicketBoughtNum, purchaseTicketResult.pointTicketBoughtNum) && Intrinsics.areEqual(this.totalTicketLeft, purchaseTicketResult.totalTicketLeft) && Intrinsics.areEqual(this.cycleTicketLeft, purchaseTicketResult.cycleTicketLeft);
    }

    public int hashCode() {
        Boolean bool = this.success;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.pointTicketBoughtNum;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.totalTicketLeft;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cycleTicketLeft;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PurchaseTicketResult(success=" + this.success + ", pointTicketBoughtNum=" + this.pointTicketBoughtNum + ", totalTicketLeft=" + this.totalTicketLeft + ", cycleTicketLeft=" + this.cycleTicketLeft + DinamicTokenizer.TokenRPR;
    }

    public PurchaseTicketResult(@Nullable Boolean bool, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.success = bool;
        this.pointTicketBoughtNum = str;
        this.totalTicketLeft = str2;
        this.cycleTicketLeft = str3;
    }

    @Nullable
    public final Boolean getSuccess() {
        return this.success;
    }

    @Nullable
    public final String getPointTicketBoughtNum() {
        return this.pointTicketBoughtNum;
    }

    @Nullable
    public final String getTotalTicketLeft() {
        return this.totalTicketLeft;
    }

    @Nullable
    public final String getCycleTicketLeft() {
        return this.cycleTicketLeft;
    }
}
