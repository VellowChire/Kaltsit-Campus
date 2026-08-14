package com.tmall.campus.user.plugin;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.alibaba.fastjson.JSON;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.tmall.campus.route.IEcommerceService;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.UserApiManager;
import com.tmall.campus.user.biz.UserDataSpace;
import com.tmall.campus.user.biz.UserInfo;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.webview.annotations.Version;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: UserJsBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(2)
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J&\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/user/plugin/UserJsBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", "bindWdMall", "", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "action", "", "params", "getUserInfo", "Companion", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class UserJsBridge extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -354742794) {
                if (iHashCode != -75444956) {
                    if (iHashCode == 989497630 && action.equals("bindWdMall")) {
                        bindWdMall(callback);
                        return true;
                    }
                } else if (action.equals("getInfo")) {
                    getUserInfo(callback);
                    return true;
                }
            } else if (action.equals("userInfoDidChange")) {
                UserApiManager.INSTANCE.updateUserInfo();
                if (callback == null) {
                    return true;
                }
                WindVaneExtensionsKt.safeSuccess(callback, (JSONObject) null);
                return true;
            }
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError$default(callback, "the method: " + action + " is not supported!", null, null, 6, null);
        return true;
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.plugin.UserJsBridge$bindWdMall$1 */
    /* JADX INFO: compiled from: UserJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.plugin.UserJsBridge$bindWdMall$1", m86453f = "UserJsBridge.kt", m86454i = {}, m86455l = {45, 56}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C230091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230091(WVCallBackContext wVCallBackContext, Continuation<? super C230091> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C230091(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C230091) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x009f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            UserInfo.VDInfo vdInfo;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserCenter userCenter = UserCenter.INSTANCE;
                this.label = 1;
                obj = userCenter.isLogin(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        WindVaneExtensionsKt.safeSuccess(this.$callback, "true");
                    } else {
                        WindVaneExtensionsKt.safeError$default(this.$callback, null, 1, null);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "USER_NOT_LOGIN", null, null, 6, null);
                return Unit.INSTANCE;
            }
            UserInfo value = UserApiManager.INSTANCE.getCurrentUserInfo().getValue();
            if (value != null && (vdInfo = value.getVdInfo()) != null && Intrinsics.areEqual(vdInfo.getBindSuccess(), Boxing.boxBoolean(true))) {
                WindVaneExtensionsKt.safeSuccess(this.$callback, "true");
                return Unit.INSTANCE;
            }
            Context context = this.$callback.getWebview().getContext();
            IEcommerceService iEcommerceService = (IEcommerceService) DRouter.build(IEcommerceService.class).getService(new Object[0]);
            if (iEcommerceService != null) {
                Intrinsics.checkNotNull(context);
                this.label = 2;
                obj = iEcommerceService.auth(context, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!((Boolean) obj).booleanValue()) {
                }
                return Unit.INSTANCE;
            }
            WindVaneExtensionsKt.safeError$default(this.$callback, null, 1, null);
            return Unit.INSTANCE;
        }
    }

    public final void bindWdMall(WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, null, null, new C230091(callback, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.plugin.UserJsBridge$getUserInfo$1 */
    /* JADX INFO: compiled from: UserJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.plugin.UserJsBridge$getUserInfo$1", m86453f = "UserJsBridge.kt", m86454i = {}, m86455l = {67}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C230101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230101(WVCallBackContext wVCallBackContext, Continuation<? super C230101> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C230101(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C230101) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    UserCenter userCenter = UserCenter.INSTANCE;
                    this.label = 1;
                    obj = userCenter.isLogin(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                WindVaneExtensionsKt.safeError(this.$callback, e.getMessage());
            }
            if (!((Boolean) obj).booleanValue()) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "USER_NOT_LOGIN", null, null, 6, null);
                return Unit.INSTANCE;
            }
            UserInfo value = UserApiManager.INSTANCE.getCurrentUserInfo().getValue();
            if (value != null) {
                JSONObject jSONObject = new JSONObject(JSON.toJSONString(value));
                jSONObject.put("userId", UserCenter.INSTANCE.getUIDSync());
                WindVaneExtensionsKt.safeSuccess(this.$callback, jSONObject);
            } else {
                UserInfo cacheUserInfo = UserDataSpace.INSTANCE.getCacheUserInfo();
                if (cacheUserInfo != null) {
                    JSONObject jSONObject2 = new JSONObject(JSON.toJSONString(cacheUserInfo));
                    jSONObject2.put("userId", UserCenter.INSTANCE.getUIDSync());
                    WindVaneExtensionsKt.safeSuccess(this.$callback, jSONObject2);
                } else {
                    WindVaneExtensionsKt.safeError$default(this.$callback, "no user info", null, null, 6, null);
                }
            }
            return Unit.INSTANCE;
        }
    }

    private final void getUserInfo(WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getIO(), null, new C230101(callback, null), 2, null);
        }
    }
}
