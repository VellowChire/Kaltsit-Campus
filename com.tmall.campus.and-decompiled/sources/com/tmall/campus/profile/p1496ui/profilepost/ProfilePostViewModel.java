package com.tmall.campus.profile.p1496ui.profilepost;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.AdvertCacheDBModel;
import com.didi.drouter.api.DRouter;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.community.ICommunityProvider;
import com.tmall.campus.profile.R$string;
import com.tmall.campus.profile.api.ProfileRepository;
import com.tmall.campus.profile.bean.ProfilePostInfo;
import com.tmall.campus.profile.bean.ProfilePublicOrDeleteResult;
import com.tmall.campus.profile.bean.ProfileReqResult;
import com.tmall.campus.profile.enums.ProfileTabType;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.UUIDGenerator;
import java.io.UnsupportedEncodingException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfilePostViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 >2\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b=\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJP\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0086@¢\u0006\u0004\b\u001a\u0010\u0019J*\u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010 \u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001d\u0010+\u001a\u0004\u0018\u00010&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R$\u0010,\u001a\u0004\u0018\u00010\u00068F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u0010\fR'\u00103\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u000102\u0018\u00010\u001c018\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\u0006018\u0006¢\u0006\f\n\u0004\b7\u00104\u001a\u0004\b8\u00106R\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020\u0006018\u0006¢\u0006\f\n\u0004\b9\u00104\u001a\u0004\b:\u00106R\u0011\u0010;\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006?"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/profilepost/ProfilePostViewModel;", "Landroidx/lifecycle/ViewModel;", "", DXBindingXConstant.RESET, "()V", "nextPage", "", "havanaId", "", "hasCache", "(Ljava/lang/String;)Z", "loadFirstPageCache", "(Ljava/lang/String;)V", "", "pageNum", "pageSize", "homepageHavanaId", "pageCursor", "tabType", "groupName", "refreshPost", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "postId", "deleteProfilePost", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postPublic", "isPraise", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/profile/bean/ProfileReqResult;", "praisePost", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", UTDataCollectorNodeColumn.PAGE, "I", "getPage", "()I", "setPage", "(I)V", "Lcom/tmall/campus/ui/widget/community/ICommunityProvider;", "communityService$delegate", "Lkotlin/Lazy;", "getCommunityService", "()Lcom/tmall/campus/ui/widget/community/ICommunityProvider;", "communityService", "curPageCursor", "Ljava/lang/String;", "getCurPageCursor", "()Ljava/lang/String;", "setCurPageCursor", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/profile/bean/ProfilePostInfo;", "profilePostInfo", "Landroidx/lifecycle/MutableLiveData;", "getProfilePostInfo", "()Landroidx/lifecycle/MutableLiveData;", "postDeleteLiveData", "getPostDeleteLiveData", "postPublicLiveData", "getPostPublicLiveData", "isFirstPage", "()Z", "<init>", "Companion", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nProfilePostViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfilePostViewModel.kt\ncom/tmall/campus/profile/ui/profilepost/ProfilePostViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
public final class ProfilePostViewModel extends ViewModel {

    @Nullable
    public String curPageCursor;
    public int page = 1;

