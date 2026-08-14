package com.tmall.campus.bill.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BudgetSummary.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJJ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0012\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0013\u0010\n¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/bill/bean/BudgetSummary;", "", "amount", "", "spent", "remaining", "dailyAvg", "dailyRemaining", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "getAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getDailyAvg", "getDailyRemaining", "percentage", "", "getPercentage", "()I", "getRemaining", "getSpent", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lcom/tmall/campus/bill/bean/BudgetSummary;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class BudgetSummary {

    @Nullable
    private final Double amount;

    @Nullable
    private final Double dailyAvg;

    @Nullable
    private final Double dailyRemaining;

    @Nullable
    private final Double remaining;

    @Nullable
    private final Double spent;

    public BudgetSummary() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ BudgetSummary copy$default(BudgetSummary budgetSummary, Double d, Double d2, Double d3, Double d4, Double d5, int i, Object obj) {
        if ((i & 1) != 0) {
            d = budgetSummary.amount;
        }
        if ((i & 2) != 0) {
            d2 = budgetSummary.spent;
        }
        Double d6 = d2;
        if ((i & 4) != 0) {
            d3 = budgetSummary.remaining;
        }
        Double d7 = d3;
        if ((i & 8) != 0) {
            d4 = budgetSummary.dailyAvg;
        }
        Double d8 = d4;
        if ((i & 16) != 0) {
            d5 = budgetSummary.dailyRemaining;
        }
        return budgetSummary.copy(d, d6, d7, d8, d5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getAmount() {
        return this.amount;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getSpent() {
        return this.spent;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getRemaining() {
        return this.remaining;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getDailyAvg() {
        return this.dailyAvg;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getDailyRemaining() {
        return this.dailyRemaining;
    }

    @NotNull
    public final BudgetSummary copy(@Nullable Double amount, @Nullable Double spent, @Nullable Double remaining, @Nullable Double dailyAvg, @Nullable Double dailyRemaining) {
        return new BudgetSummary(amount, spent, remaining, dailyAvg, dailyRemaining);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BudgetSummary)) {
            return false;
        }
        BudgetSummary budgetSummary = (BudgetSummary) other;
        return Intrinsics.areEqual((Object) this.amount, (Object) budgetSummary.amount) && Intrinsics.areEqual((Object) this.spent, (Object) budgetSummary.spent) && Intrinsics.areEqual((Object) this.remaining, (Object) budgetSummary.remaining) && Intrinsics.areEqual((Object) this.dailyAvg, (Object) budgetSummary.dailyAvg) && Intrinsics.areEqual((Object) this.dailyRemaining, (Object) budgetSummary.dailyRemaining);
    }

    public int hashCode() {
        Double d = this.amount;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.spent;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.remaining;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.dailyAvg;
        int iHashCode4 = (iHashCode3 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.dailyRemaining;
        return iHashCode4 + (d5 != null ? d5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BudgetSummary(amount=" + this.amount + ", spent=" + this.spent + ", remaining=" + this.remaining + ", dailyAvg=" + this.dailyAvg + ", dailyRemaining=" + this.dailyRemaining + DinamicTokenizer.TokenRPR;
    }

    public BudgetSummary(@Nullable Double d, @Nullable Double d2, @Nullable Double d3, @Nullable Double d4, @Nullable Double d5) {
        this.amount = d;
        this.spent = d2;
        this.remaining = d3;
        this.dailyAvg = d4;
        this.dailyRemaining = d5;
    }

    public /* synthetic */ BudgetSummary(Double d, Double d2, Double d3, Double d4, Double d5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : d, (i & 2) != 0 ? null : d2, (i & 4) != 0 ? null : d3, (i & 8) != 0 ? null : d4, (i & 16) != 0 ? null : d5);
    }

    @Nullable
    public final Double getAmount() {
        return this.amount;
    }

    @Nullable
    public final Double getSpent() {
        return this.spent;
    }

    @Nullable
    public final Double getRemaining() {
        return this.remaining;
    }

    @Nullable
    public final Double getDailyAvg() {
        return this.dailyAvg;
    }

    @Nullable
    public final Double getDailyRemaining() {
        return this.dailyRemaining;
    }

    public final int getPercentage() {
        Double d = this.amount;
        if (d == null) {
            return 0;
        }
        if (d.doubleValue() <= 0.0d) {
            return 0;
        }
        Double d2 = this.spent;
        return RangesKt___RangesKt.coerceAtLeast((int) Math.round(((d2 != null ? d2.doubleValue() : 0.0d) / this.amount.doubleValue()) * ((double) 100)), 0);
    }
}
