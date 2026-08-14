package com.tmall.campus.p1481ad.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdConfigResource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u0017\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\t\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/ad/bean/AdConfigResource;", "", "result", "", "Lcom/tmall/campus/ad/bean/AdConfigResource$AdConfig;", "(Ljava/util/List;)V", "getResult", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "AdConfig", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AdConfigResource {

    @Nullable
    private final List<AdConfig> result;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdConfigResource copy$default(AdConfigResource adConfigResource, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = adConfigResource.result;
        }
        return adConfigResource.copy(list);
    }

    @Nullable
    public final List<AdConfig> component1() {
        return this.result;
    }

    @NotNull
    public final AdConfigResource copy(@Nullable List<AdConfig> result) {
        return new AdConfigResource(result);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AdConfigResource) && Intrinsics.areEqual(this.result, ((AdConfigResource) other).result);
    }

    public int hashCode() {
        List<AdConfig> list = this.result;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdConfigResource(result=" + this.result + DinamicTokenizer.TokenRPR;
    }

    public AdConfigResource(@Nullable List<AdConfig> list) {
        this.result = list;
    }

    @Nullable
    public final List<AdConfig> getResult() {
        return this.result;
    }

    /* JADX INFO: compiled from: AdConfigResource.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008d\u0001\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u0010)\u001a\u0004\u0018\u00010\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\u0006\u0010,\u001a\u00020'J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0010R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006."}, m86443d2 = {"Lcom/tmall/campus/ad/bean/AdConfigResource$AdConfig;", "", "advertisingResourceCode", "", "androidIsOpen", "hasOpenFatigue", "dayFatigueNum", "programAdType", "androidAdId", "carouselStatus", "showFrames", "framesDuration", "isShow", "programAdSourceType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdvertisingResourceCode", "()Ljava/lang/String;", "getAndroidAdId", "getAndroidIsOpen", "getCarouselStatus", "getDayFatigueNum", "getFramesDuration", "getHasOpenFatigue", "getProgramAdSourceType", "getProgramAdType", "getShowFrames", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "getIsShow", "hashCode", "", "isCirculate", AtomString.ATOM_toString, "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AdConfig {

        @Nullable
        private final String advertisingResourceCode;

        @Nullable
        private final String androidAdId;

        @Nullable
        private final String androidIsOpen;

        @Nullable
        private final String carouselStatus;

        @Nullable
        private final String dayFatigueNum;

        @Nullable
        private final String framesDuration;

        @Nullable
        private final String hasOpenFatigue;

        @Nullable
        private final String isShow;

        @Nullable
        private final String programAdSourceType;

        @Nullable
        private final String programAdType;

        @Nullable
        private final String showFrames;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAdvertisingResourceCode() {
            return this.advertisingResourceCode;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getIsShow() {
            return this.isShow;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getProgramAdSourceType() {
            return this.programAdSourceType;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAndroidIsOpen() {
            return this.androidIsOpen;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHasOpenFatigue() {
            return this.hasOpenFatigue;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDayFatigueNum() {
            return this.dayFatigueNum;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getProgramAdType() {
            return this.programAdType;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getAndroidAdId() {
            return this.androidAdId;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getCarouselStatus() {
            return this.carouselStatus;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getShowFrames() {
            return this.showFrames;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getFramesDuration() {
            return this.framesDuration;
        }

        @NotNull
        public final AdConfig copy(@Nullable String advertisingResourceCode, @Nullable String androidIsOpen, @Nullable String hasOpenFatigue, @Nullable String dayFatigueNum, @Nullable String programAdType, @Nullable String androidAdId, @Nullable String carouselStatus, @Nullable String showFrames, @Nullable String framesDuration, @Nullable String isShow, @Nullable String programAdSourceType) {
            return new AdConfig(advertisingResourceCode, androidIsOpen, hasOpenFatigue, dayFatigueNum, programAdType, androidAdId, carouselStatus, showFrames, framesDuration, isShow, programAdSourceType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdConfig)) {
                return false;
            }
            AdConfig adConfig = (AdConfig) other;
            return Intrinsics.areEqual(this.advertisingResourceCode, adConfig.advertisingResourceCode) && Intrinsics.areEqual(this.androidIsOpen, adConfig.androidIsOpen) && Intrinsics.areEqual(this.hasOpenFatigue, adConfig.hasOpenFatigue) && Intrinsics.areEqual(this.dayFatigueNum, adConfig.dayFatigueNum) && Intrinsics.areEqual(this.programAdType, adConfig.programAdType) && Intrinsics.areEqual(this.androidAdId, adConfig.androidAdId) && Intrinsics.areEqual(this.carouselStatus, adConfig.carouselStatus) && Intrinsics.areEqual(this.showFrames, adConfig.showFrames) && Intrinsics.areEqual(this.framesDuration, adConfig.framesDuration) && Intrinsics.areEqual(this.isShow, adConfig.isShow) && Intrinsics.areEqual(this.programAdSourceType, adConfig.programAdSourceType);
        }

        public int hashCode() {
            String str = this.advertisingResourceCode;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.androidIsOpen;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.hasOpenFatigue;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.dayFatigueNum;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.programAdType;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.androidAdId;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.carouselStatus;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.showFrames;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.framesDuration;
            int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.isShow;
            int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.programAdSourceType;
            return iHashCode10 + (str11 != null ? str11.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AdConfig(advertisingResourceCode=" + this.advertisingResourceCode + ", androidIsOpen=" + this.androidIsOpen + ", hasOpenFatigue=" + this.hasOpenFatigue + ", dayFatigueNum=" + this.dayFatigueNum + ", programAdType=" + this.programAdType + ", androidAdId=" + this.androidAdId + ", carouselStatus=" + this.carouselStatus + ", showFrames=" + this.showFrames + ", framesDuration=" + this.framesDuration + ", isShow=" + this.isShow + ", programAdSourceType=" + this.programAdSourceType + DinamicTokenizer.TokenRPR;
        }

        public AdConfig(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11) {
            this.advertisingResourceCode = str;
            this.androidIsOpen = str2;
            this.hasOpenFatigue = str3;
            this.dayFatigueNum = str4;
            this.programAdType = str5;
            this.androidAdId = str6;
            this.carouselStatus = str7;
            this.showFrames = str8;
            this.framesDuration = str9;
            this.isShow = str10;
            this.programAdSourceType = str11;
        }

        @Nullable
        public final String getAdvertisingResourceCode() {
            return this.advertisingResourceCode;
        }

        @Nullable
        public final String getAndroidIsOpen() {
            return this.androidIsOpen;
        }

        @Nullable
        public final String getHasOpenFatigue() {
            return this.hasOpenFatigue;
        }

        @Nullable
        public final String getDayFatigueNum() {
            return this.dayFatigueNum;
        }

        @Nullable
        public final String getProgramAdType() {
            return this.programAdType;
        }

        @Nullable
        public final String getAndroidAdId() {
            return this.androidAdId;
        }

        @Nullable
        public final String getCarouselStatus() {
            return this.carouselStatus;
        }

        @Nullable
        public final String getShowFrames() {
            return this.showFrames;
        }

        @Nullable
        public final String getFramesDuration() {
            return this.framesDuration;
        }

        @Nullable
        public final String isShow() {
            return this.isShow;
        }

        @Nullable
        public final String getProgramAdSourceType() {
            return this.programAdSourceType;
        }

        public final boolean isCirculate() {
            String str = this.carouselStatus;
            if (str != null) {
                return Intrinsics.areEqual(str, "open");
            }
            return false;
        }

        @Nullable
        public final String getIsShow() {
            return this.isShow;
        }
    }
}
