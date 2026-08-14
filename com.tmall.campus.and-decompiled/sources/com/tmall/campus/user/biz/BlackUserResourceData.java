package com.tmall.campus.user.biz;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BlackUserResourceData.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u0017\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\t\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/user/biz/BlackUserResourceData;", "", "users", "", "Lcom/tmall/campus/user/biz/BlackUserResourceData$BlackUserInfo;", "(Ljava/util/List;)V", "getUsers", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "BlackUserInfo", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class BlackUserResourceData {

    @Nullable
    private final List<BlackUserInfo> users;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BlackUserResourceData copy$default(BlackUserResourceData blackUserResourceData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = blackUserResourceData.users;
        }
        return blackUserResourceData.copy(list);
    }

    @Nullable
    public final List<BlackUserInfo> component1() {
        return this.users;
    }

    @NotNull
    public final BlackUserResourceData copy(@Nullable List<BlackUserInfo> users) {
        return new BlackUserResourceData(users);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BlackUserResourceData) && Intrinsics.areEqual(this.users, ((BlackUserResourceData) other).users);
    }

    public int hashCode() {
        List<BlackUserInfo> list = this.users;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "BlackUserResourceData(users=" + this.users + DinamicTokenizer.TokenRPR;
    }

    public BlackUserResourceData(@Nullable List<BlackUserInfo> list) {
        this.users = list;
    }

    @Nullable
    public final List<BlackUserInfo> getUsers() {
        return this.users;
    }

    /* JADX INFO: compiled from: BlackUserResourceData.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/user/biz/BlackUserResourceData$BlackUserInfo;", "", "blockHavanaId", "", "campusNickName", "avatarUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAvatarUrl", "()Ljava/lang/String;", "getBlockHavanaId", "getCampusNickName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class BlackUserInfo {

        @Nullable
        private final String avatarUrl;

        @Nullable
        private final String blockHavanaId;

        @Nullable
        private final String campusNickName;

        public static /* synthetic */ BlackUserInfo copy$default(BlackUserInfo blackUserInfo, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = blackUserInfo.blockHavanaId;
            }
            if ((i & 2) != 0) {
                str2 = blackUserInfo.campusNickName;
            }
            if ((i & 4) != 0) {
                str3 = blackUserInfo.avatarUrl;
            }
            return blackUserInfo.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBlockHavanaId() {
            return this.blockHavanaId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCampusNickName() {
            return this.campusNickName;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAvatarUrl() {
            return this.avatarUrl;
        }

        @NotNull
        public final BlackUserInfo copy(@Nullable String blockHavanaId, @Nullable String campusNickName, @Nullable String avatarUrl) {
            return new BlackUserInfo(blockHavanaId, campusNickName, avatarUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BlackUserInfo)) {
                return false;
            }
            BlackUserInfo blackUserInfo = (BlackUserInfo) other;
            return Intrinsics.areEqual(this.blockHavanaId, blackUserInfo.blockHavanaId) && Intrinsics.areEqual(this.campusNickName, blackUserInfo.campusNickName) && Intrinsics.areEqual(this.avatarUrl, blackUserInfo.avatarUrl);
        }

        public int hashCode() {
            String str = this.blockHavanaId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.campusNickName;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.avatarUrl;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BlackUserInfo(blockHavanaId=" + this.blockHavanaId + ", campusNickName=" + this.campusNickName + ", avatarUrl=" + this.avatarUrl + DinamicTokenizer.TokenRPR;
        }

        public BlackUserInfo(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.blockHavanaId = str;
            this.campusNickName = str2;
            this.avatarUrl = str3;
        }

        @Nullable
        public final String getBlockHavanaId() {
            return this.blockHavanaId;
        }

        @Nullable
        public final String getCampusNickName() {
            return this.campusNickName;
        }

        @Nullable
        public final String getAvatarUrl() {
            return this.avatarUrl;
        }
    }
}
