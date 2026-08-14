package com.tmall.campus.user.biz;

import androidx.annotation.Keep;
import com.baidu.mobads.sdk.api.ArticleInfo;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.AdvertCacheDBModel;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.enums.AuthStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001:\u0006YZ[\\]^B·\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u000f\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010\u001fJ\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\t\u0010C\u001a\u00020\u000fHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010E\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010%J\u000b\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010P\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010)Jä\u0001\u0010Q\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u000f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÆ\u0001¢\u0006\u0002\u0010RJ\u0013\u0010S\u001a\u00020\u000f2\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010U\u001a\u00020VHÖ\u0001J\u0006\u0010W\u001a\u00020\u000fJ\t\u0010X\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010#R\u0011\u0010\u0016\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010,R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010#R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010#R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010#R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b8\u00105R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>¨\u0006_"}, m86443d2 = {"Lcom/tmall/campus/user/biz/UserInfo;", "", "socialInfo", "Lcom/tmall/campus/user/biz/UserInfo$SocialInfo;", "midNickName", "", "campusNickName", "phone", "realNameAuthentication", "Lcom/tmall/campus/user/biz/UserInfo$RealNameAuthentication;", "studentAuth", "Lcom/tmall/campus/user/biz/UserInfo$StudentAuth;", "seniorStudentAuth", "avatarUrl", "doHaveLogin", "", "weChatInfo", "Lcom/tmall/campus/user/biz/WechatInfo;", "taobaoInfo", "Lcom/tmall/campus/user/biz/TaobaoInfo;", "aliPayInfo", "Lcom/tmall/campus/user/biz/AliPayInfo;", "isLocalGenerate", "invitationCode", "bindInvitationTimeStamp", "", "openUserId", "vdInfo", "Lcom/tmall/campus/user/biz/UserInfo$VDInfo;", "memberInfo", "Lcom/tmall/campus/user/biz/UserInfo$MemberInfo;", "(Lcom/tmall/campus/user/biz/UserInfo$SocialInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/user/biz/UserInfo$RealNameAuthentication;Lcom/tmall/campus/user/biz/UserInfo$StudentAuth;Lcom/tmall/campus/user/biz/UserInfo$StudentAuth;Ljava/lang/String;Ljava/lang/Boolean;Lcom/tmall/campus/user/biz/WechatInfo;Lcom/tmall/campus/user/biz/TaobaoInfo;Lcom/tmall/campus/user/biz/AliPayInfo;ZLjava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/tmall/campus/user/biz/UserInfo$VDInfo;Lcom/tmall/campus/user/biz/UserInfo$MemberInfo;)V", "getAliPayInfo", "()Lcom/tmall/campus/user/biz/AliPayInfo;", "getAvatarUrl", "()Ljava/lang/String;", "getBindInvitationTimeStamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCampusNickName", "getDoHaveLogin", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getInvitationCode", "()Z", "getMemberInfo", "()Lcom/tmall/campus/user/biz/UserInfo$MemberInfo;", "getMidNickName", "getOpenUserId", "getPhone", "getRealNameAuthentication", "()Lcom/tmall/campus/user/biz/UserInfo$RealNameAuthentication;", "getSeniorStudentAuth", "()Lcom/tmall/campus/user/biz/UserInfo$StudentAuth;", "getSocialInfo", "()Lcom/tmall/campus/user/biz/UserInfo$SocialInfo;", "getStudentAuth", "getTaobaoInfo", "()Lcom/tmall/campus/user/biz/TaobaoInfo;", "getVdInfo", "()Lcom/tmall/campus/user/biz/UserInfo$VDInfo;", "getWeChatInfo", "()Lcom/tmall/campus/user/biz/WechatInfo;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/tmall/campus/user/biz/UserInfo$SocialInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/user/biz/UserInfo$RealNameAuthentication;Lcom/tmall/campus/user/biz/UserInfo$StudentAuth;Lcom/tmall/campus/user/biz/UserInfo$StudentAuth;Ljava/lang/String;Ljava/lang/Boolean;Lcom/tmall/campus/user/biz/WechatInfo;Lcom/tmall/campus/user/biz/TaobaoInfo;Lcom/tmall/campus/user/biz/AliPayInfo;ZLjava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/tmall/campus/user/biz/UserInfo$VDInfo;Lcom/tmall/campus/user/biz/UserInfo$MemberInfo;)Lcom/tmall/campus/user/biz/UserInfo;", "equals", "other", "hashCode", "", "isStudentOrSeniorAuthed", AtomString.ATOM_toString, "MemberInfo", "PersonalTag", "RealNameAuthentication", "SocialInfo", "StudentAuth", "VDInfo", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class UserInfo {

    @Nullable
    private final AliPayInfo aliPayInfo;

    @Nullable
    private final String avatarUrl;

    @Nullable
    private final Long bindInvitationTimeStamp;

    @Nullable
    private final String campusNickName;

    @Nullable
    private final Boolean doHaveLogin;

    @Nullable
    private final String invitationCode;
    private final boolean isLocalGenerate;

    @Nullable
    private final MemberInfo memberInfo;

    @Nullable
    private final String midNickName;

    @Nullable
    private final String openUserId;

    @Nullable
    private final String phone;

    @Nullable
    private final RealNameAuthentication realNameAuthentication;

    @Nullable
    private final StudentAuth seniorStudentAuth;

    @Nullable
    private final SocialInfo socialInfo;

    @Nullable
    private final StudentAuth studentAuth;

    @Nullable
    private final TaobaoInfo taobaoInfo;

    @Nullable
    private final VDInfo vdInfo;

    @Nullable
    private final WechatInfo weChatInfo;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SocialInfo getSocialInfo() {
        return this.socialInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final WechatInfo getWeChatInfo() {
        return this.weChatInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final TaobaoInfo getTaobaoInfo() {
        return this.taobaoInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final AliPayInfo getAliPayInfo() {
        return this.aliPayInfo;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsLocalGenerate() {
        return this.isLocalGenerate;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getInvitationCode() {
        return this.invitationCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Long getBindInvitationTimeStamp() {
        return this.bindInvitationTimeStamp;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getOpenUserId() {
        return this.openUserId;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final VDInfo getVdInfo() {
        return this.vdInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final MemberInfo getMemberInfo() {
        return this.memberInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMidNickName() {
        return this.midNickName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCampusNickName() {
        return this.campusNickName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RealNameAuthentication getRealNameAuthentication() {
        return this.realNameAuthentication;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final StudentAuth getStudentAuth() {
        return this.studentAuth;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final StudentAuth getSeniorStudentAuth() {
        return this.seniorStudentAuth;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getDoHaveLogin() {
        return this.doHaveLogin;
    }

    @NotNull
    public final UserInfo copy(@Nullable SocialInfo socialInfo, @Nullable String midNickName, @Nullable String campusNickName, @Nullable String phone, @Nullable RealNameAuthentication realNameAuthentication, @Nullable StudentAuth studentAuth, @Nullable StudentAuth seniorStudentAuth, @Nullable String avatarUrl, @Nullable Boolean doHaveLogin, @Nullable WechatInfo weChatInfo, @Nullable TaobaoInfo taobaoInfo, @Nullable AliPayInfo aliPayInfo, boolean isLocalGenerate, @Nullable String invitationCode, @Nullable Long bindInvitationTimeStamp, @Nullable String openUserId, @Nullable VDInfo vdInfo, @Nullable MemberInfo memberInfo) {
        return new UserInfo(socialInfo, midNickName, campusNickName, phone, realNameAuthentication, studentAuth, seniorStudentAuth, avatarUrl, doHaveLogin, weChatInfo, taobaoInfo, aliPayInfo, isLocalGenerate, invitationCode, bindInvitationTimeStamp, openUserId, vdInfo, memberInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInfo)) {
            return false;
        }
        UserInfo userInfo = (UserInfo) other;
        return Intrinsics.areEqual(this.socialInfo, userInfo.socialInfo) && Intrinsics.areEqual(this.midNickName, userInfo.midNickName) && Intrinsics.areEqual(this.campusNickName, userInfo.campusNickName) && Intrinsics.areEqual(this.phone, userInfo.phone) && Intrinsics.areEqual(this.realNameAuthentication, userInfo.realNameAuthentication) && Intrinsics.areEqual(this.studentAuth, userInfo.studentAuth) && Intrinsics.areEqual(this.seniorStudentAuth, userInfo.seniorStudentAuth) && Intrinsics.areEqual(this.avatarUrl, userInfo.avatarUrl) && Intrinsics.areEqual(this.doHaveLogin, userInfo.doHaveLogin) && Intrinsics.areEqual(this.weChatInfo, userInfo.weChatInfo) && Intrinsics.areEqual(this.taobaoInfo, userInfo.taobaoInfo) && Intrinsics.areEqual(this.aliPayInfo, userInfo.aliPayInfo) && this.isLocalGenerate == userInfo.isLocalGenerate && Intrinsics.areEqual(this.invitationCode, userInfo.invitationCode) && Intrinsics.areEqual(this.bindInvitationTimeStamp, userInfo.bindInvitationTimeStamp) && Intrinsics.areEqual(this.openUserId, userInfo.openUserId) && Intrinsics.areEqual(this.vdInfo, userInfo.vdInfo) && Intrinsics.areEqual(this.memberInfo, userInfo.memberInfo);
    }

    public int hashCode() {
        SocialInfo socialInfo = this.socialInfo;
        int iHashCode = (socialInfo == null ? 0 : socialInfo.hashCode()) * 31;
        String str = this.midNickName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.campusNickName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.phone;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        RealNameAuthentication realNameAuthentication = this.realNameAuthentication;
        int iHashCode5 = (iHashCode4 + (realNameAuthentication == null ? 0 : realNameAuthentication.hashCode())) * 31;
        StudentAuth studentAuth = this.studentAuth;
        int iHashCode6 = (iHashCode5 + (studentAuth == null ? 0 : studentAuth.hashCode())) * 31;
        StudentAuth studentAuth2 = this.seniorStudentAuth;
        int iHashCode7 = (iHashCode6 + (studentAuth2 == null ? 0 : studentAuth2.hashCode())) * 31;
        String str4 = this.avatarUrl;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.doHaveLogin;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        WechatInfo wechatInfo = this.weChatInfo;
        int iHashCode10 = (iHashCode9 + (wechatInfo == null ? 0 : wechatInfo.hashCode())) * 31;
        TaobaoInfo taobaoInfo = this.taobaoInfo;
        int iHashCode11 = (iHashCode10 + (taobaoInfo == null ? 0 : taobaoInfo.hashCode())) * 31;
        AliPayInfo aliPayInfo = this.aliPayInfo;
        int iHashCode12 = (((iHashCode11 + (aliPayInfo == null ? 0 : aliPayInfo.hashCode())) * 31) + Boolean.hashCode(this.isLocalGenerate)) * 31;
        String str5 = this.invitationCode;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l = this.bindInvitationTimeStamp;
        int iHashCode14 = (iHashCode13 + (l == null ? 0 : l.hashCode())) * 31;
        String str6 = this.openUserId;
        int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        VDInfo vDInfo = this.vdInfo;
        int iHashCode16 = (iHashCode15 + (vDInfo == null ? 0 : vDInfo.hashCode())) * 31;
        MemberInfo memberInfo = this.memberInfo;
        return iHashCode16 + (memberInfo != null ? memberInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UserInfo(socialInfo=" + this.socialInfo + ", midNickName=" + this.midNickName + ", campusNickName=" + this.campusNickName + ", phone=" + this.phone + ", realNameAuthentication=" + this.realNameAuthentication + ", studentAuth=" + this.studentAuth + ", seniorStudentAuth=" + this.seniorStudentAuth + ", avatarUrl=" + this.avatarUrl + ", doHaveLogin=" + this.doHaveLogin + ", weChatInfo=" + this.weChatInfo + ", taobaoInfo=" + this.taobaoInfo + ", aliPayInfo=" + this.aliPayInfo + ", isLocalGenerate=" + this.isLocalGenerate + ", invitationCode=" + this.invitationCode + ", bindInvitationTimeStamp=" + this.bindInvitationTimeStamp + ", openUserId=" + this.openUserId + ", vdInfo=" + this.vdInfo + ", memberInfo=" + this.memberInfo + DinamicTokenizer.TokenRPR;
    }

    public UserInfo(@Nullable SocialInfo socialInfo, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable RealNameAuthentication realNameAuthentication, @Nullable StudentAuth studentAuth, @Nullable StudentAuth studentAuth2, @Nullable String str4, @Nullable Boolean bool, @Nullable WechatInfo wechatInfo, @Nullable TaobaoInfo taobaoInfo, @Nullable AliPayInfo aliPayInfo, boolean z, @Nullable String str5, @Nullable Long l, @Nullable String str6, @Nullable VDInfo vDInfo, @Nullable MemberInfo memberInfo) {
        this.socialInfo = socialInfo;
        this.midNickName = str;
        this.campusNickName = str2;
        this.phone = str3;
        this.realNameAuthentication = realNameAuthentication;
        this.studentAuth = studentAuth;
        this.seniorStudentAuth = studentAuth2;
        this.avatarUrl = str4;
        this.doHaveLogin = bool;
        this.weChatInfo = wechatInfo;
        this.taobaoInfo = taobaoInfo;
        this.aliPayInfo = aliPayInfo;
        this.isLocalGenerate = z;
        this.invitationCode = str5;
        this.bindInvitationTimeStamp = l;
        this.openUserId = str6;
        this.vdInfo = vDInfo;
        this.memberInfo = memberInfo;
    }

    @Nullable
    public final SocialInfo getSocialInfo() {
        return this.socialInfo;
    }

    @Nullable
    public final String getMidNickName() {
        return this.midNickName;
    }

    @Nullable
    public final String getCampusNickName() {
        return this.campusNickName;
    }

    @Nullable
    public final String getPhone() {
        return this.phone;
    }

    @Nullable
    public final RealNameAuthentication getRealNameAuthentication() {
        return this.realNameAuthentication;
    }

    @Nullable
    public final StudentAuth getStudentAuth() {
        return this.studentAuth;
    }

    @Nullable
    public final StudentAuth getSeniorStudentAuth() {
        return this.seniorStudentAuth;
    }

    @Nullable
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    @Nullable
    public final Boolean getDoHaveLogin() {
        return this.doHaveLogin;
    }

    @Nullable
    public final WechatInfo getWeChatInfo() {
        return this.weChatInfo;
    }

    @Nullable
    public final TaobaoInfo getTaobaoInfo() {
        return this.taobaoInfo;
    }

    @Nullable
    public final AliPayInfo getAliPayInfo() {
        return this.aliPayInfo;
    }

    public final boolean isLocalGenerate() {
        return this.isLocalGenerate;
    }

    @Nullable
    public final String getInvitationCode() {
        return this.invitationCode;
    }

    @Nullable
    public final Long getBindInvitationTimeStamp() {
        return this.bindInvitationTimeStamp;
    }

    @Nullable
    public final String getOpenUserId() {
        return this.openUserId;
    }

    @Nullable
    public final VDInfo getVdInfo() {
        return this.vdInfo;
    }

    @Nullable
    public final MemberInfo getMemberInfo() {
        return this.memberInfo;
    }

    /* JADX INFO: compiled from: UserInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b,\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000fHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010$J\u0010\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010$J\u0010\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J²\u0001\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u00020\u00072\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u0005HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0019\"\u0004\b\u001e\u0010\u001fR\u001b\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\"\u0010\u0016R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010%\u001a\u0004\b&\u0010$R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019¨\u0006<"}, m86443d2 = {"Lcom/tmall/campus/user/biz/UserInfo$SocialInfo;", "", "encryptUserId", "", ArticleInfo.USER_SEX, "", "sexModified", "", "age", "birthday", "showBirthday", "departmentId", "departmentName", "introduction", "personalityTags", "", "Lcom/tmall/campus/user/biz/UserInfo$PersonalTag;", "isOneself", "socialAuthType", "socialAuthStatus", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAge", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBirthday", "()Ljava/lang/String;", "getDepartmentId", "getDepartmentName", "getEncryptUserId", "getIntroduction", "setOneself", "(Ljava/lang/String;)V", "getPersonalityTags", "()Ljava/util/List;", "getSex", "getSexModified", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getShowBirthday", "getSocialAuthStatus", "getSocialAuthType", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/user/biz/UserInfo$SocialInfo;", "equals", "other", "hashCode", AtomString.ATOM_toString, "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class SocialInfo {

        @Nullable
        private final Integer age;

        @Nullable
        private final String birthday;

        @Nullable
        private final Integer departmentId;

        @Nullable
        private final String departmentName;

        @Nullable
        private final String encryptUserId;

        @Nullable
        private final String introduction;

        @Nullable
        private String isOneself;

        @Nullable
        private final List<PersonalTag> personalityTags;

        @Nullable
        private final Integer sex;

        @Nullable
        private final Boolean sexModified;

        @Nullable
        private final Boolean showBirthday;

        @Nullable
        private final String socialAuthStatus;

        @Nullable
        private final String socialAuthType;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEncryptUserId() {
            return this.encryptUserId;
        }

        @Nullable
        public final List<PersonalTag> component10() {
            return this.personalityTags;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getIsOneself() {
            return this.isOneself;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getSocialAuthType() {
            return this.socialAuthType;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getSocialAuthStatus() {
            return this.socialAuthStatus;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getSex() {
            return this.sex;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getSexModified() {
            return this.sexModified;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getAge() {
            return this.age;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBirthday() {
            return this.birthday;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Boolean getShowBirthday() {
            return this.showBirthday;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Integer getDepartmentId() {
            return this.departmentId;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getDepartmentName() {
            return this.departmentName;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getIntroduction() {
            return this.introduction;
        }

        @NotNull
        public final SocialInfo copy(@Nullable String encryptUserId, @Nullable Integer sex, @Nullable Boolean sexModified, @Nullable Integer age, @Nullable String birthday, @Nullable Boolean showBirthday, @Nullable Integer departmentId, @Nullable String departmentName, @Nullable String introduction, @Nullable List<PersonalTag> personalityTags, @Nullable String isOneself, @Nullable String socialAuthType, @Nullable String socialAuthStatus) {
            return new SocialInfo(encryptUserId, sex, sexModified, age, birthday, showBirthday, departmentId, departmentName, introduction, personalityTags, isOneself, socialAuthType, socialAuthStatus);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SocialInfo)) {
                return false;
            }
            SocialInfo socialInfo = (SocialInfo) other;
            return Intrinsics.areEqual(this.encryptUserId, socialInfo.encryptUserId) && Intrinsics.areEqual(this.sex, socialInfo.sex) && Intrinsics.areEqual(this.sexModified, socialInfo.sexModified) && Intrinsics.areEqual(this.age, socialInfo.age) && Intrinsics.areEqual(this.birthday, socialInfo.birthday) && Intrinsics.areEqual(this.showBirthday, socialInfo.showBirthday) && Intrinsics.areEqual(this.departmentId, socialInfo.departmentId) && Intrinsics.areEqual(this.departmentName, socialInfo.departmentName) && Intrinsics.areEqual(this.introduction, socialInfo.introduction) && Intrinsics.areEqual(this.personalityTags, socialInfo.personalityTags) && Intrinsics.areEqual(this.isOneself, socialInfo.isOneself) && Intrinsics.areEqual(this.socialAuthType, socialInfo.socialAuthType) && Intrinsics.areEqual(this.socialAuthStatus, socialInfo.socialAuthStatus);
        }

        public int hashCode() {
            String str = this.encryptUserId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.sex;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Boolean bool = this.sexModified;
            int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
            Integer num2 = this.age;
            int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str2 = this.birthday;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Boolean bool2 = this.showBirthday;
            int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Integer num3 = this.departmentId;
            int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
            String str3 = this.departmentName;
            int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.introduction;
            int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
            List<PersonalTag> list = this.personalityTags;
            int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
            String str5 = this.isOneself;
            int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.socialAuthType;
            int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.socialAuthStatus;
            return iHashCode12 + (str7 != null ? str7.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SocialInfo(encryptUserId=" + this.encryptUserId + ", sex=" + this.sex + ", sexModified=" + this.sexModified + ", age=" + this.age + ", birthday=" + this.birthday + ", showBirthday=" + this.showBirthday + ", departmentId=" + this.departmentId + ", departmentName=" + this.departmentName + ", introduction=" + this.introduction + ", personalityTags=" + this.personalityTags + ", isOneself=" + this.isOneself + ", socialAuthType=" + this.socialAuthType + ", socialAuthStatus=" + this.socialAuthStatus + DinamicTokenizer.TokenRPR;
        }

        public SocialInfo(@Nullable String str, @Nullable Integer num, @Nullable Boolean bool, @Nullable Integer num2, @Nullable String str2, @Nullable Boolean bool2, @Nullable Integer num3, @Nullable String str3, @Nullable String str4, @Nullable List<PersonalTag> list, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
            this.encryptUserId = str;
            this.sex = num;
            this.sexModified = bool;
            this.age = num2;
            this.birthday = str2;
            this.showBirthday = bool2;
            this.departmentId = num3;
            this.departmentName = str3;
            this.introduction = str4;
            this.personalityTags = list;
            this.isOneself = str5;
            this.socialAuthType = str6;
            this.socialAuthStatus = str7;
        }

        @Nullable
        public final String getEncryptUserId() {
            return this.encryptUserId;
        }

        @Nullable
        public final Integer getSex() {
            return this.sex;
        }

        @Nullable
        public final Boolean getSexModified() {
            return this.sexModified;
        }

        @Nullable
        public final Integer getAge() {
            return this.age;
        }

        @Nullable
        public final String getBirthday() {
            return this.birthday;
        }

        @Nullable
        public final Boolean getShowBirthday() {
            return this.showBirthday;
        }

        @Nullable
        public final Integer getDepartmentId() {
            return this.departmentId;
        }

        @Nullable
        public final String getDepartmentName() {
            return this.departmentName;
        }

        @Nullable
        public final String getIntroduction() {
            return this.introduction;
        }

        @Nullable
        public final List<PersonalTag> getPersonalityTags() {
            return this.personalityTags;
        }

        @Nullable
        public final String isOneself() {
            return this.isOneself;
        }

        public final void setOneself(@Nullable String str) {
            this.isOneself = str;
        }

        @Nullable
        public final String getSocialAuthType() {
            return this.socialAuthType;
        }

        @Nullable
        public final String getSocialAuthStatus() {
            return this.socialAuthStatus;
        }
    }

    /* JADX INFO: compiled from: UserInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/user/biz/UserInfo$RealNameAuthentication;", "", "verified", "", "(Ljava/lang/Boolean;)V", "getVerified", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "copy", "(Ljava/lang/Boolean;)Lcom/tmall/campus/user/biz/UserInfo$RealNameAuthentication;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class RealNameAuthentication {

        @Nullable
        private final Boolean verified;

        public static /* synthetic */ RealNameAuthentication copy$default(RealNameAuthentication realNameAuthentication, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = realNameAuthentication.verified;
            }
            return realNameAuthentication.copy(bool);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getVerified() {
            return this.verified;
        }

        @NotNull
        public final RealNameAuthentication copy(@Nullable Boolean verified) {
            return new RealNameAuthentication(verified);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RealNameAuthentication) && Intrinsics.areEqual(this.verified, ((RealNameAuthentication) other).verified);
        }

        public int hashCode() {
            Boolean bool = this.verified;
            if (bool == null) {
                return 0;
            }
            return bool.hashCode();
        }

        @NotNull
        public String toString() {
            return "RealNameAuthentication(verified=" + this.verified + DinamicTokenizer.TokenRPR;
        }

        public RealNameAuthentication(@Nullable Boolean bool) {
            this.verified = bool;
        }

        @Nullable
        public final Boolean getVerified() {
            return this.verified;
        }
    }

    /* JADX INFO: compiled from: UserInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0002\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/user/biz/UserInfo$PersonalTag;", "", "isCustom", "", "tagId", "", "tagName", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTagId", "()Ljava/lang/String;", "getTagName", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/user/biz/UserInfo$PersonalTag;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class PersonalTag {

        @Nullable
        private final Boolean isCustom;

        @Nullable
        private final String tagId;

        @Nullable
        private final String tagName;

        public static /* synthetic */ PersonalTag copy$default(PersonalTag personalTag, Boolean bool, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = personalTag.isCustom;
            }
            if ((i & 2) != 0) {
                str = personalTag.tagId;
            }
            if ((i & 4) != 0) {
                str2 = personalTag.tagName;
            }
            return personalTag.copy(bool, str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getIsCustom() {
            return this.isCustom;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTagId() {
            return this.tagId;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTagName() {
            return this.tagName;
        }

        @NotNull
        public final PersonalTag copy(@Nullable Boolean isCustom, @Nullable String tagId, @Nullable String tagName) {
            return new PersonalTag(isCustom, tagId, tagName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PersonalTag)) {
                return false;
            }
            PersonalTag personalTag = (PersonalTag) other;
            return Intrinsics.areEqual(this.isCustom, personalTag.isCustom) && Intrinsics.areEqual(this.tagId, personalTag.tagId) && Intrinsics.areEqual(this.tagName, personalTag.tagName);
        }

        public int hashCode() {
            Boolean bool = this.isCustom;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            String str = this.tagId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.tagName;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PersonalTag(isCustom=" + this.isCustom + ", tagId=" + this.tagId + ", tagName=" + this.tagName + DinamicTokenizer.TokenRPR;
        }

        public PersonalTag(@Nullable Boolean bool, @Nullable String str, @Nullable String str2) {
            this.isCustom = bool;
            this.tagId = str;
            this.tagName = str2;
        }

        @Nullable
        public final String getTagId() {
            return this.tagId;
        }

        @Nullable
        public final String getTagName() {
            return this.tagName;
        }

        @Nullable
        public final Boolean isCustom() {
            return this.isCustom;
        }
    }

    /* JADX INFO: compiled from: UserInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JV\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\f¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/user/biz/UserInfo$StudentAuth;", "", "campusName", "", "authStatus", "enrollmentTime", "passAuth", "", "successBy", "ext", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getAuthStatus", "()Ljava/lang/String;", "getCampusName", "getEnrollmentTime", "getExt", "getPassAuth", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSuccessBy", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/user/biz/UserInfo$StudentAuth;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class StudentAuth {

        @Nullable
        private final String authStatus;

        @Nullable
        private final String campusName;

        @Nullable
        private final String enrollmentTime;

        @Nullable
        private final String ext;

        @Nullable
        private final Boolean passAuth;

        @Nullable
        private final String successBy;

        public static /* synthetic */ StudentAuth copy$default(StudentAuth studentAuth, String str, String str2, String str3, Boolean bool, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = studentAuth.campusName;
            }
            if ((i & 2) != 0) {
                str2 = studentAuth.authStatus;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = studentAuth.enrollmentTime;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                bool = studentAuth.passAuth;
            }
            Boolean bool2 = bool;
            if ((i & 16) != 0) {
                str4 = studentAuth.successBy;
            }
            String str8 = str4;
            if ((i & 32) != 0) {
                str5 = studentAuth.ext;
            }
            return studentAuth.copy(str, str6, str7, bool2, str8, str5);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCampusName() {
            return this.campusName;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAuthStatus() {
            return this.authStatus;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getEnrollmentTime() {
            return this.enrollmentTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Boolean getPassAuth() {
            return this.passAuth;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getSuccessBy() {
            return this.successBy;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getExt() {
            return this.ext;
        }

        @NotNull
        public final StudentAuth copy(@Nullable String campusName, @Nullable String authStatus, @Nullable String enrollmentTime, @Nullable Boolean passAuth, @Nullable String successBy, @Nullable String ext) {
            return new StudentAuth(campusName, authStatus, enrollmentTime, passAuth, successBy, ext);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StudentAuth)) {
                return false;
            }
            StudentAuth studentAuth = (StudentAuth) other;
            return Intrinsics.areEqual(this.campusName, studentAuth.campusName) && Intrinsics.areEqual(this.authStatus, studentAuth.authStatus) && Intrinsics.areEqual(this.enrollmentTime, studentAuth.enrollmentTime) && Intrinsics.areEqual(this.passAuth, studentAuth.passAuth) && Intrinsics.areEqual(this.successBy, studentAuth.successBy) && Intrinsics.areEqual(this.ext, studentAuth.ext);
        }

        public int hashCode() {
            String str = this.campusName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.authStatus;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.enrollmentTime;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Boolean bool = this.passAuth;
            int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
            String str4 = this.successBy;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.ext;
            return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "StudentAuth(campusName=" + this.campusName + ", authStatus=" + this.authStatus + ", enrollmentTime=" + this.enrollmentTime + ", passAuth=" + this.passAuth + ", successBy=" + this.successBy + ", ext=" + this.ext + DinamicTokenizer.TokenRPR;
        }

        public StudentAuth(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool, @Nullable String str4, @Nullable String str5) {
            this.campusName = str;
            this.authStatus = str2;
            this.enrollmentTime = str3;
            this.passAuth = bool;
            this.successBy = str4;
            this.ext = str5;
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
        public final String getEnrollmentTime() {
            return this.enrollmentTime;
        }

        @Nullable
        public final String getExt() {
            return this.ext;
        }

        @Nullable
        public final Boolean getPassAuth() {
            return this.passAuth;
        }

        @Nullable
        public final String getSuccessBy() {
            return this.successBy;
        }
    }

    /* JADX INFO: compiled from: UserInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J&\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0002\u0010\u0007¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/user/biz/UserInfo$VDInfo;", "", "isSyncAccount", "", "bindSuccess", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getBindSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/tmall/campus/user/biz/UserInfo$VDInfo;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class VDInfo {

        @Nullable
        private final Boolean bindSuccess;

        @Nullable
        private final Boolean isSyncAccount;

        public static /* synthetic */ VDInfo copy$default(VDInfo vDInfo, Boolean bool, Boolean bool2, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = vDInfo.isSyncAccount;
            }
            if ((i & 2) != 0) {
                bool2 = vDInfo.bindSuccess;
            }
            return vDInfo.copy(bool, bool2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getIsSyncAccount() {
            return this.isSyncAccount;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Boolean getBindSuccess() {
            return this.bindSuccess;
        }

        @NotNull
        public final VDInfo copy(@Nullable Boolean isSyncAccount, @Nullable Boolean bindSuccess) {
            return new VDInfo(isSyncAccount, bindSuccess);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VDInfo)) {
                return false;
            }
            VDInfo vDInfo = (VDInfo) other;
            return Intrinsics.areEqual(this.isSyncAccount, vDInfo.isSyncAccount) && Intrinsics.areEqual(this.bindSuccess, vDInfo.bindSuccess);
        }

        public int hashCode() {
            Boolean bool = this.isSyncAccount;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.bindSuccess;
            return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "VDInfo(isSyncAccount=" + this.isSyncAccount + ", bindSuccess=" + this.bindSuccess + DinamicTokenizer.TokenRPR;
        }

        public VDInfo(@Nullable Boolean bool, @Nullable Boolean bool2) {
            this.isSyncAccount = bool;
            this.bindSuccess = bool2;
        }

        @Nullable
        public final Boolean getBindSuccess() {
            return this.bindSuccess;
        }

        @Nullable
        public final Boolean isSyncAccount() {
            return this.isSyncAccount;
        }
    }

    /* JADX INFO: compiled from: UserInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JJ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/user/biz/UserInfo$MemberInfo;", "", "cardName", "", "cardType", AdvertCacheDBModel.COLUMN_EXPIRE_TIME, "expired", "", "upgradeUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getCardName", "()Ljava/lang/String;", "getCardType", "getExpireTime", "getExpired", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUpgradeUrl", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/tmall/campus/user/biz/UserInfo$MemberInfo;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MemberInfo {

        @Nullable
        private final String cardName;

        @Nullable
        private final String cardType;

        @Nullable
        private final String expireTime;

        @Nullable
        private final Boolean expired;

        @Nullable
        private final String upgradeUrl;

        public static /* synthetic */ MemberInfo copy$default(MemberInfo memberInfo, String str, String str2, String str3, Boolean bool, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = memberInfo.cardName;
            }
            if ((i & 2) != 0) {
                str2 = memberInfo.cardType;
            }
            String str5 = str2;
            if ((i & 4) != 0) {
                str3 = memberInfo.expireTime;
            }
            String str6 = str3;
            if ((i & 8) != 0) {
                bool = memberInfo.expired;
            }
            Boolean bool2 = bool;
            if ((i & 16) != 0) {
                str4 = memberInfo.upgradeUrl;
            }
            return memberInfo.copy(str, str5, str6, bool2, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCardName() {
            return this.cardName;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCardType() {
            return this.cardType;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getExpireTime() {
            return this.expireTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Boolean getExpired() {
            return this.expired;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getUpgradeUrl() {
            return this.upgradeUrl;
        }

        @NotNull
        public final MemberInfo copy(@Nullable String cardName, @Nullable String cardType, @Nullable String expireTime, @Nullable Boolean expired, @Nullable String upgradeUrl) {
            return new MemberInfo(cardName, cardType, expireTime, expired, upgradeUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MemberInfo)) {
                return false;
            }
            MemberInfo memberInfo = (MemberInfo) other;
            return Intrinsics.areEqual(this.cardName, memberInfo.cardName) && Intrinsics.areEqual(this.cardType, memberInfo.cardType) && Intrinsics.areEqual(this.expireTime, memberInfo.expireTime) && Intrinsics.areEqual(this.expired, memberInfo.expired) && Intrinsics.areEqual(this.upgradeUrl, memberInfo.upgradeUrl);
        }

        public int hashCode() {
            String str = this.cardName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.cardType;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.expireTime;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Boolean bool = this.expired;
            int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
            String str4 = this.upgradeUrl;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MemberInfo(cardName=" + this.cardName + ", cardType=" + this.cardType + ", expireTime=" + this.expireTime + ", expired=" + this.expired + ", upgradeUrl=" + this.upgradeUrl + DinamicTokenizer.TokenRPR;
        }

        public MemberInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool, @Nullable String str4) {
            this.cardName = str;
            this.cardType = str2;
            this.expireTime = str3;
            this.expired = bool;
            this.upgradeUrl = str4;
        }

        @Nullable
        public final String getCardName() {
            return this.cardName;
        }

        @Nullable
        public final String getCardType() {
            return this.cardType;
        }

        @Nullable
        public final String getExpireTime() {
            return this.expireTime;
        }

        @Nullable
        public final Boolean getExpired() {
            return this.expired;
        }

        @Nullable
        public final String getUpgradeUrl() {
            return this.upgradeUrl;
        }
    }

    public final boolean isStudentOrSeniorAuthed() {
        StudentAuth studentAuth = this.studentAuth;
        String authStatus = studentAuth != null ? studentAuth.getAuthStatus() : null;
        AuthStatus authStatus2 = AuthStatus.AUTHENTICATED;
        if (!Intrinsics.areEqual(authStatus, authStatus2.getValue())) {
            StudentAuth studentAuth2 = this.seniorStudentAuth;
            if (!Intrinsics.areEqual(studentAuth2 != null ? studentAuth2.getAuthStatus() : null, authStatus2.getValue())) {
                return false;
            }
        }
        return true;
    }
}
