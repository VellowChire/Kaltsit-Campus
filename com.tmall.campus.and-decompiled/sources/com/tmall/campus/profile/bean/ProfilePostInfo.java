package com.tmall.campus.profile.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.ainote.bean.AINoteItem;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfilePostInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001;B\u009f\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0005¢\u0006\u0002\u0010\u0015J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0013\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0005HÆ\u0003J\u0013\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003J\u0013\u0010+\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\nHÆ\u0003J½\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00052\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0012\b\u0002\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0005HÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\b\u00107\u001a\u0004\u0018\u00010\nJ\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\nHÖ\u0001R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0017R\u001b\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u001b\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u001b\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006<"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfilePostInfo;", "Ljava/io/Serializable;", "user", "Lcom/tmall/campus/ui/bean/PostUserInfo;", "posts", "", "Lcom/tmall/campus/ui/bean/PostInfo;", "notes", "Lcom/tmall/campus/ainote/bean/AINoteItem;", "isOneself", "", "postCount", "paidPostCount", "noteCount", "followCount", "fansCount", "postPraiseCount", "followedStatus", "pageCursor", "location", "Lcom/tmall/campus/profile/bean/ProfilePostInfo$ProfileLocationInfo;", "(Lcom/tmall/campus/ui/bean/PostUserInfo;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getFansCount", "()Ljava/lang/String;", "getFollowCount", "getFollowedStatus", "getLocation", "()Ljava/util/List;", "getNoteCount", "getNotes", "getPageCursor", "getPaidPostCount", "getPostCount", "getPostPraiseCount", "getPosts", "getUser", "()Lcom/tmall/campus/ui/bean/PostUserInfo;", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "getIsOneself", "hashCode", "", AtomString.ATOM_toString, "ProfileLocationInfo", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ProfilePostInfo implements Serializable {

    @Nullable
    private final String fansCount;

    @Nullable
    private final String followCount;

    @Nullable
    private final String followedStatus;

    @Nullable
    private final String isOneself;

    @Nullable
    private final List<ProfileLocationInfo> location;

    @Nullable
    private final String noteCount;

    @Nullable
    private final List<AINoteItem> notes;

    @Nullable
    private final String pageCursor;

    @Nullable
    private final String paidPostCount;

    @Nullable
    private final String postCount;

    @Nullable
    private final String postPraiseCount;

    @Nullable
    private final List<PostInfo> posts;

    @Nullable
    private final PostUserInfo user;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PostUserInfo getUser() {
        return this.user;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPostPraiseCount() {
        return this.postPraiseCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFollowedStatus() {
        return this.followedStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPageCursor() {
        return this.pageCursor;
    }

    @Nullable
    public final List<ProfileLocationInfo> component13() {
        return this.location;
    }

    @Nullable
    public final List<PostInfo> component2() {
        return this.posts;
    }

    @Nullable
    public final List<AINoteItem> component3() {
        return this.notes;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIsOneself() {
        return this.isOneself;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPostCount() {
        return this.postCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPaidPostCount() {
        return this.paidPostCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNoteCount() {
        return this.noteCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFollowCount() {
        return this.followCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFansCount() {
        return this.fansCount;
    }

    @NotNull
    public final ProfilePostInfo copy(@Nullable PostUserInfo user, @Nullable List<PostInfo> posts, @Nullable List<AINoteItem> notes, @Nullable String isOneself, @Nullable String postCount, @Nullable String paidPostCount, @Nullable String noteCount, @Nullable String followCount, @Nullable String fansCount, @Nullable String postPraiseCount, @Nullable String followedStatus, @Nullable String pageCursor, @Nullable List<ProfileLocationInfo> location) {
        return new ProfilePostInfo(user, posts, notes, isOneself, postCount, paidPostCount, noteCount, followCount, fansCount, postPraiseCount, followedStatus, pageCursor, location);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfilePostInfo)) {
            return false;
        }
        ProfilePostInfo profilePostInfo = (ProfilePostInfo) other;
        return Intrinsics.areEqual(this.user, profilePostInfo.user) && Intrinsics.areEqual(this.posts, profilePostInfo.posts) && Intrinsics.areEqual(this.notes, profilePostInfo.notes) && Intrinsics.areEqual(this.isOneself, profilePostInfo.isOneself) && Intrinsics.areEqual(this.postCount, profilePostInfo.postCount) && Intrinsics.areEqual(this.paidPostCount, profilePostInfo.paidPostCount) && Intrinsics.areEqual(this.noteCount, profilePostInfo.noteCount) && Intrinsics.areEqual(this.followCount, profilePostInfo.followCount) && Intrinsics.areEqual(this.fansCount, profilePostInfo.fansCount) && Intrinsics.areEqual(this.postPraiseCount, profilePostInfo.postPraiseCount) && Intrinsics.areEqual(this.followedStatus, profilePostInfo.followedStatus) && Intrinsics.areEqual(this.pageCursor, profilePostInfo.pageCursor) && Intrinsics.areEqual(this.location, profilePostInfo.location);
    }

    public int hashCode() {
        PostUserInfo postUserInfo = this.user;
        int iHashCode = (postUserInfo == null ? 0 : postUserInfo.hashCode()) * 31;
        List<PostInfo> list = this.posts;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<AINoteItem> list2 = this.notes;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.isOneself;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.postCount;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.paidPostCount;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.noteCount;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.followCount;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.fansCount;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.postPraiseCount;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.followedStatus;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.pageCursor;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List<ProfileLocationInfo> list3 = this.location;
        return iHashCode12 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProfilePostInfo(user=" + this.user + ", posts=" + this.posts + ", notes=" + this.notes + ", isOneself=" + this.isOneself + ", postCount=" + this.postCount + ", paidPostCount=" + this.paidPostCount + ", noteCount=" + this.noteCount + ", followCount=" + this.followCount + ", fansCount=" + this.fansCount + ", postPraiseCount=" + this.postPraiseCount + ", followedStatus=" + this.followedStatus + ", pageCursor=" + this.pageCursor + ", location=" + this.location + DinamicTokenizer.TokenRPR;
    }

    public ProfilePostInfo(@Nullable PostUserInfo postUserInfo, @Nullable List<PostInfo> list, @Nullable List<AINoteItem> list2, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable List<ProfileLocationInfo> list3) {
        this.user = postUserInfo;
        this.posts = list;
        this.notes = list2;
        this.isOneself = str;
        this.postCount = str2;
        this.paidPostCount = str3;
        this.noteCount = str4;
        this.followCount = str5;
        this.fansCount = str6;
        this.postPraiseCount = str7;
        this.followedStatus = str8;
        this.pageCursor = str9;
        this.location = list3;
    }

    @Nullable
    public final PostUserInfo getUser() {
        return this.user;
    }

    @Nullable
    public final List<PostInfo> getPosts() {
        return this.posts;
    }

    @Nullable
    public final List<AINoteItem> getNotes() {
        return this.notes;
    }

    @Nullable
    public final String isOneself() {
        return this.isOneself;
    }

    @Nullable
    public final String getPostCount() {
        return this.postCount;
    }

    @Nullable
    public final String getPaidPostCount() {
        return this.paidPostCount;
    }

    @Nullable
    public final String getNoteCount() {
        return this.noteCount;
    }

    @Nullable
    public final String getFollowCount() {
        return this.followCount;
    }

    @Nullable
    public final String getFansCount() {
        return this.fansCount;
    }

    @Nullable
    public final String getPostPraiseCount() {
        return this.postPraiseCount;
    }

    @Nullable
    public final String getFollowedStatus() {
        return this.followedStatus;
    }

    @Nullable
    public final String getPageCursor() {
        return this.pageCursor;
    }

    @Nullable
    public final List<ProfileLocationInfo> getLocation() {
        return this.location;
    }

    @Nullable
    public final String getIsOneself() {
        return this.isOneself;
    }

    /* JADX INFO: compiled from: ProfilePostInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\b\"\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\b¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfilePostInfo$ProfileLocationInfo;", "Ljava/io/Serializable;", "locationName", "", "tabType", "postCount", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLocationName", "()Ljava/lang/String;", "getPostCount", "setPostCount", "(Ljava/lang/String;)V", "getTabType", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ProfileLocationInfo implements Serializable {

        @Nullable
        private final String locationName;

        @Nullable
        private String postCount;

        @Nullable
        private final String tabType;

        public static /* synthetic */ ProfileLocationInfo copy$default(ProfileLocationInfo profileLocationInfo, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = profileLocationInfo.locationName;
            }
            if ((i & 2) != 0) {
                str2 = profileLocationInfo.tabType;
            }
            if ((i & 4) != 0) {
                str3 = profileLocationInfo.postCount;
            }
            return profileLocationInfo.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLocationName() {
            return this.locationName;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTabType() {
            return this.tabType;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPostCount() {
            return this.postCount;
        }

        @NotNull
        public final ProfileLocationInfo copy(@Nullable String locationName, @Nullable String tabType, @Nullable String postCount) {
            return new ProfileLocationInfo(locationName, tabType, postCount);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProfileLocationInfo)) {
                return false;
            }
            ProfileLocationInfo profileLocationInfo = (ProfileLocationInfo) other;
            return Intrinsics.areEqual(this.locationName, profileLocationInfo.locationName) && Intrinsics.areEqual(this.tabType, profileLocationInfo.tabType) && Intrinsics.areEqual(this.postCount, profileLocationInfo.postCount);
        }

        public int hashCode() {
            String str = this.locationName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.tabType;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.postCount;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ProfileLocationInfo(locationName=" + this.locationName + ", tabType=" + this.tabType + ", postCount=" + this.postCount + DinamicTokenizer.TokenRPR;
        }

        public ProfileLocationInfo(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.locationName = str;
            this.tabType = str2;
            this.postCount = str3;
        }

        @Nullable
        public final String getLocationName() {
            return this.locationName;
        }

        @Nullable
        public final String getTabType() {
            return this.tabType;
        }

        @Nullable
        public final String getPostCount() {
            return this.postCount;
        }

        public final void setPostCount(@Nullable String str) {
            this.postCount = str;
        }
    }
}
