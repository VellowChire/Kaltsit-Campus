package com.tmall.campus.profile.api;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.profile.bean.ProfileFrameworkV2Info;
import com.tmall.campus.profile.bean.ProfilePostInfo;
import com.tmall.campus.profile.bean.ProfilePublicOrDeleteResult;
import com.tmall.campus.profile.bean.ProfileReqResult;
import com.tmall.campus.user.biz.BlackUserRemoveStatus;
import com.tmall.campus.user.biz.BlackUserResourceData;
import com.tmall.campus.utils.AppInfo;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b/\u00100J8\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\t\u0010\nJZ\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\"\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J\"\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0019\u0010\u0018J*\u0010\u001b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ*\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0018\u00010\u00072\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b \u0010!J:\u0010'\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010\u00072\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b'\u0010(J\"\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010\u00072\u0006\u0010)\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, m86443d2 = {"Lcom/tmall/campus/profile/api/ProfileRepository;", "", "", "campusId", "", "platForm", "appVersion", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info;", "getProfileFrameworkV2", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "pageNum", "pageSize", "homepageHavanaId", "pageCursor", "tabType", "groupName", "Lcom/tmall/campus/profile/bean/ProfilePostInfo;", "getProfilePostInfo", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postId", "Lcom/tmall/campus/profile/bean/ProfilePublicOrDeleteResult;", "deleteProfilePost", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postTeamPublic", "Lcom/tmall/campus/user/biz/BlackUserResourceData;", "getBlackUserList", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "blockHavanaId", "blockType", "Lcom/tmall/campus/user/biz/BlackUserRemoveStatus;", "removeBlackUser", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bizId", "bizType", "praiseType", "idempotentId", "Lcom/tmall/campus/profile/bean/ProfileReqResult;", "praise", "(JIILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deviceName", "reportDeviceLogin", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/profile/api/ProfileApiService;", "profileApiService", "Lcom/tmall/campus/profile/api/ProfileApiService;", "<init>", "()V", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ProfileRepository {

    @NotNull
    public static final ProfileRepository INSTANCE = new ProfileRepository();

    @NotNull
    public static ProfileApiService profileApiService;

    static {
        Object objCreate = APICenter.get().create(ProfileApiService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        profileApiService = (ProfileApiService) objCreate;
    }

    public static /* synthetic */ Object getProfileFrameworkV2$default(ProfileRepository profileRepository, Long l, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "android";
        }
        if ((i & 4) != 0) {
            str2 = AppInfo.INSTANCE.getVersionName();
        }
        return profileRepository.getProfileFrameworkV2(l, str, str2, continuation);
    }

    @Nullable
    public final Object getProfileFrameworkV2(@Nullable Long l, @NotNull String str, @NotNull String str2, @NotNull Continuation<? super BaseResponse<ProfileFrameworkV2Info>> continuation) {
        APICall<ProfileFrameworkV2Info> profileFrameworkV2 = profileApiService.getProfileFrameworkV2(str, l, str2);
        if (profileFrameworkV2 == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(profileFrameworkV2, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getProfilePostInfo(int i, int i2, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull Continuation<? super BaseResponse<ProfilePostInfo>> continuation) {
        APICall<ProfilePostInfo> profilePostInfo = profileApiService.getProfilePostInfo(i, i2, str, str2, str3, str4);
        if (profilePostInfo == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(profilePostInfo, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object deleteProfilePost(long j, @NotNull Continuation<? super BaseResponse<ProfilePublicOrDeleteResult>> continuation) {
        APICall<ProfilePublicOrDeleteResult> aPICallDeleteProfilePost = profileApiService.deleteProfilePost(j);
        if (aPICallDeleteProfilePost == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallDeleteProfilePost, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object postTeamPublic(long j, @NotNull Continuation<? super BaseResponse<ProfilePublicOrDeleteResult>> continuation) {
        APICall<ProfilePublicOrDeleteResult> aPICallPostTeamPublic = profileApiService.postTeamPublic(j);
        if (aPICallPostTeamPublic == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallPostTeamPublic, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getBlackUserList(int i, int i2, @NotNull Continuation<? super BaseResponse<BlackUserResourceData>> continuation) {
        APICall<BlackUserResourceData> blackUserList = profileApiService.getBlackUserList(i, i2);
        if (blackUserList == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(blackUserList, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object removeBlackUser(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super BaseResponse<BlackUserRemoveStatus>> continuation) {
        APICall<BlackUserRemoveStatus> aPICallRemoveBlackUser = profileApiService.removeBlackUser(str, str2);
        if (aPICallRemoveBlackUser == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallRemoveBlackUser, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object praise(long j, int i, int i2, @NotNull String str, @NotNull Continuation<? super BaseResponse<ProfileReqResult>> continuation) {
        APICall<ProfileReqResult> aPICallPraise = profileApiService.praise(j, i, i2, str);
        if (aPICallPraise == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallPraise, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object reportDeviceLogin(@NotNull String str, @NotNull Continuation<? super BaseResponse<ProfileReqResult>> continuation) {
        APICall<ProfileReqResult> aPICallReportDeviceLogin = profileApiService.reportDeviceLogin(str);
        if (aPICallReportDeviceLogin == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallReportDeviceLogin, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }
}
