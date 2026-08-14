package com.tmall.campus.home.store.associated;

import androidx.annotation.Keep;
import com.anythink.core.p212d.p214b.C5255e;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AssociatedStoreList.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001b\u001c\u001dB+\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0013\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\rJ:\u0010\u0014\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\bHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/home/store/associated/AssociatedStoreList;", "", "data", "", "Lcom/tmall/campus/home/store/associated/AssociatedStoreList$AssociatedStore;", "resName", "", "resIndex", "", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)V", "getData", "()Ljava/util/List;", "getResIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getResName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tmall/campus/home/store/associated/AssociatedStoreList;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "AssociatedStore", "AssociatedStoreInfo", "AssociatedStoreItem", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AssociatedStoreList {

    @Nullable
    private final List<AssociatedStore> data;

    @Nullable
    private final Integer resIndex;

    @Nullable
    private final String resName;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AssociatedStoreList copy$default(AssociatedStoreList associatedStoreList, List list, String str, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            list = associatedStoreList.data;
        }
        if ((i & 2) != 0) {
            str = associatedStoreList.resName;
        }
        if ((i & 4) != 0) {
            num = associatedStoreList.resIndex;
        }
        return associatedStoreList.copy(list, str, num);
    }

    @Nullable
    public final List<AssociatedStore> component1() {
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
    public final AssociatedStoreList copy(@Nullable List<AssociatedStore> data, @Nullable String resName, @Nullable Integer resIndex) {
        return new AssociatedStoreList(data, resName, resIndex);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssociatedStoreList)) {
            return false;
        }
        AssociatedStoreList associatedStoreList = (AssociatedStoreList) other;
        return Intrinsics.areEqual(this.data, associatedStoreList.data) && Intrinsics.areEqual(this.resName, associatedStoreList.resName) && Intrinsics.areEqual(this.resIndex, associatedStoreList.resIndex);
    }

    public int hashCode() {
        List<AssociatedStore> list = this.data;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.resName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.resIndex;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AssociatedStoreList(data=" + this.data + ", resName=" + this.resName + ", resIndex=" + this.resIndex + DinamicTokenizer.TokenRPR;
    }

    public AssociatedStoreList(@Nullable List<AssociatedStore> list, @Nullable String str, @Nullable Integer num) {
        this.data = list;
        this.resName = str;
        this.resIndex = num;
    }

    @Nullable
    public final List<AssociatedStore> getData() {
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

    /* JADX INFO: compiled from: AssociatedStoreList.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/home/store/associated/AssociatedStoreList$AssociatedStore;", "", "jumpUrl", "", "storeList", "", "Lcom/tmall/campus/home/store/associated/AssociatedStoreList$AssociatedStoreInfo;", "(Ljava/lang/String;Ljava/util/List;)V", "getJumpUrl", "()Ljava/lang/String;", "getStoreList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AssociatedStore {

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final List<AssociatedStoreInfo> storeList;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AssociatedStore copy$default(AssociatedStore associatedStore, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = associatedStore.jumpUrl;
            }
            if ((i & 2) != 0) {
                list = associatedStore.storeList;
            }
            return associatedStore.copy(str, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final List<AssociatedStoreInfo> component2() {
            return this.storeList;
        }

        @NotNull
        public final AssociatedStore copy(@Nullable String jumpUrl, @Nullable List<AssociatedStoreInfo> storeList) {
            return new AssociatedStore(jumpUrl, storeList);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssociatedStore)) {
                return false;
            }
            AssociatedStore associatedStore = (AssociatedStore) other;
            return Intrinsics.areEqual(this.jumpUrl, associatedStore.jumpUrl) && Intrinsics.areEqual(this.storeList, associatedStore.storeList);
        }

        public int hashCode() {
            String str = this.jumpUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<AssociatedStoreInfo> list = this.storeList;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AssociatedStore(jumpUrl=" + this.jumpUrl + ", storeList=" + this.storeList + DinamicTokenizer.TokenRPR;
        }

        public AssociatedStore(@Nullable String str, @Nullable List<AssociatedStoreInfo> list) {
            this.jumpUrl = str;
            this.storeList = list;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final List<AssociatedStoreInfo> getStoreList() {
            return this.storeList;
        }
    }

    /* JADX INFO: compiled from: AssociatedStoreList.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0003JA\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001b\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/home/store/associated/AssociatedStoreList$AssociatedStoreInfo;", "", "storeName", "", "storeJumpUrl", "storeId", "itemList", "", "Lcom/tmall/campus/home/store/associated/AssociatedStoreList$AssociatedStoreItem;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getItemList", "()Ljava/util/List;", "getStoreId", "()Ljava/lang/String;", "getStoreJumpUrl", "getStoreName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AssociatedStoreInfo {

        @Nullable
        private final List<AssociatedStoreItem> itemList;

        @Nullable
        private final String storeId;

        @Nullable
        private final String storeJumpUrl;

        @Nullable
        private final String storeName;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AssociatedStoreInfo copy$default(AssociatedStoreInfo associatedStoreInfo, String str, String str2, String str3, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = associatedStoreInfo.storeName;
            }
            if ((i & 2) != 0) {
                str2 = associatedStoreInfo.storeJumpUrl;
            }
            if ((i & 4) != 0) {
                str3 = associatedStoreInfo.storeId;
            }
            if ((i & 8) != 0) {
                list = associatedStoreInfo.itemList;
            }
            return associatedStoreInfo.copy(str, str2, str3, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStoreName() {
            return this.storeName;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStoreJumpUrl() {
            return this.storeJumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStoreId() {
            return this.storeId;
        }

        @Nullable
        public final List<AssociatedStoreItem> component4() {
            return this.itemList;
        }

        @NotNull
        public final AssociatedStoreInfo copy(@Nullable String storeName, @Nullable String storeJumpUrl, @Nullable String storeId, @Nullable List<AssociatedStoreItem> itemList) {
            return new AssociatedStoreInfo(storeName, storeJumpUrl, storeId, itemList);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssociatedStoreInfo)) {
                return false;
            }
            AssociatedStoreInfo associatedStoreInfo = (AssociatedStoreInfo) other;
            return Intrinsics.areEqual(this.storeName, associatedStoreInfo.storeName) && Intrinsics.areEqual(this.storeJumpUrl, associatedStoreInfo.storeJumpUrl) && Intrinsics.areEqual(this.storeId, associatedStoreInfo.storeId) && Intrinsics.areEqual(this.itemList, associatedStoreInfo.itemList);
        }

        public int hashCode() {
            String str = this.storeName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.storeJumpUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.storeId;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            List<AssociatedStoreItem> list = this.itemList;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AssociatedStoreInfo(storeName=" + this.storeName + ", storeJumpUrl=" + this.storeJumpUrl + ", storeId=" + this.storeId + ", itemList=" + this.itemList + DinamicTokenizer.TokenRPR;
        }

        public AssociatedStoreInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<AssociatedStoreItem> list) {
            this.storeName = str;
            this.storeJumpUrl = str2;
            this.storeId = str3;
            this.itemList = list;
        }

        @Nullable
        public final String getStoreName() {
            return this.storeName;
        }

        @Nullable
        public final String getStoreJumpUrl() {
            return this.storeJumpUrl;
        }

        @Nullable
        public final String getStoreId() {
            return this.storeId;
        }

        @Nullable
        public final List<AssociatedStoreItem> getItemList() {
            return this.itemList;
        }
    }

    /* JADX INFO: compiled from: AssociatedStoreList.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/home/store/associated/AssociatedStoreList$AssociatedStoreItem;", "", "name", "", "detailDesc", AtomString.ATOM_EXT_img, "originalPrice", C5255e.a.f18114h, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDetailDesc", "()Ljava/lang/String;", "getImg", "getName", "getOriginalPrice", "getPrice", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AssociatedStoreItem {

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

        public static /* synthetic */ AssociatedStoreItem copy$default(AssociatedStoreItem associatedStoreItem, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = associatedStoreItem.name;
            }
            if ((i & 2) != 0) {
                str2 = associatedStoreItem.detailDesc;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = associatedStoreItem.img;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = associatedStoreItem.originalPrice;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = associatedStoreItem.price;
            }
            return associatedStoreItem.copy(str, str6, str7, str8, str5);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDetailDesc() {
            return this.detailDesc;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getImg() {
            return this.img;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getOriginalPrice() {
            return this.originalPrice;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        @NotNull
        public final AssociatedStoreItem copy(@Nullable String name, @Nullable String detailDesc, @Nullable String img, @Nullable String originalPrice, @Nullable String price) {
            return new AssociatedStoreItem(name, detailDesc, img, originalPrice, price);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssociatedStoreItem)) {
                return false;
            }
            AssociatedStoreItem associatedStoreItem = (AssociatedStoreItem) other;
            return Intrinsics.areEqual(this.name, associatedStoreItem.name) && Intrinsics.areEqual(this.detailDesc, associatedStoreItem.detailDesc) && Intrinsics.areEqual(this.img, associatedStoreItem.img) && Intrinsics.areEqual(this.originalPrice, associatedStoreItem.originalPrice) && Intrinsics.areEqual(this.price, associatedStoreItem.price);
        }

        public int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.detailDesc;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.img;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.originalPrice;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.price;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AssociatedStoreItem(name=" + this.name + ", detailDesc=" + this.detailDesc + ", img=" + this.img + ", originalPrice=" + this.originalPrice + ", price=" + this.price + DinamicTokenizer.TokenRPR;
        }

        public AssociatedStoreItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.name = str;
            this.detailDesc = str2;
            this.img = str3;
            this.originalPrice = str4;
            this.price = str5;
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
        public final String getImg() {
            return this.img;
        }

        @Nullable
        public final String getOriginalPrice() {
            return this.originalPrice;
        }

        @Nullable
        public final String getPrice() {
            return this.price;
        }
    }
}
