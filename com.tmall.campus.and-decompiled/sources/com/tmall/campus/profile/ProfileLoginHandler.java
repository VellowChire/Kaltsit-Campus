package com.tmall.campus.profile;

import android.os.Build;
import com.taobao.login4android.broadcast.LoginAction;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.profile.api.ProfileRepository;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.ProfileKeysInfo;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileLoginHandler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0001j\u0002`\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0096\u0002J\u000e\u0010\n\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/profile/ProfileLoginHandler;", "Lkotlin/Function2;", "Lcom/taobao/login4android/broadcast/LoginAction;", "", "", "Lcom/tmall/campus/user/LoginGlobalHandler;", "()V", "invoke", "action", "isAutoLogin", "reportDeviceLogin", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ProfileLoginHandler implements Function2<LoginAction, Boolean, Unit> {

    @NotNull
    public static final ProfileLoginHandler INSTANCE = new ProfileLoginHandler();

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke */
    public /* bridge */ /* synthetic */ Unit mo86887invoke(LoginAction loginAction, Boolean bool) {
        invoke(loginAction, bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ProfileLoginHandler$invoke$1 */
    /* JADX INFO: compiled from: ProfileLoginHandler.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ProfileLoginHandler$invoke$1", m86453f = "ProfileLoginHandler.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C226281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C226281(Continuation<? super C226281> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C226281 c226281 = new C226281(continuation);
            c226281.L$0 = obj;
            return c226281;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C226281) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.tmall.campus.profile.ProfileLoginHandler$invoke$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: ProfileLoginHandler.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/user/biz/ProfileKeysInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.profile.ProfileLoginHandler$invoke$1$1", m86453f = "ProfileLoginHandler.kt", m86454i = {}, m86455l = {18}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ProfileKeysInfo>, Object> {
            int label;

            public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super ProfileKeysInfo> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ProfileUpdater profileUpdater = ProfileUpdater.INSTANCE;
                    this.label = 1;
                    obj = profileUpdater.getProfileConfig(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AnonymousClass1(null), 3, null);
                BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AnonymousClass2(null), 3, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: renamed from: com.tmall.campus.profile.ProfileLoginHandler$invoke$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: ProfileLoginHandler.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.profile.ProfileLoginHandler$invoke$1$2", m86453f = "ProfileLoginHandler.kt", m86454i = {}, m86455l = {22}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;

            public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass2(continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (UserCenter.INSTANCE.getUserLoginOp()) {
                        ProfileLoginHandler profileLoginHandler = ProfileLoginHandler.INSTANCE;
                        this.label = 1;
                        if (profileLoginHandler.reportDeviceLogin(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                UserCenter.INSTANCE.setUserLoginOp(false);
                return Unit.INSTANCE;
            }
        }
    }

    public void invoke(@NotNull LoginAction action, boolean isAutoLogin) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action == LoginAction.NOTIFY_LOGIN_SUCCESS) {
            CoroutineExtensionsKt.appLaunch$default(null, null, new C226281(null), 3, null);
        }
    }

    public final Object reportDeviceLogin(Continuation<? super Unit> continuation) {
        String str;
        String string;
        String str2 = Build.BRAND;
        if ((str2 != null && !StringsKt__StringsJVMKt.isBlank(str2)) || ((str = Build.MODEL) != null && !StringsKt__StringsJVMKt.isBlank(str))) {
            string = str2 + ' ' + Build.MODEL;
        } else {
            string = Resource.getString(R$string.na_device);
        }
        Object objReportDeviceLogin = ProfileRepository.INSTANCE.reportDeviceLogin(string, continuation);
        return objReportDeviceLogin == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objReportDeviceLogin : Unit.INSTANCE;
    }
}
