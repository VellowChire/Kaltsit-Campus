package com.tmall.campus.user.preference;

import com.taobao.login4android.Login;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.user.UserLogger;
import com.tmall.campus.user.biz.CertificationResult;
import com.tmall.campus.user.biz.RecommendStatus;
import com.tmall.campus.user.biz.UserApiService;
import com.tmall.campus.user.biz.UserDataSpace;
import com.tmall.campus.user.biz.UserPreferenceInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserPreferences.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000f¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/user/preference/UserPreferences;", "", "()V", "loadUserPreference", "", "onLoadUserPreferenceSuccess", "userPreferenceInfo", "Lcom/tmall/campus/user/biz/UserPreferenceInfo;", "onUpdateCommunityAuthInfoSuccess", "certificationResult", "Lcom/tmall/campus/user/biz/CertificationResult;", "onUpdateRecommendStatusSuccess", "open", "", "setRecommendSwitchStatus", "Lkotlinx/coroutines/Job;", "updateCommunityStudentAuthInfo", "updateUserPreference", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class UserPreferences {

    @NotNull
    public static final UserPreferences INSTANCE = new UserPreferences();

    /* JADX INFO: renamed from: com.tmall.campus.user.preference.UserPreferences$updateUserPreference$1 */
    /* JADX INFO: compiled from: UserPreferences.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.preference.UserPreferences$updateUserPreference$1", m86453f = "UserPreferences.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C230151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C230151(Continuation<? super C230151> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C230151(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C230151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            APIResponse<UserPreferenceInfo> aPIResponseExecute;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!Login.checkSessionValid()) {
                UserLogger.INSTANCE.m78665d("not login, skip update user info");
                return Unit.INSTANCE;
            }
            APICall<UserPreferenceInfo> recommendationStatus = ((UserApiService) APICenter.get().create(UserApiService.class)).getRecommendationStatus();
            UserPreferenceInfo userPreferenceInfoBody = (recommendationStatus == null || (aPIResponseExecute = recommendationStatus.execute()) == null) ? null : aPIResponseExecute.body();
            if (userPreferenceInfoBody == null) {
                return Unit.INSTANCE;
            }
            UserPreferences.INSTANCE.onLoadUserPreferenceSuccess(userPreferenceInfoBody);
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Job updateUserPreference() {
        return BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new C230151(null), 2, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.preference.UserPreferences$setRecommendSwitchStatus$1 */
    /* JADX INFO: compiled from: UserPreferences.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.preference.UserPreferences$setRecommendSwitchStatus$1", m86453f = "UserPreferences.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C230131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $open;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230131(boolean z, Continuation<? super C230131> continuation) {
            super(2, continuation);
            this.$open = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C230131(this.$open, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C230131) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            APIResponse<RecommendStatus> aPIResponseExecute;
            RecommendStatus recommendStatusBody;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!Login.checkSessionValid()) {
                UserLogger.INSTANCE.m78665d("not login, skip update user info");
                return Unit.INSTANCE;
            }
            APICall<RecommendStatus> recommendationStatus = ((UserApiService) APICenter.get().create(UserApiService.class)).setRecommendationStatus(this.$open);
            if (recommendationStatus != null && (aPIResponseExecute = recommendationStatus.execute()) != null && (recommendStatusBody = aPIResponseExecute.body()) != null) {
                if (Intrinsics.areEqual(recommendStatusBody.getResult(), Boxing.boxBoolean(true))) {
                    UserPreferences.INSTANCE.onUpdateRecommendStatusSuccess(this.$open);
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Job setRecommendSwitchStatus(boolean open) {
        return BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new C230131(open, null), 2, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.preference.UserPreferences$updateCommunityStudentAuthInfo$1 */
    /* JADX INFO: compiled from: UserPreferences.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.preference.UserPreferences$updateCommunityStudentAuthInfo$1", m86453f = "UserPreferences.kt", m86454i = {}, m86455l = {52}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nUserPreferences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserPreferences.kt\ncom/tmall/campus/user/preference/UserPreferences$updateCommunityStudentAuthInfo$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n"})
    public static final class C230141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C230141(Continuation<? super C230141> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C230141(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C230141) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            BaseResponse baseResponse;
            CertificationResult certificationResult;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    APICall<CertificationResult> certificationInfo = ((UserApiService) APICenter.get().create(UserApiService.class)).getCertificationInfo();
                    if (certificationInfo != null) {
                        this.label = 1;
                        obj = MtopResponseExtensionsKt.executeImpl(certificationInfo, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                baseResponse = (BaseResponse) obj;
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (baseResponse == null) {
                return Unit.INSTANCE;
            }
            if (baseResponse.getIsSuccessful() && (certificationResult = (CertificationResult) baseResponse.getData()) != null) {
                UserPreferences.INSTANCE.onUpdateCommunityAuthInfoSuccess(certificationResult);
            }
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Job updateCommunityStudentAuthInfo() {
        return BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new C230141(null), 2, null);
    }

    public final void onLoadUserPreferenceSuccess(UserPreferenceInfo userPreferenceInfo) {
        UserDataSpace userDataSpace = UserDataSpace.INSTANCE;
        userDataSpace.storeUserPreferenceInfo(userPreferenceInfo);
        userDataSpace.getUserPreferenceInfo().postValue(userPreferenceInfo);
    }

    public final void onUpdateRecommendStatusSuccess(boolean open) {
        UserDataSpace userDataSpace = UserDataSpace.INSTANCE;
        UserPreferenceInfo value = userDataSpace.getUserPreferenceInfo().getValue();
        if (value != null) {
            value.setItemRecommend(open);
        }
        userDataSpace.getUserPreferenceInfo().postValue(value);
    }

    public final void onUpdateCommunityAuthInfoSuccess(CertificationResult certificationResult) {
        UserDataSpace.INSTANCE.getCommunityAuthInfo().postValue(certificationResult);
    }

    public final void loadUserPreference() {
        UserDataSpace userDataSpace = UserDataSpace.INSTANCE;
        UserPreferenceInfo lastUserPreferenceInfo = userDataSpace.getLastUserPreferenceInfo();
        if (lastUserPreferenceInfo != null) {
            userDataSpace.getUserPreferenceInfo().postValue(lastUserPreferenceInfo);
        }
        updateUserPreference();
    }
}
