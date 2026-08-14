package com.tmall.campus.utils.extensions;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.webview.IWVWebView;
import androidx.appcompat.app.AppCompatActivity;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: WindVaneExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u001aP\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0002\b\n¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0011\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a1\u0010\u0011\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0011\u0010\u0017\u001a\u001b\u0010\u001a\u001a\u00020\b*\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0019\u0010\u001a\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001c\u001a\u0019\u0010\u001a\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001d¢\u0006\u0004\b\u001a\u0010\u001e\u001a\u001d\u0010\u0011\u001a\u00020\b*\u00020\u00002\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0011\u0010\u001c\u001a\u0019\u0010\u001a\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u0012¨\u0006\u001f"}, m86443d2 = {"Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "Lkotlin/coroutines/CoroutineContext;", AtomString.ATOM_EXT_context, "Lkotlinx/coroutines/CoroutineStart;", "start", "Lkotlin/Function2;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", AtomString.ATOM_EXT_block, "Lkotlinx/coroutines/Job;", "launch", "(Landroid/taobao/windvane/jsbridge/WVCallBackContext;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/Job;", "Landroid/taobao/windvane/jsbridge/WVResult;", "wvResult", "safeError", "(Landroid/taobao/windvane/jsbridge/WVCallBackContext;Landroid/taobao/windvane/jsbridge/WVResult;)V", "", "retCode", "message", "code", "(Landroid/taobao/windvane/jsbridge/WVCallBackContext;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lorg/json/JSONObject;", "data", "safeSuccess", "(Landroid/taobao/windvane/jsbridge/WVCallBackContext;Lorg/json/JSONObject;)V", "(Landroid/taobao/windvane/jsbridge/WVCallBackContext;Ljava/lang/String;)V", "", "(Landroid/taobao/windvane/jsbridge/WVCallBackContext;I)V", "campus_utils_release"}, m86444k = 2, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWindVaneExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindVaneExtensions.kt\ncom/tmall/campus/utils/extensions/WindVaneExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n"})
public final class WindVaneExtensionsKt {
    public static /* synthetic */ Job launch$default(WVCallBackContext wVCallBackContext, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getIO();
        }
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return launch(wVCallBackContext, coroutineContext, coroutineStart, function2);
    }

    @Nullable
    public static final Job launch(@NotNull WVCallBackContext wVCallBackContext, @NotNull CoroutineContext context, @NotNull CoroutineStart start, @NotNull Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(wVCallBackContext, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(block, "block");
        IWVWebView webview = wVCallBackContext.getWebview();
        Context context2 = webview != null ? webview.getContext() : null;
        AppCompatActivity appCompatActivity = context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null;
        if (appCompatActivity != null) {
            return CoroutineExtensionsKt.launch(appCompatActivity, context, start, block);
        }
        return null;
    }

    public static final void safeError(@NotNull final WVCallBackContext wVCallBackContext, @NotNull final WVResult wvResult) {
        Intrinsics.checkNotNullParameter(wVCallBackContext, "<this>");
        Intrinsics.checkNotNullParameter(wvResult, "wvResult");
        IWVWebView webview = wVCallBackContext.getWebview();
        if (webview != null) {
            webview._post(new Runnable() { // from class: com.tmall.campus.utils.extensions.WindVaneExtensionsKt$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    WindVaneExtensionsKt.safeError$lambda$0(wVCallBackContext, wvResult);
                }
            });
        }
    }

    public static final void safeError$lambda$0(WVCallBackContext this_safeError, WVResult wvResult) {
        Intrinsics.checkNotNullParameter(this_safeError, "$this_safeError");
        Intrinsics.checkNotNullParameter(wvResult, "$wvResult");
        this_safeError.error(wvResult);
    }

    public static /* synthetic */ void safeError$default(WVCallBackContext wVCallBackContext, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        safeError(wVCallBackContext, str, str2, str3);
    }

    public static final void safeError(@NotNull final WVCallBackContext wVCallBackContext, @NotNull String retCode, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(wVCallBackContext, "<this>");
        Intrinsics.checkNotNullParameter(retCode, "retCode");
        final WVResult wVResult = new WVResult();
        if (str != null && str.length() != 0) {
            wVResult.addData("message", str);
        }
        if (str2 != null && str2.length() != 0) {
            wVResult.addData("code", str2);
        }
        wVResult.setResult(retCode);
        IWVWebView webview = wVCallBackContext.getWebview();
        if (webview != null) {
            webview._post(new Runnable() { // from class: com.tmall.campus.utils.extensions.WindVaneExtensionsKt$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    WindVaneExtensionsKt.safeError$lambda$1(wVCallBackContext, wVResult);
                }
            });
        }
    }

    public static final void safeError$lambda$1(WVCallBackContext this_safeError, WVResult wvResult) {
        Intrinsics.checkNotNullParameter(this_safeError, "$this_safeError");
        Intrinsics.checkNotNullParameter(wvResult, "$wvResult");
        this_safeError.error(wvResult);
    }

    public static final void safeSuccess(@NotNull final WVCallBackContext wVCallBackContext, @Nullable JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(wVCallBackContext, "<this>");
        final WVResult wVResult = new WVResult();
        Object obj = jSONObject;
        if (jSONObject == null) {
            obj = Boolean.TRUE;
        }
        wVResult.addData("data", obj);
        IWVWebView webview = wVCallBackContext.getWebview();
        if (webview != null) {
            webview._post(new Runnable() { // from class: com.tmall.campus.utils.extensions.WindVaneExtensionsKt$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    WindVaneExtensionsKt.safeSuccess$lambda$2(wVCallBackContext, wVResult);
                }
            });
        }
    }

    public static final void safeSuccess$lambda$2(WVCallBackContext this_safeSuccess, WVResult wvResult) {
        Intrinsics.checkNotNullParameter(this_safeSuccess, "$this_safeSuccess");
        Intrinsics.checkNotNullParameter(wvResult, "$wvResult");
        this_safeSuccess.success(wvResult);
    }

    public static final void safeSuccess(@NotNull final WVCallBackContext wVCallBackContext, @NotNull String data) {
        Intrinsics.checkNotNullParameter(wVCallBackContext, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        final WVResult wVResult = new WVResult();
        wVResult.addData("data", data);
        IWVWebView webview = wVCallBackContext.getWebview();
        if (webview != null) {
            webview._post(new Runnable() { // from class: com.tmall.campus.utils.extensions.WindVaneExtensionsKt$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    WindVaneExtensionsKt.safeSuccess$lambda$3(wVCallBackContext, wVResult);
                }
            });
        }
    }

    public static final void safeSuccess$lambda$3(WVCallBackContext this_safeSuccess, WVResult wvResult) {
        Intrinsics.checkNotNullParameter(this_safeSuccess, "$this_safeSuccess");
        Intrinsics.checkNotNullParameter(wvResult, "$wvResult");
        this_safeSuccess.success(wvResult);
    }

    public static final void safeSuccess(@NotNull final WVCallBackContext wVCallBackContext, int i) {
        Intrinsics.checkNotNullParameter(wVCallBackContext, "<this>");
        final WVResult wVResult = new WVResult();
        wVResult.addData("data", Integer.valueOf(i));
        IWVWebView webview = wVCallBackContext.getWebview();
        if (webview != null) {
            webview._post(new Runnable() { // from class: com.tmall.campus.utils.extensions.WindVaneExtensionsKt$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    WindVaneExtensionsKt.safeSuccess$lambda$4(wVCallBackContext, wVResult);
                }
            });
        }
    }

    public static final void safeSuccess$lambda$4(WVCallBackContext this_safeSuccess, WVResult wvResult) {
        Intrinsics.checkNotNullParameter(this_safeSuccess, "$this_safeSuccess");
        Intrinsics.checkNotNullParameter(wvResult, "$wvResult");
        this_safeSuccess.success(wvResult);
    }

    public static /* synthetic */ void safeError$default(WVCallBackContext wVCallBackContext, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        safeError(wVCallBackContext, str);
    }

    public static final void safeError(@NotNull final WVCallBackContext wVCallBackContext, @Nullable String str) {
        Intrinsics.checkNotNullParameter(wVCallBackContext, "<this>");
        final WVResult wVResult = new WVResult();
        if (str != null) {
            wVResult.addData("message", str);
        }
        IWVWebView webview = wVCallBackContext.getWebview();
        if (webview != null) {
            webview._post(new Runnable() { // from class: com.tmall.campus.utils.extensions.WindVaneExtensionsKt$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    WindVaneExtensionsKt.safeError$lambda$6(wVCallBackContext, wVResult);
                }
            });
        }
    }

    public static final void safeError$lambda$6(WVCallBackContext this_safeError, WVResult wvResult) {
        Intrinsics.checkNotNullParameter(this_safeError, "$this_safeError");
        Intrinsics.checkNotNullParameter(wvResult, "$wvResult");
        this_safeError.error(wvResult);
    }

    public static final void safeSuccess(@NotNull final WVCallBackContext wVCallBackContext, @NotNull final WVResult wvResult) {
        Intrinsics.checkNotNullParameter(wVCallBackContext, "<this>");
        Intrinsics.checkNotNullParameter(wvResult, "wvResult");
        IWVWebView webview = wVCallBackContext.getWebview();
        if (webview != null) {
            webview._post(new Runnable() { // from class: com.tmall.campus.utils.extensions.WindVaneExtensionsKt$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    WindVaneExtensionsKt.safeSuccess$lambda$7(wVCallBackContext, wvResult);
                }
            });
        }
    }

    public static final void safeSuccess$lambda$7(WVCallBackContext this_safeSuccess, WVResult wvResult) {
        Intrinsics.checkNotNullParameter(this_safeSuccess, "$this_safeSuccess");
        Intrinsics.checkNotNullParameter(wvResult, "$wvResult");
        this_safeSuccess.success(wvResult);
    }
}
