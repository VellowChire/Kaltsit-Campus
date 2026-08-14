package com.tmall.campus.user.biz;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import com.tmall.campus.user.channel.UpdateChannelResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0003\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004H'¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u00042\b\b\u0001\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u00042\b\b\u0001\u0010\u0010\u001a\u00020\u0002H'¢\u0006\u0004\b\u0012\u0010\u0007J-\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u00022\b\b\u0001\u0010\u0014\u001a\u00020\u0002H'¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u00042\b\b\u0001\u0010\u0018\u001a\u00020\u0002H'¢\u0006\u0004\b\u001a\u0010\u0007J\u0019\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u0004H'¢\u0006\u0004\b\u001c\u0010\nJ#\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u00042\b\b\u0001\u0010\u001d\u001a\u00020\u0002H'¢\u0006\u0004\b\u001f\u0010\u0007¨\u0006 "}, m86443d2 = {"Lcom/tmall/campus/user/biz/UserApiService;", "", "", "platForm", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/user/biz/UserInfo;", "getUserInfo", "(Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/user/biz/UserPreferenceInfo;", "getRecommendationStatus", "()Lcom/tmall/campus/apicenter/APICall;", "", "turnOn", "Lcom/tmall/campus/user/biz/RecommendStatus;", "setRecommendationStatus", "(Z)Lcom/tmall/campus/apicenter/APICall;", "profileKeys", "Lcom/tmall/campus/user/biz/ProfileKeysInfo;", "getProfileKeys", "profileId", "profileValue", "Lcom/tmall/campus/user/biz/CommonStatus;", "updateProfileKeys", "(Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "channelSource", "Lcom/tmall/campus/user/channel/UpdateChannelResult;", "updateChannel", "Lcom/tmall/campus/user/biz/CertificationResult;", "getCertificationInfo", "sourceURL", "Lcom/tmall/campus/user/biz/ElemeAuthorizedResult;", "getElemeUrl", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public interface UserApiService {
    @API(value = "mtop.tmall.campus.content.user.invitation.certification.info.get", version = "1.0")
    @Nullable
    APICall<CertificationResult> getCertificationInfo();

    @API(value = "mtop.tmall.campus.guide.app.eleme.url.auth", version = "1.0")
    @Nullable
    APICall<ElemeAuthorizedResult> getElemeUrl(@Field("sourceURL") @NotNull String sourceURL);

    @API(value = "mtop.tmall.campus.member.user.profile.get", version = "1.0")
    @Nullable
    APICall<ProfileKeysInfo> getProfileKeys(@Field("profileKeys") @NotNull String profileKeys);

    @API(value = "mtop.tmall.campus.guide.app.user.profile.get", version = "1.0")
    @Nullable
    APICall<UserPreferenceInfo> getRecommendationStatus();

    @API(value = "mtop.tmall.campus.member.app.user.get", version = "1.0")
    @Nullable
    APICall<UserInfo> getUserInfo(@Field("platForm") @NotNull String platForm);

    @API(value = "mtop.tmall.campus.guide.app.user.profile.item.recommend.set", version = "1.0")
    @Nullable
    APICall<RecommendStatus> setRecommendationStatus(@Field("openItemRecommend") boolean turnOn);

    @API(value = "mtop.tmall.campus.member.user.channel.source.update", version = "1.0")
    @Nullable
    APICall<UpdateChannelResult> updateChannel(@Field("channelSource") @NotNull String channelSource);

    @API(value = "mtop.tmall.campus.member.user.profile.set", version = "1.0")
    @Nullable
    APICall<CommonStatus> updateProfileKeys(@Field("profileId") @NotNull String profileId, @Field("profileValue") @NotNull String profileValue);

    /* JADX INFO: compiled from: UserApiService.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ APICall getUserInfo$default(UserApiService userApiService, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUserInfo");
            }
            if ((i & 1) != 0) {
                str = "android";
            }
            return userApiService.getUserInfo(str);
        }
    }
}
