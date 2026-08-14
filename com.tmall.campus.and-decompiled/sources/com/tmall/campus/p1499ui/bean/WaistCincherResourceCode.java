package com.tmall.campus.p1499ui.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WaistCincherResourceCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/WaistCincherResourceCode;", "", "moduleName", "", "waistCincherCode", "Lcom/tmall/campus/ui/bean/WaistCincherResourceCode$WaistCincherCode;", "(Ljava/lang/String;Lcom/tmall/campus/ui/bean/WaistCincherResourceCode$WaistCincherCode;)V", "getModuleName", "()Ljava/lang/String;", "getWaistCincherCode", "()Lcom/tmall/campus/ui/bean/WaistCincherResourceCode$WaistCincherCode;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "WaistCincherCode", "WaistCincherList", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class WaistCincherResourceCode {

    @Nullable
    private final String moduleName;

    @Nullable
    private final WaistCincherCode waistCincherCode;

    public static /* synthetic */ WaistCincherResourceCode copy$default(WaistCincherResourceCode waistCincherResourceCode, String str, WaistCincherCode waistCincherCode, int i, Object obj) {
        if ((i & 1) != 0) {
            str = waistCincherResourceCode.moduleName;
        }
        if ((i & 2) != 0) {
            waistCincherCode = waistCincherResourceCode.waistCincherCode;
        }
        return waistCincherResourceCode.copy(str, waistCincherCode);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WaistCincherCode getWaistCincherCode() {
        return this.waistCincherCode;
    }

    @NotNull
    public final WaistCincherResourceCode copy(@Nullable String moduleName, @JSONField(name = "waist-cincher-resource") @Nullable WaistCincherCode waistCincherCode) {
        return new WaistCincherResourceCode(moduleName, waistCincherCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WaistCincherResourceCode)) {
            return false;
        }
        WaistCincherResourceCode waistCincherResourceCode = (WaistCincherResourceCode) other;
        return Intrinsics.areEqual(this.moduleName, waistCincherResourceCode.moduleName) && Intrinsics.areEqual(this.waistCincherCode, waistCincherResourceCode.waistCincherCode);
    }

    public int hashCode() {
        String str = this.moduleName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        WaistCincherCode waistCincherCode = this.waistCincherCode;
        return iHashCode + (waistCincherCode != null ? waistCincherCode.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WaistCincherResourceCode(moduleName=" + this.moduleName + ", waistCincherCode=" + this.waistCincherCode + DinamicTokenizer.TokenRPR;
    }

    public WaistCincherResourceCode(@Nullable String str, @JSONField(name = "waist-cincher-resource") @Nullable WaistCincherCode waistCincherCode) {
        this.moduleName = str;
        this.waistCincherCode = waistCincherCode;
    }

    @Nullable
    public final String getModuleName() {
        return this.moduleName;
    }

    @Nullable
    public final WaistCincherCode getWaistCincherCode() {
        return this.waistCincherCode;
    }

    /* JADX INFO: compiled from: WaistCincherResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/WaistCincherResourceCode$WaistCincherCode;", "", "data", "", "Lcom/tmall/campus/ui/bean/WaistCincherResourceCode$WaistCincherList;", "(Ljava/util/List;)V", "getData", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class WaistCincherCode {

        @Nullable
        private final List<WaistCincherList> data;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ WaistCincherCode copy$default(WaistCincherCode waistCincherCode, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = waistCincherCode.data;
            }
            return waistCincherCode.copy(list);
        }

        @Nullable
        public final List<WaistCincherList> component1() {
            return this.data;
        }

        @NotNull
        public final WaistCincherCode copy(@Nullable List<WaistCincherList> data) {
            return new WaistCincherCode(data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WaistCincherCode) && Intrinsics.areEqual(this.data, ((WaistCincherCode) other).data);
        }

        public int hashCode() {
            List<WaistCincherList> list = this.data;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "WaistCincherCode(data=" + this.data + DinamicTokenizer.TokenRPR;
        }

        public WaistCincherCode(@Nullable List<WaistCincherList> list) {
            this.data = list;
        }

        @Nullable
        public final List<WaistCincherList> getData() {
            return this.data;
        }
    }

    /* JADX INFO: compiled from: WaistCincherResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J8\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/WaistCincherResourceCode$WaistCincherList;", "", "carousel", "", "carouselTime", "", "data", "", "Lcom/tmall/campus/ui/bean/ImageBannerInfo;", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;)V", "getCarousel", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCarouselTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getData", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;)Lcom/tmall/campus/ui/bean/WaistCincherResourceCode$WaistCincherList;", "equals", "other", "hashCode", AtomString.ATOM_toString, "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class WaistCincherList {

        @Nullable
        private final Boolean carousel;

        @Nullable
        private final Integer carouselTime;

        @Nullable
        private final List<ImageBannerInfo> data;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ WaistCincherList copy$default(WaistCincherList waistCincherList, Boolean bool, Integer num, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = waistCincherList.carousel;
            }
            if ((i & 2) != 0) {
                num = waistCincherList.carouselTime;
            }
            if ((i & 4) != 0) {
                list = waistCincherList.data;
            }
            return waistCincherList.copy(bool, num, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getCarousel() {
            return this.carousel;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getCarouselTime() {
            return this.carouselTime;
        }

        @Nullable
        public final List<ImageBannerInfo> component3() {
            return this.data;
        }

        @NotNull
        public final WaistCincherList copy(@Nullable Boolean carousel, @Nullable Integer carouselTime, @Nullable List<ImageBannerInfo> data) {
            return new WaistCincherList(carousel, carouselTime, data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WaistCincherList)) {
                return false;
            }
            WaistCincherList waistCincherList = (WaistCincherList) other;
            return Intrinsics.areEqual(this.carousel, waistCincherList.carousel) && Intrinsics.areEqual(this.carouselTime, waistCincherList.carouselTime) && Intrinsics.areEqual(this.data, waistCincherList.data);
        }

        public int hashCode() {
            Boolean bool = this.carousel;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Integer num = this.carouselTime;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            List<ImageBannerInfo> list = this.data;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "WaistCincherList(carousel=" + this.carousel + ", carouselTime=" + this.carouselTime + ", data=" + this.data + DinamicTokenizer.TokenRPR;
        }

        public WaistCincherList(@Nullable Boolean bool, @Nullable Integer num, @Nullable List<ImageBannerInfo> list) {
            this.carousel = bool;
            this.carouselTime = num;
            this.data = list;
        }

        @Nullable
        public final Boolean getCarousel() {
            return this.carousel;
        }

        @Nullable
        public final Integer getCarouselTime() {
            return this.carouselTime;
        }

        @Nullable
        public final List<ImageBannerInfo> getData() {
            return this.data;
        }
    }
}
