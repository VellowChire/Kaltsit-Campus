package com.tmall.campus.bill.bean;

import androidx.annotation.Keep;
import com.taobao.accs.common.Constants;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BillParams.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/bill/bean/BillParams;", "Ljava/io/Serializable;", Constants.KEY_MODE, "", "item", "Lcom/tmall/campus/bill/bean/BillItem;", "(Ljava/lang/String;Lcom/tmall/campus/bill/bean/BillItem;)V", "getItem", "()Lcom/tmall/campus/bill/bean/BillItem;", "getMode", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class BillParams implements Serializable {

    @Nullable
    private final BillItem item;

    @Nullable
    private final String mode;

    /* JADX WARN: Multi-variable type inference failed */
    public BillParams() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ BillParams copy$default(BillParams billParams, String str, BillItem billItem, int i, Object obj) {
        if ((i & 1) != 0) {
            str = billParams.mode;
        }
        if ((i & 2) != 0) {
            billItem = billParams.item;
        }
        return billParams.copy(str, billItem);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BillItem getItem() {
        return this.item;
    }

    @NotNull
    public final BillParams copy(@Nullable String mode, @Nullable BillItem item) {
        return new BillParams(mode, item);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillParams)) {
            return false;
        }
        BillParams billParams = (BillParams) other;
        return Intrinsics.areEqual(this.mode, billParams.mode) && Intrinsics.areEqual(this.item, billParams.item);
    }

    public int hashCode() {
        String str = this.mode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        BillItem billItem = this.item;
        return iHashCode + (billItem != null ? billItem.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BillParams(mode=" + this.mode + ", item=" + this.item + DinamicTokenizer.TokenRPR;
    }

    public BillParams(@Nullable String str, @Nullable BillItem billItem) {
        this.mode = str;
        this.item = billItem;
    }

    public /* synthetic */ BillParams(String str, BillItem billItem, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : billItem);
    }

    @Nullable
    public final String getMode() {
        return this.mode;
    }

    @Nullable
    public final BillItem getItem() {
        return this.item;
    }
}
