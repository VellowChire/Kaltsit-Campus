package com.tmall.campus.profile.api;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import com.tmall.campus.p1499ui.bean.CommentOnResult;
import com.tmall.campus.profile.bean.ProfileFrameworkV2Info;
import com.tmall.campus.profile.bean.ProfilePostInfo;
import com.tmall.campus.profile.bean.ProfilePublicOrDeleteResult;
import com.tmall.campus.profile.bean.ProfileReqResult;
import com.tmall.campus.profile.p1496ui.profilepost.UpdateBackgroundResult;
import com.tmall.campus.user.biz.BlackUserRemoveStatus;
import com.tmall.campus.user.biz.BlackUserResourceData;
import com.tmall.campus.user.biz.ProfileKeysInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J=\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\t\u0010\nJ]\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00072\b\b\u0001\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\u000b2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00072\b\b\u0001\u0010\u0015\u001a\u00020\u0004H'¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00072\b\b\u0001\u0010\u0015\u001a\u00020\u0004H'¢\u0006\u0004\b\u0019\u0010\u0018J-\u0010\u001b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u00072\b\b\u0001\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\u000bH'¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0018\u00010\u00072\b\b\u0001\u0010\u001d\u001a\u00020\u00022\b\b\u0001\u0010\u001e\u001a\u00020\u0002H'¢\u0006\u0004\b \u0010!J#\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\u00072\b\b\u0001\u0010\"\u001a\u00020\u0002H'¢\u0006\u0004\b$\u0010%J#\u0010(\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010\u00072\b\b\u0001\u0010&\u001a\u00020\u0002H'¢\u0006\u0004\b(\u0010%J-\u0010+\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010\u00072\b\b\u0001\u0010)\u001a\u00020\u00022\b\b\u0001\u0010*\u001a\u00020\u0002H'¢\u0006\u0004\b+\u0010!JA\u00100\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010\u00072\b\b\u0001\u0010,\u001a\u00020\u00042\b\b\u0001\u0010-\u001a\u00020\u000b2\b\b\u0001\u0010.\u001a\u00020\u000b2\b\b\u0001\u0010/\u001a\u00020\u0002H'¢\u0006\u0004\b0\u00101Jy\u00109\u001a\f\u0012\u0006\u0012\u0004\u0018\u000108\u0018\u00010\u00072\b\b\u0001\u0010,\u001a\u00020\u00042\b\b\u0001\u0010-\u001a\u00020\u000b2\b\b\u0001\u00102\u001a\u00020\u00042\b\b\u0001\u00103\u001a\u00020\u00042\b\b\u0001\u00104\u001a\u00020\u00022\b\b\u0001\u0010/\u001a\u00020\u00022\n\b\u0003\u00105\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u00106\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u00107\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b9\u0010:J#\u0010=\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010<\u0018\u00010\u00072\b\b\u0001\u0010;\u001a\u00020\u0002H'¢\u0006\u0004\b=\u0010%J#\u0010?\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010\u00072\b\b\u0001\u0010>\u001a\u00020\u0002H'¢\u0006\u0004\b?\u0010%¨\u0006@"}, m86443d2 = {"Lcom/tmall/campus/profile/api/ProfileApiService;", "", "", "platForm", "", "campusId", "appVersion", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info;", "getProfileFrameworkV2", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "", "pageNum", "pageSize", "homepageHavanaId", "pageCursor", "tabType", "groupName", "Lcom/tmall/campus/profile/bean/ProfilePostInfo;", "getProfilePostInfo", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "postId", "Lcom/tmall/campus/profile/bean/ProfilePublicOrDeleteResult;", "deleteProfilePost", "(J)Lcom/tmall/campus/apicenter/APICall;", "postTeamPublic", "Lcom/tmall/campus/user/biz/BlackUserResourceData;", "getBlackUserList", "(II)Lcom/tmall/campus/apicenter/APICall;", "blockHavanaId", "blockType", "Lcom/tmall/campus/user/biz/BlackUserRemoveStatus;", "removeBlackUser", "(Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "profileKeys", "Lcom/tmall/campus/user/biz/ProfileKeysInfo;", "getProfileConfig", "(Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "userProfileListReqList", "Lcom/tmall/campus/profile/bean/ProfileReqResult;", "updateProfileKeys", "profileKey", "profileValue", "updateProfileConfig", "bizId", "bizType", "praiseType", "idempotentId", "praise", "(JIILjava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "parentCommentId", "refCommentId", "content", "mediaType", "mediaListStr", "mentionList", "Lcom/tmall/campus/ui/bean/CommentOnResult;", "commentOn", "(JIJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "backgroundImageOssKey", "Lcom/tmall/campus/profile/ui/profilepost/UpdateBackgroundResult;", "updateUserBackground", "deviceName", "reportDeviceLogin", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public interface ProfileApiService {
    @API(value = "mtop.tmall.campus.content.comment", version = "1.0")
    @Nullable
    APICall<CommentOnResult> commentOn(@Field("bizId") long bizId, @Field("bizType") int bizType, @Field("parentCommentId") long parentCommentId, @Field("refCommentId") long refCommentId, @Field("content") @NotNull String content, @Field("idempotentId") @NotNull String idempotentId, @Field("mediaType") @Nullable String mediaType, @Field("mediaListStr") @Nullable String mediaListStr, @Field("mentionList") @Nullable String mentionList);

    @API(value = "mtop.tmall.campus.content.post.delete", version = "1.0")
    @Nullable
    APICall<ProfilePublicOrDeleteResult> deleteProfilePost(@Field("postId") long postId);

    @API(value = "mtop.tmall.campus.member.user.relation.blacklist.get", version = "1.0")
    @Nullable
    APICall<BlackUserResourceData> getBlackUserList(@Field("pageNum") int pageNum, @Field("pageSize") int pageSize);

    @API(value = "mtop.tmall.campus.member.user.profile.get", version = "1.0")
    @Nullable
    APICall<ProfileKeysInfo> getProfileConfig(@Field("profileKeys") @NotNull String profileKeys);

    @API(value = "mtop.tmall.campus.guide.app.userprofile.framework.v2", version = "1.0")
    @Nullable
    APICall<ProfileFrameworkV2Info> getProfileFrameworkV2(@Field("platForm") @Nullable String platForm, @Field("campusId") @Nullable Long campusId, @Field("appVersion") @Nullable String appVersion);

    @API(value = "mtop.tmall.campus.content.user.homepage.get", version = "1.0")
    @Nullable
    APICall<ProfilePostInfo> getProfilePostInfo(@Field("pageNum") int pageNum, @Field("pageSize") int pageSize, @Field("homepageHavanaId") @Nullable String homepageHavanaId, @Field("pageCursor") @Nullable String pageCursor, @Field("tabType") @Nullable String tabType, @Field("groupName") @Nullable String groupName);

    @API(value = "mtop.tmall.campus.content.post.team.publicity", version = "1.0")
    @Nullable
    APICall<ProfilePublicOrDeleteResult> postTeamPublic(@Field("postId") long postId);

    @API(value = "mtop.tmall.campus.content.post.praise", version = "1.0")
    @Nullable
    APICall<ProfileReqResult> praise(@Field("bizId") long bizId, @Field("bizType") int bizType, @Field("praiseType") int praiseType, @Field("idempotentId") @NotNull String idempotentId);

    @API(value = "mtop.tmall.campus.member.user.relation.block", version = "1.0")
    @Nullable
    APICall<BlackUserRemoveStatus> removeBlackUser(@Field("blockHavanaId") @NotNull String blockHavanaId, @Field("blockType") @NotNull String blockType);

    @API(value = "mtop.tmall.campus.member.app.user.device.login.report", version = "1.0")
    @Nullable
    APICall<ProfileReqResult> reportDeviceLogin(@Field("deviceName") @NotNull String deviceName);

    @API(value = "mtop.tmall.campus.member.user.profile.set", version = "1.0")
    @Nullable
    APICall<ProfileReqResult> updateProfileConfig(@Field("profileKey") @NotNull String profileKey, @Field("profileValue") @NotNull String profileValue);

    @API(value = "mtop.tmall.campus.member.user.profile.list.set", version = "1.0")
    @Nullable
    APICall<ProfileReqResult> updateProfileKeys(@Field("userProfileListReqList") @NotNull String userProfileListReqList);

    @API(value = "mtop.tmall.campus.member.user.background.image.update", version = "1.0")
    @Nullable
    APICall<UpdateBackgroundResult> updateUserBackground(@Field("backgroundImageOssKey") @NotNull String backgroundImageOssKey);
}
