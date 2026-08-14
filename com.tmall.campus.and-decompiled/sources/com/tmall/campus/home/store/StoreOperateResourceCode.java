package com.tmall.campus.home.store;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.anythink.core.p212d.p214b.C5255e;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.store.associated.AssociatedStoreList;
import com.tmall.campus.home.store.garden.GardenStoreList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StoreOperateResourceCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001:\u0017\u001e\u001f !\"#$%&'()*+,-./01234B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u00065"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode;", "", "moduleName", "", "storeOperateList", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$StoreOperateList;", "gardenStoreList", "Lcom/tmall/campus/home/store/garden/GardenStoreList;", "associatedStoreList", "Lcom/tmall/campus/home/store/associated/AssociatedStoreList;", "(Ljava/lang/String;Lcom/tmall/campus/home/store/StoreOperateResourceCode$StoreOperateList;Lcom/tmall/campus/home/store/garden/GardenStoreList;Lcom/tmall/campus/home/store/associated/AssociatedStoreList;)V", "getAssociatedStoreList", "()Lcom/tmall/campus/home/store/associated/AssociatedStoreList;", "getGardenStoreList", "()Lcom/tmall/campus/home/store/garden/GardenStoreList;", "getModuleName", "()Ljava/lang/String;", "getStoreOperateList", "()Lcom/tmall/campus/home/store/StoreOperateResourceCode$StoreOperateList;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "CommonCouponInfo", "ConfigInfo", "CouponBagPromotionInfo", "CouponCenterInfo", "CouponListPromotion", "CouponPack", "GroupBuyingInfo", "GroupBuyingItem", "LimitedTimeActivityInfo", "LimitedTimeActivityItem", "MembershipActivity", "MembershipPriceItem", "MembershipPromotion", "PaidMemberInfo", "PromotionDesc", "StoreInfo", "StoreOperateInfo", "StoreOperateList", "StorePromotion", "StorePromotionImg", "TakeawayCategory", "TakeawayInfo", "TakeawayItem", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class StoreOperateResourceCode {

    @Nullable
    private final AssociatedStoreList associatedStoreList;

    @Nullable
    private final GardenStoreList gardenStoreList;

    @Nullable
    private final String moduleName;

    @Nullable
    private final StoreOperateList storeOperateList;

    public static /* synthetic */ StoreOperateResourceCode copy$default(StoreOperateResourceCode storeOperateResourceCode, String str, StoreOperateList storeOperateList, GardenStoreList gardenStoreList, AssociatedStoreList associatedStoreList, int i, Object obj) {
        if ((i & 1) != 0) {
            str = storeOperateResourceCode.moduleName;
        }
        if ((i & 2) != 0) {
            storeOperateList = storeOperateResourceCode.storeOperateList;
        }
        if ((i & 4) != 0) {
            gardenStoreList = storeOperateResourceCode.gardenStoreList;
        }
        if ((i & 8) != 0) {
            associatedStoreList = storeOperateResourceCode.associatedStoreList;
        }
        return storeOperateResourceCode.copy(str, storeOperateList, gardenStoreList, associatedStoreList);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StoreOperateList getStoreOperateList() {
        return this.storeOperateList;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GardenStoreList getGardenStoreList() {
        return this.gardenStoreList;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AssociatedStoreList getAssociatedStoreList() {
        return this.associatedStoreList;
    }

    @NotNull
    public final StoreOperateResourceCode copy(@Nullable String moduleName, @JSONField(name = "store-benefit-list") @Nullable StoreOperateList storeOperateList, @JSONField(name = "garden-store-list") @Nullable GardenStoreList gardenStoreList, @JSONField(name = "associated-store-list") @Nullable AssociatedStoreList associatedStoreList) {
        return new StoreOperateResourceCode(moduleName, storeOperateList, gardenStoreList, associatedStoreList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreOperateResourceCode)) {
            return false;
        }
        StoreOperateResourceCode storeOperateResourceCode = (StoreOperateResourceCode) other;
        return Intrinsics.areEqual(this.moduleName, storeOperateResourceCode.moduleName) && Intrinsics.areEqual(this.storeOperateList, storeOperateResourceCode.storeOperateList) && Intrinsics.areEqual(this.gardenStoreList, storeOperateResourceCode.gardenStoreList) && Intrinsics.areEqual(this.associatedStoreList, storeOperateResourceCode.associatedStoreList);
    }

    public int hashCode() {
        String str = this.moduleName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        StoreOperateList storeOperateList = this.storeOperateList;
        int iHashCode2 = (iHashCode + (storeOperateList == null ? 0 : storeOperateList.hashCode())) * 31;
        GardenStoreList gardenStoreList = this.gardenStoreList;
        int iHashCode3 = (iHashCode2 + (gardenStoreList == null ? 0 : gardenStoreList.hashCode())) * 31;
        AssociatedStoreList associatedStoreList = this.associatedStoreList;
        return iHashCode3 + (associatedStoreList != null ? associatedStoreList.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StoreOperateResourceCode(moduleName=" + this.moduleName + ", storeOperateList=" + this.storeOperateList + ", gardenStoreList=" + this.gardenStoreList + ", associatedStoreList=" + this.associatedStoreList + DinamicTokenizer.TokenRPR;
    }

    public StoreOperateResourceCode(@Nullable String str, @JSONField(name = "store-benefit-list") @Nullable StoreOperateList storeOperateList, @JSONField(name = "garden-store-list") @Nullable GardenStoreList gardenStoreList, @JSONField(name = "associated-store-list") @Nullable AssociatedStoreList associatedStoreList) {
        this.moduleName = str;
        this.storeOperateList = storeOperateList;
        this.gardenStoreList = gardenStoreList;
        this.associatedStoreList = associatedStoreList;
    }

    @Nullable
    public final String getModuleName() {
        return this.moduleName;
    }

    @Nullable
    public final StoreOperateList getStoreOperateList() {
        return this.storeOperateList;
    }

    @Nullable
    public final GardenStoreList getGardenStoreList() {
        return this.gardenStoreList;
    }

    @Nullable
    public final AssociatedStoreList getAssociatedStoreList() {
        return this.associatedStoreList;
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0013\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\rJ:\u0010\u0014\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\bHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$StoreOperateList;", "", "data", "", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$StorePromotion;", "resName", "", "resIndex", "", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)V", "getData", "()Ljava/util/List;", "getResIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getResName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tmall/campus/home/store/StoreOperateResourceCode$StoreOperateList;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class StoreOperateList {

        @Nullable
        private final List<StorePromotion> data;

        @Nullable
        private final Integer resIndex;

        @Nullable
        private final String resName;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ StoreOperateList copy$default(StoreOperateList storeOperateList, List list, String str, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                list = storeOperateList.data;
            }
            if ((i & 2) != 0) {
                str = storeOperateList.resName;
            }
            if ((i & 4) != 0) {
                num = storeOperateList.resIndex;
            }
            return storeOperateList.copy(list, str, num);
        }

        @Nullable
        public final List<StorePromotion> component1() {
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
        public final StoreOperateList copy(@Nullable List<StorePromotion> data, @Nullable String resName, @Nullable Integer resIndex) {
            return new StoreOperateList(data, resName, resIndex);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StoreOperateList)) {
                return false;
            }
            StoreOperateList storeOperateList = (StoreOperateList) other;
            return Intrinsics.areEqual(this.data, storeOperateList.data) && Intrinsics.areEqual(this.resName, storeOperateList.resName) && Intrinsics.areEqual(this.resIndex, storeOperateList.resIndex);
        }

        public int hashCode() {
            List<StorePromotion> list = this.data;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.resName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.resIndex;
            return iHashCode2 + (num != null ? num.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "StoreOperateList(data=" + this.data + ", resName=" + this.resName + ", resIndex=" + this.resIndex + DinamicTokenizer.TokenRPR;
        }

        public StoreOperateList(@Nullable List<StorePromotion> list, @Nullable String str, @Nullable Integer num) {
            this.data = list;
            this.resName = str;
            this.resIndex = num;
        }

        @Nullable
        public final List<StorePromotion> getData() {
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
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0002\u0010\u001cJ\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0013\u0010=\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u00ad\u0001\u0010C\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÆ\u0001J\u0013\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010G\u001a\u00020HHÖ\u0001J\t\u0010I\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001b\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\"R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b4\u00105¨\u0006J"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$StorePromotion;", "", "storeName", "", "defaultUrl", "storePromotion", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$StorePromotionImg;", "list", "", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$StoreOperateInfo;", "membershipPromotion", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$MembershipPromotion;", "limitedTimeActivity", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$LimitedTimeActivityInfo;", "couponPackPromotion", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponBagPromotionInfo;", "offlineCouponListPromotion", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponListPromotion;", "paidMemberInfo", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$PaidMemberInfo;", "storeInfo", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$StoreInfo;", "takeawayInfo", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$TakeawayInfo;", "configInfo", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$ConfigInfo;", "groupBuyingInfo", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$GroupBuyingInfo;", "(Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/home/store/StoreOperateResourceCode$StorePromotionImg;Ljava/util/List;Lcom/tmall/campus/home/store/StoreOperateResourceCode$MembershipPromotion;Lcom/tmall/campus/home/store/StoreOperateResourceCode$LimitedTimeActivityInfo;Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponBagPromotionInfo;Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponListPromotion;Lcom/tmall/campus/home/store/StoreOperateResourceCode$PaidMemberInfo;Lcom/tmall/campus/home/store/StoreOperateResourceCode$StoreInfo;Lcom/tmall/campus/home/store/StoreOperateResourceCode$TakeawayInfo;Lcom/tmall/campus/home/store/StoreOperateResourceCode$ConfigInfo;Lcom/tmall/campus/home/store/StoreOperateResourceCode$GroupBuyingInfo;)V", "getConfigInfo", "()Lcom/tmall/campus/home/store/StoreOperateResourceCode$ConfigInfo;", "getCouponPackPromotion", "()Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponBagPromotionInfo;", "getDefaultUrl", "()Ljava/lang/String;", "getGroupBuyingInfo", "()Lcom/tmall/campus/home/store/StoreOperateResourceCode$GroupBuyingInfo;", "getLimitedTimeActivity", "()Lcom/tmall/campus/home/store/StoreOperateResourceCode$LimitedTimeActivityInfo;", "getList", "()Ljava/util/List;", "getMembershipPromotion", "()Lcom/tmall/campus/home/store/StoreOperateResourceCode$MembershipPromotion;", "getOfflineCouponListPromotion", "()Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponListPromotion;", "getPaidMemberInfo", "()Lcom/tmall/campus/home/store/StoreOperateResourceCode$PaidMemberInfo;", "getStoreInfo", "()Lcom/tmall/campus/home/store/StoreOperateResourceCode$StoreInfo;", "getStoreName", "getStorePromotion", "()Lcom/tmall/campus/home/store/StoreOperateResourceCode$StorePromotionImg;", "getTakeawayInfo", "()Lcom/tmall/campus/home/store/StoreOperateResourceCode$TakeawayInfo;", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class StorePromotion {

        @Nullable
        private final ConfigInfo configInfo;

        @Nullable
        private final CouponBagPromotionInfo couponPackPromotion;

        @Nullable
        private final String defaultUrl;

        @Nullable
        private final GroupBuyingInfo groupBuyingInfo;

        @Nullable
        private final LimitedTimeActivityInfo limitedTimeActivity;

        @Nullable
        private final List<StoreOperateInfo> list;

        @Nullable
        private final MembershipPromotion membershipPromotion;

        @Nullable
        private final CouponListPromotion offlineCouponListPromotion;

        @Nullable
        private final PaidMemberInfo paidMemberInfo;

        @Nullable
        private final StoreInfo storeInfo;

        @Nullable
        private final String storeName;

        @Nullable
        private final StorePromotionImg storePromotion;

        @Nullable
        private final TakeawayInfo takeawayInfo;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStoreName() {
            return this.storeName;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final StoreInfo getStoreInfo() {
            return this.storeInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final TakeawayInfo getTakeawayInfo() {
            return this.takeawayInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final ConfigInfo getConfigInfo() {
            return this.configInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final GroupBuyingInfo getGroupBuyingInfo() {
            return this.groupBuyingInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDefaultUrl() {
            return this.defaultUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final StorePromotionImg getStorePromotion() {
            return this.storePromotion;
        }

        @Nullable
        public final List<StoreOperateInfo> component4() {
            return this.list;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final MembershipPromotion getMembershipPromotion() {
            return this.membershipPromotion;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final LimitedTimeActivityInfo getLimitedTimeActivity() {
            return this.limitedTimeActivity;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final CouponBagPromotionInfo getCouponPackPromotion() {
            return this.couponPackPromotion;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final CouponListPromotion getOfflineCouponListPromotion() {
            return this.offlineCouponListPromotion;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final PaidMemberInfo getPaidMemberInfo() {
            return this.paidMemberInfo;
        }

        @NotNull
        public final StorePromotion copy(@Nullable String storeName, @Nullable String defaultUrl, @Nullable StorePromotionImg storePromotion, @Nullable List<StoreOperateInfo> list, @Nullable MembershipPromotion membershipPromotion, @Nullable LimitedTimeActivityInfo limitedTimeActivity, @Nullable CouponBagPromotionInfo couponPackPromotion, @Nullable CouponListPromotion offlineCouponListPromotion, @Nullable PaidMemberInfo paidMemberInfo, @Nullable StoreInfo storeInfo, @Nullable TakeawayInfo takeawayInfo, @Nullable ConfigInfo configInfo, @Nullable GroupBuyingInfo groupBuyingInfo) {
            return new StorePromotion(storeName, defaultUrl, storePromotion, list, membershipPromotion, limitedTimeActivity, couponPackPromotion, offlineCouponListPromotion, paidMemberInfo, storeInfo, takeawayInfo, configInfo, groupBuyingInfo);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StorePromotion)) {
                return false;
            }
            StorePromotion storePromotion = (StorePromotion) other;
            return Intrinsics.areEqual(this.storeName, storePromotion.storeName) && Intrinsics.areEqual(this.defaultUrl, storePromotion.defaultUrl) && Intrinsics.areEqual(this.storePromotion, storePromotion.storePromotion) && Intrinsics.areEqual(this.list, storePromotion.list) && Intrinsics.areEqual(this.membershipPromotion, storePromotion.membershipPromotion) && Intrinsics.areEqual(this.limitedTimeActivity, storePromotion.limitedTimeActivity) && Intrinsics.areEqual(this.couponPackPromotion, storePromotion.couponPackPromotion) && Intrinsics.areEqual(this.offlineCouponListPromotion, storePromotion.offlineCouponListPromotion) && Intrinsics.areEqual(this.paidMemberInfo, storePromotion.paidMemberInfo) && Intrinsics.areEqual(this.storeInfo, storePromotion.storeInfo) && Intrinsics.areEqual(this.takeawayInfo, storePromotion.takeawayInfo) && Intrinsics.areEqual(this.configInfo, storePromotion.configInfo) && Intrinsics.areEqual(this.groupBuyingInfo, storePromotion.groupBuyingInfo);
        }

        public int hashCode() {
            String str = this.storeName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.defaultUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            StorePromotionImg storePromotionImg = this.storePromotion;
            int iHashCode3 = (iHashCode2 + (storePromotionImg == null ? 0 : storePromotionImg.hashCode())) * 31;
            List<StoreOperateInfo> list = this.list;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            MembershipPromotion membershipPromotion = this.membershipPromotion;
            int iHashCode5 = (iHashCode4 + (membershipPromotion == null ? 0 : membershipPromotion.hashCode())) * 31;
            LimitedTimeActivityInfo limitedTimeActivityInfo = this.limitedTimeActivity;
            int iHashCode6 = (iHashCode5 + (limitedTimeActivityInfo == null ? 0 : limitedTimeActivityInfo.hashCode())) * 31;
            CouponBagPromotionInfo couponBagPromotionInfo = this.couponPackPromotion;
            int iHashCode7 = (iHashCode6 + (couponBagPromotionInfo == null ? 0 : couponBagPromotionInfo.hashCode())) * 31;
            CouponListPromotion couponListPromotion = this.offlineCouponListPromotion;
            int iHashCode8 = (iHashCode7 + (couponListPromotion == null ? 0 : couponListPromotion.hashCode())) * 31;
            PaidMemberInfo paidMemberInfo = this.paidMemberInfo;
            int iHashCode9 = (iHashCode8 + (paidMemberInfo == null ? 0 : paidMemberInfo.hashCode())) * 31;
            StoreInfo storeInfo = this.storeInfo;
            int iHashCode10 = (iHashCode9 + (storeInfo == null ? 0 : storeInfo.hashCode())) * 31;
            TakeawayInfo takeawayInfo = this.takeawayInfo;
            int iHashCode11 = (iHashCode10 + (takeawayInfo == null ? 0 : takeawayInfo.hashCode())) * 31;
            ConfigInfo configInfo = this.configInfo;
            int iHashCode12 = (iHashCode11 + (configInfo == null ? 0 : configInfo.hashCode())) * 31;
            GroupBuyingInfo groupBuyingInfo = this.groupBuyingInfo;
            return iHashCode12 + (groupBuyingInfo != null ? groupBuyingInfo.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "StorePromotion(storeName=" + this.storeName + ", defaultUrl=" + this.defaultUrl + ", storePromotion=" + this.storePromotion + ", list=" + this.list + ", membershipPromotion=" + this.membershipPromotion + ", limitedTimeActivity=" + this.limitedTimeActivity + ", couponPackPromotion=" + this.couponPackPromotion + ", offlineCouponListPromotion=" + this.offlineCouponListPromotion + ", paidMemberInfo=" + this.paidMemberInfo + ", storeInfo=" + this.storeInfo + ", takeawayInfo=" + this.takeawayInfo + ", configInfo=" + this.configInfo + ", groupBuyingInfo=" + this.groupBuyingInfo + DinamicTokenizer.TokenRPR;
        }

        public StorePromotion(@Nullable String str, @Nullable String str2, @Nullable StorePromotionImg storePromotionImg, @Nullable List<StoreOperateInfo> list, @Nullable MembershipPromotion membershipPromotion, @Nullable LimitedTimeActivityInfo limitedTimeActivityInfo, @Nullable CouponBagPromotionInfo couponBagPromotionInfo, @Nullable CouponListPromotion couponListPromotion, @Nullable PaidMemberInfo paidMemberInfo, @Nullable StoreInfo storeInfo, @Nullable TakeawayInfo takeawayInfo, @Nullable ConfigInfo configInfo, @Nullable GroupBuyingInfo groupBuyingInfo) {
            this.storeName = str;
            this.defaultUrl = str2;
            this.storePromotion = storePromotionImg;
            this.list = list;
            this.membershipPromotion = membershipPromotion;
            this.limitedTimeActivity = limitedTimeActivityInfo;
            this.couponPackPromotion = couponBagPromotionInfo;
            this.offlineCouponListPromotion = couponListPromotion;
            this.paidMemberInfo = paidMemberInfo;
            this.storeInfo = storeInfo;
            this.takeawayInfo = takeawayInfo;
            this.configInfo = configInfo;
            this.groupBuyingInfo = groupBuyingInfo;
        }

        @Nullable
        public final String getStoreName() {
            return this.storeName;
        }

        @Nullable
        public final String getDefaultUrl() {
            return this.defaultUrl;
        }

        @Nullable
        public final StorePromotionImg getStorePromotion() {
            return this.storePromotion;
        }

        @Nullable
        public final List<StoreOperateInfo> getList() {
            return this.list;
        }

        @Nullable
        public final MembershipPromotion getMembershipPromotion() {
            return this.membershipPromotion;
        }

        @Nullable
        public final LimitedTimeActivityInfo getLimitedTimeActivity() {
            return this.limitedTimeActivity;
        }

        @Nullable
        public final CouponBagPromotionInfo getCouponPackPromotion() {
            return this.couponPackPromotion;
        }

        @Nullable
        public final CouponListPromotion getOfflineCouponListPromotion() {
            return this.offlineCouponListPromotion;
        }

        @Nullable
        public final PaidMemberInfo getPaidMemberInfo() {
            return this.paidMemberInfo;
        }

        @Nullable
        public final StoreInfo getStoreInfo() {
            return this.storeInfo;
        }

        @Nullable
        public final TakeawayInfo getTakeawayInfo() {
            return this.takeawayInfo;
        }

        @Nullable
        public final ConfigInfo getConfigInfo() {
            return this.configInfo;
        }

        @Nullable
        public final GroupBuyingInfo getGroupBuyingInfo() {
            return this.groupBuyingInfo;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$StorePromotionImg;", "", "descImg", "", "width", "height", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDescImg", "()Ljava/lang/String;", "getHeight", "getWidth", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class StorePromotionImg {

        @Nullable
        private final String descImg;

        @Nullable
        private final String height;

        @Nullable
        private final String width;

        public static /* synthetic */ StorePromotionImg copy$default(StorePromotionImg storePromotionImg, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = storePromotionImg.descImg;
            }
            if ((i & 2) != 0) {
                str2 = storePromotionImg.width;
            }
            if ((i & 4) != 0) {
                str3 = storePromotionImg.height;
            }
            return storePromotionImg.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDescImg() {
            return this.descImg;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getWidth() {
            return this.width;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHeight() {
            return this.height;
        }

        @NotNull
        public final StorePromotionImg copy(@Nullable String descImg, @Nullable String width, @Nullable String height) {
            return new StorePromotionImg(descImg, width, height);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StorePromotionImg)) {
                return false;
            }
            StorePromotionImg storePromotionImg = (StorePromotionImg) other;
            return Intrinsics.areEqual(this.descImg, storePromotionImg.descImg) && Intrinsics.areEqual(this.width, storePromotionImg.width) && Intrinsics.areEqual(this.height, storePromotionImg.height);
        }

        public int hashCode() {
            String str = this.descImg;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.width;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.height;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "StorePromotionImg(descImg=" + this.descImg + ", width=" + this.width + ", height=" + this.height + DinamicTokenizer.TokenRPR;
        }

        public StorePromotionImg(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.descImg = str;
            this.width = str2;
            this.height = str3;
        }

        @Nullable
        public final String getDescImg() {
            return this.descImg;
        }

        @Nullable
        public final String getWidth() {
            return this.width;
        }

        @Nullable
        public final String getHeight() {
            return this.height;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0013\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\nHÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\nHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$MembershipPromotion;", "", "activity", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$MembershipActivity;", "promotionDesc", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$PromotionDesc;", "memberShipPromotionItems", "", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$MembershipPriceItem;", "jumpUrl", "", "(Lcom/tmall/campus/home/store/StoreOperateResourceCode$MembershipActivity;Lcom/tmall/campus/home/store/StoreOperateResourceCode$PromotionDesc;Ljava/util/List;Ljava/lang/String;)V", "getActivity", "()Lcom/tmall/campus/home/store/StoreOperateResourceCode$MembershipActivity;", "getJumpUrl", "()Ljava/lang/String;", "getMemberShipPromotionItems", "()Ljava/util/List;", "getPromotionDesc", "()Lcom/tmall/campus/home/store/StoreOperateResourceCode$PromotionDesc;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MembershipPromotion {

        @Nullable
        private final MembershipActivity activity;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final List<MembershipPriceItem> memberShipPromotionItems;

        @Nullable
        private final PromotionDesc promotionDesc;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MembershipPromotion copy$default(MembershipPromotion membershipPromotion, MembershipActivity membershipActivity, PromotionDesc promotionDesc, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                membershipActivity = membershipPromotion.activity;
            }
            if ((i & 2) != 0) {
                promotionDesc = membershipPromotion.promotionDesc;
            }
            if ((i & 4) != 0) {
                list = membershipPromotion.memberShipPromotionItems;
            }
            if ((i & 8) != 0) {
                str = membershipPromotion.jumpUrl;
            }
            return membershipPromotion.copy(membershipActivity, promotionDesc, list, str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MembershipActivity getActivity() {
            return this.activity;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PromotionDesc getPromotionDesc() {
            return this.promotionDesc;
        }

        @Nullable
        public final List<MembershipPriceItem> component3() {
            return this.memberShipPromotionItems;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @NotNull
        public final MembershipPromotion copy(@Nullable MembershipActivity activity, @Nullable PromotionDesc promotionDesc, @Nullable List<MembershipPriceItem> memberShipPromotionItems, @Nullable String jumpUrl) {
            return new MembershipPromotion(activity, promotionDesc, memberShipPromotionItems, jumpUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MembershipPromotion)) {
                return false;
            }
            MembershipPromotion membershipPromotion = (MembershipPromotion) other;
            return Intrinsics.areEqual(this.activity, membershipPromotion.activity) && Intrinsics.areEqual(this.promotionDesc, membershipPromotion.promotionDesc) && Intrinsics.areEqual(this.memberShipPromotionItems, membershipPromotion.memberShipPromotionItems) && Intrinsics.areEqual(this.jumpUrl, membershipPromotion.jumpUrl);
        }

        public int hashCode() {
            MembershipActivity membershipActivity = this.activity;
            int iHashCode = (membershipActivity == null ? 0 : membershipActivity.hashCode()) * 31;
            PromotionDesc promotionDesc = this.promotionDesc;
            int iHashCode2 = (iHashCode + (promotionDesc == null ? 0 : promotionDesc.hashCode())) * 31;
            List<MembershipPriceItem> list = this.memberShipPromotionItems;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            String str = this.jumpUrl;
            return iHashCode3 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MembershipPromotion(activity=" + this.activity + ", promotionDesc=" + this.promotionDesc + ", memberShipPromotionItems=" + this.memberShipPromotionItems + ", jumpUrl=" + this.jumpUrl + DinamicTokenizer.TokenRPR;
        }

        public MembershipPromotion(@Nullable MembershipActivity membershipActivity, @Nullable PromotionDesc promotionDesc, @Nullable List<MembershipPriceItem> list, @Nullable String str) {
            this.activity = membershipActivity;
            this.promotionDesc = promotionDesc;
            this.memberShipPromotionItems = list;
            this.jumpUrl = str;
        }

        @Nullable
        public final MembershipActivity getActivity() {
            return this.activity;
        }

        @Nullable
        public final PromotionDesc getPromotionDesc() {
            return this.promotionDesc;
        }

        @Nullable
        public final List<MembershipPriceItem> getMemberShipPromotionItems() {
            return this.memberShipPromotionItems;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$MembershipActivity;", "", "descImg", "", "width", "height", "beginTime", "isPreheat", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBeginTime", "()Ljava/lang/String;", "getDescImg", "getHeight", "getWidth", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MembershipActivity {

        @Nullable
        private final String beginTime;

        @Nullable
        private final String descImg;

        @Nullable
        private final String height;

        @Nullable
        private final String isPreheat;

        @Nullable
        private final String width;

        public static /* synthetic */ MembershipActivity copy$default(MembershipActivity membershipActivity, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = membershipActivity.descImg;
            }
            if ((i & 2) != 0) {
                str2 = membershipActivity.width;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = membershipActivity.height;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = membershipActivity.beginTime;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = membershipActivity.isPreheat;
            }
            return membershipActivity.copy(str, str6, str7, str8, str5);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDescImg() {
            return this.descImg;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getWidth() {
            return this.width;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHeight() {
            return this.height;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getBeginTime() {
            return this.beginTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getIsPreheat() {
            return this.isPreheat;
        }

        @NotNull
        public final MembershipActivity copy(@Nullable String descImg, @Nullable String width, @Nullable String height, @Nullable String beginTime, @Nullable String isPreheat) {
            return new MembershipActivity(descImg, width, height, beginTime, isPreheat);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MembershipActivity)) {
                return false;
            }
            MembershipActivity membershipActivity = (MembershipActivity) other;
            return Intrinsics.areEqual(this.descImg, membershipActivity.descImg) && Intrinsics.areEqual(this.width, membershipActivity.width) && Intrinsics.areEqual(this.height, membershipActivity.height) && Intrinsics.areEqual(this.beginTime, membershipActivity.beginTime) && Intrinsics.areEqual(this.isPreheat, membershipActivity.isPreheat);
        }

        public int hashCode() {
            String str = this.descImg;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.width;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.height;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.beginTime;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.isPreheat;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MembershipActivity(descImg=" + this.descImg + ", width=" + this.width + ", height=" + this.height + ", beginTime=" + this.beginTime + ", isPreheat=" + this.isPreheat + DinamicTokenizer.TokenRPR;
        }

        public MembershipActivity(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.descImg = str;
            this.width = str2;
            this.height = str3;
            this.beginTime = str4;
            this.isPreheat = str5;
        }

        @Nullable
        public final String getDescImg() {
            return this.descImg;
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
        public final String getBeginTime() {
            return this.beginTime;
        }

        @Nullable
        public final String isPreheat() {
            return this.isPreheat;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$PromotionDesc;", "", "fontColorHex", "", "bgColorHex", "description", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBgColorHex", "()Ljava/lang/String;", "getDescription", "getFontColorHex", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class PromotionDesc {

        @Nullable
        private final String bgColorHex;

        @Nullable
        private final String description;

        @Nullable
        private final String fontColorHex;

        public static /* synthetic */ PromotionDesc copy$default(PromotionDesc promotionDesc, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = promotionDesc.fontColorHex;
            }
            if ((i & 2) != 0) {
                str2 = promotionDesc.bgColorHex;
            }
            if ((i & 4) != 0) {
                str3 = promotionDesc.description;
            }
            return promotionDesc.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFontColorHex() {
            return this.fontColorHex;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBgColorHex() {
            return this.bgColorHex;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final PromotionDesc copy(@Nullable String fontColorHex, @Nullable String bgColorHex, @Nullable String description) {
            return new PromotionDesc(fontColorHex, bgColorHex, description);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PromotionDesc)) {
                return false;
            }
            PromotionDesc promotionDesc = (PromotionDesc) other;
            return Intrinsics.areEqual(this.fontColorHex, promotionDesc.fontColorHex) && Intrinsics.areEqual(this.bgColorHex, promotionDesc.bgColorHex) && Intrinsics.areEqual(this.description, promotionDesc.description);
        }

        public int hashCode() {
            String str = this.fontColorHex;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.bgColorHex;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.description;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PromotionDesc(fontColorHex=" + this.fontColorHex + ", bgColorHex=" + this.bgColorHex + ", description=" + this.description + DinamicTokenizer.TokenRPR;
        }

        public PromotionDesc(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.fontColorHex = str;
            this.bgColorHex = str2;
            this.description = str3;
        }

        @Nullable
        public final String getFontColorHex() {
            return this.fontColorHex;
        }

        @Nullable
        public final String getBgColorHex() {
            return this.bgColorHex;
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$MembershipPriceItem;", "", "itemTitle", "", "ordinaryPrice", "promotionPrice", "discountDesc", "picUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDiscountDesc", "()Ljava/lang/String;", "getItemTitle", "getOrdinaryPrice", "getPicUrl", "getPromotionPrice", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MembershipPriceItem {

        @Nullable
        private final String discountDesc;

        @Nullable
        private final String itemTitle;

        @Nullable
        private final String ordinaryPrice;

        @Nullable
        private final String picUrl;

        @Nullable
        private final String promotionPrice;

        public static /* synthetic */ MembershipPriceItem copy$default(MembershipPriceItem membershipPriceItem, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = membershipPriceItem.itemTitle;
            }
            if ((i & 2) != 0) {
                str2 = membershipPriceItem.ordinaryPrice;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = membershipPriceItem.promotionPrice;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = membershipPriceItem.discountDesc;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = membershipPriceItem.picUrl;
            }
            return membershipPriceItem.copy(str, str6, str7, str8, str5);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getItemTitle() {
            return this.itemTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOrdinaryPrice() {
            return this.ordinaryPrice;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPromotionPrice() {
            return this.promotionPrice;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDiscountDesc() {
            return this.discountDesc;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getPicUrl() {
            return this.picUrl;
        }

        @NotNull
        public final MembershipPriceItem copy(@Nullable String itemTitle, @Nullable String ordinaryPrice, @Nullable String promotionPrice, @Nullable String discountDesc, @Nullable String picUrl) {
            return new MembershipPriceItem(itemTitle, ordinaryPrice, promotionPrice, discountDesc, picUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MembershipPriceItem)) {
                return false;
            }
            MembershipPriceItem membershipPriceItem = (MembershipPriceItem) other;
            return Intrinsics.areEqual(this.itemTitle, membershipPriceItem.itemTitle) && Intrinsics.areEqual(this.ordinaryPrice, membershipPriceItem.ordinaryPrice) && Intrinsics.areEqual(this.promotionPrice, membershipPriceItem.promotionPrice) && Intrinsics.areEqual(this.discountDesc, membershipPriceItem.discountDesc) && Intrinsics.areEqual(this.picUrl, membershipPriceItem.picUrl);
        }

        public int hashCode() {
            String str = this.itemTitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.ordinaryPrice;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.promotionPrice;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.discountDesc;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.picUrl;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MembershipPriceItem(itemTitle=" + this.itemTitle + ", ordinaryPrice=" + this.ordinaryPrice + ", promotionPrice=" + this.promotionPrice + ", discountDesc=" + this.discountDesc + ", picUrl=" + this.picUrl + DinamicTokenizer.TokenRPR;
        }

        public MembershipPriceItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.itemTitle = str;
            this.ordinaryPrice = str2;
            this.promotionPrice = str3;
            this.discountDesc = str4;
            this.picUrl = str5;
        }

        @Nullable
        public final String getItemTitle() {
            return this.itemTitle;
        }

        @Nullable
        public final String getOrdinaryPrice() {
            return this.ordinaryPrice;
        }

        @Nullable
        public final String getPromotionPrice() {
            return this.promotionPrice;
        }

        @Nullable
        public final String getDiscountDesc() {
            return this.discountDesc;
        }

        @Nullable
        public final String getPicUrl() {
            return this.picUrl;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0013\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001b\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$LimitedTimeActivityInfo;", "", "jumpUrl", "", "promotionDesc", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$PromotionDesc;", "activityList", "", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$LimitedTimeActivityItem;", "(Ljava/lang/String;Lcom/tmall/campus/home/store/StoreOperateResourceCode$PromotionDesc;Ljava/util/List;)V", "getActivityList", "()Ljava/util/List;", "getJumpUrl", "()Ljava/lang/String;", "getPromotionDesc", "()Lcom/tmall/campus/home/store/StoreOperateResourceCode$PromotionDesc;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class LimitedTimeActivityInfo {

        @Nullable
        private final List<LimitedTimeActivityItem> activityList;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final PromotionDesc promotionDesc;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LimitedTimeActivityInfo copy$default(LimitedTimeActivityInfo limitedTimeActivityInfo, String str, PromotionDesc promotionDesc, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = limitedTimeActivityInfo.jumpUrl;
            }
            if ((i & 2) != 0) {
                promotionDesc = limitedTimeActivityInfo.promotionDesc;
            }
            if ((i & 4) != 0) {
                list = limitedTimeActivityInfo.activityList;
            }
            return limitedTimeActivityInfo.copy(str, promotionDesc, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PromotionDesc getPromotionDesc() {
            return this.promotionDesc;
        }

        @Nullable
        public final List<LimitedTimeActivityItem> component3() {
            return this.activityList;
        }

        @NotNull
        public final LimitedTimeActivityInfo copy(@Nullable String jumpUrl, @Nullable PromotionDesc promotionDesc, @Nullable List<LimitedTimeActivityItem> activityList) {
            return new LimitedTimeActivityInfo(jumpUrl, promotionDesc, activityList);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LimitedTimeActivityInfo)) {
                return false;
            }
            LimitedTimeActivityInfo limitedTimeActivityInfo = (LimitedTimeActivityInfo) other;
            return Intrinsics.areEqual(this.jumpUrl, limitedTimeActivityInfo.jumpUrl) && Intrinsics.areEqual(this.promotionDesc, limitedTimeActivityInfo.promotionDesc) && Intrinsics.areEqual(this.activityList, limitedTimeActivityInfo.activityList);
        }

        public int hashCode() {
            String str = this.jumpUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            PromotionDesc promotionDesc = this.promotionDesc;
            int iHashCode2 = (iHashCode + (promotionDesc == null ? 0 : promotionDesc.hashCode())) * 31;
            List<LimitedTimeActivityItem> list = this.activityList;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LimitedTimeActivityInfo(jumpUrl=" + this.jumpUrl + ", promotionDesc=" + this.promotionDesc + ", activityList=" + this.activityList + DinamicTokenizer.TokenRPR;
        }

        public LimitedTimeActivityInfo(@Nullable String str, @Nullable PromotionDesc promotionDesc, @Nullable List<LimitedTimeActivityItem> list) {
            this.jumpUrl = str;
            this.promotionDesc = promotionDesc;
            this.activityList = list;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final PromotionDesc getPromotionDesc() {
            return this.promotionDesc;
        }

        @Nullable
        public final List<LimitedTimeActivityItem> getActivityList() {
            return this.activityList;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$LimitedTimeActivityItem;", "", "type", "", AtomString.ATOM_EXT_img, "name", "detailDesc", C5255e.a.f18114h, "originalPrice", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDetailDesc", "()Ljava/lang/String;", "getImg", "getName", "getOriginalPrice", "getPrice", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class LimitedTimeActivityItem {

        @Nullable
        private final String detailDesc;

        @Nullable
        private final String img;

        @Nullable
        private final String name;

        @Nullable
        private final String originalPrice;

        @Nullable
        private final String price;

        @Nullable
        private final String type;

        public static /* synthetic */ LimitedTimeActivityItem copy$default(LimitedTimeActivityItem limitedTimeActivityItem, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                str = limitedTimeActivityItem.type;
            }
            if ((i & 2) != 0) {
                str2 = limitedTimeActivityItem.img;
            }
            String str7 = str2;
            if ((i & 4) != 0) {
                str3 = limitedTimeActivityItem.name;
            }
            String str8 = str3;
            if ((i & 8) != 0) {
                str4 = limitedTimeActivityItem.detailDesc;
            }
            String str9 = str4;
            if ((i & 16) != 0) {
                str5 = limitedTimeActivityItem.price;
            }
            String str10 = str5;
            if ((i & 32) != 0) {
                str6 = limitedTimeActivityItem.originalPrice;
            }
            return limitedTimeActivityItem.copy(str, str7, str8, str9, str10, str6);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getImg() {
            return this.img;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDetailDesc() {
            return this.detailDesc;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getOriginalPrice() {
            return this.originalPrice;
        }

        @NotNull
        public final LimitedTimeActivityItem copy(@Nullable String type, @Nullable String img, @Nullable String name, @Nullable String detailDesc, @Nullable String price, @Nullable String originalPrice) {
            return new LimitedTimeActivityItem(type, img, name, detailDesc, price, originalPrice);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LimitedTimeActivityItem)) {
                return false;
            }
            LimitedTimeActivityItem limitedTimeActivityItem = (LimitedTimeActivityItem) other;
            return Intrinsics.areEqual(this.type, limitedTimeActivityItem.type) && Intrinsics.areEqual(this.img, limitedTimeActivityItem.img) && Intrinsics.areEqual(this.name, limitedTimeActivityItem.name) && Intrinsics.areEqual(this.detailDesc, limitedTimeActivityItem.detailDesc) && Intrinsics.areEqual(this.price, limitedTimeActivityItem.price) && Intrinsics.areEqual(this.originalPrice, limitedTimeActivityItem.originalPrice);
        }

        public int hashCode() {
            String str = this.type;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.img;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.name;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.detailDesc;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.price;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.originalPrice;
            return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LimitedTimeActivityItem(type=" + this.type + ", img=" + this.img + ", name=" + this.name + ", detailDesc=" + this.detailDesc + ", price=" + this.price + ", originalPrice=" + this.originalPrice + DinamicTokenizer.TokenRPR;
        }

        public LimitedTimeActivityItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
            this.type = str;
            this.img = str2;
            this.name = str3;
            this.detailDesc = str4;
            this.price = str5;
            this.originalPrice = str6;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final String getImg() {
            return this.img;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final String getDetailDesc() {
            return this.detailDesc;
        }

        @Nullable
        public final String getPrice() {
            return this.price;
        }

        @Nullable
        public final String getOriginalPrice() {
            return this.originalPrice;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0013\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001b\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponBagPromotionInfo;", "", "jumpUrl", "", "promotionDesc", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$PromotionDesc;", "couponPackList", "", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponPack;", "(Ljava/lang/String;Lcom/tmall/campus/home/store/StoreOperateResourceCode$PromotionDesc;Ljava/util/List;)V", "getCouponPackList", "()Ljava/util/List;", "getJumpUrl", "()Ljava/lang/String;", "getPromotionDesc", "()Lcom/tmall/campus/home/store/StoreOperateResourceCode$PromotionDesc;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CouponBagPromotionInfo {

        @Nullable
        private final List<CouponPack> couponPackList;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final PromotionDesc promotionDesc;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CouponBagPromotionInfo copy$default(CouponBagPromotionInfo couponBagPromotionInfo, String str, PromotionDesc promotionDesc, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = couponBagPromotionInfo.jumpUrl;
            }
            if ((i & 2) != 0) {
                promotionDesc = couponBagPromotionInfo.promotionDesc;
            }
            if ((i & 4) != 0) {
                list = couponBagPromotionInfo.couponPackList;
            }
            return couponBagPromotionInfo.copy(str, promotionDesc, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PromotionDesc getPromotionDesc() {
            return this.promotionDesc;
        }

        @Nullable
        public final List<CouponPack> component3() {
            return this.couponPackList;
        }

        @NotNull
        public final CouponBagPromotionInfo copy(@Nullable String jumpUrl, @Nullable PromotionDesc promotionDesc, @Nullable List<CouponPack> couponPackList) {
            return new CouponBagPromotionInfo(jumpUrl, promotionDesc, couponPackList);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CouponBagPromotionInfo)) {
                return false;
            }
            CouponBagPromotionInfo couponBagPromotionInfo = (CouponBagPromotionInfo) other;
            return Intrinsics.areEqual(this.jumpUrl, couponBagPromotionInfo.jumpUrl) && Intrinsics.areEqual(this.promotionDesc, couponBagPromotionInfo.promotionDesc) && Intrinsics.areEqual(this.couponPackList, couponBagPromotionInfo.couponPackList);
        }

        public int hashCode() {
            String str = this.jumpUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            PromotionDesc promotionDesc = this.promotionDesc;
            int iHashCode2 = (iHashCode + (promotionDesc == null ? 0 : promotionDesc.hashCode())) * 31;
            List<CouponPack> list = this.couponPackList;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CouponBagPromotionInfo(jumpUrl=" + this.jumpUrl + ", promotionDesc=" + this.promotionDesc + ", couponPackList=" + this.couponPackList + DinamicTokenizer.TokenRPR;
        }

        public CouponBagPromotionInfo(@Nullable String str, @Nullable PromotionDesc promotionDesc, @Nullable List<CouponPack> list) {
            this.jumpUrl = str;
            this.promotionDesc = promotionDesc;
            this.couponPackList = list;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final PromotionDesc getPromotionDesc() {
            return this.promotionDesc;
        }

        @Nullable
        public final List<CouponPack> getCouponPackList() {
            return this.couponPackList;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponPack;", "", "itemShowName", "", C5255e.a.f18114h, "originalPrice", "jumpUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getItemShowName", "()Ljava/lang/String;", "getJumpUrl", "getOriginalPrice", "getPrice", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CouponPack {

        @Nullable
        private final String itemShowName;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String originalPrice;

        @Nullable
        private final String price;

        public static /* synthetic */ CouponPack copy$default(CouponPack couponPack, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = couponPack.itemShowName;
            }
            if ((i & 2) != 0) {
                str2 = couponPack.price;
            }
            if ((i & 4) != 0) {
                str3 = couponPack.originalPrice;
            }
            if ((i & 8) != 0) {
                str4 = couponPack.jumpUrl;
            }
            return couponPack.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getItemShowName() {
            return this.itemShowName;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOriginalPrice() {
            return this.originalPrice;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @NotNull
        public final CouponPack copy(@Nullable String itemShowName, @Nullable String price, @Nullable String originalPrice, @Nullable String jumpUrl) {
            return new CouponPack(itemShowName, price, originalPrice, jumpUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CouponPack)) {
                return false;
            }
            CouponPack couponPack = (CouponPack) other;
            return Intrinsics.areEqual(this.itemShowName, couponPack.itemShowName) && Intrinsics.areEqual(this.price, couponPack.price) && Intrinsics.areEqual(this.originalPrice, couponPack.originalPrice) && Intrinsics.areEqual(this.jumpUrl, couponPack.jumpUrl);
        }

        public int hashCode() {
            String str = this.itemShowName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.price;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.originalPrice;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.jumpUrl;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CouponPack(itemShowName=" + this.itemShowName + ", price=" + this.price + ", originalPrice=" + this.originalPrice + ", jumpUrl=" + this.jumpUrl + DinamicTokenizer.TokenRPR;
        }

        public CouponPack(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.itemShowName = str;
            this.price = str2;
            this.originalPrice = str3;
            this.jumpUrl = str4;
        }

        @Nullable
        public final String getItemShowName() {
            return this.itemShowName;
        }

        @Nullable
        public final String getPrice() {
            return this.price;
        }

        @Nullable
        public final String getOriginalPrice() {
            return this.originalPrice;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0013\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001b\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponListPromotion;", "", "jumpUrl", "", "promotionDesc", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$PromotionDesc;", "couponList", "", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponCenterInfo;", "(Ljava/lang/String;Lcom/tmall/campus/home/store/StoreOperateResourceCode$PromotionDesc;Ljava/util/List;)V", "getCouponList", "()Ljava/util/List;", "getJumpUrl", "()Ljava/lang/String;", "getPromotionDesc", "()Lcom/tmall/campus/home/store/StoreOperateResourceCode$PromotionDesc;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CouponListPromotion {

        @Nullable
        private final List<CouponCenterInfo> couponList;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final PromotionDesc promotionDesc;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CouponListPromotion copy$default(CouponListPromotion couponListPromotion, String str, PromotionDesc promotionDesc, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = couponListPromotion.jumpUrl;
            }
            if ((i & 2) != 0) {
                promotionDesc = couponListPromotion.promotionDesc;
            }
            if ((i & 4) != 0) {
                list = couponListPromotion.couponList;
            }
            return couponListPromotion.copy(str, promotionDesc, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PromotionDesc getPromotionDesc() {
            return this.promotionDesc;
        }

        @Nullable
        public final List<CouponCenterInfo> component3() {
            return this.couponList;
        }

        @NotNull
        public final CouponListPromotion copy(@Nullable String jumpUrl, @Nullable PromotionDesc promotionDesc, @Nullable List<CouponCenterInfo> couponList) {
            return new CouponListPromotion(jumpUrl, promotionDesc, couponList);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CouponListPromotion)) {
                return false;
            }
            CouponListPromotion couponListPromotion = (CouponListPromotion) other;
            return Intrinsics.areEqual(this.jumpUrl, couponListPromotion.jumpUrl) && Intrinsics.areEqual(this.promotionDesc, couponListPromotion.promotionDesc) && Intrinsics.areEqual(this.couponList, couponListPromotion.couponList);
        }

        public int hashCode() {
            String str = this.jumpUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            PromotionDesc promotionDesc = this.promotionDesc;
            int iHashCode2 = (iHashCode + (promotionDesc == null ? 0 : promotionDesc.hashCode())) * 31;
            List<CouponCenterInfo> list = this.couponList;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CouponListPromotion(jumpUrl=" + this.jumpUrl + ", promotionDesc=" + this.promotionDesc + ", couponList=" + this.couponList + DinamicTokenizer.TokenRPR;
        }

        public CouponListPromotion(@Nullable String str, @Nullable PromotionDesc promotionDesc, @Nullable List<CouponCenterInfo> list) {
            this.jumpUrl = str;
            this.promotionDesc = promotionDesc;
            this.couponList = list;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final PromotionDesc getPromotionDesc() {
            return this.promotionDesc;
        }

        @Nullable
        public final List<CouponCenterInfo> getCouponList() {
            return this.couponList;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponCenterInfo;", "", "displayAmount", "", "name", "jumpUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDisplayAmount", "()Ljava/lang/String;", "getJumpUrl", "getName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CouponCenterInfo {

        @Nullable
        private final String displayAmount;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String name;

        public static /* synthetic */ CouponCenterInfo copy$default(CouponCenterInfo couponCenterInfo, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = couponCenterInfo.displayAmount;
            }
            if ((i & 2) != 0) {
                str2 = couponCenterInfo.name;
            }
            if ((i & 4) != 0) {
                str3 = couponCenterInfo.jumpUrl;
            }
            return couponCenterInfo.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDisplayAmount() {
            return this.displayAmount;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @NotNull
        public final CouponCenterInfo copy(@Nullable String displayAmount, @Nullable String name, @Nullable String jumpUrl) {
            return new CouponCenterInfo(displayAmount, name, jumpUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CouponCenterInfo)) {
                return false;
            }
            CouponCenterInfo couponCenterInfo = (CouponCenterInfo) other;
            return Intrinsics.areEqual(this.displayAmount, couponCenterInfo.displayAmount) && Intrinsics.areEqual(this.name, couponCenterInfo.name) && Intrinsics.areEqual(this.jumpUrl, couponCenterInfo.jumpUrl);
        }

        public int hashCode() {
            String str = this.displayAmount;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.name;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.jumpUrl;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CouponCenterInfo(displayAmount=" + this.displayAmount + ", name=" + this.name + ", jumpUrl=" + this.jumpUrl + DinamicTokenizer.TokenRPR;
        }

        public CouponCenterInfo(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.displayAmount = str;
            this.name = str2;
            this.jumpUrl = str3;
        }

        @Nullable
        public final String getDisplayAmount() {
            return this.displayAmount;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fHÆ\u0003J\t\u0010)\u001a\u00020\u0011HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J©\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0011HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016¨\u00068"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$StoreOperateInfo;", "", "name", "", AtomString.ATOM_EXT_img, "type", "jumpUrl", "displayStartFee", "displayAmount", "effectiveTime", "reversePriceYuan", "promPriceYuan", "startTime", "endTime", "desc", "", "itemType", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;I)V", "getDesc", "()Ljava/util/List;", "getDisplayAmount", "()Ljava/lang/String;", "getDisplayStartFee", "getEffectiveTime", "getEndTime", "getImg", "getItemType", "()I", "setItemType", "(I)V", "getJumpUrl", "getName", "getPromPriceYuan", "getReversePriceYuan", "getStartTime", "getType", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class StoreOperateInfo {

        @Nullable
        private final List<String> desc;

        @Nullable
        private final String displayAmount;

        @Nullable
        private final String displayStartFee;

        @Nullable
        private final String effectiveTime;

        @Nullable
        private final String endTime;

        @Nullable
        private final String img;
        private int itemType;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String name;

        @Nullable
        private final String promPriceYuan;

        @Nullable
        private final String reversePriceYuan;

        @Nullable
        private final String startTime;

        @Nullable
        private final String type;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getStartTime() {
            return this.startTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getEndTime() {
            return this.endTime;
        }

        @Nullable
        public final List<String> component12() {
            return this.desc;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final int getItemType() {
            return this.itemType;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getImg() {
            return this.img;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDisplayStartFee() {
            return this.displayStartFee;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getDisplayAmount() {
            return this.displayAmount;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getEffectiveTime() {
            return this.effectiveTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getReversePriceYuan() {
            return this.reversePriceYuan;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getPromPriceYuan() {
            return this.promPriceYuan;
        }

        @NotNull
        public final StoreOperateInfo copy(@Nullable String name, @Nullable String img, @Nullable String type, @Nullable String jumpUrl, @Nullable String displayStartFee, @Nullable String displayAmount, @Nullable String effectiveTime, @Nullable String reversePriceYuan, @Nullable String promPriceYuan, @Nullable String startTime, @Nullable String endTime, @Nullable List<String> desc, int itemType) {
            return new StoreOperateInfo(name, img, type, jumpUrl, displayStartFee, displayAmount, effectiveTime, reversePriceYuan, promPriceYuan, startTime, endTime, desc, itemType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StoreOperateInfo)) {
                return false;
            }
            StoreOperateInfo storeOperateInfo = (StoreOperateInfo) other;
            return Intrinsics.areEqual(this.name, storeOperateInfo.name) && Intrinsics.areEqual(this.img, storeOperateInfo.img) && Intrinsics.areEqual(this.type, storeOperateInfo.type) && Intrinsics.areEqual(this.jumpUrl, storeOperateInfo.jumpUrl) && Intrinsics.areEqual(this.displayStartFee, storeOperateInfo.displayStartFee) && Intrinsics.areEqual(this.displayAmount, storeOperateInfo.displayAmount) && Intrinsics.areEqual(this.effectiveTime, storeOperateInfo.effectiveTime) && Intrinsics.areEqual(this.reversePriceYuan, storeOperateInfo.reversePriceYuan) && Intrinsics.areEqual(this.promPriceYuan, storeOperateInfo.promPriceYuan) && Intrinsics.areEqual(this.startTime, storeOperateInfo.startTime) && Intrinsics.areEqual(this.endTime, storeOperateInfo.endTime) && Intrinsics.areEqual(this.desc, storeOperateInfo.desc) && this.itemType == storeOperateInfo.itemType;
        }

        public int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.img;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.type;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.jumpUrl;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.displayStartFee;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.displayAmount;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.effectiveTime;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.reversePriceYuan;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.promPriceYuan;
            int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.startTime;
            int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.endTime;
            int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
            List<String> list = this.desc;
            return ((iHashCode11 + (list != null ? list.hashCode() : 0)) * 31) + Integer.hashCode(this.itemType);
        }

        @NotNull
        public String toString() {
            return "StoreOperateInfo(name=" + this.name + ", img=" + this.img + ", type=" + this.type + ", jumpUrl=" + this.jumpUrl + ", displayStartFee=" + this.displayStartFee + ", displayAmount=" + this.displayAmount + ", effectiveTime=" + this.effectiveTime + ", reversePriceYuan=" + this.reversePriceYuan + ", promPriceYuan=" + this.promPriceYuan + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", desc=" + this.desc + ", itemType=" + this.itemType + DinamicTokenizer.TokenRPR;
        }

        public StoreOperateInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable List<String> list, int i) {
            this.name = str;
            this.img = str2;
            this.type = str3;
            this.jumpUrl = str4;
            this.displayStartFee = str5;
            this.displayAmount = str6;
            this.effectiveTime = str7;
            this.reversePriceYuan = str8;
            this.promPriceYuan = str9;
            this.startTime = str10;
            this.endTime = str11;
            this.desc = list;
            this.itemType = i;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final String getImg() {
            return this.img;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final String getDisplayStartFee() {
            return this.displayStartFee;
        }

        @Nullable
        public final String getDisplayAmount() {
            return this.displayAmount;
        }

        @Nullable
        public final String getEffectiveTime() {
            return this.effectiveTime;
        }

        @Nullable
        public final String getReversePriceYuan() {
            return this.reversePriceYuan;
        }

        @Nullable
        public final String getPromPriceYuan() {
            return this.promPriceYuan;
        }

        @Nullable
        public final String getStartTime() {
            return this.startTime;
        }

        @Nullable
        public final String getEndTime() {
            return this.endTime;
        }

        @Nullable
        public final List<String> getDesc() {
            return this.desc;
        }

        public final int getItemType() {
            return this.itemType;
        }

        public final void setItemType(int i) {
            this.itemType = i;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$PaidMemberInfo;", "", "savedAmount", "", "opening", "openingTime", "expirationTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExpirationTime", "()Ljava/lang/String;", "getOpening", "getOpeningTime", "getSavedAmount", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class PaidMemberInfo {

        @Nullable
        private final String expirationTime;

        @Nullable
        private final String opening;

        @Nullable
        private final String openingTime;

        @Nullable
        private final String savedAmount;

        public static /* synthetic */ PaidMemberInfo copy$default(PaidMemberInfo paidMemberInfo, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = paidMemberInfo.savedAmount;
            }
            if ((i & 2) != 0) {
                str2 = paidMemberInfo.opening;
            }
            if ((i & 4) != 0) {
                str3 = paidMemberInfo.openingTime;
            }
            if ((i & 8) != 0) {
                str4 = paidMemberInfo.expirationTime;
            }
            return paidMemberInfo.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSavedAmount() {
            return this.savedAmount;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOpening() {
            return this.opening;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOpeningTime() {
            return this.openingTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getExpirationTime() {
            return this.expirationTime;
        }

        @NotNull
        public final PaidMemberInfo copy(@Nullable String savedAmount, @Nullable String opening, @Nullable String openingTime, @Nullable String expirationTime) {
            return new PaidMemberInfo(savedAmount, opening, openingTime, expirationTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaidMemberInfo)) {
                return false;
            }
            PaidMemberInfo paidMemberInfo = (PaidMemberInfo) other;
            return Intrinsics.areEqual(this.savedAmount, paidMemberInfo.savedAmount) && Intrinsics.areEqual(this.opening, paidMemberInfo.opening) && Intrinsics.areEqual(this.openingTime, paidMemberInfo.openingTime) && Intrinsics.areEqual(this.expirationTime, paidMemberInfo.expirationTime);
        }

        public int hashCode() {
            String str = this.savedAmount;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.opening;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.openingTime;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.expirationTime;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PaidMemberInfo(savedAmount=" + this.savedAmount + ", opening=" + this.opening + ", openingTime=" + this.openingTime + ", expirationTime=" + this.expirationTime + DinamicTokenizer.TokenRPR;
        }

        public PaidMemberInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.savedAmount = str;
            this.opening = str2;
            this.openingTime = str3;
            this.expirationTime = str4;
        }

        @Nullable
        public final String getSavedAmount() {
            return this.savedAmount;
        }

        @Nullable
        public final String getOpening() {
            return this.opening;
        }

        @Nullable
        public final String getOpeningTime() {
            return this.openingTime;
        }

        @Nullable
        public final String getExpirationTime() {
            return this.expirationTime;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$StoreInfo;", "", "storeId", "", "storeName", "paidMemberStore", "paidMemberDesc", "jumpUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getJumpUrl", "()Ljava/lang/String;", "getPaidMemberDesc", "getPaidMemberStore", "getStoreId", "getStoreName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class StoreInfo {

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String paidMemberDesc;

        @Nullable
        private final String paidMemberStore;

        @Nullable
        private final String storeId;

        @Nullable
        private final String storeName;

        public static /* synthetic */ StoreInfo copy$default(StoreInfo storeInfo, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = storeInfo.storeId;
            }
            if ((i & 2) != 0) {
                str2 = storeInfo.storeName;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = storeInfo.paidMemberStore;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = storeInfo.paidMemberDesc;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = storeInfo.jumpUrl;
            }
            return storeInfo.copy(str, str6, str7, str8, str5);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStoreId() {
            return this.storeId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStoreName() {
            return this.storeName;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPaidMemberStore() {
            return this.paidMemberStore;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPaidMemberDesc() {
            return this.paidMemberDesc;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @NotNull
        public final StoreInfo copy(@Nullable String storeId, @Nullable String storeName, @Nullable String paidMemberStore, @Nullable String paidMemberDesc, @Nullable String jumpUrl) {
            return new StoreInfo(storeId, storeName, paidMemberStore, paidMemberDesc, jumpUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StoreInfo)) {
                return false;
            }
            StoreInfo storeInfo = (StoreInfo) other;
            return Intrinsics.areEqual(this.storeId, storeInfo.storeId) && Intrinsics.areEqual(this.storeName, storeInfo.storeName) && Intrinsics.areEqual(this.paidMemberStore, storeInfo.paidMemberStore) && Intrinsics.areEqual(this.paidMemberDesc, storeInfo.paidMemberDesc) && Intrinsics.areEqual(this.jumpUrl, storeInfo.jumpUrl);
        }

        public int hashCode() {
            String str = this.storeId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.storeName;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.paidMemberStore;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.paidMemberDesc;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.jumpUrl;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "StoreInfo(storeId=" + this.storeId + ", storeName=" + this.storeName + ", paidMemberStore=" + this.paidMemberStore + ", paidMemberDesc=" + this.paidMemberDesc + ", jumpUrl=" + this.jumpUrl + DinamicTokenizer.TokenRPR;
        }

        public StoreInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.storeId = str;
            this.storeName = str2;
            this.paidMemberStore = str3;
            this.paidMemberDesc = str4;
            this.jumpUrl = str5;
        }

        @Nullable
        public final String getStoreId() {
            return this.storeId;
        }

        @Nullable
        public final String getStoreName() {
            return this.storeName;
        }

        @Nullable
        public final String getPaidMemberStore() {
            return this.paidMemberStore;
        }

        @Nullable
        public final String getPaidMemberDesc() {
            return this.paidMemberDesc;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u0003\u0012\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\u0013\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0013\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u0003HÆ\u0003J]\u0010\u001b\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u00032\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\bHÖ\u0001R\u001b\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$TakeawayInfo;", "", "itemList", "", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$TakeawayItem;", "promotionDesc", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$PromotionDesc;", "jumpUrl", "", "couponList", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponCenterInfo;", "categoryList", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$TakeawayCategory;", "(Ljava/util/List;Lcom/tmall/campus/home/store/StoreOperateResourceCode$PromotionDesc;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getCategoryList", "()Ljava/util/List;", "getCouponList", "getItemList", "getJumpUrl", "()Ljava/lang/String;", "getPromotionDesc", "()Lcom/tmall/campus/home/store/StoreOperateResourceCode$PromotionDesc;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class TakeawayInfo {

        @Nullable
        private final List<TakeawayCategory> categoryList;

        @Nullable
        private final List<CouponCenterInfo> couponList;

        @Nullable
        private final List<TakeawayItem> itemList;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final PromotionDesc promotionDesc;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TakeawayInfo copy$default(TakeawayInfo takeawayInfo, List list, PromotionDesc promotionDesc, String str, List list2, List list3, int i, Object obj) {
            if ((i & 1) != 0) {
                list = takeawayInfo.itemList;
            }
            if ((i & 2) != 0) {
                promotionDesc = takeawayInfo.promotionDesc;
            }
            PromotionDesc promotionDesc2 = promotionDesc;
            if ((i & 4) != 0) {
                str = takeawayInfo.jumpUrl;
            }
            String str2 = str;
            if ((i & 8) != 0) {
                list2 = takeawayInfo.couponList;
            }
            List list4 = list2;
            if ((i & 16) != 0) {
                list3 = takeawayInfo.categoryList;
            }
            return takeawayInfo.copy(list, promotionDesc2, str2, list4, list3);
        }

        @Nullable
        public final List<TakeawayItem> component1() {
            return this.itemList;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PromotionDesc getPromotionDesc() {
            return this.promotionDesc;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final List<CouponCenterInfo> component4() {
            return this.couponList;
        }

        @Nullable
        public final List<TakeawayCategory> component5() {
            return this.categoryList;
        }

        @NotNull
        public final TakeawayInfo copy(@Nullable List<TakeawayItem> itemList, @Nullable PromotionDesc promotionDesc, @Nullable String jumpUrl, @Nullable List<CouponCenterInfo> couponList, @Nullable List<TakeawayCategory> categoryList) {
            return new TakeawayInfo(itemList, promotionDesc, jumpUrl, couponList, categoryList);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TakeawayInfo)) {
                return false;
            }
            TakeawayInfo takeawayInfo = (TakeawayInfo) other;
            return Intrinsics.areEqual(this.itemList, takeawayInfo.itemList) && Intrinsics.areEqual(this.promotionDesc, takeawayInfo.promotionDesc) && Intrinsics.areEqual(this.jumpUrl, takeawayInfo.jumpUrl) && Intrinsics.areEqual(this.couponList, takeawayInfo.couponList) && Intrinsics.areEqual(this.categoryList, takeawayInfo.categoryList);
        }

        public int hashCode() {
            List<TakeawayItem> list = this.itemList;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            PromotionDesc promotionDesc = this.promotionDesc;
            int iHashCode2 = (iHashCode + (promotionDesc == null ? 0 : promotionDesc.hashCode())) * 31;
            String str = this.jumpUrl;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            List<CouponCenterInfo> list2 = this.couponList;
            int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<TakeawayCategory> list3 = this.categoryList;
            return iHashCode4 + (list3 != null ? list3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TakeawayInfo(itemList=" + this.itemList + ", promotionDesc=" + this.promotionDesc + ", jumpUrl=" + this.jumpUrl + ", couponList=" + this.couponList + ", categoryList=" + this.categoryList + DinamicTokenizer.TokenRPR;
        }

        public TakeawayInfo(@Nullable List<TakeawayItem> list, @Nullable PromotionDesc promotionDesc, @Nullable String str, @Nullable List<CouponCenterInfo> list2, @Nullable List<TakeawayCategory> list3) {
            this.itemList = list;
            this.promotionDesc = promotionDesc;
            this.jumpUrl = str;
            this.couponList = list2;
            this.categoryList = list3;
        }

        @Nullable
        public final List<TakeawayItem> getItemList() {
            return this.itemList;
        }

        @Nullable
        public final PromotionDesc getPromotionDesc() {
            return this.promotionDesc;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final List<CouponCenterInfo> getCouponList() {
            return this.couponList;
        }

        @Nullable
        public final List<TakeawayCategory> getCategoryList() {
            return this.categoryList;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$TakeawayItem;", "", "itemId", "", "itemName", "originalPrice", C5255e.a.f18114h, "jumpUrl", "picUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getItemId", "()Ljava/lang/String;", "getItemName", "getJumpUrl", "getOriginalPrice", "getPicUrl", "getPrice", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class TakeawayItem {

        @Nullable
        private final String itemId;

        @Nullable
        private final String itemName;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String originalPrice;

        @Nullable
        private final String picUrl;

        @Nullable
        private final String price;

        public static /* synthetic */ TakeawayItem copy$default(TakeawayItem takeawayItem, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                str = takeawayItem.itemId;
            }
            if ((i & 2) != 0) {
                str2 = takeawayItem.itemName;
            }
            String str7 = str2;
            if ((i & 4) != 0) {
                str3 = takeawayItem.originalPrice;
            }
            String str8 = str3;
            if ((i & 8) != 0) {
                str4 = takeawayItem.price;
            }
            String str9 = str4;
            if ((i & 16) != 0) {
                str5 = takeawayItem.jumpUrl;
            }
            String str10 = str5;
            if ((i & 32) != 0) {
                str6 = takeawayItem.picUrl;
            }
            return takeawayItem.copy(str, str7, str8, str9, str10, str6);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getItemName() {
            return this.itemName;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOriginalPrice() {
            return this.originalPrice;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getPicUrl() {
            return this.picUrl;
        }

        @NotNull
        public final TakeawayItem copy(@Nullable String itemId, @Nullable String itemName, @Nullable String originalPrice, @Nullable String price, @Nullable String jumpUrl, @Nullable String picUrl) {
            return new TakeawayItem(itemId, itemName, originalPrice, price, jumpUrl, picUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TakeawayItem)) {
                return false;
            }
            TakeawayItem takeawayItem = (TakeawayItem) other;
            return Intrinsics.areEqual(this.itemId, takeawayItem.itemId) && Intrinsics.areEqual(this.itemName, takeawayItem.itemName) && Intrinsics.areEqual(this.originalPrice, takeawayItem.originalPrice) && Intrinsics.areEqual(this.price, takeawayItem.price) && Intrinsics.areEqual(this.jumpUrl, takeawayItem.jumpUrl) && Intrinsics.areEqual(this.picUrl, takeawayItem.picUrl);
        }

        public int hashCode() {
            String str = this.itemId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.itemName;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.originalPrice;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.price;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.jumpUrl;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.picUrl;
            return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TakeawayItem(itemId=" + this.itemId + ", itemName=" + this.itemName + ", originalPrice=" + this.originalPrice + ", price=" + this.price + ", jumpUrl=" + this.jumpUrl + ", picUrl=" + this.picUrl + DinamicTokenizer.TokenRPR;
        }

        public TakeawayItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
            this.itemId = str;
            this.itemName = str2;
            this.originalPrice = str3;
            this.price = str4;
            this.jumpUrl = str5;
            this.picUrl = str6;
        }

        @Nullable
        public final String getItemId() {
            return this.itemId;
        }

        @Nullable
        public final String getItemName() {
            return this.itemName;
        }

        @Nullable
        public final String getOriginalPrice() {
            return this.originalPrice;
        }

        @Nullable
        public final String getPrice() {
            return this.price;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final String getPicUrl() {
            return this.picUrl;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$TakeawayCategory;", "", "name", "", "picUrl", "jumpUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getJumpUrl", "()Ljava/lang/String;", "getName", "getPicUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class TakeawayCategory {

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String name;

        @Nullable
        private final String picUrl;

        public static /* synthetic */ TakeawayCategory copy$default(TakeawayCategory takeawayCategory, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = takeawayCategory.name;
            }
            if ((i & 2) != 0) {
                str2 = takeawayCategory.picUrl;
            }
            if ((i & 4) != 0) {
                str3 = takeawayCategory.jumpUrl;
            }
            return takeawayCategory.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPicUrl() {
            return this.picUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @NotNull
        public final TakeawayCategory copy(@Nullable String name, @Nullable String picUrl, @Nullable String jumpUrl) {
            return new TakeawayCategory(name, picUrl, jumpUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TakeawayCategory)) {
                return false;
            }
            TakeawayCategory takeawayCategory = (TakeawayCategory) other;
            return Intrinsics.areEqual(this.name, takeawayCategory.name) && Intrinsics.areEqual(this.picUrl, takeawayCategory.picUrl) && Intrinsics.areEqual(this.jumpUrl, takeawayCategory.jumpUrl);
        }

        public int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.picUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.jumpUrl;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TakeawayCategory(name=" + this.name + ", picUrl=" + this.picUrl + ", jumpUrl=" + this.jumpUrl + DinamicTokenizer.TokenRPR;
        }

        public TakeawayCategory(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.name = str;
            this.picUrl = str2;
            this.jumpUrl = str3;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final String getPicUrl() {
            return this.picUrl;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$CommonCouponInfo;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "couponPrice", "Ljava/lang/String;", "getCouponPrice", "name", "getName", C5255e.a.f18114h, "getPrice", "type", "getType", "jumpUrl", "getJumpUrl", "btnText", "getBtnText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final /* data */ class CommonCouponInfo {

        @Nullable
        public final String btnText;

        @Nullable
        public final String couponPrice;

        @Nullable
        public final String jumpUrl;

        @Nullable
        public final String name;

        @Nullable
        public final String price;

        @Nullable
        public final String type;

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CommonCouponInfo)) {
                return false;
            }
            CommonCouponInfo commonCouponInfo = (CommonCouponInfo) other;
            return Intrinsics.areEqual(this.couponPrice, commonCouponInfo.couponPrice) && Intrinsics.areEqual(this.name, commonCouponInfo.name) && Intrinsics.areEqual(this.price, commonCouponInfo.price) && Intrinsics.areEqual(this.type, commonCouponInfo.type) && Intrinsics.areEqual(this.jumpUrl, commonCouponInfo.jumpUrl) && Intrinsics.areEqual(this.btnText, commonCouponInfo.btnText);
        }

        public int hashCode() {
            String str = this.couponPrice;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.name;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.price;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.type;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.jumpUrl;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.btnText;
            return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CommonCouponInfo(couponPrice=" + this.couponPrice + ", name=" + this.name + ", price=" + this.price + ", type=" + this.type + ", jumpUrl=" + this.jumpUrl + ", btnText=" + this.btnText + DinamicTokenizer.TokenRPR;
        }

        public CommonCouponInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
            this.couponPrice = str;
            this.name = str2;
            this.price = str3;
            this.type = str4;
            this.jumpUrl = str5;
            this.btnText = str6;
        }

        @Nullable
        public final String getCouponPrice() {
            return this.couponPrice;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final String getPrice() {
            return this.price;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$ConfigInfo;", "", "couponScrollNum", "", "(Ljava/lang/String;)V", "getCouponScrollNum", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ConfigInfo {

        @Nullable
        private final String couponScrollNum;

        public static /* synthetic */ ConfigInfo copy$default(ConfigInfo configInfo, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = configInfo.couponScrollNum;
            }
            return configInfo.copy(str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCouponScrollNum() {
            return this.couponScrollNum;
        }

        @NotNull
        public final ConfigInfo copy(@Nullable String couponScrollNum) {
            return new ConfigInfo(couponScrollNum);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ConfigInfo) && Intrinsics.areEqual(this.couponScrollNum, ((ConfigInfo) other).couponScrollNum);
        }

        public int hashCode() {
            String str = this.couponScrollNum;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConfigInfo(couponScrollNum=" + this.couponScrollNum + DinamicTokenizer.TokenRPR;
        }

        public ConfigInfo(@Nullable String str) {
            this.couponScrollNum = str;
        }

        @Nullable
        public final String getCouponScrollNum() {
            return this.couponScrollNum;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\t\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$GroupBuyingInfo;", "", "groupCouponInfoList", "", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$GroupBuyingItem;", "(Ljava/util/List;)V", "getGroupCouponInfoList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class GroupBuyingInfo {

        @Nullable
        private final List<GroupBuyingItem> groupCouponInfoList;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GroupBuyingInfo copy$default(GroupBuyingInfo groupBuyingInfo, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = groupBuyingInfo.groupCouponInfoList;
            }
            return groupBuyingInfo.copy(list);
        }

        @Nullable
        public final List<GroupBuyingItem> component1() {
            return this.groupCouponInfoList;
        }

        @NotNull
        public final GroupBuyingInfo copy(@Nullable List<GroupBuyingItem> groupCouponInfoList) {
            return new GroupBuyingInfo(groupCouponInfoList);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GroupBuyingInfo) && Intrinsics.areEqual(this.groupCouponInfoList, ((GroupBuyingInfo) other).groupCouponInfoList);
        }

        public int hashCode() {
            List<GroupBuyingItem> list = this.groupCouponInfoList;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "GroupBuyingInfo(groupCouponInfoList=" + this.groupCouponInfoList + DinamicTokenizer.TokenRPR;
        }

        public GroupBuyingInfo(@Nullable List<GroupBuyingItem> list) {
            this.groupCouponInfoList = list;
        }

        @Nullable
        public final List<GroupBuyingItem> getGroupCouponInfoList() {
            return this.groupCouponInfoList;
        }
    }

    /* JADX INFO: compiled from: StoreOperateResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperateResourceCode$GroupBuyingItem;", "", "name", "", "displayAmount", "description", "jumpUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getDisplayAmount", "getJumpUrl", "getName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class GroupBuyingItem {

        @Nullable
        private final String description;

        @Nullable
        private final String displayAmount;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String name;

        public static /* synthetic */ GroupBuyingItem copy$default(GroupBuyingItem groupBuyingItem, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = groupBuyingItem.name;
            }
            if ((i & 2) != 0) {
                str2 = groupBuyingItem.displayAmount;
            }
            if ((i & 4) != 0) {
                str3 = groupBuyingItem.description;
            }
            if ((i & 8) != 0) {
                str4 = groupBuyingItem.jumpUrl;
            }
            return groupBuyingItem.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDisplayAmount() {
            return this.displayAmount;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @NotNull
        public final GroupBuyingItem copy(@Nullable String name, @Nullable String displayAmount, @Nullable String description, @Nullable String jumpUrl) {
            return new GroupBuyingItem(name, displayAmount, description, jumpUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GroupBuyingItem)) {
                return false;
            }
            GroupBuyingItem groupBuyingItem = (GroupBuyingItem) other;
            return Intrinsics.areEqual(this.name, groupBuyingItem.name) && Intrinsics.areEqual(this.displayAmount, groupBuyingItem.displayAmount) && Intrinsics.areEqual(this.description, groupBuyingItem.description) && Intrinsics.areEqual(this.jumpUrl, groupBuyingItem.jumpUrl);
        }

        public int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.displayAmount;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.description;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.jumpUrl;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GroupBuyingItem(name=" + this.name + ", displayAmount=" + this.displayAmount + ", description=" + this.description + ", jumpUrl=" + this.jumpUrl + DinamicTokenizer.TokenRPR;
        }

        public GroupBuyingItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.name = str;
            this.displayAmount = str2;
            this.description = str3;
            this.jumpUrl = str4;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final String getDisplayAmount() {
            return this.displayAmount;
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }
    }
}
