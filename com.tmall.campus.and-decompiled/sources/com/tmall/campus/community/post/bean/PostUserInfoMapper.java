package com.tmall.campus.community.post.bean;

import com.baidu.mobads.sdk.internal.C5735bn;
import com.tmall.campus.p1499ui.bean.FollowStatus;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.UserInfo;
import com.tmall.campus.utils.BaseMapper;
import com.tmall.campus.utils.DecryptUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PostUserInfoMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\nH\u0002¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/PostUserInfoMapper;", "Lcom/tmall/campus/utils/BaseMapper;", "Lcom/tmall/campus/ui/bean/PostUserInfo;", "Lcom/tmall/campus/user/biz/UserInfo;", "()V", "transform", "data", "index", "", "transformLabels", "", "", C5735bn.f21301l, "Lcom/tmall/campus/user/biz/UserInfo$PersonalTag;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPostUserInfoMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostUserInfoMapper.kt\ncom/tmall/campus/community/post/bean/PostUserInfoMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n1855#2:52\n1856#2:54\n1#3:53\n*S KotlinDebug\n*F\n+ 1 PostUserInfoMapper.kt\ncom/tmall/campus/community/post/bean/PostUserInfoMapper\n*L\n44#1:52\n44#1:54\n*E\n"})
public final class PostUserInfoMapper extends BaseMapper<PostUserInfo, UserInfo> {
    @Override // com.tmall.campus.utils.BaseMapper
    @NotNull
    public PostUserInfo transform(@NotNull UserInfo data, int index) {
        PostUserInfoMapper postUserInfoMapper;
        List<UserInfo.PersonalTag> personalityTags;
        Intrinsics.checkNotNullParameter(data, "data");
        String strEncryptUserId = DecryptUtil.INSTANCE.encryptUserId(UserCenter.INSTANCE.getUIDSync());
        String campusNickName = data.getCampusNickName();
        String avatarUrl = data.getAvatarUrl();
        UserInfo.StudentAuth studentAuth = data.getStudentAuth();
        String authStatus = studentAuth != null ? studentAuth.getAuthStatus() : null;
        UserInfo.StudentAuth studentAuth2 = data.getStudentAuth();
        String campusName = studentAuth2 != null ? studentAuth2.getCampusName() : null;
        UserInfo.SocialInfo socialInfo = data.getSocialInfo();
        if (socialInfo != null) {
            personalityTags = socialInfo.getPersonalityTags();
            postUserInfoMapper = this;
        } else {
            postUserInfoMapper = this;
            personalityTags = null;
        }
        List<String> listTransformLabels = postUserInfoMapper.transformLabels(personalityTags);
        UserInfo.SocialInfo socialInfo2 = data.getSocialInfo();
        String strValueOf = String.valueOf(socialInfo2 != null ? socialInfo2.getSex() : null);
        UserInfo.SocialInfo socialInfo3 = data.getSocialInfo();
        String strValueOf2 = String.valueOf(socialInfo3 != null ? socialInfo3.getAge() : null);
        UserInfo.SocialInfo socialInfo4 = data.getSocialInfo();
        String introduction = socialInfo4 != null ? socialInfo4.getIntroduction() : null;
        UserInfo.SocialInfo socialInfo5 = data.getSocialInfo();
        String strValueOf3 = String.valueOf(socialInfo5 != null ? socialInfo5.getShowBirthday() : null);
        UserInfo.SocialInfo socialInfo6 = data.getSocialInfo();
        String socialAuthType = socialInfo6 != null ? socialInfo6.getSocialAuthType() : null;
        UserInfo.SocialInfo socialInfo7 = data.getSocialInfo();
        return new PostUserInfo(strEncryptUserId, campusNickName, avatarUrl, authStatus, campusName, "1", "false", "false", "false", "false", listTransformLabels, strValueOf, strValueOf2, introduction, strValueOf3, "true", null, socialAuthType, socialInfo7 != null ? socialInfo7.getSocialAuthStatus() : null, null, null, null, null, FollowStatus.UNKNOWN.getStatus(), null, null);
    }

    public final List<String> transformLabels(List<UserInfo.PersonalTag> tags) {
        String tagName;
        String tagName2;
        ArrayList arrayList = new ArrayList();
        if (tags != null) {
            for (UserInfo.PersonalTag personalTag : tags) {
                if (personalTag != null && (tagName = personalTag.getTagName()) != null && (!StringsKt__StringsJVMKt.isBlank(tagName)) && (tagName2 = personalTag.getTagName()) != null) {
                    arrayList.add(tagName2);
                }
            }
        }
        return arrayList;
    }
}
