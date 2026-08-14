package com.tmall.campus.p1499ui.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PurchasePostInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PurchasePostInfo;", "", "paidContent", "Lcom/tmall/campus/ui/bean/PaidContent;", "(Lcom/tmall/campus/ui/bean/PaidContent;)V", "getPaidContent", "()Lcom/tmall/campus/ui/bean/PaidContent;", "setPaidContent", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PurchasePostInfo {

    @Nullable
    private PaidContent paidContent;

    public static /* synthetic */ PurchasePostInfo copy$default(PurchasePostInfo purchasePostInfo, PaidContent paidContent, int i, Object obj) {
        if ((i & 1) != 0) {
            paidContent = purchasePostInfo.paidContent;
        }
        return purchasePostInfo.copy(paidContent);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PaidContent getPaidContent() {
        return this.paidContent;
    }

    @NotNull
    public final PurchasePostInfo copy(@Nullable PaidContent paidContent) {
        return new PurchasePostInfo(paidContent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PurchasePostInfo) && Intrinsics.areEqual(this.paidContent, ((PurchasePostInfo) other).paidContent);
    }

    public int hashCode() {
        PaidContent paidContent = this.paidContent;
        if (paidContent == null) {
            return 0;
        }
        return paidContent.hashCode();
    }

    @NotNull
    public String toString() {
        return "PurchasePostInfo(paidContent=" + this.paidContent + DinamicTokenizer.TokenRPR;
    }

    public PurchasePostInfo(@Nullable PaidContent paidContent) {
        this.paidContent = paidContent;
    }

    @Nullable
    public final PaidContent getPaidContent() {
        return this.paidContent;
    }

    public final void setPaidContent(@Nullable PaidContent paidContent) {
        this.paidContent = paidContent;
    }
}
