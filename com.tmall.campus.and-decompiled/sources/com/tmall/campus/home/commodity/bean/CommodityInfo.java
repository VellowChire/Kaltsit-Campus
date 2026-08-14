package com.tmall.campus.home.commodity.bean;

import androidx.annotation.Keep;
import com.anythink.nativead.api.NativeAd;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommodityInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001MB·\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0010\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010\u0018J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010\"J\u0013\u0010:\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0012HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010=\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jâ\u0001\u0010F\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0012\b\u0002\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÆ\u0001¢\u0006\u0002\u0010GJ\u0013\u0010H\u001a\u00020I2\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010K\u001a\u00020\u0010HÖ\u0001J\t\u0010L\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u001b\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b(\u0010\"\"\u0004\b)\u0010$R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001aR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001aR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001aR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001a\"\u0004\b3\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001a¨\u0006N"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/bean/CommodityInfo;", "", "type", "", "picUrl", "itemTitle", "soldQuantity", "reservePrice", "itemTag", "url", "promotionAmount", "aspectRatio", "subsidy", "couponAmount", "pointGiftQuantity", "index", "", "benefitPoints", "", "Lcom/tmall/campus/home/commodity/bean/CommodityInfo$BenefitPoint;", "adId", "location", "takuData", "Lcom/anythink/nativead/api/NativeAd;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Lcom/anythink/nativead/api/NativeAd;)V", "getAdId", "()Ljava/lang/String;", "setAdId", "(Ljava/lang/String;)V", "getAspectRatio", "getBenefitPoints", "()Ljava/util/List;", "getCouponAmount", "getIndex", "()Ljava/lang/Integer;", "setIndex", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getItemTag", "getItemTitle", "getLocation", "setLocation", "getPicUrl", "getPointGiftQuantity", "getPromotionAmount", "getReservePrice", "getSoldQuantity", "getSubsidy", "getTakuData", "()Lcom/anythink/nativead/api/NativeAd;", "getType", "setType", "getUrl", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Lcom/anythink/nativead/api/NativeAd;)Lcom/tmall/campus/home/commodity/bean/CommodityInfo;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "BenefitPoint", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CommodityInfo {

    @Nullable
    private String adId;

    @Nullable
    private final String aspectRatio;

    @Nullable
    private final List<BenefitPoint> benefitPoints;

    @Nullable
    private final String couponAmount;

    @Nullable
    private Integer index;

    @Nullable
    private final String itemTag;

    @Nullable
    private final String itemTitle;

    @Nullable
    private Integer location;

    @Nullable
    private final String picUrl;

    @Nullable
    private final String pointGiftQuantity;

    @Nullable
    private final String promotionAmount;

    @Nullable
    private final String reservePrice;

    @Nullable
    private final String soldQuantity;

    @Nullable
    private final String subsidy;

    @Nullable
    private final NativeAd takuData;

    @Nullable
    private String type;

    @Nullable
    private final String url;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSubsidy() {
        return this.subsidy;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCouponAmount() {
        return this.couponAmount;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPointGiftQuantity() {
        return this.pointGiftQuantity;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getIndex() {
        return this.index;
    }

    @Nullable
    public final List<BenefitPoint> component14() {
        return this.benefitPoints;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getAdId() {
        return this.adId;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Integer getLocation() {
        return this.location;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final NativeAd getTakuData() {
        return this.takuData;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPicUrl() {
        return this.picUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getItemTitle() {
        return this.itemTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSoldQuantity() {
        return this.soldQuantity;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReservePrice() {
        return this.reservePrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getItemTag() {
        return this.itemTag;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPromotionAmount() {
        return this.promotionAmount;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAspectRatio() {
        return this.aspectRatio;
    }

    @NotNull
    public final CommodityInfo copy(@Nullable String type, @Nullable String picUrl, @Nullable String itemTitle, @Nullable String soldQuantity, @Nullable String reservePrice, @Nullable String itemTag, @Nullable String url, @Nullable String promotionAmount, @Nullable String aspectRatio, @Nullable String subsidy, @Nullable String couponAmount, @Nullable String pointGiftQuantity, @Nullable Integer index, @Nullable List<BenefitPoint> benefitPoints, @Nullable String adId, @Nullable Integer location, @Nullable NativeAd takuData) {
        return new CommodityInfo(type, picUrl, itemTitle, soldQuantity, reservePrice, itemTag, url, promotionAmount, aspectRatio, subsidy, couponAmount, pointGiftQuantity, index, benefitPoints, adId, location, takuData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommodityInfo)) {
            return false;
        }
        CommodityInfo commodityInfo = (CommodityInfo) other;
        return Intrinsics.areEqual(this.type, commodityInfo.type) && Intrinsics.areEqual(this.picUrl, commodityInfo.picUrl) && Intrinsics.areEqual(this.itemTitle, commodityInfo.itemTitle) && Intrinsics.areEqual(this.soldQuantity, commodityInfo.soldQuantity) && Intrinsics.areEqual(this.reservePrice, commodityInfo.reservePrice) && Intrinsics.areEqual(this.itemTag, commodityInfo.itemTag) && Intrinsics.areEqual(this.url, commodityInfo.url) && Intrinsics.areEqual(this.promotionAmount, commodityInfo.promotionAmount) && Intrinsics.areEqual(this.aspectRatio, commodityInfo.aspectRatio) && Intrinsics.areEqual(this.subsidy, commodityInfo.subsidy) && Intrinsics.areEqual(this.couponAmount, commodityInfo.couponAmount) && Intrinsics.areEqual(this.pointGiftQuantity, commodityInfo.pointGiftQuantity) && Intrinsics.areEqual(this.index, commodityInfo.index) && Intrinsics.areEqual(this.benefitPoints, commodityInfo.benefitPoints) && Intrinsics.areEqual(this.adId, commodityInfo.adId) && Intrinsics.areEqual(this.location, commodityInfo.location) && Intrinsics.areEqual(this.takuData, commodityInfo.takuData);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.picUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.itemTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.soldQuantity;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.reservePrice;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.itemTag;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.url;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.promotionAmount;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.aspectRatio;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.subsidy;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.couponAmount;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.pointGiftQuantity;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Integer num = this.index;
        int iHashCode13 = (iHashCode12 + (num == null ? 0 : num.hashCode())) * 31;
        List<BenefitPoint> list = this.benefitPoints;
        int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
        String str13 = this.adId;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Integer num2 = this.location;
        int iHashCode16 = (iHashCode15 + (num2 == null ? 0 : num2.hashCode())) * 31;
        NativeAd nativeAd = this.takuData;
        return iHashCode16 + (nativeAd != null ? nativeAd.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommodityInfo(type=" + this.type + ", picUrl=" + this.picUrl + ", itemTitle=" + this.itemTitle + ", soldQuantity=" + this.soldQuantity + ", reservePrice=" + this.reservePrice + ", itemTag=" + this.itemTag + ", url=" + this.url + ", promotionAmount=" + this.promotionAmount + ", aspectRatio=" + this.aspectRatio + ", subsidy=" + this.subsidy + ", couponAmount=" + this.couponAmount + ", pointGiftQuantity=" + this.pointGiftQuantity + ", index=" + this.index + ", benefitPoints=" + this.benefitPoints + ", adId=" + this.adId + ", location=" + this.location + ", takuData=" + this.takuData + DinamicTokenizer.TokenRPR;
    }

    public CommodityInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable Integer num, @Nullable List<BenefitPoint> list, @Nullable String str13, @Nullable Integer num2, @Nullable NativeAd nativeAd) {
        this.type = str;
        this.picUrl = str2;
        this.itemTitle = str3;
        this.soldQuantity = str4;
        this.reservePrice = str5;
        this.itemTag = str6;
        this.url = str7;
        this.promotionAmount = str8;
        this.aspectRatio = str9;
        this.subsidy = str10;
        this.couponAmount = str11;
        this.pointGiftQuantity = str12;
        this.index = num;
        this.benefitPoints = list;
        this.adId = str13;
        this.location = num2;
        this.takuData = nativeAd;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }

    @Nullable
    public final String getPicUrl() {
        return this.picUrl;
    }

    @Nullable
    public final String getItemTitle() {
        return this.itemTitle;
    }

    @Nullable
    public final String getSoldQuantity() {
        return this.soldQuantity;
    }

    @Nullable
    public final String getReservePrice() {
        return this.reservePrice;
    }

    @Nullable
    public final String getItemTag() {
        return this.itemTag;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    public final String getPromotionAmount() {
        return this.promotionAmount;
    }

    @Nullable
    public final String getAspectRatio() {
        return this.aspectRatio;
    }

    @Nullable
    public final String getSubsidy() {
        return this.subsidy;
    }

    @Nullable
    public final String getCouponAmount() {
        return this.couponAmount;
    }

    @Nullable
    public final String getPointGiftQuantity() {
        return this.pointGiftQuantity;
    }

    @Nullable
    public final Integer getIndex() {
        return this.index;
    }

    public final void setIndex(@Nullable Integer num) {
        this.index = num;
    }

    @Nullable
    public final List<BenefitPoint> getBenefitPoints() {
        return this.benefitPoints;
    }

    @Nullable
    public final String getAdId() {
        return this.adId;
    }

    public final void setAdId(@Nullable String str) {
        this.adId = str;
    }

    @Nullable
    public final Integer getLocation() {
        return this.location;
    }

    public final void setLocation(@Nullable Integer num) {
        this.location = num;
    }

    @Nullable
    public final NativeAd getTakuData() {
        return this.takuData;
    }

    /* JADX INFO: compiled from: CommodityInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/bean/CommodityInfo$BenefitPoint;", "", "type", "", "desc", "subsidyDesc", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDesc", "()Ljava/lang/String;", "getSubsidyDesc", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class BenefitPoint {

        @Nullable
        private final String desc;

        @Nullable
        private final String subsidyDesc;

        @Nullable
        private final String type;

        public static /* synthetic */ BenefitPoint copy$default(BenefitPoint benefitPoint, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = benefitPoint.type;
            }
            if ((i & 2) != 0) {
                str2 = benefitPoint.desc;
            }
            if ((i & 4) != 0) {
                str3 = benefitPoint.subsidyDesc;
            }
            return benefitPoint.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSubsidyDesc() {
            return this.subsidyDesc;
        }

        @NotNull
        public final BenefitPoint copy(@Nullable String type, @Nullable String desc, @Nullable String subsidyDesc) {
            return new BenefitPoint(type, desc, subsidyDesc);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BenefitPoint)) {
                return false;
            }
            BenefitPoint benefitPoint = (BenefitPoint) other;
            return Intrinsics.areEqual(this.type, benefitPoint.type) && Intrinsics.areEqual(this.desc, benefitPoint.desc) && Intrinsics.areEqual(this.subsidyDesc, benefitPoint.subsidyDesc);
        }

        public int hashCode() {
            String str = this.type;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.desc;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.subsidyDesc;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BenefitPoint(type=" + this.type + ", desc=" + this.desc + ", subsidyDesc=" + this.subsidyDesc + DinamicTokenizer.TokenRPR;
        }

        public BenefitPoint(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.type = str;
            this.desc = str2;
            this.subsidyDesc = str3;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        public final String getSubsidyDesc() {
            return this.subsidyDesc;
        }
    }
}
