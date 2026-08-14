package com.tmall.campus.route;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import androidx.core.os.BundleKt;
import com.alibaba.fastjson.JSON;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: WVCallbackManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b(\u0010)J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tH\u0007¢\u0006\u0004\b\u0007\u0010\u000bJ!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\fJW\u0010\u0015\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102*\u0010\u0014\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00130\u0012\"\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u001d\u0010 R0\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100!j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0010`\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, m86443d2 = {"Lcom/tmall/campus/route/WVCallbackManager;", "", "Landroid/content/Intent;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "", "result", "", "setCallbackResult", "(Landroid/content/Intent;Ljava/lang/String;)V", "", "resultMap", "(Landroid/content/Intent;Ljava/util/Map;)V", "(Landroid/content/Intent;Ljava/lang/Object;)V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, FileProvider.ATTR_PATH, "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callback", "", "Lkotlin/Pair;", "params", "openUriForResult", "(Landroid/content/Context;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;[Lkotlin/Pair;)V", "ret", MediationConstant.KEY_ERROR_MSG, "errorCode", "callbackError", "(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/taobao/windvane/jsbridge/WVResult;", "callbackSuccess", "(Landroid/content/Intent;Landroid/taobao/windvane/jsbridge/WVResult;)V", "Lorg/json/JSONObject;", "(Landroid/content/Intent;Lorg/json/JSONObject;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "routeCallbackMap", "Ljava/util/HashMap;", "Ljava/util/concurrent/atomic/AtomicInteger;", "callbackKey", "Ljava/util/concurrent/atomic/AtomicInteger;", "<init>", "()V", "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWVCallbackManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WVCallbackManager.kt\ncom/tmall/campus/route/WVCallbackManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,111:1\n1855#2,2:112\n*S KotlinDebug\n*F\n+ 1 WVCallbackManager.kt\ncom/tmall/campus/route/WVCallbackManager\n*L\n84#1:112,2\n*E\n"})
public final class WVCallbackManager {

    @NotNull
    public static final WVCallbackManager INSTANCE = new WVCallbackManager();

    @NotNull
    public static final HashMap<String, WVCallBackContext> routeCallbackMap = new HashMap<>();

    @NotNull
    public static AtomicInteger callbackKey = new AtomicInteger(1);

    public final void openUriForResult(@Nullable Context context, @Nullable String path, @Nullable WVCallBackContext callback, @NotNull Pair<String, ? extends Object>... params) {
        final String strValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        Bundle bundle = new Bundle();
        if (callback != null) {
            strValueOf = String.valueOf(callbackKey.get());
            routeCallbackMap.put(strValueOf, callback);
            bundle.putString("callback_key", strValueOf);
            callbackKey.incrementAndGet();
        } else {
            strValueOf = null;
        }
        bundle.putAll(BundleKt.bundleOf((Pair[]) Arrays.copyOf(params, params.length)));
        Router.INSTANCE.navigation(context, path, bundle, new Function0<Unit>() { // from class: com.tmall.campus.route.WVCallbackManager.openUriForResult.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                WVCallBackContext wVCallBackContext;
                if (strValueOf == null || (wVCallBackContext = (WVCallBackContext) WVCallbackManager.routeCallbackMap.remove(strValueOf)) == null) {
                    return;
                }
                WindVaneExtensionsKt.safeError$default(wVCallBackContext, "NAVIGATION_FAILED", null, null, 6, null);
            }
        });
    }

    public static /* synthetic */ void callbackError$default(WVCallbackManager wVCallbackManager, Intent intent, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        wVCallbackManager.callbackError(intent, str, str2, str3);
    }

    public final void callbackError(@NotNull Intent intent, @NotNull String ret, @Nullable String errorMsg, @Nullable String errorCode) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(ret, "ret");
        WVCallBackContext wVCallBackContext = (WVCallBackContext) TypeIntrinsics.asMutableMap(routeCallbackMap).remove(intent.getStringExtra("callback_key"));
        if (wVCallBackContext != null) {
            WindVaneExtensionsKt.safeError(wVCallBackContext, ret, errorMsg, errorCode);
        }
    }

    public final void callbackSuccess(@NotNull Intent intent, @NotNull WVResult result) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(result, "result");
        WVCallBackContext wVCallBackContext = (WVCallBackContext) TypeIntrinsics.asMutableMap(routeCallbackMap).remove(intent.getStringExtra("callback_key"));
        if (wVCallBackContext != null) {
            WindVaneExtensionsKt.safeSuccess(wVCallBackContext, result);
        }
    }

    public final void callbackSuccess(@NotNull Intent intent, @Nullable JSONObject result) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        WVCallBackContext wVCallBackContext = (WVCallBackContext) TypeIntrinsics.asMutableMap(routeCallbackMap).remove(intent.getStringExtra("callback_key"));
        if (wVCallBackContext != null) {
            WindVaneExtensionsKt.safeSuccess(wVCallBackContext, result);
        }
    }

    @JvmStatic
    public static final void setCallbackResult(@NotNull Intent intent, @Nullable String result) {
        WVCallBackContext wVCallBackContextRemove;
        Intrinsics.checkNotNullParameter(intent, "intent");
        JSONObject jSONObject = new JSONObject();
        String stringExtra = intent.getStringExtra("callback_key");
        if (stringExtra != null) {
            HashMap<String, WVCallBackContext> map = routeCallbackMap;
            if (map.get(stringExtra) == null || (wVCallBackContextRemove = map.remove(stringExtra)) == null) {
                return;
            }
            if (result == null) {
                WindVaneExtensionsKt.safeError(wVCallBackContextRemove, (String) null);
            } else {
                jSONObject.put("result", result);
                WindVaneExtensionsKt.safeSuccess(wVCallBackContextRemove, jSONObject);
            }
        }
    }

    @JvmStatic
    public static final void setCallbackResult(@NotNull Intent intent, @NotNull Map<String, ? extends Object> resultMap) {
        WVCallBackContext wVCallBackContextRemove;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(resultMap, "resultMap");
        JSONObject jSONObject = new JSONObject();
        String stringExtra = intent.getStringExtra("callback_key");
        if (stringExtra != null) {
            HashMap<String, WVCallBackContext> map = routeCallbackMap;
            if (map.get(stringExtra) == null || (wVCallBackContextRemove = map.remove(stringExtra)) == null) {
                return;
            }
            if (resultMap.isEmpty()) {
                WindVaneExtensionsKt.safeError(wVCallBackContextRemove, (String) null);
                return;
            }
            for (String str : resultMap.keySet()) {
                jSONObject.put(str, resultMap.get(str));
            }
            WindVaneExtensionsKt.safeSuccess(wVCallBackContextRemove, jSONObject);
        }
    }

    @JvmStatic
    public static final void setCallbackResult(@NotNull Intent intent, @Nullable Object result) {
        WVCallBackContext wVCallBackContextRemove;
        Intrinsics.checkNotNullParameter(intent, "intent");
        String stringExtra = intent.getStringExtra("callback_key");
        if (stringExtra != null) {
            HashMap<String, WVCallBackContext> map = routeCallbackMap;
            if (map.get(stringExtra) == null || (wVCallBackContextRemove = map.remove(stringExtra)) == null) {
                return;
            }
            if (result == null) {
                WindVaneExtensionsKt.safeError(wVCallBackContextRemove, (String) null);
            } else {
                WindVaneExtensionsKt.safeSuccess(wVCallBackContextRemove, new JSONObject(JSON.toJSONString(result)));
            }
        }
    }
}
