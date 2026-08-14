package com.tmall.campus.messager.service.api;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OrderListInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/messager/service/api/ServiceItemDTO;", "Ljava/io/Serializable;", "attrName", "", "buyAmount", "linePriceFee", "linePriceFeeYuan", "serviceItemId", "serviceItemName", "unitPrice", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAttrName", "()Ljava/lang/String;", "getBuyAmount", "getLinePriceFee", "getLinePriceFeeYuan", "getServiceItemId", "getServiceItemName", "getUnitPrice", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ServiceItemDTO implements Serializable {

    @Nullable
    private final String attrName;

    @Nullable
    private final String buyAmount;

    @Nullable
    private final String linePriceFee;

    @Nullable
    private final String linePriceFeeYuan;

    @Nullable
    private final String serviceItemId;

    @Nullable
    private final String serviceItemName;

    @Nullable
    private final String unitPrice;

    public static /* synthetic */ ServiceItemDTO copy$default(ServiceItemDTO serviceItemDTO, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = serviceItemDTO.attrName;
        }
        if ((i & 2) != 0) {
            str2 = serviceItemDTO.buyAmount;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = serviceItemDTO.linePriceFee;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = serviceItemDTO.linePriceFeeYuan;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = serviceItemDTO.serviceItemId;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = serviceItemDTO.serviceItemName;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = serviceItemDTO.unitPrice;
        }
        return serviceItemDTO.copy(str, str8, str9, str10, str11, str12, str7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAttrName() {
        return this.attrName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBuyAmount() {
        return this.buyAmount;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLinePriceFee() {
        return this.linePriceFee;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLinePriceFeeYuan() {
        return this.linePriceFeeYuan;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getServiceItemId() {
        return this.serviceItemId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getServiceItemName() {
        return this.serviceItemName;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUnitPrice() {
        return this.unitPrice;
    }

    @NotNull
    public final ServiceItemDTO copy(@Nullable String attrName, @Nullable String buyAmount, @Nullable String linePriceFee, @Nullable String linePriceFeeYuan, @Nullable String serviceItemId, @Nullable String serviceItemName, @Nullable String unitPrice) {
        return new ServiceItemDTO(attrName, buyAmount, linePriceFee, linePriceFeeYuan, serviceItemId, serviceItemName, unitPrice);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceItemDTO)) {
            return false;
        }
        ServiceItemDTO serviceItemDTO = (ServiceItemDTO) other;
        return Intrinsics.areEqual(this.attrName, serviceItemDTO.attrName) && Intrinsics.areEqual(this.buyAmount, serviceItemDTO.buyAmount) && Intrinsics.areEqual(this.linePriceFee, serviceItemDTO.linePriceFee) && Intrinsics.areEqual(this.linePriceFeeYuan, serviceItemDTO.linePriceFeeYuan) && Intrinsics.areEqual(this.serviceItemId, serviceItemDTO.serviceItemId) && Intrinsics.areEqual(this.serviceItemName, serviceItemDTO.serviceItemName) && Intrinsics.areEqual(this.unitPrice, serviceItemDTO.unitPrice);
    }

    public int hashCode() {
        String str = this.attrName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.buyAmount;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.linePriceFee;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.linePriceFeeYuan;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.serviceItemId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.serviceItemName;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.unitPrice;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ServiceItemDTO(attrName=" + this.attrName + ", buyAmount=" + this.buyAmount + ", linePriceFee=" + this.linePriceFee + ", linePriceFeeYuan=" + this.linePriceFeeYuan + ", serviceItemId=" + this.serviceItemId + ", serviceItemName=" + this.serviceItemName + ", unitPrice=" + this.unitPrice + DinamicTokenizer.TokenRPR;
    }

    public ServiceItemDTO(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.attrName = str;
        this.buyAmount = str2;
        this.linePriceFee = str3;
        this.linePriceFeeYuan = str4;
        this.serviceItemId = str5;
        this.serviceItemName = str6;
        this.unitPrice = str7;
    }

    @Nullable
    public final String getAttrName() {
        return this.attrName;
    }

    @Nullable
    public final String getBuyAmount() {
        return this.buyAmount;
    }

    @Nullable
    public final String getLinePriceFee() {
        return this.linePriceFee;
    }

    @Nullable
    public final String getLinePriceFeeYuan() {
        return this.linePriceFeeYuan;
    }

    @Nullable
    public final String getServiceItemId() {
        return this.serviceItemId;
    }

    @Nullable
    public final String getServiceItemName() {
        return this.serviceItemName;
    }

    @Nullable
    public final String getUnitPrice() {
        return this.unitPrice;
    }
}
