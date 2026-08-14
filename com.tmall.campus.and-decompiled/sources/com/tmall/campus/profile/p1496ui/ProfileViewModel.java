package com.tmall.campus.profile.p1496ui;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.alibaba.fastjson.JSON;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.profile.api.ProfileRepository;
import com.tmall.campus.profile.bean.ProfileFrameworkV2Info;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0019\u0010\nJ\u0010\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u0006\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u0007\u0010\u0004J\u0010\u0010\b\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nR'\u0010\u000e\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f0\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/ProfileViewModel;", "Landroidx/lifecycle/ViewModel;", "", "hasCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "loadProfilePageFrameworkInfoCache", "refreshProfileFragment", "refreshProfilePageInfo", "loadUserInfo", "()V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info;", "profileFrameworkInfo", "Landroidx/lifecycle/MutableLiveData;", "getProfileFrameworkInfo", "()Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Function0;", "onRefreshStart", "Lkotlin/jvm/functions/Function0;", "getOnRefreshStart", "()Lkotlin/jvm/functions/Function0;", "setOnRefreshStart", "(Lkotlin/jvm/functions/Function0;)V", "<init>", "Companion", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ProfileViewModel extends ViewModel {

    @Nullable
    public Function0<Unit> onRefreshStart;

    @NotNull
    public final MutableLiveData<BaseResponse<ProfileFrameworkV2Info>> profileFrameworkInfo = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.ProfileViewModel$refreshProfileFragment$1 */
    /* JADX INFO: compiled from: ProfileViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.ProfileViewModel", m86453f = "ProfileViewModel.kt", m86454i = {0}, m86455l = {49}, m86456m = "refreshProfileFragment", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C226761 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C226761(Continuation<? super C226761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProfileViewModel.this.refreshProfileFragment(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.ProfileViewModel$refreshProfilePageInfo$1 */
    /* JADX INFO: compiled from: ProfileViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.ProfileViewModel", m86453f = "ProfileViewModel.kt", m86454i = {0}, m86455l = {56}, m86456m = "refreshProfilePageInfo", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C226771 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C226771(Continuation<? super C226771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProfileViewModel.this.refreshProfilePageInfo(this);
        }
    }

    @NotNull
    public final MutableLiveData<BaseResponse<ProfileFrameworkV2Info>> getProfileFrameworkInfo() {
        return this.profileFrameworkInfo;
    }

    public final void setOnRefreshStart(@Nullable Function0<Unit> function0) {
        this.onRefreshStart = function0;
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.ProfileViewModel$hasCache$2 */
    /* JADX INFO: compiled from: ProfileViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.ProfileViewModel$hasCache$2", m86453f = "ProfileViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C226742 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        int label;

        public C226742(Continuation<? super C226742> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C226742(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
            return ((C226742) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(((CharSequence) KVPreferences.INSTANCE.get("user_page_info_v2", "")).length() > 0);
        }
    }

    @Nullable
    public final Object hasCache(@NotNull Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C226742(null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.ProfileViewModel$loadProfilePageFrameworkInfoCache$2 */
    /* JADX INFO: compiled from: ProfileViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.ProfileViewModel$loadProfilePageFrameworkInfoCache$2", m86453f = "ProfileViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C226752 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C226752(Continuation<? super C226752> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ProfileViewModel.this.new C226752(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C226752) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) KVPreferences.INSTANCE.get("user_page_info_v2", "");
            if (str.length() > 0) {
                try {
                    ProfileFrameworkV2Info profileFrameworkV2Info = (ProfileFrameworkV2Info) JSON.parseObject(str, ProfileFrameworkV2Info.class);
                    BaseResponse<ProfileFrameworkV2Info> value = ProfileViewModel.this.getProfileFrameworkInfo().getValue();
                    if (!Intrinsics.areEqual(profileFrameworkV2Info, value != null ? value.getData() : null)) {
                        ProfileViewModel.this.getProfileFrameworkInfo().postValue(new BaseResponse<>(ErrorCode.f71445OK, null, profileFrameworkV2Info, false, 8, null));
                    }
                } catch (Exception unused) {
                    ProfileViewModel.this.getProfileFrameworkInfo().postValue(null);
                }
            } else {
                ProfileViewModel.this.getProfileFrameworkInfo().postValue(null);
            }
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final Object loadProfilePageFrameworkInfoCache(@NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C226752(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void loadUserInfo() {
        UserCenter.INSTANCE.updateUserInfoSilence();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object refreshProfileFragment(@NotNull Continuation<? super Unit> continuation) {
        C226761 c226761;
        ProfileViewModel profileViewModel;
        Function0<Unit> function0;
        if (continuation instanceof C226761) {
            c226761 = (C226761) continuation;
            int i = c226761.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c226761.label = i - Integer.MIN_VALUE;
            } else {
                c226761 = new C226761(continuation);
            }
        }
        Object objHasCache = c226761.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c226761.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objHasCache);
            c226761.L$0 = this;
            c226761.label = 1;
            objHasCache = hasCache(c226761);
            if (objHasCache == coroutine_suspended) {
                return coroutine_suspended;
            }
            profileViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            profileViewModel = (ProfileViewModel) c226761.L$0;
            ResultKt.throwOnFailure(objHasCache);
        }
        if (!((Boolean) objHasCache).booleanValue() && (function0 = profileViewModel.onRefreshStart) != null) {
            function0.invoke();
        }
        profileViewModel.loadUserInfo();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object refreshProfilePageInfo(@NotNull Continuation<? super Unit> continuation) {
        C226771 c226771;
        ProfileViewModel profileViewModel;
        if (continuation instanceof C226771) {
            c226771 = (C226771) continuation;
            int i = c226771.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c226771.label = i - Integer.MIN_VALUE;
            } else {
                c226771 = new C226771(continuation);
            }
        }
        C226771 c2267712 = c226771;
        Object profileFrameworkV2$default = c2267712.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2267712.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(profileFrameworkV2$default);
            ProfileRepository profileRepository = ProfileRepository.INSTANCE;
            String campusId = SchoolUtils.INSTANCE.getCampusId();
            Long longOrNull = campusId != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(campusId) : null;
            c2267712.L$0 = this;
            c2267712.label = 1;
            profileFrameworkV2$default = ProfileRepository.getProfileFrameworkV2$default(profileRepository, longOrNull, null, null, c2267712, 6, null);
            if (profileFrameworkV2$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            profileViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            profileViewModel = (ProfileViewModel) c2267712.L$0;
            ResultKt.throwOnFailure(profileFrameworkV2$default);
        }
        BaseResponse<ProfileFrameworkV2Info> baseResponse = (BaseResponse) profileFrameworkV2$default;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            profileViewModel.profileFrameworkInfo.postValue(baseResponse);
            return Unit.INSTANCE;
        }
        if (baseResponse.getData() != null) {
            KVPreferences.INSTANCE.put("user_page_info_v2", JSON.toJSONString(baseResponse.getData()));
            profileViewModel.profileFrameworkInfo.postValue(baseResponse);
        }
        return Unit.INSTANCE;
    }
}
