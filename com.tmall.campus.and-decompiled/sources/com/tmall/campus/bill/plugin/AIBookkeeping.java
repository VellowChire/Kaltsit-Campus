package com.tmall.campus.bill.plugin;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.webview.IWVWebView;
import com.alibaba.fastjson.JSON;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.tmall.campus.bill.bean.BillParams;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.route.WVCallbackManager;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.webview.annotations.Version;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIBookkeeping.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(1)
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0012\u001a\u0004\u0018\u00010\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/bill/plugin/AIBookkeeping;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "", "action", "params", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callback", "", IMUSWeexWatchAdapter.RECORD_EXECUTE, "(Ljava/lang/String;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "Lkotlinx/coroutines/Job;", "openInput", "(Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Lkotlinx/coroutines/Job;", "Lcom/tmall/campus/route/INavigator;", "navigator$delegate", "Lkotlin/Lazy;", "getNavigator", "()Lcom/tmall/campus/route/INavigator;", "navigator", "<init>", "()V", "Companion", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class AIBookkeeping extends WVApiPlugin {

    /* JADX INFO: renamed from: navigator$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy navigator = LazyKt__LazyJVMKt.lazy(new Function0<INavigator>() { // from class: com.tmall.campus.bill.plugin.AIBookkeeping$navigator$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final INavigator invoke() {
            return (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
        }
    });

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (Intrinsics.areEqual(action, "openInput")) {
            openInput(params, callback);
            return true;
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError(callback, "the method: " + action + " is not supported!");
        return true;
    }

    /* JADX INFO: renamed from: com.tmall.campus.bill.plugin.AIBookkeeping$openInput$1 */
    /* JADX INFO: compiled from: AIBookkeeping.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bill.plugin.AIBookkeeping$openInput$1", m86453f = "AIBookkeeping.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215151(String str, WVCallBackContext wVCallBackContext, Continuation<? super C215151> continuation) {
            super(2, continuation);
            this.$params = str;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215151(this.$params, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            BillParams billParams;
            String mode;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                billParams = (BillParams) JSON.parseObject(this.$params, BillParams.class);
            } catch (Exception e) {
                WindVaneExtensionsKt.safeError(this.$callback, e.getMessage());
            }
            if (billParams != null && (mode = billParams.getMode()) != null && mode.length() != 0) {
                IWVWebView webview = this.$callback.getWebview();
                WVCallbackManager.INSTANCE.openUriForResult(webview != null ? webview.getContext() : null, "aiBookkeeping/input", this.$callback, TuplesKt.m86450to("bill_params", billParams));
                return Unit.INSTANCE;
            }
            WindVaneExtensionsKt.safeError(this.$callback, "invalid params!");
            return Unit.INSTANCE;
        }
    }

    public final Job openInput(String params, WVCallBackContext callback) {
        if (callback != null) {
            return WindVaneExtensionsKt.launch$default(callback, Dispatchers.getMain(), null, new C215151(params, callback, null), 2, null);
        }
        return null;
    }
}
