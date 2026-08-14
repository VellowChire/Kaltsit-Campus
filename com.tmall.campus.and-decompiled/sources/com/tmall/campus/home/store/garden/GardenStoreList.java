package com.tmall.campus.home.store.garden;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.store.StoreOperateResourceCode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GardenStoreList.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001a\u001b\u001cB#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\fJ2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/home/store/garden/GardenStoreList;", "", "data", "Lcom/tmall/campus/home/store/garden/GardenStoreList$GardenStore;", "resName", "", "resIndex", "", "(Lcom/tmall/campus/home/store/garden/GardenStoreList$GardenStore;Ljava/lang/String;Ljava/lang/Integer;)V", "getData", "()Lcom/tmall/campus/home/store/garden/GardenStoreList$GardenStore;", "getResIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getResName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Lcom/tmall/campus/home/store/garden/GardenStoreList$GardenStore;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tmall/campus/home/store/garden/GardenStoreList;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "GardenStore", "GardenStoreInfo", "PromotionTag", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class GardenStoreList {

    @Nullable
    private final GardenStore data;

    @Nullable
    private final Integer resIndex;

    @Nullable
    private final String resName;

    public static /* synthetic */ GardenStoreList copy$default(GardenStoreList gardenStoreList, GardenStore gardenStore, String str, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            gardenStore = gardenStoreList.data;
        }
        if ((i & 2) != 0) {
            str = gardenStoreList.resName;
        }
        if ((i & 4) != 0) {
            num = gardenStoreList.resIndex;
        }
        return gardenStoreList.copy(gardenStore, str, num);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GardenStore getData() {
        return this.data;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResName() {
        return this.resName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getResIndex() {
        return this.resIndex;
    }

    @NotNull
    public final GardenStoreList copy(@Nullable GardenStore data, @Nullable String resName, @Nullable Integer resIndex) {
        return new GardenStoreList(data, resName, resIndex);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GardenStoreList)) {
            return false;
        }
        GardenStoreList gardenStoreList = (GardenStoreList) other;
        return Intrinsics.areEqual(this.data, gardenStoreList.data) && Intrinsics.areEqual(this.resName, gardenStoreList.resName) && Intrinsics.areEqual(this.resIndex, gardenStoreList.resIndex);
    }

    public int hashCode() {
        GardenStore gardenStore = this.data;
        int iHashCode = (gardenStore == null ? 0 : gardenStore.hashCode()) * 31;
        String str = this.resName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.resIndex;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GardenStoreList(data=" + this.data + ", resName=" + this.resName + ", resIndex=" + this.resIndex + DinamicTokenizer.TokenRPR;
    }

    public GardenStoreList(@Nullable GardenStore gardenStore, @Nullable String str, @Nullable Integer num) {
        this.data = gardenStore;
        this.resName = str;
        this.resIndex = num;
    }

    @Nullable
    public final GardenStore getData() {
        return this.data;
    }

    @Nullable
    public final String getResName() {
        return this.resName;
    }

    @Nullable
    public final Integer getResIndex() {
        return this.resIndex;
    }

    /* JADX INFO: compiled from: GardenStoreList.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006¢\u0006\u0002\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0003J\u0013\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006HÆ\u0003JI\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0012\b\u0002\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u001b\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001b\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/home/store/garden/GardenStoreList$GardenStore;", "", "promotionPicUrl", "", "jumpUrl", "storeList", "", "Lcom/tmall/campus/home/store/garden/GardenStoreList$GardenStoreInfo;", "couponList", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponCenterInfo;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getCouponList", "()Ljava/util/List;", "getJumpUrl", "()Ljava/lang/String;", "getPromotionPicUrl", "getStoreList", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class GardenStore {

        @Nullable
        private final List<StoreOperateResourceCode.CouponCenterInfo> couponList;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String promotionPicUrl;

        @Nullable
        private final List<GardenStoreInfo> storeList;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GardenStore copy$default(GardenStore gardenStore, String str, String str2, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = gardenStore.promotionPicUrl;
            }
            if ((i & 2) != 0) {
                str2 = gardenStore.jumpUrl;
            }
            if ((i & 4) != 0) {
                list = gardenStore.storeList;
            }
            if ((i & 8) != 0) {
                list2 = gardenStore.couponList;
            }
            return gardenStore.copy(str, str2, list, list2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPromotionPicUrl() {
            return this.promotionPicUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final List<GardenStoreInfo> component3() {
            return this.storeList;
        }

        @Nullable
        public final List<StoreOperateResourceCode.CouponCenterInfo> component4() {
            return this.couponList;
        }

        @NotNull
        public final GardenStore copy(@Nullable String promotionPicUrl, @Nullable String jumpUrl, @Nullable List<GardenStoreInfo> storeList, @Nullable List<StoreOperateResourceCode.CouponCenterInfo> couponList) {
            return new GardenStore(promotionPicUrl, jumpUrl, storeList, couponList);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GardenStore)) {
                return false;
            }
            GardenStore gardenStore = (GardenStore) other;
            return Intrinsics.areEqual(this.promotionPicUrl, gardenStore.promotionPicUrl) && Intrinsics.areEqual(this.jumpUrl, gardenStore.jumpUrl) && Intrinsics.areEqual(this.storeList, gardenStore.storeList) && Intrinsics.areEqual(this.couponList, gardenStore.couponList);
        }

        public int hashCode() {
            String str = this.promotionPicUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.jumpUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<GardenStoreInfo> list = this.storeList;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            List<StoreOperateResourceCode.CouponCenterInfo> list2 = this.couponList;
            return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GardenStore(promotionPicUrl=" + this.promotionPicUrl + ", jumpUrl=" + this.jumpUrl + ", storeList=" + this.storeList + ", couponList=" + this.couponList + DinamicTokenizer.TokenRPR;
        }

        public GardenStore(@Nullable String str, @Nullable String str2, @Nullable List<GardenStoreInfo> list, @Nullable List<StoreOperateResourceCode.CouponCenterInfo> list2) {
            this.promotionPicUrl = str;
            this.jumpUrl = str2;
            this.storeList = list;
            this.couponList = list2;
        }

        @Nullable
        public final String getPromotionPicUrl() {
            return this.promotionPicUrl;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final List<GardenStoreInfo> getStoreList() {
            return this.storeList;
        }

        @Nullable
        public final List<StoreOperateResourceCode.CouponCenterInfo> getCouponList() {
            return this.couponList;
        }
    }

    /* JADX INFO: compiled from: GardenStoreList.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/home/store/garden/GardenStoreList$GardenStoreInfo;", "", "storeName", "", "storePicUrl", "storeJumpUrl", "promotionTag", "Lcom/tmall/campus/home/store/garden/GardenStoreList$PromotionTag;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/home/store/garden/GardenStoreList$PromotionTag;)V", "getPromotionTag", "()Lcom/tmall/campus/home/store/garden/GardenStoreList$PromotionTag;", "getStoreJumpUrl", "()Ljava/lang/String;", "getStoreName", "getStorePicUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class GardenStoreInfo {

        @Nullable
        private final PromotionTag promotionTag;

        @Nullable
        private final String storeJumpUrl;

        @Nullable
        private final String storeName;

        @Nullable
        private final String storePicUrl;

        public static /* synthetic */ GardenStoreInfo copy$default(GardenStoreInfo gardenStoreInfo, String str, String str2, String str3, PromotionTag promotionTag, int i, Object obj) {
            if ((i & 1) != 0) {
                str = gardenStoreInfo.storeName;
            }
            if ((i & 2) != 0) {
                str2 = gardenStoreInfo.storePicUrl;
            }
            if ((i & 4) != 0) {
                str3 = gardenStoreInfo.storeJumpUrl;
            }
            if ((i & 8) != 0) {
                promotionTag = gardenStoreInfo.promotionTag;
            }
            return gardenStoreInfo.copy(str, str2, str3, promotionTag);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStoreName() {
            return this.storeName;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStorePicUrl() {
            return this.storePicUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStoreJumpUrl() {
            return this.storeJumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final PromotionTag getPromotionTag() {
            return this.promotionTag;
        }

        @NotNull
        public final GardenStoreInfo copy(@Nullable String storeName, @Nullable String storePicUrl, @Nullable String storeJumpUrl, @Nullable PromotionTag promotionTag) {
            return new GardenStoreInfo(storeName, storePicUrl, storeJumpUrl, promotionTag);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GardenStoreInfo)) {
                return false;
            }
            GardenStoreInfo gardenStoreInfo = (GardenStoreInfo) other;
            return Intrinsics.areEqual(this.storeName, gardenStoreInfo.storeName) && Intrinsics.areEqual(this.storePicUrl, gardenStoreInfo.storePicUrl) && Intrinsics.areEqual(this.storeJumpUrl, gardenStoreInfo.storeJumpUrl) && Intrinsics.areEqual(this.promotionTag, gardenStoreInfo.promotionTag);
        }

        public int hashCode() {
            String str = this.storeName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.storePicUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.storeJumpUrl;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            PromotionTag promotionTag = this.promotionTag;
            return iHashCode3 + (promotionTag != null ? promotionTag.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GardenStoreInfo(storeName=" + this.storeName + ", storePicUrl=" + this.storePicUrl + ", storeJumpUrl=" + this.storeJumpUrl + ", promotionTag=" + this.promotionTag + DinamicTokenizer.TokenRPR;
        }

        public GardenStoreInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable PromotionTag promotionTag) {
            this.storeName = str;
            this.storePicUrl = str2;
            this.storeJumpUrl = str3;
            this.promotionTag = promotionTag;
        }

        @Nullable
        public final String getStoreName() {
            return this.storeName;
        }

        @Nullable
        public final String getStorePicUrl() {
            return this.storePicUrl;
        }

        @Nullable
        public final String getStoreJumpUrl() {
            return this.storeJumpUrl;
        }

        @Nullable
        public final PromotionTag getPromotionTag() {
            return this.promotionTag;
        }
    }

    /* JADX INFO: compiled from: GardenStoreList.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/home/store/garden/GardenStoreList$PromotionTag;", "", "desc", "", "type", "(Ljava/lang/String;Ljava/lang/String;)V", "getDesc", "()Ljava/lang/String;", "getType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class PromotionTag {

        @Nullable
        private final String desc;

        @Nullable
        private final String type;

        public static /* synthetic */ PromotionTag copy$default(PromotionTag promotionTag, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = promotionTag.desc;
            }
            if ((i & 2) != 0) {
                str2 = promotionTag.type;
            }
            return promotionTag.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        public final PromotionTag copy(@Nullable String desc, @Nullable String type) {
            return new PromotionTag(desc, type);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PromotionTag)) {
                return false;
            }
            PromotionTag promotionTag = (PromotionTag) other;
            return Intrinsics.areEqual(this.desc, promotionTag.desc) && Intrinsics.areEqual(this.type, promotionTag.type);
        }

        public int hashCode() {
            String str = this.desc;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.type;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PromotionTag(desc=" + this.desc + ", type=" + this.type + DinamicTokenizer.TokenRPR;
        }

        public PromotionTag(@Nullable String str, @Nullable String str2) {
            this.desc = str;
            this.type = str2;
        }

        @Nullable
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }
    }
}
