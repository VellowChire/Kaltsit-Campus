package com.tmall.campus.messager.service.api;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OrderListInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/messager/service/api/OrderListInfo;", "", "code", "", "data", "Lcom/tmall/campus/messager/service/api/Data;", "fail", "pageNum", "totalNum", "(Ljava/lang/String;Lcom/tmall/campus/messager/service/api/Data;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getData", "()Lcom/tmall/campus/messager/service/api/Data;", "getFail", "getPageNum", "getTotalNum", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class OrderListInfo {

    @Nullable
    private final String code;

    @Nullable
    private final Data data;

    @Nullable
    private final String fail;

    @Nullable
    private final String pageNum;

    @Nullable
    private final String totalNum;

    public static /* synthetic */ OrderListInfo copy$default(OrderListInfo orderListInfo, String str, Data data, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderListInfo.code;
        }
        if ((i & 2) != 0) {
            data = orderListInfo.data;
        }
        Data data2 = data;
        if ((i & 4) != 0) {
            str2 = orderListInfo.fail;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = orderListInfo.pageNum;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            str4 = orderListInfo.totalNum;
        }
        return orderListInfo.copy(str, data2, str5, str6, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Data getData() {
        return this.data;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFail() {
        return this.fail;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPageNum() {
        return this.pageNum;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTotalNum() {
        return this.totalNum;
    }

    @NotNull
    public final OrderListInfo copy(@Nullable String code, @Nullable Data data, @Nullable String fail, @Nullable String pageNum, @Nullable String totalNum) {
        return new OrderListInfo(code, data, fail, pageNum, totalNum);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderListInfo)) {
            return false;
        }
        OrderListInfo orderListInfo = (OrderListInfo) other;
        return Intrinsics.areEqual(this.code, orderListInfo.code) && Intrinsics.areEqual(this.data, orderListInfo.data) && Intrinsics.areEqual(this.fail, orderListInfo.fail) && Intrinsics.areEqual(this.pageNum, orderListInfo.pageNum) && Intrinsics.areEqual(this.totalNum, orderListInfo.totalNum);
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Data data = this.data;
        int iHashCode2 = (iHashCode + (data == null ? 0 : data.hashCode())) * 31;
        String str2 = this.fail;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pageNum;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.totalNum;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrderListInfo(code=" + this.code + ", data=" + this.data + ", fail=" + this.fail + ", pageNum=" + this.pageNum + ", totalNum=" + this.totalNum + DinamicTokenizer.TokenRPR;
    }

    public OrderListInfo(@Nullable String str, @Nullable Data data, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.code = str;
        this.data = data;
        this.fail = str2;
        this.pageNum = str3;
        this.totalNum = str4;
    }

    @Nullable
    public final String getCode() {
        return this.code;
    }

    @Nullable
    public final Data getData() {
        return this.data;
    }

    @Nullable
    public final String getFail() {
        return this.fail;
    }

    @Nullable
    public final String getPageNum() {
        return this.pageNum;
    }

    @Nullable
    public final String getTotalNum() {
        return this.totalNum;
    }
}
