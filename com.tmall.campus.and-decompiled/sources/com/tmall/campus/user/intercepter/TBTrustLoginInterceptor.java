package com.tmall.campus.user.intercepter;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.didi.drouter.router.IRouterInterceptor;
import com.didi.drouter.router.Request;
import com.tmall.campus.user.UserCallback;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.UserLogger;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TBTrustLoginInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/user/intercepter/TBTrustLoginInterceptor;", "Lcom/didi/drouter/router/IRouterInterceptor;", "()V", "handle", "", "request", "Lcom/didi/drouter/router/Request;", "Companion", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TBTrustLoginInterceptor implements IRouterInterceptor {
    @Override // com.didi.drouter.router.IRouterInterceptor
    public void handle(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        UserLogger.INSTANCE.m78665d("taobao login interceptor start");
        Context context = request.getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity == null) {
            request.getInterceptor().onInterrupt();
        } else {
            CoroutineExtensionsKt.launch$default(appCompatActivity, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C230061(request, appCompatActivity, null), 2, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.intercepter.TBTrustLoginInterceptor$handle$1 */
    /* JADX INFO: compiled from: TBTrustLoginInterceptor.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.intercepter.TBTrustLoginInterceptor$handle$1", m86453f = "TBTrustLoginInterceptor.kt", m86454i = {}, m86455l = {28, 40, 44}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C230061 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AppCompatActivity $activity;
        final /* synthetic */ Request $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230061(Request request, AppCompatActivity appCompatActivity, Continuation<? super C230061> continuation) {
            super(2, continuation);
            this.$request = request;
            this.$activity = appCompatActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C230061(this.$request, this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C230061) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String string = this.$request.getString("userSite");
                if (string == null || string.length() == 0 || Intrinsics.areEqual(string, "TAO_BAO")) {
                    UserCenter userCenter = UserCenter.INSTANCE;
                    AppCompatActivity appCompatActivity = this.$activity;
                    final Request request = this.$request;
                    UserCallback userCallback = new UserCallback() { // from class: com.tmall.campus.user.intercepter.TBTrustLoginInterceptor.handle.1.1
                        @Override // com.tmall.campus.user.UserCallback
                        public void callback(boolean result) {
                            if (result) {
                                request.getInterceptor().onContinue();
                            } else {
                                request.getInterceptor().onInterrupt();
                            }
                        }
                    };
                    this.label = 1;
                    if (userCenter.fullLogin(appCompatActivity, userCallback, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                UserCenter userCenter2 = UserCenter.INSTANCE;
                this.label = 2;
                obj = userCenter2.isLogin(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        this.$request.getInterceptor().onContinue();
                        return Unit.INSTANCE;
                    }
                    UserCenter userCenter3 = UserCenter.INSTANCE;
                    this.label = 3;
                    obj = userCenter3.campusLogin(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            }
            if (((Boolean) obj).booleanValue()) {
                this.$request.getInterceptor().onContinue();
            } else {
                this.$request.getInterceptor().onInterrupt();
            }
            return Unit.INSTANCE;
        }
    }
}
