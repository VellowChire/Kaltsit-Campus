package com.tmall.campus.user.biz;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileKeysInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B)\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0013\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J1\u0010\f\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001b\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/user/biz/ProfileKeysInfo;", "", "profileItemList", "", "Lcom/tmall/campus/user/biz/ProfileKeysInfo$ProfileItemInfo;", "otherProfileItemList", "(Ljava/util/List;Ljava/util/List;)V", "getOtherProfileItemList", "()Ljava/util/List;", "getProfileItemList", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "ProfileItemInfo", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ProfileKeysInfo {

    @Nullable
    private final List<ProfileItemInfo> otherProfileItemList;

    @Nullable
    private final List<ProfileItemInfo> profileItemList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProfileKeysInfo copy$default(ProfileKeysInfo profileKeysInfo, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = profileKeysInfo.profileItemList;
        }
        if ((i & 2) != 0) {
            list2 = profileKeysInfo.otherProfileItemList;
        }
        return profileKeysInfo.copy(list, list2);
    }

    @Nullable
    public final List<ProfileItemInfo> component1() {
        return this.profileItemList;
    }

    @Nullable
    public final List<ProfileItemInfo> component2() {
        return this.otherProfileItemList;
    }

    @NotNull
    public final ProfileKeysInfo copy(@Nullable List<ProfileItemInfo> profileItemList, @Nullable List<ProfileItemInfo> otherProfileItemList) {
        return new ProfileKeysInfo(profileItemList, otherProfileItemList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileKeysInfo)) {
            return false;
        }
        ProfileKeysInfo profileKeysInfo = (ProfileKeysInfo) other;
        return Intrinsics.areEqual(this.profileItemList, profileKeysInfo.profileItemList) && Intrinsics.areEqual(this.otherProfileItemList, profileKeysInfo.otherProfileItemList);
    }

    public int hashCode() {
        List<ProfileItemInfo> list = this.profileItemList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<ProfileItemInfo> list2 = this.otherProfileItemList;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProfileKeysInfo(profileItemList=" + this.profileItemList + ", otherProfileItemList=" + this.otherProfileItemList + DinamicTokenizer.TokenRPR;
    }

    public ProfileKeysInfo(@Nullable List<ProfileItemInfo> list, @Nullable List<ProfileItemInfo> list2) {
        this.profileItemList = list;
        this.otherProfileItemList = list2;
    }

    @Nullable
    public final List<ProfileItemInfo> getProfileItemList() {
        return this.profileItemList;
    }

    @Nullable
    public final List<ProfileItemInfo> getOtherProfileItemList() {
        return this.otherProfileItemList;
    }

    /* JADX INFO: compiled from: ProfileKeysInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/user/biz/ProfileKeysInfo$ProfileItemInfo;", "", "profileId", "", "profileKey", "profileValue", "profileName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProfileId", "()Ljava/lang/String;", "getProfileKey", "getProfileName", "getProfileValue", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ProfileItemInfo {

        @Nullable
        private final String profileId;

        @Nullable
        private final String profileKey;

        @Nullable
        private final String profileName;

        @Nullable
        private final String profileValue;

        public static /* synthetic */ ProfileItemInfo copy$default(ProfileItemInfo profileItemInfo, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = profileItemInfo.profileId;
            }
            if ((i & 2) != 0) {
                str2 = profileItemInfo.profileKey;
            }
            if ((i & 4) != 0) {
                str3 = profileItemInfo.profileValue;
            }
            if ((i & 8) != 0) {
                str4 = profileItemInfo.profileName;
            }
            return profileItemInfo.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProfileId() {
            return this.profileId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProfileKey() {
            return this.profileKey;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getProfileValue() {
            return this.profileValue;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getProfileName() {
            return this.profileName;
        }

        @NotNull
        public final ProfileItemInfo copy(@Nullable String profileId, @Nullable String profileKey, @Nullable String profileValue, @Nullable String profileName) {
            return new ProfileItemInfo(profileId, profileKey, profileValue, profileName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProfileItemInfo)) {
                return false;
            }
            ProfileItemInfo profileItemInfo = (ProfileItemInfo) other;
            return Intrinsics.areEqual(this.profileId, profileItemInfo.profileId) && Intrinsics.areEqual(this.profileKey, profileItemInfo.profileKey) && Intrinsics.areEqual(this.profileValue, profileItemInfo.profileValue) && Intrinsics.areEqual(this.profileName, profileItemInfo.profileName);
        }

        public int hashCode() {
            String str = this.profileId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.profileKey;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.profileValue;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.profileName;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ProfileItemInfo(profileId=" + this.profileId + ", profileKey=" + this.profileKey + ", profileValue=" + this.profileValue + ", profileName=" + this.profileName + DinamicTokenizer.TokenRPR;
        }

        public ProfileItemInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.profileId = str;
            this.profileKey = str2;
            this.profileValue = str3;
            this.profileName = str4;
        }

        @Nullable
        public final String getProfileId() {
            return this.profileId;
        }

        @Nullable
        public final String getProfileKey() {
            return this.profileKey;
        }

        @Nullable
        public final String getProfileValue() {
            return this.profileValue;
        }

        @Nullable
        public final String getProfileName() {
            return this.profileName;
        }
    }
}
