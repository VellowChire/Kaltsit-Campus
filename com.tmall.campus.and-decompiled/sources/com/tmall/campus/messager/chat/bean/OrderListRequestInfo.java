package com.tmall.campus.messager.chat.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OrderListRequestInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\rJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jn\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\n\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000f¨\u0006("}, m86443d2 = {"Lcom/tmall/campus/messager/chat/bean/OrderListRequestInfo;", "", "pageNum", "", "startTime", "", "campusAreaCode", "pageSize", "businessType", "endTime", "isQueryToPayOrderList", "", "isv", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getBusinessType", "()Ljava/lang/String;", "getCampusAreaCode", "getEndTime", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getIsv", "getPageNum", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPageSize", "getStartTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/tmall/campus/messager/chat/bean/OrderListRequestInfo;", "equals", "other", "hashCode", AtomString.ATOM_toString, "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class OrderListRequestInfo {

    @Nullable
    private final String businessType;

    @Nullable
    private final String campusAreaCode;

    @Nullable
    private final String endTime;

    @Nullable
    private final Boolean isQueryToPayOrderList;

    @Nullable
    private final String isv;

    @Nullable
    private final Integer pageNum;

    @Nullable
    private final Integer pageSize;

    @Nullable
    private final String startTime;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getPageNum() {
        return this.pageNum;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStartTime() {
        return this.startTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCampusAreaCode() {
        return this.campusAreaCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getPageSize() {
        return this.pageSize;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBusinessType() {
        return this.businessType;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEndTime() {
        return this.endTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsQueryToPayOrderList() {
        return this.isQueryToPayOrderList;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getIsv() {
        return this.isv;
    }

    @NotNull
    public final OrderListRequestInfo copy(@Nullable Integer pageNum, @Nullable String startTime, @Nullable String campusAreaCode, @Nullable Integer pageSize, @Nullable String businessType, @Nullable String endTime, @Nullable Boolean isQueryToPayOrderList, @Nullable String isv) {
        return new OrderListRequestInfo(pageNum, startTime, campusAreaCode, pageSize, businessType, endTime, isQueryToPayOrderList, isv);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderListRequestInfo)) {
            return false;
        }
        OrderListRequestInfo orderListRequestInfo = (OrderListRequestInfo) other;
        return Intrinsics.areEqual(this.pageNum, orderListRequestInfo.pageNum) && Intrinsics.areEqual(this.startTime, orderListRequestInfo.startTime) && Intrinsics.areEqual(this.campusAreaCode, orderListRequestInfo.campusAreaCode) && Intrinsics.areEqual(this.pageSize, orderListRequestInfo.pageSize) && Intrinsics.areEqual(this.businessType, orderListRequestInfo.businessType) && Intrinsics.areEqual(this.endTime, orderListRequestInfo.endTime) && Intrinsics.areEqual(this.isQueryToPayOrderList, orderListRequestInfo.isQueryToPayOrderList) && Intrinsics.areEqual(this.isv, orderListRequestInfo.isv);
    }

    public int hashCode() {
        Integer num = this.pageNum;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.startTime;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.campusAreaCode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.pageSize;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.businessType;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.endTime;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.isQueryToPayOrderList;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.isv;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrderListRequestInfo(pageNum=" + this.pageNum + ", startTime=" + this.startTime + ", campusAreaCode=" + this.campusAreaCode + ", pageSize=" + this.pageSize + ", businessType=" + this.businessType + ", endTime=" + this.endTime + ", isQueryToPayOrderList=" + this.isQueryToPayOrderList + ", isv=" + this.isv + DinamicTokenizer.TokenRPR;
    }

    public OrderListRequestInfo(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable Integer num2, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool, @Nullable String str5) {
        this.pageNum = num;
        this.startTime = str;
        this.campusAreaCode = str2;
        this.pageSize = num2;
        this.businessType = str3;
        this.endTime = str4;
        this.isQueryToPayOrderList = bool;
        this.isv = str5;
    }

    @Nullable
    public final Integer getPageNum() {
        return this.pageNum;
    }

    @Nullable
    public final String getStartTime() {
        return this.startTime;
    }

    @Nullable
    public final String getCampusAreaCode() {
        return this.campusAreaCode;
    }

    public /* synthetic */ OrderListRequestInfo(Integer num, String str, String str2, Integer num2, String str3, String str4, Boolean bool, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? 10 : num2, (i & 16) != 0 ? "WASH_AND_CARE" : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? Boolean.FALSE : bool, (i & 128) != 0 ? "CAMPUS" : str5);
    }

    @Nullable
    public final Integer getPageSize() {
        return this.pageSize;
    }

    @Nullable
    public final String getBusinessType() {
        return this.businessType;
    }

    @Nullable
    public final String getEndTime() {
        return this.endTime;
    }

    @Nullable
    public final Boolean isQueryToPayOrderList() {
        return this.isQueryToPayOrderList;
    }

    @Nullable
    public final String getIsv() {
        return this.isv;
    }
}
