package com.tmall.campus.bill.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.common.MUSConstants;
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
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003JD\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/bill/bean/DailyBillGroup;", "", MUSConstants.DATE, "", "dayIncome", "", "dayExpense", "bills", "", "Lcom/tmall/campus/bill/bean/BillItem;", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)V", "getBills", "()Ljava/util/List;", AtomString.ATOM_EXT_getDate, "()Ljava/lang/String;", "getDayExpense", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getDayIncome", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)Lcom/tmall/campus/bill/bean/DailyBillGroup;", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class DailyBillGroup {

    @Nullable
    private final List<BillItem> bills;

    @Nullable
    private final String date;

    @Nullable
    private final Double dayExpense;

    @Nullable
    private final Double dayIncome;

    public DailyBillGroup() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DailyBillGroup copy$default(DailyBillGroup dailyBillGroup, String str, Double d, Double d2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dailyBillGroup.date;
        }
        if ((i & 2) != 0) {
            d = dailyBillGroup.dayIncome;
        }
        if ((i & 4) != 0) {
            d2 = dailyBillGroup.dayExpense;
        }
        if ((i & 8) != 0) {
            list = dailyBillGroup.bills;
        }
        return dailyBillGroup.copy(str, d, d2, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getDayIncome() {
        return this.dayIncome;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getDayExpense() {
        return this.dayExpense;
    }

    @Nullable
    public final List<BillItem> component4() {
        return this.bills;
    }

    @NotNull
    public final DailyBillGroup copy(@Nullable String date, @Nullable Double dayIncome, @Nullable Double dayExpense, @Nullable List<BillItem> bills) {
        return new DailyBillGroup(date, dayIncome, dayExpense, bills);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyBillGroup)) {
            return false;
        }
        DailyBillGroup dailyBillGroup = (DailyBillGroup) other;
        return Intrinsics.areEqual(this.date, dailyBillGroup.date) && Intrinsics.areEqual((Object) this.dayIncome, (Object) dailyBillGroup.dayIncome) && Intrinsics.areEqual((Object) this.dayExpense, (Object) dailyBillGroup.dayExpense) && Intrinsics.areEqual(this.bills, dailyBillGroup.bills);
    }

    public int hashCode() {
        String str = this.date;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d = this.dayIncome;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.dayExpense;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        List<BillItem> list = this.bills;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DailyBillGroup(date=" + this.date + ", dayIncome=" + this.dayIncome + ", dayExpense=" + this.dayExpense + ", bills=" + this.bills + DinamicTokenizer.TokenRPR;
    }

    public DailyBillGroup(@Nullable String str, @Nullable Double d, @Nullable Double d2, @Nullable List<BillItem> list) {
        this.date = str;
        this.dayIncome = d;
        this.dayExpense = d2;
        this.bills = list;
    }

    public /* synthetic */ DailyBillGroup(String str, Double d, Double d2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : d, (i & 4) != 0 ? null : d2, (i & 8) != 0 ? null : list);
    }

    @Nullable
    public final String getDate() {
        return this.date;
    }

    @Nullable
    public final Double getDayIncome() {
        return this.dayIncome;
    }

    @Nullable
    public final Double getDayExpense() {
        return this.dayExpense;
    }

    @Nullable
    public final List<BillItem> getBills() {
        return this.bills;
    }
}
