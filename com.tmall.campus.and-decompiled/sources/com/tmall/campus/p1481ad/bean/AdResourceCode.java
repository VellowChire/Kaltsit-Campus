package com.tmall.campus.p1481ad.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.anythink.nativead.api.NativeAd;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubixnow.adtype.nativead.api.UMNNativeAdBean;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdResourceCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0011\u0012\u0013B\u0017\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\t\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/ad/bean/AdResourceCode;", "", "resourceFrameList", "", "Lcom/tmall/campus/ad/bean/AdResourceCode$AdData;", "(Ljava/util/List;)V", "getResourceFrameList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "AdData", "AdResource", "ResourceData", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AdResourceCode {

    @Nullable
    private final List<AdData> resourceFrameList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdResourceCode copy$default(AdResourceCode adResourceCode, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = adResourceCode.resourceFrameList;
        }
        return adResourceCode.copy(list);
    }

    @Nullable
    public final List<AdData> component1() {
        return this.resourceFrameList;
    }

    @NotNull
    public final AdResourceCode copy(@Nullable List<AdData> resourceFrameList) {
        return new AdResourceCode(resourceFrameList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AdResourceCode) && Intrinsics.areEqual(this.resourceFrameList, ((AdResourceCode) other).resourceFrameList);
    }

    public int hashCode() {
        List<AdData> list = this.resourceFrameList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdResourceCode(resourceFrameList=" + this.resourceFrameList + DinamicTokenizer.TokenRPR;
    }

    public AdResourceCode(@Nullable List<AdData> list) {
        this.resourceFrameList = list;
    }

    @Nullable
    public final List<AdData> getResourceFrameList() {
        return this.resourceFrameList;
    }

    /* JADX INFO: compiled from: AdResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/ad/bean/AdResourceCode$AdData;", "", "planData", "Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;", "resourceFrameId", "", "(Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;Ljava/lang/String;)V", "getPlanData", "()Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;", "getResourceFrameId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AdData {

        @Nullable
        private final AdResource planData;

        @Nullable
        private final String resourceFrameId;

        public static /* synthetic */ AdData copy$default(AdData adData, AdResource adResource, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                adResource = adData.planData;
            }
            if ((i & 2) != 0) {
                str = adData.resourceFrameId;
            }
            return adData.copy(adResource, str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AdResource getPlanData() {
            return this.planData;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getResourceFrameId() {
            return this.resourceFrameId;
        }

        @NotNull
        public final AdData copy(@Nullable AdResource planData, @Nullable String resourceFrameId) {
            return new AdData(planData, resourceFrameId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdData)) {
                return false;
            }
            AdData adData = (AdData) other;
            return Intrinsics.areEqual(this.planData, adData.planData) && Intrinsics.areEqual(this.resourceFrameId, adData.resourceFrameId);
        }

        public int hashCode() {
            AdResource adResource = this.planData;
            int iHashCode = (adResource == null ? 0 : adResource.hashCode()) * 31;
            String str = this.resourceFrameId;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AdData(planData=" + this.planData + ", resourceFrameId=" + this.resourceFrameId + DinamicTokenizer.TokenRPR;
        }

        public AdData(@Nullable AdResource adResource, @Nullable String str) {
            this.planData = adResource;
            this.resourceFrameId = str;
        }

        @Nullable
        public final AdResource getPlanData() {
            return this.planData;
        }

        @Nullable
        public final String getResourceFrameId() {
            return this.resourceFrameId;
        }
    }

    /* JADX INFO: compiled from: AdResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0012\b\u0001\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010#\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nHÂ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0089\u0001\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0012\b\u0003\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\b\u0010+\u001a\u0004\u0018\u00010\u0003J\b\u0010,\u001a\u0004\u0018\u00010\u0003J\b\u0010-\u001a\u0004\u0018\u00010\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u001b\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012¨\u00061"}, m86443d2 = {"Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;", "Ljava/io/Serializable;", "node", "", "type", "isCarousel", "isPreload", "duration", "isShowAdTag", "_resources", "", "Lcom/tmall/campus/ad/bean/AdResourceCode$ResourceData;", "width", "height", "ext", "Lcom/alibaba/fastjson/JSONObject;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;)V", "getDuration", "()Ljava/lang/String;", "getExt", "()Lcom/alibaba/fastjson/JSONObject;", "getHeight", "getNode", "resources", "getResources", "()Ljava/util/List;", "getType", "getWidth", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "getIsCarousel", "getIsPreload", "getIsShowAdTag", "hashCode", "", AtomString.ATOM_toString, "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AdResource implements Serializable {

        @Nullable
        private final List<ResourceData> _resources;

        @Nullable
        private final String duration;

        @Nullable
        private final JSONObject ext;

        @Nullable
        private final String height;

        @Nullable
        private final String isCarousel;

        @Nullable
        private final String isPreload;

        @Nullable
        private final String isShowAdTag;

        @Nullable
        private final String node;

        @Nullable
        private final String type;

        @Nullable
        private final String width;

        private final List<ResourceData> component7() {
            return this._resources;
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNode() {
            return this.node;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final JSONObject getExt() {
            return this.ext;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getIsCarousel() {
            return this.isCarousel;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getIsPreload() {
            return this.isPreload;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDuration() {
            return this.duration;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getIsShowAdTag() {
            return this.isShowAdTag;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getWidth() {
            return this.width;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getHeight() {
            return this.height;
        }

        @NotNull
        public final AdResource copy(@Nullable String node, @Nullable String type, @Nullable String isCarousel, @Nullable String isPreload, @Nullable String duration, @Nullable String isShowAdTag, @JSONField(name = "resources") @Nullable List<ResourceData> _resources, @Nullable String width, @Nullable String height, @Nullable JSONObject ext) {
            return new AdResource(node, type, isCarousel, isPreload, duration, isShowAdTag, _resources, width, height, ext);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdResource)) {
                return false;
            }
            AdResource adResource = (AdResource) other;
            return Intrinsics.areEqual(this.node, adResource.node) && Intrinsics.areEqual(this.type, adResource.type) && Intrinsics.areEqual(this.isCarousel, adResource.isCarousel) && Intrinsics.areEqual(this.isPreload, adResource.isPreload) && Intrinsics.areEqual(this.duration, adResource.duration) && Intrinsics.areEqual(this.isShowAdTag, adResource.isShowAdTag) && Intrinsics.areEqual(this._resources, adResource._resources) && Intrinsics.areEqual(this.width, adResource.width) && Intrinsics.areEqual(this.height, adResource.height) && Intrinsics.areEqual(this.ext, adResource.ext);
        }

        public int hashCode() {
            String str = this.node;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.type;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.isCarousel;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.isPreload;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.duration;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.isShowAdTag;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            List<ResourceData> list = this._resources;
            int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
            String str7 = this.width;
            int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.height;
            int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
            JSONObject jSONObject = this.ext;
            return iHashCode9 + (jSONObject != null ? jSONObject.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AdResource(node=" + this.node + ", type=" + this.type + ", isCarousel=" + this.isCarousel + ", isPreload=" + this.isPreload + ", duration=" + this.duration + ", isShowAdTag=" + this.isShowAdTag + ", _resources=" + this._resources + ", width=" + this.width + ", height=" + this.height + ", ext=" + this.ext + DinamicTokenizer.TokenRPR;
        }

        public AdResource(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @JSONField(name = "resources") @Nullable List<ResourceData> list, @Nullable String str7, @Nullable String str8, @Nullable JSONObject jSONObject) {
            this.node = str;
            this.type = str2;
            this.isCarousel = str3;
            this.isPreload = str4;
            this.duration = str5;
            this.isShowAdTag = str6;
            this._resources = list;
            this.width = str7;
            this.height = str8;
            this.ext = jSONObject;
        }

        @Nullable
        public final String getNode() {
            return this.node;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final String isCarousel() {
            return this.isCarousel;
        }

        @Nullable
        public final String isPreload() {
            return this.isPreload;
        }

        @Nullable
        public final String getDuration() {
            return this.duration;
        }

        @Nullable
        public final String isShowAdTag() {
            return this.isShowAdTag;
        }

        @Nullable
        public final String getWidth() {
            return this.width;
        }

        @Nullable
        public final String getHeight() {
            return this.height;
        }

        @Nullable
        public final JSONObject getExt() {
            return this.ext;
        }

        @Nullable
        public final List<ResourceData> getResources() {
            List<ResourceData> list = this._resources;
            if (list != null) {
                return CollectionsKt___CollectionsKt.take(list, 10);
            }
            return null;
        }

        @Nullable
        public final String getIsCarousel() {
            return this.isCarousel;
        }

        @Nullable
        public final String getIsPreload() {
            return this.isPreload;
        }

        @Nullable
        public final String getIsShowAdTag() {
            return this.isShowAdTag;
        }
    }

    /* JADX INFO: compiled from: AdResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0086\u0001\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020\bHÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0012¨\u00062"}, m86443d2 = {"Lcom/tmall/campus/ad/bean/AdResourceCode$ResourceData;", "Ljava/io/Serializable;", "url", "", "type", "route", "adIdentifier", "location", "", "miaozhenStatistics", "miaozhenActivityId", "miaozhenSpid", "ubixData", "Lcom/ubixnow/adtype/nativead/api/UMNNativeAdBean;", "takuAdData", "Lcom/anythink/nativead/api/NativeAd;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ubixnow/adtype/nativead/api/UMNNativeAdBean;Lcom/anythink/nativead/api/NativeAd;)V", "getAdIdentifier", "()Ljava/lang/String;", "getLocation", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMiaozhenActivityId", "getMiaozhenSpid", "getMiaozhenStatistics", "getRoute", "getTakuAdData", "()Lcom/anythink/nativead/api/NativeAd;", "getType", "getUbixData", "()Lcom/ubixnow/adtype/nativead/api/UMNNativeAdBean;", "getUrl", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ubixnow/adtype/nativead/api/UMNNativeAdBean;Lcom/anythink/nativead/api/NativeAd;)Lcom/tmall/campus/ad/bean/AdResourceCode$ResourceData;", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ResourceData implements Serializable {

        @Nullable
        private final String adIdentifier;

        @Nullable
        private final Integer location;

        @Nullable
        private final String miaozhenActivityId;

        @Nullable
        private final String miaozhenSpid;

        @Nullable
        private final String miaozhenStatistics;

        @Nullable
        private final String route;

        @Nullable
        private final NativeAd takuAdData;

        @Nullable
        private final String type;

        @Nullable
        private final UMNNativeAdBean ubixData;

        @Nullable
        private final String url;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final NativeAd getTakuAdData() {
            return this.takuAdData;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRoute() {
            return this.route;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getAdIdentifier() {
            return this.adIdentifier;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getLocation() {
            return this.location;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getMiaozhenStatistics() {
            return this.miaozhenStatistics;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getMiaozhenActivityId() {
            return this.miaozhenActivityId;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getMiaozhenSpid() {
            return this.miaozhenSpid;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final UMNNativeAdBean getUbixData() {
            return this.ubixData;
        }

        @NotNull
        public final ResourceData copy(@Nullable String url, @Nullable String type, @Nullable String route, @Nullable String adIdentifier, @Nullable Integer location, @Nullable String miaozhenStatistics, @Nullable String miaozhenActivityId, @Nullable String miaozhenSpid, @JSONField(serialize = false) @Nullable UMNNativeAdBean ubixData, @JSONField(serialize = false) @Nullable NativeAd takuAdData) {
            return new ResourceData(url, type, route, adIdentifier, location, miaozhenStatistics, miaozhenActivityId, miaozhenSpid, ubixData, takuAdData);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResourceData)) {
                return false;
            }
            ResourceData resourceData = (ResourceData) other;
            return Intrinsics.areEqual(this.url, resourceData.url) && Intrinsics.areEqual(this.type, resourceData.type) && Intrinsics.areEqual(this.route, resourceData.route) && Intrinsics.areEqual(this.adIdentifier, resourceData.adIdentifier) && Intrinsics.areEqual(this.location, resourceData.location) && Intrinsics.areEqual(this.miaozhenStatistics, resourceData.miaozhenStatistics) && Intrinsics.areEqual(this.miaozhenActivityId, resourceData.miaozhenActivityId) && Intrinsics.areEqual(this.miaozhenSpid, resourceData.miaozhenSpid) && Intrinsics.areEqual(this.ubixData, resourceData.ubixData) && Intrinsics.areEqual(this.takuAdData, resourceData.takuAdData);
        }

        public int hashCode() {
            String str = this.url;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.type;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.route;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.adIdentifier;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Integer num = this.location;
            int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
            String str5 = this.miaozhenStatistics;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.miaozhenActivityId;
            int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.miaozhenSpid;
            int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
            UMNNativeAdBean uMNNativeAdBean = this.ubixData;
            int iHashCode9 = (iHashCode8 + (uMNNativeAdBean == null ? 0 : uMNNativeAdBean.hashCode())) * 31;
            NativeAd nativeAd = this.takuAdData;
            return iHashCode9 + (nativeAd != null ? nativeAd.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ResourceData(url=" + this.url + ", type=" + this.type + ", route=" + this.route + ", adIdentifier=" + this.adIdentifier + ", location=" + this.location + ", miaozhenStatistics=" + this.miaozhenStatistics + ", miaozhenActivityId=" + this.miaozhenActivityId + ", miaozhenSpid=" + this.miaozhenSpid + ", ubixData=" + this.ubixData + ", takuAdData=" + this.takuAdData + DinamicTokenizer.TokenRPR;
        }

        public ResourceData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Integer num, @Nullable String str5, @Nullable String str6, @Nullable String str7, @JSONField(serialize = false) @Nullable UMNNativeAdBean uMNNativeAdBean, @JSONField(serialize = false) @Nullable NativeAd nativeAd) {
            this.url = str;
            this.type = str2;
            this.route = str3;
            this.adIdentifier = str4;
            this.location = num;
            this.miaozhenStatistics = str5;
            this.miaozhenActivityId = str6;
            this.miaozhenSpid = str7;
            this.ubixData = uMNNativeAdBean;
            this.takuAdData = nativeAd;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final String getRoute() {
            return this.route;
        }

        @Nullable
        public final String getAdIdentifier() {
            return this.adIdentifier;
        }

        @Nullable
        public final Integer getLocation() {
            return this.location;
        }

        @Nullable
        public final String getMiaozhenStatistics() {
            return this.miaozhenStatistics;
        }

        @Nullable
        public final String getMiaozhenActivityId() {
            return this.miaozhenActivityId;
        }

        @Nullable
        public final String getMiaozhenSpid() {
            return this.miaozhenSpid;
        }

        @Nullable
        public final UMNNativeAdBean getUbixData() {
            return this.ubixData;
        }

        @Nullable
        public final NativeAd getTakuAdData() {
            return this.takuAdData;
        }
    }
}
