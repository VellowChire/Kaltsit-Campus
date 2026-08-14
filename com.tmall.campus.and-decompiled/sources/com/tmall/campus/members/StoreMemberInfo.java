package com.tmall.campus.members;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StoreMemberInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/members/StoreMemberInfo;", "", "paidMemberInfo", "Lcom/tmall/campus/members/StoreMemberInfo$PaidMemberInfo;", "storeInfo", "Lcom/tmall/campus/members/StoreMemberInfo$StoreInfo;", "(Lcom/tmall/campus/members/StoreMemberInfo$PaidMemberInfo;Lcom/tmall/campus/members/StoreMemberInfo$StoreInfo;)V", "getPaidMemberInfo", "()Lcom/tmall/campus/members/StoreMemberInfo$PaidMemberInfo;", "getStoreInfo", "()Lcom/tmall/campus/members/StoreMemberInfo$StoreInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "PaidMemberInfo", "StoreInfo", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class StoreMemberInfo {

    @Nullable
    private final PaidMemberInfo paidMemberInfo;

    @Nullable
    private final StoreInfo storeInfo;

    public static /* synthetic */ StoreMemberInfo copy$default(StoreMemberInfo storeMemberInfo, PaidMemberInfo paidMemberInfo, StoreInfo storeInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            paidMemberInfo = storeMemberInfo.paidMemberInfo;
        }
        if ((i & 2) != 0) {
            storeInfo = storeMemberInfo.storeInfo;
        }
        return storeMemberInfo.copy(paidMemberInfo, storeInfo);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PaidMemberInfo getPaidMemberInfo() {
        return this.paidMemberInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StoreInfo getStoreInfo() {
        return this.storeInfo;
    }

    @NotNull
    public final StoreMemberInfo copy(@Nullable PaidMemberInfo paidMemberInfo, @Nullable StoreInfo storeInfo) {
        return new StoreMemberInfo(paidMemberInfo, storeInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreMemberInfo)) {
            return false;
        }
        StoreMemberInfo storeMemberInfo = (StoreMemberInfo) other;
        return Intrinsics.areEqual(this.paidMemberInfo, storeMemberInfo.paidMemberInfo) && Intrinsics.areEqual(this.storeInfo, storeMemberInfo.storeInfo);
    }

    public int hashCode() {
        PaidMemberInfo paidMemberInfo = this.paidMemberInfo;
        int iHashCode = (paidMemberInfo == null ? 0 : paidMemberInfo.hashCode()) * 31;
        StoreInfo storeInfo = this.storeInfo;
        return iHashCode + (storeInfo != null ? storeInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StoreMemberInfo(paidMemberInfo=" + this.paidMemberInfo + ", storeInfo=" + this.storeInfo + DinamicTokenizer.TokenRPR;
    }

    public StoreMemberInfo(@Nullable PaidMemberInfo paidMemberInfo, @Nullable StoreInfo storeInfo) {
        this.paidMemberInfo = paidMemberInfo;
        this.storeInfo = storeInfo;
    }

    @Nullable
    public final PaidMemberInfo getPaidMemberInfo() {
        return this.paidMemberInfo;
    }

    @Nullable
    public final StoreInfo getStoreInfo() {
        return this.storeInfo;
    }

    /* JADX INFO: compiled from: StoreMemberInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/members/StoreMemberInfo$PaidMemberInfo;", "", "savedAmount", "", "openingTime", "expirationTime", "firstOpeningTime", "opening", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExpirationTime", "()Ljava/lang/String;", "getFirstOpeningTime", "getOpening", "getOpeningTime", "getSavedAmount", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class PaidMemberInfo {

        @Nullable
        private final String expirationTime;

        @Nullable
        private final String firstOpeningTime;

        @Nullable
        private final String opening;

        @Nullable
        private final String openingTime;

        @Nullable
        private final String savedAmount;

        public static /* synthetic */ PaidMemberInfo copy$default(PaidMemberInfo paidMemberInfo, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = paidMemberInfo.savedAmount;
            }
            if ((i & 2) != 0) {
                str2 = paidMemberInfo.openingTime;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = paidMemberInfo.expirationTime;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = paidMemberInfo.firstOpeningTime;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = paidMemberInfo.opening;
            }
            return paidMemberInfo.copy(str, str6, str7, str8, str5);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSavedAmount() {
            return this.savedAmount;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOpeningTime() {
            return this.openingTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getExpirationTime() {
            return this.expirationTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getFirstOpeningTime() {
            return this.firstOpeningTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getOpening() {
            return this.opening;
        }

        @NotNull
        public final PaidMemberInfo copy(@Nullable String savedAmount, @Nullable String openingTime, @Nullable String expirationTime, @Nullable String firstOpeningTime, @Nullable String opening) {
            return new PaidMemberInfo(savedAmount, openingTime, expirationTime, firstOpeningTime, opening);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaidMemberInfo)) {
                return false;
            }
            PaidMemberInfo paidMemberInfo = (PaidMemberInfo) other;
            return Intrinsics.areEqual(this.savedAmount, paidMemberInfo.savedAmount) && Intrinsics.areEqual(this.openingTime, paidMemberInfo.openingTime) && Intrinsics.areEqual(this.expirationTime, paidMemberInfo.expirationTime) && Intrinsics.areEqual(this.firstOpeningTime, paidMemberInfo.firstOpeningTime) && Intrinsics.areEqual(this.opening, paidMemberInfo.opening);
        }

        public int hashCode() {
            String str = this.savedAmount;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.openingTime;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.expirationTime;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.firstOpeningTime;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.opening;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PaidMemberInfo(savedAmount=" + this.savedAmount + ", openingTime=" + this.openingTime + ", expirationTime=" + this.expirationTime + ", firstOpeningTime=" + this.firstOpeningTime + ", opening=" + this.opening + DinamicTokenizer.TokenRPR;
        }

        public PaidMemberInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.savedAmount = str;
            this.openingTime = str2;
            this.expirationTime = str3;
            this.firstOpeningTime = str4;
            this.opening = str5;
        }

        @Nullable
        public final String getSavedAmount() {
            return this.savedAmount;
        }

        @Nullable
        public final String getOpeningTime() {
            return this.openingTime;
        }

        @Nullable
        public final String getExpirationTime() {
            return this.expirationTime;
        }

        @Nullable
        public final String getFirstOpeningTime() {
            return this.firstOpeningTime;
        }

        @Nullable
        public final String getOpening() {
            return this.opening;
        }
    }

    /* JADX INFO: compiled from: StoreMemberInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/members/StoreMemberInfo$StoreInfo;", "", "storeId", "", "jumpUrl", "storeName", "paidMemberStore", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getJumpUrl", "()Ljava/lang/String;", "getPaidMemberStore", "getStoreId", "getStoreName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class StoreInfo {

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String paidMemberStore;

        @Nullable
        private final String storeId;

        @Nullable
        private final String storeName;

        public static /* synthetic */ StoreInfo copy$default(StoreInfo storeInfo, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = storeInfo.storeId;
            }
            if ((i & 2) != 0) {
                str2 = storeInfo.jumpUrl;
            }
            if ((i & 4) != 0) {
                str3 = storeInfo.storeName;
            }
            if ((i & 8) != 0) {
                str4 = storeInfo.paidMemberStore;
            }
            return storeInfo.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStoreId() {
            return this.storeId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStoreName() {
            return this.storeName;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPaidMemberStore() {
            return this.paidMemberStore;
        }

        @NotNull
        public final StoreInfo copy(@Nullable String storeId, @Nullable String jumpUrl, @Nullable String storeName, @Nullable String paidMemberStore) {
            return new StoreInfo(storeId, jumpUrl, storeName, paidMemberStore);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StoreInfo)) {
                return false;
            }
            StoreInfo storeInfo = (StoreInfo) other;
            return Intrinsics.areEqual(this.storeId, storeInfo.storeId) && Intrinsics.areEqual(this.jumpUrl, storeInfo.jumpUrl) && Intrinsics.areEqual(this.storeName, storeInfo.storeName) && Intrinsics.areEqual(this.paidMemberStore, storeInfo.paidMemberStore);
        }

        public int hashCode() {
            String str = this.storeId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.jumpUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.storeName;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.paidMemberStore;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "StoreInfo(storeId=" + this.storeId + ", jumpUrl=" + this.jumpUrl + ", storeName=" + this.storeName + ", paidMemberStore=" + this.paidMemberStore + DinamicTokenizer.TokenRPR;
        }

        public StoreInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.storeId = str;
            this.jumpUrl = str2;
            this.storeName = str3;
            this.paidMemberStore = str4;
        }

        @Nullable
        public final String getStoreId() {
            return this.storeId;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final String getStoreName() {
            return this.storeName;
        }

        @Nullable
        public final String getPaidMemberStore() {
            return this.paidMemberStore;
        }
    }
}