    /* JADX INFO: renamed from: communityService$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy communityService = LazyKt__LazyJVMKt.lazy(new Function0<ICommunityProvider>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostViewModel$communityService$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ICommunityProvider invoke() {
            return (ICommunityProvider) DRouter.build(ICommunityProvider.class).getService(new Object[0]);
        }
    });

    @NotNull
    public final MutableLiveData<BaseResponse<ProfilePostInfo>> profilePostInfo = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<String> postDeleteLiveData = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<String> postPublicLiveData = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostViewModel$deleteProfilePost$1 */
    /* JADX INFO: compiled from: ProfilePostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostViewModel", m86453f = "ProfilePostViewModel.kt", m86454i = {0, 0}, m86455l = {81}, m86456m = "deleteProfilePost", m86457n = {"this", "postId"}, m86458s = {"L$0", "J$0"})
    public static final class C227761 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C227761(Continuation<? super C227761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProfilePostViewModel.this.deleteProfilePost(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostViewModel$postPublic$1 */
    /* JADX INFO: compiled from: ProfilePostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostViewModel", m86453f = "ProfilePostViewModel.kt", m86454i = {0, 0}, m86455l = {94}, m86456m = "postPublic", m86457n = {"this", "postId"}, m86458s = {"L$0", "J$0"})
    public static final class C227771 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C227771(Continuation<? super C227771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProfilePostViewModel.this.postPublic(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostViewModel$refreshPost$1 */
    /* JADX INFO: compiled from: ProfilePostViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostViewModel", m86453f = "ProfilePostViewModel.kt", m86454i = {0, 0, 0, 0}, m86455l = {69}, m86456m = "refreshPost", m86457n = {"this", "homepageHavanaId", "tabType", "pageNum"}, m86458s = {"L$0", "L$1", "L$2", "I$0"})
    public static final class C227781 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C227781(Continuation<? super C227781> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProfilePostViewModel.this.refreshPost(0, 0, null, null, null, null, this);
        }
    }

    public final int getPage() {
        return this.page;
    }

    public final ICommunityProvider getCommunityService() {
        return (ICommunityProvider) this.communityService.getValue();
    }

    public final void reset() {
        this.page = 1;
    }

    public final void nextPage() {
        this.page++;
    }

    public final boolean isFirstPage() {
        return this.page == 1;
    }

    public final void setCurPageCursor(@Nullable String str) {
        this.curPageCursor = str;
    }

    @Nullable
    public final String getCurPageCursor() {
        if (this.page == 1) {
            return null;
        }
        return this.curPageCursor;
    }

    @NotNull
    public final MutableLiveData<BaseResponse<ProfilePostInfo>> getProfilePostInfo() {
        return this.profilePostInfo;
    }

    @NotNull
    public final MutableLiveData<String> getPostDeleteLiveData() {
        return this.postDeleteLiveData;
    }

    @NotNull
    public final MutableLiveData<String> getPostPublicLiveData() {
        return this.postPublicLiveData;
    }

    public final boolean hasCache(@Nullable String havanaId) throws UnsupportedEncodingException {
        ICommunityProvider communityService;
        String strDecryptUserId = DecryptUtil.INSTANCE.decryptUserId(havanaId);
        if (strDecryptUserId == null) {
            strDecryptUserId = UserCenter.INSTANCE.getUIDSync();
        }
        if (strDecryptUserId == null || (communityService = getCommunityService()) == null) {
            return false;
        }
        return communityService.hasCache("profile_post_" + strDecryptUserId);
    }

    public final void loadFirstPageCache(@Nullable String havanaId) throws UnsupportedEncodingException {
        ProfilePostInfo profilePostInfo;
        ICommunityProvider communityService = getCommunityService();
        if (communityService == null || !communityService.isCacheOpen()) {
            return;
        }
        String strDecryptUserId = DecryptUtil.INSTANCE.decryptUserId(havanaId);
        if (strDecryptUserId == null) {
            strDecryptUserId = UserCenter.INSTANCE.getUIDSync();
        }
        if (strDecryptUserId == null) {
            return;
        }
        ICommunityProvider communityService2 = getCommunityService();
        if (communityService2 != null) {
            profilePostInfo = (ProfilePostInfo) communityService2.getCache("profile_post_" + strDecryptUserId);
        } else {
            profilePostInfo = null;
        }
        if (profilePostInfo == null) {
            this.profilePostInfo.postValue(null);
        } else {
            this.profilePostInfo.postValue(new BaseResponse<>(ErrorCode.f71445OK, AdvertCacheDBModel.COLUMN_CACHE_DATA, profilePostInfo, false, 8, null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object refreshPost(int i, int i2, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull Continuation<? super Unit> continuation) throws UnsupportedEncodingException {
        C227781 c227781;
        String str5;
        String str6;
        int i3;
        Object profilePostInfo;
        ProfilePostViewModel profilePostViewModel;
        ICommunityProvider communityService;
        if (continuation instanceof C227781) {
            c227781 = (C227781) continuation;
            int i4 = c227781.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c227781.label = i4 - Integer.MIN_VALUE;
            } else {
                c227781 = new C227781(continuation);
            }
        }
        C227781 c2277812 = c227781;
        Object obj = c2277812.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c2277812.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            ProfileRepository profileRepository = ProfileRepository.INSTANCE;
            c2277812.L$0 = this;
            str5 = str;
            c2277812.L$1 = str5;
            str6 = str3;
            c2277812.L$2 = str6;
            i3 = i;
            c2277812.I$0 = i3;
            c2277812.label = 1;
            profilePostInfo = profileRepository.getProfilePostInfo(i, i2, str, str2, str3, str4, c2277812);
            if (profilePostInfo == coroutine_suspended) {
                return coroutine_suspended;
            }
            profilePostViewModel = this;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i6 = c2277812.I$0;
            String str7 = (String) c2277812.L$2;
            String str8 = (String) c2277812.L$1;
            profilePostViewModel = (ProfilePostViewModel) c2277812.L$0;
            ResultKt.throwOnFailure(obj);
            i3 = i6;
            str6 = str7;
            profilePostInfo = obj;
            str5 = str8;
        }
        BaseResponse<ProfilePostInfo> baseResponse = (BaseResponse) profilePostInfo;
        if (i3 == 1 && Intrinsics.areEqual(str6, ProfileTabType.PROFILE_POST.getType()) && baseResponse != null && baseResponse.getIsSuccessful() && baseResponse.getData() != null) {
            String strDecryptUserId = DecryptUtil.INSTANCE.decryptUserId(str5);
            if (strDecryptUserId == null) {
                strDecryptUserId = UserCenter.INSTANCE.getUIDSync();
            }
            if (strDecryptUserId != null && (communityService = profilePostViewModel.getCommunityService()) != null) {
                ProfilePostInfo data = baseResponse.getData();
                Intrinsics.checkNotNull(data);
                communityService.putCache("profile_post_" + strDecryptUserId, data);
            }
        }
        profilePostViewModel.profilePostInfo.postValue(baseResponse);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object deleteProfilePost(long j, @NotNull Continuation<? super Unit> continuation) {
        C227761 c227761;
        ProfilePostViewModel profilePostViewModel;
        String message;
        String result;
        if (continuation instanceof C227761) {
            c227761 = (C227761) continuation;
            int i = c227761.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c227761.label = i - Integer.MIN_VALUE;
            } else {
                c227761 = new C227761(continuation);
            }
        }
        Object objDeleteProfilePost = c227761.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c227761.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objDeleteProfilePost);
            ProfileRepository profileRepository = ProfileRepository.INSTANCE;
            c227761.L$0 = this;
            c227761.J$0 = j;
            c227761.label = 1;
            objDeleteProfilePost = profileRepository.deleteProfilePost(j, c227761);
            if (objDeleteProfilePost == coroutine_suspended) {
                return coroutine_suspended;
            }
            profilePostViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c227761.J$0;
            profilePostViewModel = (ProfilePostViewModel) c227761.L$0;
            ResultKt.throwOnFailure(objDeleteProfilePost);
        }
        BaseResponse baseResponse = (BaseResponse) objDeleteProfilePost;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                ToastUtils.showToast$default(message, 0, 2, null);
            }
            return Unit.INSTANCE;
        }
        ProfilePublicOrDeleteResult profilePublicOrDeleteResult = (ProfilePublicOrDeleteResult) baseResponse.getData();
        if (profilePublicOrDeleteResult == null || (result = profilePublicOrDeleteResult.getResult()) == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(result), Boxing.boxBoolean(true))) {
            ToastUtils.showToast$default(Resource.getString(R$string.post_delete_error), 0, 2, null);
            return Unit.INSTANCE;
        }
        profilePostViewModel.postDeleteLiveData.postValue(String.valueOf(j));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object postPublic(long j, @NotNull Continuation<? super Unit> continuation) {
        C227771 c227771;
        ProfilePostViewModel profilePostViewModel;
        String message;
        String result;
        if (continuation instanceof C227771) {
            c227771 = (C227771) continuation;
            int i = c227771.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c227771.label = i - Integer.MIN_VALUE;
            } else {
                c227771 = new C227771(continuation);
            }
        }
        Object objPostTeamPublic = c227771.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c227771.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objPostTeamPublic);
            ProfileRepository profileRepository = ProfileRepository.INSTANCE;
            c227771.L$0 = this;
            c227771.J$0 = j;
            c227771.label = 1;
            objPostTeamPublic = profileRepository.postTeamPublic(j, c227771);
            if (objPostTeamPublic == coroutine_suspended) {
                return coroutine_suspended;
            }
            profilePostViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c227771.J$0;
            profilePostViewModel = (ProfilePostViewModel) c227771.L$0;
            ResultKt.throwOnFailure(objPostTeamPublic);
        }
        BaseResponse baseResponse = (BaseResponse) objPostTeamPublic;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                ToastUtils.showToast$default(message, 0, 2, null);
            }
            return Unit.INSTANCE;
        }
        ProfilePublicOrDeleteResult profilePublicOrDeleteResult = (ProfilePublicOrDeleteResult) baseResponse.getData();
        if (profilePublicOrDeleteResult == null || (result = profilePublicOrDeleteResult.getResult()) == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(result), Boxing.boxBoolean(true))) {
            ToastUtils.showToast$default(Resource.getString(R$string.post_public_error), 0, 2, null);
            return Unit.INSTANCE;
        }
        profilePostViewModel.postPublicLiveData.postValue(String.valueOf(j));
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object praisePost(long j, boolean z, @NotNull Continuation<? super BaseResponse<ProfileReqResult>> continuation) {
        return ProfileRepository.INSTANCE.praise(j, 1, z ? 1 : 2, UUIDGenerator.INSTANCE.newOne(), continuation);
    }
}
