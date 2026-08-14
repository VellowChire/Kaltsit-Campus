package com.tmall.campus.bill.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HomeSummaryResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u000fJD\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\nHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/bill/bean/HomeSummaryResponse;", "", "assetOverview", "Lcom/tmall/campus/bill/bean/AssetOverview;", "budgetSummary", "Lcom/tmall/campus/bill/bean/BudgetSummary;", "recentBills", "", "Lcom/tmall/campus/bill/bean/DailyBillGroup;", "autoBillEnabled", "", "(Lcom/tmall/campus/bill/bean/AssetOverview;Lcom/tmall/campus/bill/bean/BudgetSummary;Ljava/util/List;Ljava/lang/Integer;)V", "getAssetOverview", "()Lcom/tmall/campus/bill/bean/AssetOverview;", "getAutoBillEnabled", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBudgetSummary", "()Lcom/tmall/campus/bill/bean/BudgetSummary;", "getRecentBills", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "(Lcom/tmall/campus/bill/bean/AssetOverview;Lcom/tmall/campus/bill/bean/BudgetSummary;Ljava/util/List;Ljava/lang/Integer;)Lcom/tmall/campus/bill/bean/HomeSummaryResponse;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class HomeSummaryResponse {

    @Nullable
    private final AssetOverview assetOverview;

    @Nullable
    private final Integer autoBillEnabled;

    @Nullable
    private final BudgetSummary budgetSummary;

    @Nullable
    private final List<DailyBillGroup> recentBills;

    public HomeSummaryResponse() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeSummaryResponse copy$default(HomeSummaryResponse homeSummaryResponse, AssetOverview assetOverview, BudgetSummary budgetSummary, List list, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            assetOverview = homeSummaryResponse.assetOverview;
        }
        if ((i & 2) != 0) {
            budgetSummary = homeSummaryResponse.budgetSummary;
        }
        if ((i & 4) != 0) {
            list = homeSummaryResponse.recentBills;
        }
        if ((i & 8) != 0) {
            num = homeSummaryResponse.autoBillEnabled;
        }
        return homeSummaryResponse.copy(assetOverview, budgetSummary, list, num);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AssetOverview getAssetOverview() {
        return this.assetOverview;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BudgetSummary getBudgetSummary() {
        return this.budgetSummary;
    }

    @Nullable
    public final List<DailyBillGroup> component3() {
        return this.recentBills;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getAutoBillEnabled() {
        return this.autoBillEnabled;
    }

    @NotNull
    public final HomeSummaryResponse copy(@Nullable AssetOverview assetOverview, @Nullable BudgetSummary budgetSummary, @Nullable List<DailyBillGroup> recentBills, @Nullable Integer autoBillEnabled) {
        return new HomeSummaryResponse(assetOverview, budgetSummary, recentBills, autoBillEnabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeSummaryResponse)) {
            return false;
        }
        HomeSummaryResponse homeSummaryResponse = (HomeSummaryResponse) other;
        return Intrinsics.areEqual(this.assetOverview, homeSummaryResponse.assetOverview) && Intrinsics.areEqual(this.budgetSummary, homeSummaryResponse.budgetSummary) && Intrinsics.areEqual(this.recentBills, homeSummaryResponse.recentBills) && Intrinsics.areEqual(this.autoBillEnabled, homeSummaryResponse.autoBillEnabled);
    }

    public int hashCode() {
        AssetOverview assetOverview = this.assetOverview;
        int iHashCode = (assetOverview == null ? 0 : assetOverview.hashCode()) * 31;
        BudgetSummary budgetSummary = this.budgetSummary;
        int iHashCode2 = (iHashCode + (budgetSummary == null ? 0 : budgetSummary.hashCode())) * 31;
        List<DailyBillGroup> list = this.recentBills;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.autoBillEnabled;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HomeSummaryResponse(assetOverview=" + this.assetOverview + ", budgetSummary=" + this.budgetSummary + ", recentBills=" + this.recentBills + ", autoBillEnabled=" + this.autoBillEnabled + DinamicTokenizer.TokenRPR;
    }

    public HomeSummaryResponse(@Nullable AssetOverview assetOverview, @Nullable BudgetSummary budgetSummary, @Nullable List<DailyBillGroup> list, @Nullable Integer num) {
        this.assetOverview = assetOverview;
        this.budgetSummary = budgetSummary;
        this.recentBills = list;
        this.autoBillEnabled = num;
    }

    public /* synthetic */ HomeSummaryResponse(AssetOverview assetOverview, BudgetSummary budgetSummary, List list, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : assetOverview, (i & 2) != 0 ? null : budgetSummary, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : num);
    }

    @Nullable
    public final AssetOverview getAssetOverview() {
        return this.assetOverview;
    }

    @Nullable
    public final BudgetSummary getBudgetSummary() {
        return this.budgetSummary;
    }

    @Nullable
    public final List<DailyBillGroup> getRecentBills() {
        return this.recentBills;
    }

    @Nullable
    public final Integer getAutoBillEnabled() {
        return this.autoBillEnabled;
    }
}
