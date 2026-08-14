package com.tmall.campus.profile.p1496ui;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.alibaba.fastjson.JSON;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.profile.R$string;
import com.tmall.campus.profile.api.ProfileRepository;
import com.tmall.campus.user.biz.BlackUserRemoveStatus;
import com.tmall.campus.user.biz.BlackUserResourceData;
import com.tmall.campus.utils.ToastUtils;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BlackUserViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0007\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010\u0013J\u001e\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0018R!\u0010\u0003\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\b¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/BlackUserViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "blackUserInfo", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/user/biz/BlackUserResourceData;", "getBlackUserInfo", "()Landroidx/lifecycle/MutableLiveData;", "blackUserStatus", "", "getBlackUserStatus", "", "pageNum", "", "pageSize", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasCache", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadBlackUserInfo", "removeBlackUser", "blockHavanaId", "blockType", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nBlackUserViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlackUserViewModel.kt\ncom/tmall/campus/profile/ui/BlackUserViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
public final class BlackUserViewModel extends ViewModel {

    @NotNull
    public final MutableLiveData<BaseResponse<BlackUserResourceData>> blackUserInfo = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<String> blackUserStatus = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.BlackUserViewModel$getBlackUserInfo$1 */
    /* JADX INFO: compiled from: BlackUserViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.BlackUserViewModel", m86453f = "BlackUserViewModel.kt", m86454i = {0}, m86455l = {76, 79}, m86456m = "getBlackUserInfo", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C226401 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C226401(Continuation<? super C226401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BlackUserViewModel.this.getBlackUserInfo(0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.BlackUserViewModel$removeBlackUser$1 */
    /* JADX INFO: compiled from: BlackUserViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.BlackUserViewModel", m86453f = "BlackUserViewModel.kt", m86454i = {0, 0}, m86455l = {52}, m86456m = "removeBlackUser", m86457n = {"this", "blockType"}, m86458s = {"L$0", "L$1"})
    public static final class C226431 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C226431(Continuation<? super C226431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BlackUserViewModel.this.removeBlackUser(null, null, this);
        }
    }

    @NotNull
    public final MutableLiveData<BaseResponse<BlackUserResourceData>> getBlackUserInfo() {
        return this.blackUserInfo;
    }

    @NotNull
    public final MutableLiveData<String> getBlackUserStatus() {
        return this.blackUserStatus;
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.BlackUserViewModel$hasCache$2 */
    /* JADX INFO: compiled from: BlackUserViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.BlackUserViewModel$hasCache$2", m86453f = "BlackUserViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C226412 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        int label;

        public C226412(Continuation<? super C226412> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C226412(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
            return ((C226412) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(((CharSequence) KVPreferences.INSTANCE.get("black_user_preference", "")).length() > 0);
        }
    }

    @Nullable
    public final Object hasCache(@NotNull Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C226412(null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.BlackUserViewModel$loadBlackUserInfo$2 */
    /* JADX INFO: compiled from: BlackUserViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.BlackUserViewModel$loadBlackUserInfo$2", m86453f = "BlackUserViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C226422 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C226422(Continuation<? super C226422> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return BlackUserViewModel.this.new C226422(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C226422) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) KVPreferences.INSTANCE.get("black_user_preference", "");
            if (str.length() > 0) {
                try {
                    BlackUserResourceData blackUserResourceData = (BlackUserResourceData) JSON.parseObject(str, BlackUserResourceData.class);
                    BaseResponse<BlackUserResourceData> value = BlackUserViewModel.this.getBlackUserInfo().getValue();
                    if (!Intrinsics.areEqual(blackUserResourceData, value != null ? value.getData() : null)) {
                        BlackUserViewModel.this.getBlackUserInfo().postValue(new BaseResponse<>(ErrorCode.f71445OK, null, blackUserResourceData, false, 8, null));
                    }
                } catch (Exception unused) {
                    BlackUserViewModel.this.getBlackUserInfo().postValue(null);
                }
            } else {
                BlackUserViewModel.this.getBlackUserInfo().postValue(null);
            }
            return Unit.INSTANCE;
        }
    }

    public final Object loadBlackUserInfo(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C226422(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object removeBlackUser(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation) {
        C226431 c226431;
        BlackUserViewModel blackUserViewModel;
        String message;
        String string;
        String result;
        if (continuation instanceof C226431) {
            c226431 = (C226431) continuation;
            int i = c226431.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c226431.label = i - Integer.MIN_VALUE;
            } else {
                c226431 = new C226431(continuation);
            }
        }
        Object objRemoveBlackUser = c226431.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c226431.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRemoveBlackUser);
            ProfileRepository profileRepository = ProfileRepository.INSTANCE;
            c226431.L$0 = this;
            c226431.L$1 = str2;
            c226431.label = 1;
            objRemoveBlackUser = profileRepository.removeBlackUser(str, str2, c226431);
            if (objRemoveBlackUser == coroutine_suspended) {
                return coroutine_suspended;
            }
            blackUserViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c226431.L$1;
            blackUserViewModel = (BlackUserViewModel) c226431.L$0;
            ResultKt.throwOnFailure(objRemoveBlackUser);
        }
        BaseResponse baseResponse = (BaseResponse) objRemoveBlackUser;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                ToastUtils.showToast$default(message, 0, 2, null);
            }
            return Unit.INSTANCE;
        }
        BlackUserRemoveStatus blackUserRemoveStatus = (BlackUserRemoveStatus) baseResponse.getData();
        if (blackUserRemoveStatus == null || (result = blackUserRemoveStatus.getResult()) == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(result), Boxing.boxBoolean(true))) {
            if (Intrinsics.areEqual(str2, "BLOCK")) {
                string = Resource.getString(R$string.block_error);
            } else {
                string = Intrinsics.areEqual(str2, "UNBLOCK") ? Resource.getString(R$string.unblock_error) : null;
            }
            if (string != null) {
                ToastUtils.showToast$default(string, 0, 2, null);
            }
            return Unit.INSTANCE;
        }
        blackUserViewModel.blackUserStatus.postValue(str2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getBlackUserInfo(int i, int i2, @NotNull Continuation<? super Unit> continuation) {
        C226401 c226401;
        BlackUserViewModel blackUserViewModel;
        BaseResponse<BlackUserResourceData> baseResponse;
        if (continuation instanceof C226401) {
            c226401 = (C226401) continuation;
            int i3 = c226401.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c226401.label = i3 - Integer.MIN_VALUE;
            } else {
                c226401 = new C226401(continuation);
            }
        }
        Object blackUserList = c226401.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c226401.label;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(blackUserList);
                ProfileRepository profileRepository = ProfileRepository.INSTANCE;
                c226401.L$0 = this;
                c226401.label = 1;
                blackUserList = profileRepository.getBlackUserList(i, i2, c226401);
                if (blackUserList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                blackUserViewModel = this;
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(blackUserList);
                    return Unit.INSTANCE;
                }
                blackUserViewModel = (BlackUserViewModel) c226401.L$0;
                ResultKt.throwOnFailure(blackUserList);
            }
            baseResponse = (BaseResponse) blackUserList;
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            c226401.L$0 = null;
            c226401.label = 2;
            if (blackUserViewModel.loadBlackUserInfo(c226401) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        if (baseResponse.getData() != null) {
            KVPreferences.INSTANCE.put("black_user_preference", JSON.toJSONString(baseResponse.getData()));
            blackUserViewModel.blackUserInfo.postValue(baseResponse);
        }
        return Unit.INSTANCE;
    }
}
