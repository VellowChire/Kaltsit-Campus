package com.tmall.campus.members.quickpay;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.members.paymethod.PayMethodInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PayAbilityInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJJ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/members/quickpay/PayAbilityInfo;", "", "showQuickPay", "", "quickPayActivated", "suggestedActivateItem", "Lcom/tmall/campus/members/quickpay/SuggestedActivateItem;", "selectedPayMethod", "Lcom/tmall/campus/members/paymethod/PayMethodInfo;", "hasPayMethod", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tmall/campus/members/quickpay/SuggestedActivateItem;Lcom/tmall/campus/members/paymethod/PayMethodInfo;Ljava/lang/Boolean;)V", "getHasPayMethod", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getQuickPayActivated", "getSelectedPayMethod", "()Lcom/tmall/campus/members/paymethod/PayMethodInfo;", "getShowQuickPay", "getSuggestedActivateItem", "()Lcom/tmall/campus/members/quickpay/SuggestedActivateItem;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tmall/campus/members/quickpay/SuggestedActivateItem;Lcom/tmall/campus/members/paymethod/PayMethodInfo;Ljava/lang/Boolean;)Lcom/tmall/campus/members/quickpay/PayAbilityInfo;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PayAbilityInfo {

    @Nullable
    private final Boolean hasPayMethod;

    @Nullable
    private final Boolean quickPayActivated;

    @Nullable
    private final PayMethodInfo selectedPayMethod;

    @Nullable
    private final Boolean showQuickPay;

    @Nullable
    private final SuggestedActivateItem suggestedActivateItem;

    public static /* synthetic */ PayAbilityInfo copy$default(PayAbilityInfo payAbilityInfo, Boolean bool, Boolean bool2, SuggestedActivateItem suggestedActivateItem, PayMethodInfo payMethodInfo, Boolean bool3, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = payAbilityInfo.showQuickPay;
        }
        if ((i & 2) != 0) {
            bool2 = payAbilityInfo.quickPayActivated;
        }
        Boolean bool4 = bool2;
        if ((i & 4) != 0) {
            suggestedActivateItem = payAbilityInfo.suggestedActivateItem;
        }
        SuggestedActivateItem suggestedActivateItem2 = suggestedActivateItem;
        if ((i & 8) != 0) {
            payMethodInfo = payAbilityInfo.selectedPayMethod;
        }
        PayMethodInfo payMethodInfo2 = payMethodInfo;
        if ((i & 16) != 0) {
            bool3 = payAbilityInfo.hasPayMethod;
        }
        return payAbilityInfo.copy(bool, bool4, suggestedActivateItem2, payMethodInfo2, bool3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getShowQuickPay() {
        return this.showQuickPay;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getQuickPayActivated() {
        return this.quickPayActivated;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SuggestedActivateItem getSuggestedActivateItem() {
        return this.suggestedActivateItem;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PayMethodInfo getSelectedPayMethod() {
        return this.selectedPayMethod;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getHasPayMethod() {
        return this.hasPayMethod;
    }

    @NotNull
    public final PayAbilityInfo copy(@Nullable Boolean showQuickPay, @Nullable Boolean quickPayActivated, @Nullable SuggestedActivateItem suggestedActivateItem, @Nullable PayMethodInfo selectedPayMethod, @Nullable Boolean hasPayMethod) {
        return new PayAbilityInfo(showQuickPay, quickPayActivated, suggestedActivateItem, selectedPayMethod, hasPayMethod);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayAbilityInfo)) {
            return false;
        }
        PayAbilityInfo payAbilityInfo = (PayAbilityInfo) other;
        return Intrinsics.areEqual(this.showQuickPay, payAbilityInfo.showQuickPay) && Intrinsics.areEqual(this.quickPayActivated, payAbilityInfo.quickPayActivated) && Intrinsics.areEqual(this.suggestedActivateItem, payAbilityInfo.suggestedActivateItem) && Intrinsics.areEqual(this.selectedPayMethod, payAbilityInfo.selectedPayMethod) && Intrinsics.areEqual(this.hasPayMethod, payAbilityInfo.hasPayMethod);
    }

    public int hashCode() {
        Boolean bool = this.showQuickPay;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.quickPayActivated;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        SuggestedActivateItem suggestedActivateItem = this.suggestedActivateItem;
        int iHashCode3 = (iHashCode2 + (suggestedActivateItem == null ? 0 : suggestedActivateItem.hashCode())) * 31;
        PayMethodInfo payMethodInfo = this.selectedPayMethod;
        int iHashCode4 = (iHashCode3 + (payMethodInfo == null ? 0 : payMethodInfo.hashCode())) * 31;
        Boolean bool3 = this.hasPayMethod;
        return iHashCode4 + (bool3 != null ? bool3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PayAbilityInfo(showQuickPay=" + this.showQuickPay + ", quickPayActivated=" + this.quickPayActivated + ", suggestedActivateItem=" + this.suggestedActivateItem + ", selectedPayMethod=" + this.selectedPayMethod + ", hasPayMethod=" + this.hasPayMethod + DinamicTokenizer.TokenRPR;
    }

    public PayAbilityInfo(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable SuggestedActivateItem suggestedActivateItem, @Nullable PayMethodInfo payMethodInfo, @Nullable Boolean bool3) {
        this.showQuickPay = bool;
        this.quickPayActivated = bool2;
        this.suggestedActivateItem = suggestedActivateItem;
        this.selectedPayMethod = payMethodInfo;
        this.hasPayMethod = bool3;
    }

    @Nullable
    public final Boolean getShowQuickPay() {
        return this.showQuickPay;
    }

    @Nullable
    public final Boolean getQuickPayActivated() {
        return this.quickPayActivated;
    }

    @Nullable
    public final SuggestedActivateItem getSuggestedActivateItem() {
        return this.suggestedActivateItem;
    }

    @Nullable
    public final PayMethodInfo getSelectedPayMethod() {
        return this.selectedPayMethod;
    }

    @Nullable
    public final Boolean getHasPayMethod() {
        return this.hasPayMethod;
    }
}
