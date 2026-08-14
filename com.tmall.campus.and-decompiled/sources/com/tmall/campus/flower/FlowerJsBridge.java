package com.tmall.campus.flower;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.webview.IWVWebView;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.FlowerInfo;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.webview.annotations.Version;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: FlowerJsBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(1)
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0018\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0082@¢\u0006\u0002\u0010\r¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/flower/FlowerJsBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "action", "", "params", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "getFlowers", "", "loadFlowers", "(Landroid/taobao/windvane/jsbridge/WVCallBackContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "biz_flowers_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class FlowerJsBridge extends WVApiPlugin {

    /* JADX INFO: renamed from: com.tmall.campus.flower.FlowerJsBridge$loadFlowers$1 */
    /* JADX INFO: compiled from: FlowerJsBridge.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.flower.FlowerJsBridge", m86453f = "FlowerJsBridge.kt", m86454i = {0}, m86455l = {41, 45}, m86456m = "loadFlowers", m86457n = {"callback"}, m86458s = {"L$0"})
    public static final class C222251 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C222251(Continuation<? super C222251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowerJsBridge.this.loadFlowers(null, this);
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (Intrinsics.areEqual(action, "getFlowers")) {
            getFlowers(callback);
            return true;
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError$default(callback, "the method: " + action + " is not supported!", null, null, 6, null);
        return true;
    }

    /* JADX INFO: renamed from: com.tmall.campus.flower.FlowerJsBridge$getFlowers$1 */
    /* JADX INFO: compiled from: FlowerJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.flower.FlowerJsBridge$getFlowers$1", m86453f = "FlowerJsBridge.kt", m86454i = {}, m86455l = {37}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C222241(WVCallBackContext wVCallBackContext, Continuation<? super C222241> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return FlowerJsBridge.this.new C222241(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowerJsBridge flowerJsBridge = FlowerJsBridge.this;
                WVCallBackContext wVCallBackContext = this.$callback;
                this.label = 1;
                if (flowerJsBridge.loadFlowers(wVCallBackContext, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void getFlowers(WVCallBackContext callback) {
        IWVWebView webview;
        Context context = (callback == null || (webview = callback.getWebview()) == null) ? null : webview.getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null) {
            CoroutineExtensionsKt.launch$default(appCompatActivity, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C222241(callback, null), 2, (Object) null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadFlowers(final WVCallBackContext wVCallBackContext, Continuation<? super Unit> continuation) {
        C222251 c222251;
        if (continuation instanceof C222251) {
            c222251 = (C222251) continuation;
            int i = c222251.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c222251.label = i - Integer.MIN_VALUE;
            } else {
                c222251 = new C222251(continuation);
            }
        }
        Object objIsLogin = c222251.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c222251.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objIsLogin);
            UserCenter userCenter = UserCenter.INSTANCE;
            c222251.L$0 = wVCallBackContext;
            c222251.label = 1;
            objIsLogin = userCenter.isLogin(c222251);
            if (objIsLogin == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objIsLogin);
                return Unit.INSTANCE;
            }
            wVCallBackContext = (WVCallBackContext) c222251.L$0;
            ResultKt.throwOnFailure(objIsLogin);
        }
        if (!((Boolean) objIsLogin).booleanValue()) {
            if (wVCallBackContext != null) {
                WindVaneExtensionsKt.safeError(wVCallBackContext, (String) null);
            }
            return Unit.INSTANCE;
        }
        FlowerRepository flowerRepository = FlowerRepository.INSTANCE;
        Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.tmall.campus.flower.FlowerJsBridge.loadFlowers.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Integer num) {
                FlowerInfo value = FlowerRepository.INSTANCE.getFlowerInfo().getValue();
                Log.d("FlowerViewModel", "getFlowers: " + value);
                HashMap map = new HashMap();
                map.put("unClaimedFlowers", Integer.valueOf(num != null ? num.intValue() : 0));
                map.put("totalFlowers", Integer.valueOf(value != null ? value.getAmount() : 0));
                WVResult wVResult = new WVResult();
                wVResult.addData("data", new JSONObject((Map<?, ?>) map));
                WVCallBackContext wVCallBackContext2 = wVCallBackContext;
                if (wVCallBackContext2 != null) {
                    WindVaneExtensionsKt.safeSuccess(wVCallBackContext2, wVResult);
                }
            }
        };
        c222251.L$0 = null;
        c222251.label = 2;
        if (flowerRepository.getLatestFlowers(function1, c222251) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
