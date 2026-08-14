package com.tmall.campus.p1499ui.bean;

import androidx.annotation.Keep;
import com.baidu.mobads.sdk.api.ArticleInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.p1574uc.webview.export.extension.UCExtension;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostUserInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002ghB\u0091\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010 J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÇ\u0002\u0010_\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010`\u001a\u00020a2\b\u0010b\u001a\u0004\u0018\u00010cHÖ\u0003J\t\u0010d\u001a\u00020eHÖ\u0001J\t\u0010f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\"R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\"R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\"R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\"\"\u0004\b+\u0010,R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\"\"\u0004\b.\u0010,R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\"\"\u0004\b0\u0010,R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\"R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\"R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\"\"\u0004\b3\u0010,R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\"R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\"\"\u0004\b8\u0010,R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\"R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\"R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\"R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\"R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\"R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\"¨\u0006i"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostUserInfo;", "Ljava/io/Serializable;", "id", "", "campusNickName", "avatarUrl", "authStatus", "campusName", "campusDepartmentName", "status", "activeBlocked", "passiveBlocked", "isForbidden", "personalityLabels", "", ArticleInfo.USER_SEX, "age", "introduction", "showBirthday", "isOneself", "backgroundImage", "socialAuthType", "socialAuthStatus", "recommendReason", "Lcom/tmall/campus/ui/bean/PostUserInfo$RecommendReason;", "followCount", "fansCount", "postPraiseCount", "followedStatus", "recommendTag", "Lcom/tmall/campus/ui/bean/PostUserInfo$RecommendTag;", "vipType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostUserInfo$RecommendReason;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostUserInfo$RecommendTag;Ljava/lang/String;)V", "getActiveBlocked", "()Ljava/lang/String;", "getAge", "getAuthStatus", "getAvatarUrl", "getBackgroundImage", "getCampusDepartmentName", "getCampusName", "getCampusNickName", "getFansCount", "setFansCount", "(Ljava/lang/String;)V", "getFollowCount", "setFollowCount", "getFollowedStatus", "setFollowedStatus", "getId", "getIntroduction", "setOneself", "getPassiveBlocked", "getPersonalityLabels", "()Ljava/util/List;", "getPostPraiseCount", "setPostPraiseCount", "getRecommendReason", "()Lcom/tmall/campus/ui/bean/PostUserInfo$RecommendReason;", "getRecommendTag", "()Lcom/tmall/campus/ui/bean/PostUserInfo$RecommendTag;", "setRecommendTag", "(Lcom/tmall/campus/ui/bean/PostUserInfo$RecommendTag;)V", "getSex", "getShowBirthday", "getSocialAuthStatus", "getSocialAuthType", "getStatus", "getVipType", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "RecommendReason", "RecommendTag", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PostUserInfo implements Serializable {

    @Nullable
    private final String activeBlocked;

    @Nullable
    private final String age;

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
    private String fansCount;

    @Nullable
    private String followCount;

    @Nullable
    private String followedStatus;

    @Nullable
    private final String id;

    @Nullable
    private final String introduction;

    @Nullable
    private final String isForbidden;

    @Nullable
    private String isOneself;

    @Nullable
    private final String passiveBlocked;

    @Nullable
    private final List<String> personalityLabels;

    @Nullable
    private String postPraiseCount;

    @Nullable
    private final RecommendReason recommendReason;

    @Nullable
    private RecommendTag recommendTag;

    @Nullable
    private final String sex;

    @Nullable
    private final String showBirthday;

    @Nullable
    private final String socialAuthStatus;

    @Nullable
    private final String socialAuthType;

    @Nullable
    private final String status;

    @Nullable
    private final String vipType;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getIsForbidden() {
        return this.isForbidden;
    }

    @Nullable
    public final List<String> component11() {
        return this.personalityLabels;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSex() {
        return this.sex;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getAge() {
        return this.age;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getIntroduction() {
        return this.introduction;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getShowBirthday() {
        return this.showBirthday;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getIsOneself() {
        return this.isOneself;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getSocialAuthType() {
        return this.socialAuthType;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getSocialAuthStatus() {
        return this.socialAuthStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCampusNickName() {
        return this.campusNickName;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final RecommendReason getRecommendReason() {
        return this.recommendReason;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getFollowCount() {
        return this.followCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getFansCount() {
        return this.fansCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getPostPraiseCount() {
        return this.postPraiseCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getFollowedStatus() {
        return this.followedStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final RecommendTag getRecommendTag() {
        return this.recommendTag;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getVipType() {
        return this.vipType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAuthStatus() {
        return this.authStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCampusName() {
        return this.campusName;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCampusDepartmentName() {
        return this.campusDepartmentName;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getActiveBlocked() {
        return this.activeBlocked;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPassiveBlocked() {
        return this.passiveBlocked;
    }

    @NotNull
    public final PostUserInfo copy(@Nullable String id, @Nullable String campusNickName, @Nullable String avatarUrl, @Nullable String authStatus, @Nullable String campusName, @Nullable String campusDepartmentName, @Nullable String status, @Nullable String activeBlocked, @Nullable String passiveBlocked, @Nullable String isForbidden, @Nullable List<String> personalityLabels, @Nullable String sex, @Nullable String age, @Nullable String introduction, @Nullable String showBirthday, @Nullable String isOneself, @Nullable String backgroundImage, @Nullable String socialAuthType, @Nullable String socialAuthStatus, @Nullable RecommendReason recommendReason, @Nullable String followCount, @Nullable String fansCount, @Nullable String postPraiseCount, @Nullable String followedStatus, @Nullable RecommendTag recommendTag, @Nullable String vipType) {
        return new PostUserInfo(id, campusNickName, avatarUrl, authStatus, campusName, campusDepartmentName, status, activeBlocked, passiveBlocked, isForbidden, personalityLabels, sex, age, introduction, showBirthday, isOneself, backgroundImage, socialAuthType, socialAuthStatus, recommendReason, followCount, fansCount, postPraiseCount, followedStatus, recommendTag, vipType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostUserInfo)) {
            return false;
        }
        PostUserInfo postUserInfo = (PostUserInfo) other;
        return Intrinsics.areEqual(this.id, postUserInfo.id) && Intrinsics.areEqual(this.campusNickName, postUserInfo.campusNickName) && Intrinsics.areEqual(this.avatarUrl, postUserInfo.avatarUrl) && Intrinsics.areEqual(this.authStatus, postUserInfo.authStatus) && Intrinsics.areEqual(this.campusName, postUserInfo.campusName) && Intrinsics.areEqual(this.campusDepartmentName, postUserInfo.campusDepartmentName) && Intrinsics.areEqual(this.status, postUserInfo.status) && Intrinsics.areEqual(this.activeBlocked, postUserInfo.activeBlocked) && Intrinsics.areEqual(this.passiveBlocked, postUserInfo.passiveBlocked) && Intrinsics.areEqual(this.isForbidden, postUserInfo.isForbidden) && Intrinsics.areEqual(this.personalityLabels, postUserInfo.personalityLabels) && Intrinsics.areEqual(this.sex, postUserInfo.sex) && Intrinsics.areEqual(this.age, postUserInfo.age) && Intrinsics.areEqual(this.introduction, postUserInfo.introduction) && Intrinsics.areEqual(this.showBirthday, postUserInfo.showBirthday) && Intrinsics.areEqual(this.isOneself, postUserInfo.isOneself) && Intrinsics.areEqual(this.backgroundImage, postUserInfo.backgroundImage) && Intrinsics.areEqual(this.socialAuthType, postUserInfo.socialAuthType) && Intrinsics.areEqual(this.socialAuthStatus, postUserInfo.socialAuthStatus) && Intrinsics.areEqual(this.recommendReason, postUserInfo.recommendReason) && Intrinsics.areEqual(this.followCount, postUserInfo.followCount) && Intrinsics.areEqual(this.fansCount, postUserInfo.fansCount) && Intrinsics.areEqual(this.postPraiseCount, postUserInfo.postPraiseCount) && Intrinsics.areEqual(this.followedStatus, postUserInfo.followedStatus) && Intrinsics.areEqual(this.recommendTag, postUserInfo.recommendTag) && Intrinsics.areEqual(this.vipType, postUserInfo.vipType);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.campusNickName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.avatarUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.authStatus;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.campusName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.campusDepartmentName;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.status;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.activeBlocked;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.passiveBlocked;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.isForbidden;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        List<String> list = this.personalityLabels;
        int iHashCode11 = (iHashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        String str11 = this.sex;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.age;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.introduction;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.showBirthday;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.isOneself;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.backgroundImage;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.socialAuthType;
        int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.socialAuthStatus;
        int iHashCode19 = (iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31;
        RecommendReason recommendReason = this.recommendReason;
        int iHashCode20 = (iHashCode19 + (recommendReason == null ? 0 : recommendReason.hashCode())) * 31;
        String str19 = this.followCount;
        int iHashCode21 = (iHashCode20 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.fansCount;
        int iHashCode22 = (iHashCode21 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.postPraiseCount;
        int iHashCode23 = (iHashCode22 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.followedStatus;
        int iHashCode24 = (iHashCode23 + (str22 == null ? 0 : str22.hashCode())) * 31;
        RecommendTag recommendTag = this.recommendTag;
        int iHashCode25 = (iHashCode24 + (recommendTag == null ? 0 : recommendTag.hashCode())) * 31;
        String str23 = this.vipType;
        return iHashCode25 + (str23 != null ? str23.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PostUserInfo(id=" + this.id + ", campusNickName=" + this.campusNickName + ", avatarUrl=" + this.avatarUrl + ", authStatus=" + this.authStatus + ", campusName=" + this.campusName + ", campusDepartmentName=" + this.campusDepartmentName + ", status=" + this.status + ", activeBlocked=" + this.activeBlocked + ", passiveBlocked=" + this.passiveBlocked + ", isForbidden=" + this.isForbidden + ", personalityLabels=" + this.personalityLabels + ", sex=" + this.sex + ", age=" + this.age + ", introduction=" + this.introduction + ", showBirthday=" + this.showBirthday + ", isOneself=" + this.isOneself + ", backgroundImage=" + this.backgroundImage + ", socialAuthType=" + this.socialAuthType + ", socialAuthStatus=" + this.socialAuthStatus + ", recommendReason=" + this.recommendReason + ", followCount=" + this.followCount + ", fansCount=" + this.fansCount + ", postPraiseCount=" + this.postPraiseCount + ", followedStatus=" + this.followedStatus + ", recommendTag=" + this.recommendTag + ", vipType=" + this.vipType + DinamicTokenizer.TokenRPR;
    }

    public PostUserInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable List<String> list, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable RecommendReason recommendReason, @Nullable String str19, @Nullable String str20, @Nullable String str21, @Nullable String str22, @Nullable RecommendTag recommendTag, @Nullable String str23) {
        this.id = str;
        this.campusNickName = str2;
        this.avatarUrl = str3;
        this.authStatus = str4;
        this.campusName = str5;
        this.campusDepartmentName = str6;
        this.status = str7;
        this.activeBlocked = str8;
        this.passiveBlocked = str9;
        this.isForbidden = str10;
        this.personalityLabels = list;
        this.sex = str11;
        this.age = str12;
        this.introduction = str13;
        this.showBirthday = str14;
        this.isOneself = str15;
        this.backgroundImage = str16;
        this.socialAuthType = str17;
        this.socialAuthStatus = str18;
        this.recommendReason = recommendReason;
        this.followCount = str19;
        this.fansCount = str20;
        this.postPraiseCount = str21;
        this.followedStatus = str22;
        this.recommendTag = recommendTag;
        this.vipType = str23;
    }

    public /* synthetic */ PostUserInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List list, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, RecommendReason recommendReason, String str19, String str20, String str21, String str22, RecommendTag recommendTag, String str23, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, list, str11, str12, str13, str14, str15, str16, str17, str18, recommendReason, str19, str20, str21, str22, recommendTag, (i & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? null : str23);
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getCampusNickName() {
        return this.campusNickName;
    }

    @Nullable
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    @Nullable
    public final String getAuthStatus() {
        return this.authStatus;
    }

    @Nullable
    public final String getCampusName() {
        return this.campusName;
    }

    @Nullable
    public final String getCampusDepartmentName() {
        return this.campusDepartmentName;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final String getActiveBlocked() {
        return this.activeBlocked;
    }

    @Nullable
    public final String getPassiveBlocked() {
        return this.passiveBlocked;
    }

    @Nullable
    public final String isForbidden() {
        return this.isForbidden;
    }

    @Nullable
    public final List<String> getPersonalityLabels() {
        return this.personalityLabels;
    }

    @Nullable
    public final String getSex() {
        return this.sex;
    }

    @Nullable
    public final String getAge() {
        return this.age;
    }

    @Nullable
    public final String getIntroduction() {
        return this.introduction;
    }

    @Nullable
    public final String getShowBirthday() {
        return this.showBirthday;
    }

    @Nullable
    public final String isOneself() {
        return this.isOneself;
    }

    public final void setOneself(@Nullable String str) {
        this.isOneself = str;
    }

    @Nullable
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    @Nullable
    public final String getSocialAuthType() {
        return this.socialAuthType;
    }

    @Nullable
    public final String getSocialAuthStatus() {
        return this.socialAuthStatus;
    }

    @Nullable
    public final RecommendReason getRecommendReason() {
        return this.recommendReason;
    }

    @Nullable
    public final String getFollowCount() {
        return this.followCount;
    }

    public final void setFollowCount(@Nullable String str) {
        this.followCount = str;
    }

    @Nullable
    public final String getFansCount() {
        return this.fansCount;
    }

    public final void setFansCount(@Nullable String str) {
        this.fansCount = str;
    }

    @Nullable
    public final String getPostPraiseCount() {
        return this.postPraiseCount;
    }

    public final void setPostPraiseCount(@Nullable String str) {
        this.postPraiseCount = str;
    }

    @Nullable
    public final String getFollowedStatus() {
        return this.followedStatus;
    }

    public final void setFollowedStatus(@Nullable String str) {
        this.followedStatus = str;
    }

    @Nullable
    public final RecommendTag getRecommendTag() {
        return this.recommendTag;
    }

    public final void setRecommendTag(@Nullable RecommendTag recommendTag) {
        this.recommendTag = recommendTag;
    }

    @Nullable
    public final String getVipType() {
        return this.vipType;
    }

    /* JADX INFO: compiled from: PostUserInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostUserInfo$RecommendReason;", "Ljava/io/Serializable;", "name", "", "type", "desc", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDesc", "()Ljava/lang/String;", "getName", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class RecommendReason implements Serializable {

        @Nullable
        private final String desc;

        @Nullable
        private final String name;

        @Nullable
        private final String type;

        public static /* synthetic */ RecommendReason copy$default(RecommendReason recommendReason, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = recommendReason.name;
            }
            if ((i & 2) != 0) {
                str2 = recommendReason.type;
            }
            if ((i & 4) != 0) {
                str3 = recommendReason.desc;
            }
            return recommendReason.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        @NotNull
        public final RecommendReason copy(@Nullable String name, @Nullable String type, @Nullable String desc) {
            return new RecommendReason(name, type, desc);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecommendReason)) {
                return false;
            }
            RecommendReason recommendReason = (RecommendReason) other;
            return Intrinsics.areEqual(this.name, recommendReason.name) && Intrinsics.areEqual(this.type, recommendReason.type) && Intrinsics.areEqual(this.desc, recommendReason.desc);
        }

        public int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.type;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.desc;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RecommendReason(name=" + this.name + ", type=" + this.type + ", desc=" + this.desc + DinamicTokenizer.TokenRPR;
        }

        public RecommendReason(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.name = str;
            this.type = str2;
            this.desc = str3;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final String getDesc() {
            return this.desc;
        }
    }

    /* JADX INFO: compiled from: PostUserInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostUserInfo$RecommendTag;", "Ljava/io/Serializable;", "color", "", RemoteMessageConst.Notification.ICON, "tag", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getColor", "()Ljava/lang/String;", "getIcon", "getTag", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class RecommendTag implements Serializable {

        @Nullable
        private final String color;

        @Nullable
        private final String icon;

        @Nullable
        private final String tag;

        public static /* synthetic */ RecommendTag copy$default(RecommendTag recommendTag, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = recommendTag.color;
            }
            if ((i & 2) != 0) {
                str2 = recommendTag.icon;
            }
            if ((i & 4) != 0) {
                str3 = recommendTag.tag;
            }
            return recommendTag.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getColor() {
            return this.color;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        @NotNull
        public final RecommendTag copy(@Nullable String color, @Nullable String icon, @Nullable String tag) {
            return new RecommendTag(color, icon, tag);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecommendTag)) {
                return false;
            }
            RecommendTag recommendTag = (RecommendTag) other;
            return Intrinsics.areEqual(this.color, recommendTag.color) && Intrinsics.areEqual(this.icon, recommendTag.icon) && Intrinsics.areEqual(this.tag, recommendTag.tag);
        }

        public int hashCode() {
            String str = this.color;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.icon;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.tag;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RecommendTag(color=" + this.color + ", icon=" + this.icon + ", tag=" + this.tag + DinamicTokenizer.TokenRPR;
        }

        public RecommendTag(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.color = str;
            this.icon = str2;
            this.tag = str3;
        }

        @Nullable
        public final String getColor() {
            return this.color;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getTag() {
            return this.tag;
        }
    }
}
