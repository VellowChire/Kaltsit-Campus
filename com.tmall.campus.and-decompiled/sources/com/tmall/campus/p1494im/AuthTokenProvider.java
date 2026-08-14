package com.tmall.campus.p1494im;

import com.alibaba.dingpaas.base.DPSAuthToken;
import com.alibaba.dingpaas.base.DPSAuthTokenCallback;
import com.alibaba.dingpaas.base.DPSAuthTokenExpiredReason;
import com.alibaba.dingpaas.base.DPSAuthTokenGotCallback;
import com.alibaba.dingpaas.base.DPSUserId;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.utils.AppInfo;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AuthTokenProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J&\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/im/AuthTokenProvider;", "Lcom/alibaba/dingpaas/base/DPSAuthTokenCallback;", "()V", "getAuthToken", "", "callback", "Lcom/alibaba/dingpaas/base/DPSAuthTokenGotCallback;", "onCallback", "s", "Lcom/alibaba/dingpaas/base/DPSUserId;", "reason", "Lcom/alibaba/dingpaas/base/DPSAuthTokenExpiredReason;", "campus_im_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AuthTokenProvider implements DPSAuthTokenCallback {

    /* JADX INFO: renamed from: com.tmall.campus.im.AuthTokenProvider$onCallback$1 */
    /* JADX INFO: compiled from: AuthTokenProvider.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.im.AuthTokenProvider$onCallback$1", m86453f = "AuthTokenProvider.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DPSAuthTokenGotCallback $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C223281(DPSAuthTokenGotCallback dPSAuthTokenGotCallback, Continuation<? super C223281> continuation) {
            super(2, continuation);
            this.$callback = dPSAuthTokenGotCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AuthTokenProvider.this.new C223281(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223281) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AuthTokenProvider.this.getAuthToken(this.$callback);
            return Unit.INSTANCE;
        }
    }

    @Override // com.alibaba.dingpaas.base.DPSAuthTokenCallback
    public void onCallback(@Nullable DPSUserId s, @Nullable DPSAuthTokenGotCallback callback, @Nullable DPSAuthTokenExpiredReason reason) {
        CoroutineExtensionsKt.launch$default(AppInfo.getAppContext(), (CoroutineContext) null, (CoroutineStart) null, new C223281(callback, null), 3, (Object) null);
    }

    public final void getAuthToken(DPSAuthTokenGotCallback callback) {
        APIResponse<AuthTokenInfo> aPIResponseExecute;
        try {
            APICall<AuthTokenInfo> authToken = ((IMApiService) APICenter.get().create(IMApiService.class)).getAuthToken();
            AuthTokenInfo authTokenInfoBody = (authToken == null || (aPIResponseExecute = authToken.execute()) == null) ? null : aPIResponseExecute.body();
            DPSAuthToken dPSAuthToken = new DPSAuthToken(authTokenInfoBody != null ? authTokenInfoBody.getAccessToken() : null, authTokenInfoBody != null ? authTokenInfoBody.getRefreshToken() : null);
            if (callback != null) {
                callback.onSuccess(dPSAuthToken);
            }
        } catch (Exception e) {
            if (callback != null) {
                callback.onFailure(1, e.getMessage());
            }
        }
    }
}
