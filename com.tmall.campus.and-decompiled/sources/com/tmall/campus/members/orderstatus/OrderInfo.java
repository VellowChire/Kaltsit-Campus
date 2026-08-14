package com.tmall.campus.members.orderstatus;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OrderInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jz\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010$J\t\u0010%\u001a\u00020&HÖ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020&HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\u0019\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020&HÖ\u0001R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012¨\u00062"}, m86443d2 = {"Lcom/tmall/campus/members/orderstatus/OrderInfo;", "Landroid/os/Parcelable;", "paymentOrderId", "", "payFee", "", "payFeeStr", "payeeName", "status", "actualPayFee", "actualPayFeeStr", "payConfirmReason", "url", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActualPayFee", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getActualPayFeeStr", "()Ljava/lang/String;", "getPayConfirmReason", "getPayFee", "getPayFeeStr", "getPayeeName", "getPaymentOrderId", "getStatus", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/members/orderstatus/OrderInfo;", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class OrderInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrderInfo> CREATOR = new Creator();

    @Nullable
    private final Long actualPayFee;

    @Nullable
    private final String actualPayFeeStr;

    @Nullable
    private final String payConfirmReason;

    @Nullable
    private final Long payFee;

    @Nullable
    private final String payFeeStr;

    @Nullable
    private final String payeeName;

    @Nullable
    private final String paymentOrderId;

    @Nullable
    private final String status;

    @Nullable
    private final String url;

    /* JADX INFO: compiled from: OrderInfo.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<OrderInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final OrderInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrderInfo(parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final OrderInfo[] newArray(int i) {
            return new OrderInfo[i];
        }
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPaymentOrderId() {
        return this.paymentOrderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getPayFee() {
        return this.payFee;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPayFeeStr() {
        return this.payFeeStr;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPayeeName() {
        return this.payeeName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getActualPayFee() {
        return this.actualPayFee;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getActualPayFeeStr() {
        return this.actualPayFeeStr;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPayConfirmReason() {
        return this.payConfirmReason;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final OrderInfo copy(@Nullable String paymentOrderId, @Nullable Long payFee, @Nullable String payFeeStr, @Nullable String payeeName, @Nullable String status, @Nullable Long actualPayFee, @Nullable String actualPayFeeStr, @Nullable String payConfirmReason, @Nullable String url) {
        return new OrderInfo(paymentOrderId, payFee, payFeeStr, payeeName, status, actualPayFee, actualPayFeeStr, payConfirmReason, url);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderInfo)) {
            return false;
        }
        OrderInfo orderInfo = (OrderInfo) other;
        return Intrinsics.areEqual(this.paymentOrderId, orderInfo.paymentOrderId) && Intrinsics.areEqual(this.payFee, orderInfo.payFee) && Intrinsics.areEqual(this.payFeeStr, orderInfo.payFeeStr) && Intrinsics.areEqual(this.payeeName, orderInfo.payeeName) && Intrinsics.areEqual(this.status, orderInfo.status) && Intrinsics.areEqual(this.actualPayFee, orderInfo.actualPayFee) && Intrinsics.areEqual(this.actualPayFeeStr, orderInfo.actualPayFeeStr) && Intrinsics.areEqual(this.payConfirmReason, orderInfo.payConfirmReason) && Intrinsics.areEqual(this.url, orderInfo.url);
    }

    public int hashCode() {
        String str = this.paymentOrderId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.payFee;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.payFeeStr;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.payeeName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.status;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l2 = this.actualPayFee;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str5 = this.actualPayFeeStr;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.payConfirmReason;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.url;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrderInfo(paymentOrderId=" + this.paymentOrderId + ", payFee=" + this.payFee + ", payFeeStr=" + this.payFeeStr + ", payeeName=" + this.payeeName + ", status=" + this.status + ", actualPayFee=" + this.actualPayFee + ", actualPayFeeStr=" + this.actualPayFeeStr + ", payConfirmReason=" + this.payConfirmReason + ", url=" + this.url + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.paymentOrderId);
        Long l = this.payFee;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
        parcel.writeString(this.payFeeStr);
        parcel.writeString(this.payeeName);
        parcel.writeString(this.status);
        Long l2 = this.actualPayFee;
        if (l2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l2.longValue());
        }
        parcel.writeString(this.actualPayFeeStr);
        parcel.writeString(this.payConfirmReason);
        parcel.writeString(this.url);
    }

    public OrderInfo(@Nullable String str, @Nullable Long l, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Long l2, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.paymentOrderId = str;
        this.payFee = l;
        this.payFeeStr = str2;
        this.payeeName = str3;
        this.status = str4;
        this.actualPayFee = l2;
        this.actualPayFeeStr = str5;
        this.payConfirmReason = str6;
        this.url = str7;
    }

    @Nullable
    public final String getPaymentOrderId() {
        return this.paymentOrderId;
    }

    @Nullable
    public final Long getPayFee() {
        return this.payFee;
    }

    @Nullable
    public final String getPayFeeStr() {
        return this.payFeeStr;
    }

    @Nullable
    public final String getPayeeName() {
        return this.payeeName;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final Long getActualPayFee() {
        return this.actualPayFee;
    }

    @Nullable
    public final String getActualPayFeeStr() {
        return this.actualPayFeeStr;
    }

    @Nullable
    public final String getPayConfirmReason() {
        return this.payConfirmReason;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }
}
