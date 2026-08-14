package com.tmall.campus.home.commodity.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommodityOperationResourceCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0010B\u0011\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/bean/CommodityOperationResourceCode;", "", "commodityOperationCode", "Lcom/tmall/campus/home/commodity/bean/CommodityOperationResourceCode$CommodityOperationCode;", "(Lcom/tmall/campus/home/commodity/bean/CommodityOperationResourceCode$CommodityOperationCode;)V", "getCommodityOperationCode", "()Lcom/tmall/campus/home/commodity/bean/CommodityOperationResourceCode$CommodityOperationCode;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "CommodityOperationCode", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CommodityOperationResourceCode {

    @Nullable
    private final CommodityOperationCode commodityOperationCode;

    public static /* synthetic */ CommodityOperationResourceCode copy$default(CommodityOperationResourceCode commodityOperationResourceCode, CommodityOperationCode commodityOperationCode, int i, Object obj) {
        if ((i & 1) != 0) {
            commodityOperationCode = commodityOperationResourceCode.commodityOperationCode;
        }
        return commodityOperationResourceCode.copy(commodityOperationCode);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CommodityOperationCode getCommodityOperationCode() {
        return this.commodityOperationCode;
    }

    @NotNull
    public final CommodityOperationResourceCode copy(@JSONField(name = "commodity-flow-code") @Nullable CommodityOperationCode commodityOperationCode) {
        return new CommodityOperationResourceCode(commodityOperationCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CommodityOperationResourceCode) && Intrinsics.areEqual(this.commodityOperationCode, ((CommodityOperationResourceCode) other).commodityOperationCode);
    }

    public int hashCode() {
        CommodityOperationCode commodityOperationCode = this.commodityOperationCode;
        if (commodityOperationCode == null) {
            return 0;
        }
        return commodityOperationCode.hashCode();
    }

    @NotNull
    public String toString() {
        return "CommodityOperationResourceCode(commodityOperationCode=" + this.commodityOperationCode + DinamicTokenizer.TokenRPR;
    }

    public CommodityOperationResourceCode(@JSONField(name = "commodity-flow-code") @Nullable CommodityOperationCode commodityOperationCode) {
        this.commodityOperationCode = commodityOperationCode;
    }

    @Nullable
    public final CommodityOperationCode getCommodityOperationCode() {
        return this.commodityOperationCode;
    }

    /* JADX INFO: compiled from: CommodityOperationResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/bean/CommodityOperationResourceCode$CommodityOperationCode;", "", "data", "", "Lcom/tmall/campus/home/commodity/bean/CommodityInfo;", "(Ljava/util/List;)V", "getData", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CommodityOperationCode {

        @Nullable
        private final List<CommodityInfo> data;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CommodityOperationCode copy$default(CommodityOperationCode commodityOperationCode, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = commodityOperationCode.data;
            }
            return commodityOperationCode.copy(list);
        }

        @Nullable
        public final List<CommodityInfo> component1() {
            return this.data;
        }

        @NotNull
        public final CommodityOperationCode copy(@Nullable List<CommodityInfo> data) {
            return new CommodityOperationCode(data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CommodityOperationCode) && Intrinsics.areEqual(this.data, ((CommodityOperationCode) other).data);
        }

        public int hashCode() {
            List<CommodityInfo> list = this.data;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "CommodityOperationCode(data=" + this.data + DinamicTokenizer.TokenRPR;
        }

        public CommodityOperationCode(@Nullable List<CommodityInfo> list) {
            this.data = list;
        }

        @Nullable
        public final List<CommodityInfo> getData() {
            return this.data;
        }
    }
}
