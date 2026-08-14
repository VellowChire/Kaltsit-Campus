package com.tmall.campus.community.message.bean;

import androidx.annotation.Keep;
import com.baidu.mobads.sdk.api.ArticleInfo;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FollowMessageInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0002\b,\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u00ad\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u0010\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0013\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0010HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003JÖ\u0001\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010;J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\u0003HÖ\u0001J\t\u0010@\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u001b\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b&\u0010\u0017R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001aR\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b)\u0010\u0017¨\u0006A"}, m86443d2 = {"Lcom/tmall/campus/community/message/bean/FollowMessageInfo;", "", "age", "", "authStatus", "", "avatarUrl", "backgroundImage", "campusDepartmentName", "campusName", "campusNickName", "followedStatus", "followedUpdateTime", "id", "introduction", "personalityLabels", "", ArticleInfo.USER_SEX, "socialAuthStatus", "socialAuthType", "status", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getAge", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAuthStatus", "()Ljava/lang/String;", "getAvatarUrl", "getBackgroundImage", "getCampusDepartmentName", "getCampusName", "getCampusNickName", "getFollowedStatus", "getFollowedUpdateTime", "getId", "getIntroduction", "getPersonalityLabels", "()Ljava/util/List;", "getSex", "getSocialAuthStatus", "getSocialAuthType", "getStatus", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tmall/campus/community/message/bean/FollowMessageInfo;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class FollowMessageInfo {

    @Nullable
    private final Integer age;

    @Nullable
    private final String authStatus;

    @Nullable
    private final String avatarUrl;

    @Nullable
    private final String backgroundImage;

    @Nullable
    private final String campusDepartmentName;

    @Nullable
    private final String campusName;

    @Nullable
    private final String campusNickName;

    @Nullable
    private final String followedStatus;

    @Nullable
    private final String followedUpdateTime;

    @Nullable
    private final String id;

    @Nullable
    private final String introduction;

    @Nullable
    private final List<String> personalityLabels;

    @Nullable
    private final Integer sex;

    @Nullable
    private final String socialAuthStatus;

    @Nullable
    private final String socialAuthType;

    @Nullable
    private final Integer status;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getAge() {
        return this.age;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getIntroduction() {
        return this.introduction;
    }

    @Nullable
    public final List<String> component12() {
        return this.personalityLabels;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getSex() {
        return this.sex;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSocialAuthStatus() {
        return this.socialAuthStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getSocialAuthType() {
        return this.socialAuthType;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAuthStatus() {
        return this.authStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCampusDepartmentName() {
        return this.campusDepartmentName;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCampusName() {
        return this.campusName;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCampusNickName() {
        return this.campusNickName;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFollowedStatus() {
        return this.followedStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFollowedUpdateTime() {
        return this.followedUpdateTime;
    }

    @NotNull
    public final FollowMessageInfo copy(@Nullable Integer age, @Nullable String authStatus, @Nullable String avatarUrl, @Nullable String backgroundImage, @Nullable String campusDepartmentName, @Nullable String campusName, @Nullable String campusNickName, @Nullable String followedStatus, @Nullable String followedUpdateTime, @Nullable String id, @Nullable String introduction, @Nullable List<String> personalityLabels, @Nullable Integer sex, @Nullable String socialAuthStatus, @Nullable String socialAuthType, @Nullable Integer status) {
        return new FollowMessageInfo(age, authStatus, avatarUrl, backgroundImage, campusDepartmentName, campusName, campusNickName, followedStatus, followedUpdateTime, id, introduction, personalityLabels, sex, socialAuthStatus, socialAuthType, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FollowMessageInfo)) {
            return false;
        }
        FollowMessageInfo followMessageInfo = (FollowMessageInfo) other;
        return Intrinsics.areEqual(this.age, followMessageInfo.age) && Intrinsics.areEqual(this.authStatus, followMessageInfo.authStatus) && Intrinsics.areEqual(this.avatarUrl, followMessageInfo.avatarUrl) && Intrinsics.areEqual(this.backgroundImage, followMessageInfo.backgroundImage) && Intrinsics.areEqual(this.campusDepartmentName, followMessageInfo.campusDepartmentName) && Intrinsics.areEqual(this.campusName, followMessageInfo.campusName) && Intrinsics.areEqual(this.campusNickName, followMessageInfo.campusNickName) && Intrinsics.areEqual(this.followedStatus, followMessageInfo.followedStatus) && Intrinsics.areEqual(this.followedUpdateTime, followMessageInfo.followedUpdateTime) && Intrinsics.areEqual(this.id, followMessageInfo.id) && Intrinsics.areEqual(this.introduction, followMessageInfo.introduction) && Intrinsics.areEqual(this.personalityLabels, followMessageInfo.personalityLabels) && Intrinsics.areEqual(this.sex, followMessageInfo.sex) && Intrinsics.areEqual(this.socialAuthStatus, followMessageInfo.socialAuthStatus) && Intrinsics.areEqual(this.socialAuthType, followMessageInfo.socialAuthType) && Intrinsics.areEqual(this.status, followMessageInfo.status);
    }

    public int hashCode() {
        Integer num = this.age;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.authStatus;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.avatarUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundImage;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.campusDepartmentName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.campusName;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.campusNickName;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.followedStatus;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.followedUpdateTime;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.id;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.introduction;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        List<String> list = this.personalityLabels;
        int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.sex;
        int iHashCode13 = (iHashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str11 = this.socialAuthStatus;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.socialAuthType;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Integer num3 = this.status;
        return iHashCode15 + (num3 != null ? num3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FollowMessageInfo(age=" + this.age + ", authStatus=" + this.authStatus + ", avatarUrl=" + this.avatarUrl + ", backgroundImage=" + this.backgroundImage + ", campusDepartmentName=" + this.campusDepartmentName + ", campusName=" + this.campusName + ", campusNickName=" + this.campusNickName + ", followedStatus=" + this.followedStatus + ", followedUpdateTime=" + this.followedUpdateTime + ", id=" + this.id + ", introduction=" + this.introduction + ", personalityLabels=" + this.personalityLabels + ", sex=" + this.sex + ", socialAuthStatus=" + this.socialAuthStatus + ", socialAuthType=" + this.socialAuthType + ", status=" + this.status + DinamicTokenizer.TokenRPR;
    }

    public FollowMessageInfo(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable List<String> list, @Nullable Integer num2, @Nullable String str11, @Nullable String str12, @Nullable Integer num3) {
        this.age = num;
        this.authStatus = str;
        this.avatarUrl = str2;
        this.backgroundImage = str3;
        this.campusDepartmentName = str4;
        this.campusName = str5;
        this.campusNickName = str6;
        this.followedStatus = str7;
        this.followedUpdateTime = str8;
        this.id = str9;
        this.introduction = str10;
        this.personalityLabels = list;
        this.sex = num2;
        this.socialAuthStatus = str11;
        this.socialAuthType = str12;
        this.status = num3;
    }

    @Nullable
    public final Integer getAge() {
        return this.age;
    }

    @Nullable
    public final String getAuthStatus() {
        return this.authStatus;
    }

    @Nullable
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    @Nullable
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    @Nullable
    public final String getCampusDepartmentName() {
        return this.campusDepartmentName;
    }

    @Nullable
    public final String getCampusName() {
        return this.campusName;
    }

    @Nullable
    public final String getCampusNickName() {
        return this.campusNickName;
    }

    @Nullable
    public final String getFollowedStatus() {
        return this.followedStatus;
    }

    @Nullable
    public final String getFollowedUpdateTime() {
        return this.followedUpdateTime;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getIntroduction() {
        return this.introduction;
    }

    @Nullable
    public final List<String> getPersonalityLabels() {
        return this.personalityLabels;
    }

    @Nullable
    public final Integer getSex() {
        return this.sex;
    }

    @Nullable
    public final String getSocialAuthStatus() {
        return this.socialAuthStatus;
    }

    @Nullable
    public final String getSocialAuthType() {
        return this.socialAuthType;
    }

    @Nullable
    public final Integer getStatus() {
        return this.status;
    }
}
