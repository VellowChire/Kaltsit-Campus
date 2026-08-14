package com.tmall.campus.bizwebview.openapi;

import android.app.Activity;
import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.webview.IWVWebView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSON;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.example.caller.BankABCCaller;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.bizwebview.R$string;
import com.tmall.campus.bizwebview.openapi.bean.AuthToken;
import com.tmall.campus.bizwebview.openapi.bean.PathPlanParam;
import com.tmall.campus.bizwebview.plugin.Navigator;
import com.tmall.campus.cashier.AliPay;
import com.tmall.campus.p1499ui.util.AMapUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.BottomTextListDialog;
import com.tmall.campus.route.RoutePath;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.UserDataSpace;
import com.tmall.campus.user.biz.UserInfo;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: OpenApiJsBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0014\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0014\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/openapi/OpenApiJsBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "action", "", "params", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "getAuthToken", "Lkotlinx/coroutines/Job;", "getOpenUserId", "getStudentAuthInfo", "openAbcPay", "openPathPlan", "openScanCode", "", "openSesameCredit", "openSystemBrowser", "Companion", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class OpenApiJsBridge extends WVApiPlugin {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (action != null) {
            switch (action.hashCode()) {
                case -1424405274:
                    if (action.equals("abcPay")) {
                        openAbcPay(params, callback);
                        return true;
                    }
                    break;
                case -1334590767:
                    if (action.equals("sesameCredit")) {
                        openSesameCredit(params, callback);
                        return true;
                    }
                    break;
                case -891002358:
                    if (action.equals("scanCode")) {
                        openScanCode(callback);
                        return true;
                    }
                    break;
                case -608702565:
                    if (action.equals("getStudentAuthInfo")) {
                        getStudentAuthInfo(callback);
                        return true;
                    }
                    break;
                case -605855793:
                    if (action.equals("openSystemBrowser")) {
                        openSystemBrowser(params, callback);
                        return true;
                    }
                    break;
                case 106797350:
                    if (action.equals("getOpenUserId")) {
                        getOpenUserId(callback);
                        return true;
                    }
                    break;
                case 1234290926:
                    if (action.equals("pathPlan")) {
                        openPathPlan(params, callback);
                        return true;
                    }
                    break;
                case 1440982651:
                    if (action.equals("getAuthToken")) {
                        getAuthToken(callback);
                        return true;
                    }
                    break;
            }
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError$default(callback, "the method: " + action + " is not supported!", null, null, 6, null);
        return true;
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.openapi.OpenApiJsBridge$openAbcPay$1 */
    /* JADX INFO: compiled from: OpenApiJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.openapi.OpenApiJsBridge$openAbcPay$1", m86453f = "OpenApiJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215281(WVCallBackContext wVCallBackContext, String str, Continuation<? super C215281> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
            this.$params = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215281(this.$callback, this.$params, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215281) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String string;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            IWVWebView webview = this.$callback.getWebview();
            Context context = webview != null ? webview.getContext() : null;
            FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
            if (fragmentActivity == null) {
                return Unit.INSTANCE;
            }
            try {
                string = JSON.parseObject(this.$params).getString("token");
            } catch (Exception unused) {
                WVCallBackContext wVCallBackContext = this.$callback;
                WVResult RET_PARAM_ERR = WVResult.RET_PARAM_ERR;
                Intrinsics.checkNotNullExpressionValue(RET_PARAM_ERR, "RET_PARAM_ERR");
                WindVaneExtensionsKt.safeError(wVCallBackContext, RET_PARAM_ERR);
            }
            if (string != null && !StringsKt__StringsJVMKt.isBlank(string)) {
                if (BankABCCaller.isBankABCAvaiable(fragmentActivity)) {
                    BankABCCaller.startBankABC(fragmentActivity, fragmentActivity.getPackageName(), fragmentActivity.getClass().getName(), "pay", string);
                } else {
                    WindVaneExtensionsKt.safeError(this.$callback, "HY_PARAM_ERR", Resource.getString(R$string.not_install_abc), "APP_NOT_INSTALLED");
                }
                return Unit.INSTANCE;
            }
            WVCallBackContext wVCallBackContext2 = this.$callback;
            WVResult RET_PARAM_ERR2 = WVResult.RET_PARAM_ERR;
            Intrinsics.checkNotNullExpressionValue(RET_PARAM_ERR2, "RET_PARAM_ERR");
            WindVaneExtensionsKt.safeError(wVCallBackContext2, RET_PARAM_ERR2);
            return Unit.INSTANCE;
        }
    }

    public final Job openAbcPay(String params, WVCallBackContext callback) {
        if (callback != null) {
            return WindVaneExtensionsKt.launch$default(callback, null, null, new C215281(callback, params, null), 3, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.openapi.OpenApiJsBridge$openPathPlan$1 */
    /* JADX INFO: compiled from: OpenApiJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.openapi.OpenApiJsBridge$openPathPlan$1", m86453f = "OpenApiJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215291(WVCallBackContext wVCallBackContext, String str, Continuation<? super C215291> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
            this.$params = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215291(this.$callback, this.$params, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215291) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ArrayList<String> arrayListArrayListOf;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            IWVWebView webview = this.$callback.getWebview();
            Context context = webview != null ? webview.getContext() : null;
            final FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
            if (fragmentActivity == null) {
                return Unit.INSTANCE;
            }
            if (AMapUtils.INSTANCE.isInstallAMap()) {
                arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(Resource.getString(R$string.amap));
            } else {
                arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(Resource.getString(R$string.install_amap));
            }
            BottomTextListDialog bottomTextListDialogNewInstance = BottomTextListDialog.INSTANCE.newInstance(arrayListArrayListOf);
            final String str = this.$params;
            final WVCallBackContext wVCallBackContext = this.$callback;
            bottomTextListDialogNewInstance.setOnClick(new Function1<String, Unit>() { // from class: com.tmall.campus.bizwebview.openapi.OpenApiJsBridge.openPathPlan.1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                    invoke2(str2);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (Intrinsics.areEqual(it, Resource.getString(R$string.amap))) {
                        try {
                            PathPlanParam pathPlanParam = (PathPlanParam) JSON.parseObject(str, PathPlanParam.class);
                            AMapUtils.INSTANCE.gotoAMap(fragmentActivity, pathPlanParam.getSlat(), pathPlanParam.getSlon(), pathPlanParam.getSname(), pathPlanParam.getDlat(), pathPlanParam.getDlon(), pathPlanParam.getDname(), pathPlanParam.getT(), pathPlanParam.getRideType());
                            WindVaneExtensionsKt.safeSuccess(wVCallBackContext, (JSONObject) null);
                            return;
                        } catch (Exception unused) {
                            WVCallBackContext wVCallBackContext2 = wVCallBackContext;
                            WVResult RET_PARAM_ERR = WVResult.RET_PARAM_ERR;
                            Intrinsics.checkNotNullExpressionValue(RET_PARAM_ERR, "RET_PARAM_ERR");
                            WindVaneExtensionsKt.safeError(wVCallBackContext2, RET_PARAM_ERR);
                            return;
                        }
                    }
                    if (Intrinsics.areEqual(it, Resource.getString(R$string.install_amap))) {
                        AMapUtils.INSTANCE.gotoInstallAMap();
                        WindVaneExtensionsKt.safeError$default(wVCallBackContext, "AMAP_NOT_INSTALLED", null, null, 6, null);
                    }
                }
            });
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            bottomTextListDialogNewInstance.show(supportFragmentManager, (String) null);
            return Unit.INSTANCE;
        }
    }

    public final Job openPathPlan(String params, WVCallBackContext callback) {
        if (callback != null) {
            return WindVaneExtensionsKt.launch$default(callback, null, null, new C215291(callback, params, null), 3, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.openapi.OpenApiJsBridge$openSesameCredit$1 */
    /* JADX INFO: compiled from: OpenApiJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.openapi.OpenApiJsBridge$openSesameCredit$1", m86453f = "OpenApiJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215301(WVCallBackContext wVCallBackContext, String str, Continuation<? super C215301> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
            this.$params = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215301(this.$callback, this.$params, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215301) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String string;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            IWVWebView webview = this.$callback.getWebview();
            Context context = webview != null ? webview.getContext() : null;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null) {
                return Unit.INSTANCE;
            }
            try {
                string = JSON.parseObject(this.$params).getString("orderString");
            } catch (Exception unused) {
                WVCallBackContext wVCallBackContext = this.$callback;
                WVResult RET_PARAM_ERR = WVResult.RET_PARAM_ERR;
                Intrinsics.checkNotNullExpressionValue(RET_PARAM_ERR, "RET_PARAM_ERR");
                WindVaneExtensionsKt.safeError(wVCallBackContext, RET_PARAM_ERR);
            }
            if (string != null && !StringsKt__StringsJVMKt.isBlank(string)) {
                AliPay aliPay = AliPay.INSTANCE;
                Intrinsics.checkNotNull(string);
                final WVCallBackContext wVCallBackContext2 = this.$callback;
                aliPay.callAliPay(activity, string, new Function2<Boolean, String, Unit>() { // from class: com.tmall.campus.bizwebview.openapi.OpenApiJsBridge.openSesameCredit.1.1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: invoke */
                    public /* bridge */ /* synthetic */ Unit mo86887invoke(Boolean bool, String str) {
                        invoke(bool.booleanValue(), str);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean z, @Nullable String str) {
                        if (z) {
                            WindVaneExtensionsKt.safeSuccess(wVCallBackContext2, (JSONObject) null);
                        } else {
                            WindVaneExtensionsKt.safeError(wVCallBackContext2, str);
                        }
                    }
                });
                return Unit.INSTANCE;
            }
            WVCallBackContext wVCallBackContext3 = this.$callback;
            WVResult RET_PARAM_ERR2 = WVResult.RET_PARAM_ERR;
            Intrinsics.checkNotNullExpressionValue(RET_PARAM_ERR2, "RET_PARAM_ERR");
            WindVaneExtensionsKt.safeError(wVCallBackContext3, RET_PARAM_ERR2);
            return Unit.INSTANCE;
        }
    }

    public final Job openSesameCredit(String params, WVCallBackContext callback) {
        if (callback != null) {
            return WindVaneExtensionsKt.launch$default(callback, null, null, new C215301(callback, params, null), 3, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.openapi.OpenApiJsBridge$openSystemBrowser$1 */
    /* JADX INFO: compiled from: OpenApiJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.openapi.OpenApiJsBridge$openSystemBrowser$1", m86453f = "OpenApiJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215311(String str, WVCallBackContext wVCallBackContext, Continuation<? super C215311> continuation) {
            super(2, continuation);
            this.$params = str;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215311(this.$params, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215311) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String string;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                string = JSON.parseObject(this.$params).getString(ContentProviderManager.PROVIDER_URI);
            } catch (Exception unused) {
                WVCallBackContext wVCallBackContext = this.$callback;
                WVResult RET_PARAM_ERR = WVResult.RET_PARAM_ERR;
                Intrinsics.checkNotNullExpressionValue(RET_PARAM_ERR, "RET_PARAM_ERR");
                WindVaneExtensionsKt.safeError(wVCallBackContext, RET_PARAM_ERR);
            }
            if (string != null && string.length() != 0) {
                Intrinsics.checkNotNull(string);
                if (StringsKt__StringsJVMKt.startsWith$default(string, "http", false, 2, null)) {
                    Context context = this.$callback.getWebview().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    RouterExtensionsKt.openSystemBrowser(context, string);
                    return Unit.INSTANCE;
                }
            }
            WVCallBackContext wVCallBackContext2 = this.$callback;
            WVResult RET_PARAM_ERR2 = WVResult.RET_PARAM_ERR;
            Intrinsics.checkNotNullExpressionValue(RET_PARAM_ERR2, "RET_PARAM_ERR");
            WindVaneExtensionsKt.safeError(wVCallBackContext2, RET_PARAM_ERR2);
            return Unit.INSTANCE;
        }
    }

    public final Job openSystemBrowser(String params, WVCallBackContext callback) {
        if (callback != null) {
            return WindVaneExtensionsKt.launch$default(callback, null, null, new C215311(params, callback, null), 3, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.openapi.OpenApiJsBridge$getStudentAuthInfo$1 */
    /* JADX INFO: compiled from: OpenApiJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.openapi.OpenApiJsBridge$getStudentAuthInfo$1", m86453f = "OpenApiJsBridge.kt", m86454i = {}, m86455l = {148}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215271(WVCallBackContext wVCallBackContext, Continuation<? super C215271> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215271(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            UserInfo.StudentAuth studentAuth;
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
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "NOT_LOGIN", null, null, 6, null);
                return Unit.INSTANCE;
            }
            UserInfo value = UserCenter.INSTANCE.getUserLiveData().getValue();
            if (value == null || (studentAuth = value.getStudentAuth()) == null) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "NOT_AUTH_INFO", null, null, 6, null);
                return Unit.INSTANCE;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("campusName", studentAuth.getCampusName());
            jSONObject.put("authStatus", studentAuth.getAuthStatus());
            jSONObject.put("enrollmentTime", studentAuth.getEnrollmentTime());
            jSONObject.put("passAuth", studentAuth.getPassAuth());
            jSONObject.put("successBy", studentAuth.getSuccessBy());
            jSONObject.put("ext", studentAuth.getExt());
            WindVaneExtensionsKt.safeSuccess(this.$callback, jSONObject);
            return Unit.INSTANCE;
        }
    }

    public final Job getStudentAuthInfo(WVCallBackContext callback) {
        if (callback != null) {
            return WindVaneExtensionsKt.launch$default(callback, null, null, new C215271(callback, null), 3, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.openapi.OpenApiJsBridge$getOpenUserId$1 */
    /* JADX INFO: compiled from: OpenApiJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.openapi.OpenApiJsBridge$getOpenUserId$1", m86453f = "OpenApiJsBridge.kt", m86454i = {}, m86455l = {165}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215261(WVCallBackContext wVCallBackContext, Continuation<? super C215261> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215261(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215261) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String openUserId;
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
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "NOT_LOGIN", null, null, 6, null);
                return Unit.INSTANCE;
            }
            UserInfo value = UserCenter.INSTANCE.getUserLiveData().getValue();
            if (value != null) {
                openUserId = value.getOpenUserId();
            } else {
                UserInfo cacheUserInfo = UserDataSpace.INSTANCE.getCacheUserInfo();
                openUserId = cacheUserInfo != null ? cacheUserInfo.getOpenUserId() : null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("openUserId", openUserId);
            WindVaneExtensionsKt.safeSuccess(this.$callback, jSONObject);
            return Unit.INSTANCE;
        }
    }

    public final Job getOpenUserId(WVCallBackContext callback) {
        if (callback != null) {
            return WindVaneExtensionsKt.launch$default(callback, null, null, new C215261(callback, null), 3, null);
        }
        return null;
    }

    public final void openScanCode(WVCallBackContext callback) {
        IWVWebView webview;
        Navigator.INSTANCE.openPage((callback == null || (webview = callback.getWebview()) == null) ? null : webview.getContext(), RoutePath.INSTANCE.buildNativeRouteUri("/tools/scan"), callback);
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.openapi.OpenApiJsBridge$getAuthToken$1 */
    /* JADX INFO: compiled from: OpenApiJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.openapi.OpenApiJsBridge$getAuthToken$1", m86453f = "OpenApiJsBridge.kt", m86454i = {}, m86455l = {189}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215251(WVCallBackContext wVCallBackContext, Continuation<? super C215251> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215251(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215251) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            APIResponse<AuthToken> aPIResponseExecute;
            AuthToken authTokenBody;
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
                e.printStackTrace();
                WindVaneExtensionsKt.safeError$default(this.$callback, "OBTAIN_TOKEN_FAILED: " + e.getMessage(), null, null, 6, null);
            }
            if (!((Boolean) obj).booleanValue()) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "USER_NOT_LOGIN", null, null, 6, null);
                return Unit.INSTANCE;
            }
            APICall<AuthToken> authToken = ((OpenApiService) APICenter.get().create(OpenApiService.class)).getAuthToken();
            String accessToken = (authToken == null || (aPIResponseExecute = authToken.execute()) == null || (authTokenBody = aPIResponseExecute.body()) == null) ? null : authTokenBody.getAccessToken();
            if (accessToken != null && accessToken.length() != 0) {
                WindVaneExtensionsKt.safeSuccess(this.$callback, accessToken);
                return Unit.INSTANCE;
            }
            WindVaneExtensionsKt.safeError$default(this.$callback, "TOKEN_SERVICE_ERROR", null, null, 6, null);
            return Unit.INSTANCE;
        }
    }

    public final Job getAuthToken(WVCallBackContext callback) {
        if (callback != null) {
            return WindVaneExtensionsKt.launch$default(callback, null, null, new C215251(callback, null), 3, null);
        }
        return null;
    }
}
