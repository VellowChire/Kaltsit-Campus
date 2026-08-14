package com.tmall.campus.route.bean;

import androidx.annotation.Keep;
import com.baidu.mobads.sdk.api.ArticleInfo;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExtUserInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010/\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\nHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0095\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\u0006\u00109\u001a\u000204J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0012\"\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R$\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0012R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010\u0015R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006;"}, m86443d2 = {"Lcom/tmall/campus/route/bean/ExtUserInfo;", "Ljava/io/Serializable;", "uid", "", "nickname", "avatar", ArticleInfo.USER_SEX, "campus", "introduction", "labels", "", "socialAuthType", "followedStatus", "bizId", "vipInfo", "Lcom/tmall/campus/route/bean/VipInfo;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/route/bean/VipInfo;)V", "getAvatar", "()Ljava/lang/String;", "getBizId", "setBizId", "(Ljava/lang/String;)V", "getCampus", "getFollowedStatus", "setFollowedStatus", "getIntroduction", "getLabels", "()Ljava/util/List;", "setLabels", "(Ljava/util/List;)V", "getNickname", "getSex", "getSocialAuthType", "getUid", "setUid", "getVipInfo", "()Lcom/tmall/campus/route/bean/VipInfo;", "setVipInfo", "(Lcom/tmall/campus/route/bean/VipInfo;)V", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "isSocial", AtomString.ATOM_toString, "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ExtUserInfo implements Serializable {

    @Nullable
    private final String avatar;

    @Nullable
    private String bizId;

    @Nullable
    private final String campus;

    @Nullable
    private String followedStatus;

    @Nullable
    private final String introduction;

    @Nullable
    private List<String> labels;

    @Nullable
    private final String nickname;

    @Nullable
    private final String sex;

    @Nullable
    private final String socialAuthType;

    @Nullable
    private String uid;

    @Nullable
    private VipInfo vipInfo;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBizId() {
        return this.bizId;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final VipInfo getVipInfo() {
        return this.vipInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSex() {
        return this.sex;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCampus() {
        return this.campus;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIntroduction() {
        return this.introduction;
    }

    @Nullable
    public final List<String> component7() {
        return this.labels;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSocialAuthType() {
        return this.socialAuthType;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFollowedStatus() {
        return this.followedStatus;
    }

    @NotNull
    public final ExtUserInfo copy(@Nullable String uid, @Nullable String nickname, @Nullable String avatar, @Nullable String sex, @Nullable String campus, @Nullable String introduction, @Nullable List<String> labels, @Nullable String socialAuthType, @Nullable String followedStatus, @Nullable String bizId, @Nullable VipInfo vipInfo) {
        return new ExtUserInfo(uid, nickname, avatar, sex, campus, introduction, labels, socialAuthType, followedStatus, bizId, vipInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtUserInfo)) {
            return false;
        }
        ExtUserInfo extUserInfo = (ExtUserInfo) other;
        return Intrinsics.areEqual(this.uid, extUserInfo.uid) && Intrinsics.areEqual(this.nickname, extUserInfo.nickname) && Intrinsics.areEqual(this.avatar, extUserInfo.avatar) && Intrinsics.areEqual(this.sex, extUserInfo.sex) && Intrinsics.areEqual(this.campus, extUserInfo.campus) && Intrinsics.areEqual(this.introduction, extUserInfo.introduction) && Intrinsics.areEqual(this.labels, extUserInfo.labels) && Intrinsics.areEqual(this.socialAuthType, extUserInfo.socialAuthType) && Intrinsics.areEqual(this.followedStatus, extUserInfo.followedStatus) && Intrinsics.areEqual(this.bizId, extUserInfo.bizId) && Intrinsics.areEqual(this.vipInfo, extUserInfo.vipInfo);
    }

    public int hashCode() {
        String str = this.uid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nickname;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.avatar;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.sex;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.campus;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.introduction;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<String> list = this.labels;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str7 = this.socialAuthType;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.followedStatus;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.bizId;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        VipInfo vipInfo = this.vipInfo;
        return iHashCode10 + (vipInfo != null ? vipInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExtUserInfo(uid=" + this.uid + ", nickname=" + this.nickname + ", avatar=" + this.avatar + ", sex=" + this.sex + ", campus=" + this.campus + ", introduction=" + this.introduction + ", labels=" + this.labels + ", socialAuthType=" + this.socialAuthType + ", followedStatus=" + this.followedStatus + ", bizId=" + this.bizId + ", vipInfo=" + this.vipInfo + DinamicTokenizer.TokenRPR;
    }

    public ExtUserInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable List<String> list, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable VipInfo vipInfo) {
        this.uid = str;
        this.nickname = str2;
        this.avatar = str3;
        this.sex = str4;
        this.campus = str5;
        this.introduction = str6;
        this.labels = list;
        this.socialAuthType = str7;
        this.followedStatus = str8;
        this.bizId = str9;
        this.vipInfo = vipInfo;
    }

    @Nullable
    public final String getUid() {
        return this.uid;
    }

    public final void setUid(@Nullable String str) {
        this.uid = str;
    }

    @Nullable
    public final String getNickname() {
        return this.nickname;
    }

    @Nullable
    public final String getAvatar() {
        return this.avatar;
    }

    @Nullable
    public final String getSex() {
        return this.sex;
    }

    @Nullable
    public final String getCampus() {
        return this.campus;
    }

    @Nullable
    public final String getIntroduction() {
        return this.introduction;
    }

    @Nullable
    public final List<String> getLabels() {
        return this.labels;
    }

    public final void setLabels(@Nullable List<String> list) {
        this.labels = list;
    }

    @Nullable
    public final String getSocialAuthType() {
        return this.socialAuthType;
    }

    @Nullable
    public final String getFollowedStatus() {
        return this.followedStatus;
    }

    public final void setFollowedStatus(@Nullable String str) {
        this.followedStatus = str;
    }

    @Nullable
    public final String getBizId() {
        return this.bizId;
    }

    public final void setBizId(@Nullable String str) {
        this.bizId = str;
    }

    @Nullable
    public final VipInfo getVipInfo() {
        return this.vipInfo;
    }

    public final void setVipInfo(@Nullable VipInfo vipInfo) {
        this.vipInfo = vipInfo;
    }

    public final boolean isSocial() {
        String str = this.socialAuthType;
        return !(str == null || StringsKt__StringsJVMKt.isBlank(str));
    }
}
