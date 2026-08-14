package com.tmall.campus.bill.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HomeSummaryResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ2\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\b¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/bill/bean/AssetOverview;", "", "totalIncome", "", "totalExpense", "balance", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "getBalance", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getTotalExpense", "getTotalIncome", "component1", "component2", "component3", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lcom/tmall/campus/bill/bean/AssetOverview;", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AssetOverview {

    @Nullable
    private final Double balance;

    @Nullable
    private final Double totalExpense;

    @Nullable
    private final Double totalIncome;

    public AssetOverview() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ AssetOverview copy$default(AssetOverview assetOverview, Double d, Double d2, Double d3, int i, Object obj) {
        if ((i & 1) != 0) {
            d = assetOverview.totalIncome;
        }
        if ((i & 2) != 0) {
            d2 = assetOverview.totalExpense;
        }
        if ((i & 4) != 0) {
            d3 = assetOverview.balance;
        }
        return assetOverview.copy(d, d2, d3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getTotalIncome() {
        return this.totalIncome;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getTotalExpense() {
        return this.totalExpense;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getBalance() {
        return this.balance;
    }

    @NotNull
    public final AssetOverview copy(@Nullable Double totalIncome, @Nullable Double totalExpense, @Nullable Double balance) {
        return new AssetOverview(totalIncome, totalExpense, balance);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssetOverview)) {
            return false;
        }
        AssetOverview assetOverview = (AssetOverview) other;
        return Intrinsics.areEqual((Object) this.totalIncome, (Object) assetOverview.totalIncome) && Intrinsics.areEqual((Object) this.totalExpense, (Object) assetOverview.totalExpense) && Intrinsics.areEqual((Object) this.balance, (Object) assetOverview.balance);
    }

    public int hashCode() {
        Double d = this.totalIncome;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.totalExpense;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.balance;
        return iHashCode2 + (d3 != null ? d3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AssetOverview(totalIncome=" + this.totalIncome + ", totalExpense=" + this.totalExpense + ", balance=" + this.balance + DinamicTokenizer.TokenRPR;
    }

    public AssetOverview(@Nullable Double d, @Nullable Double d2, @Nullable Double d3) {
        this.totalIncome = d;
        this.totalExpense = d2;
        this.balance = d3;
    }

    public /* synthetic */ AssetOverview(Double d, Double d2, Double d3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : d, (i & 2) != 0 ? null : d2, (i & 4) != 0 ? null : d3);
    }

    @Nullable
    public final Double getTotalIncome() {
        return this.totalIncome;
    }

    @Nullable
    public final Double getTotalExpense() {
        return this.totalExpense;
    }

    @Nullable
    public final Double getBalance() {
        return this.balance;
    }
}
