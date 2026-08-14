package com.tmall.campus.route;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.os.BundleKt;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: MegaCallbackManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001cB\t\b\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJW\u0010\u0011\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2*\u0010\u0010\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000f0\u000e\"\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012R0\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u0013j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f`\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/route/MegaCallbackManager;", "", "Landroid/content/Intent;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "", "result", "", "setCallbackResult", "(Landroid/content/Intent;Ljava/lang/String;)V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, FileProvider.ATTR_PATH, "Lcom/tmall/campus/route/MegaCallbackManager$MegaCallback;", "callback", "", "Lkotlin/Pair;", "params", "openUriForResult", "(Landroid/content/Context;Ljava/lang/String;Lcom/tmall/campus/route/MegaCallbackManager$MegaCallback;[Lkotlin/Pair;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "routeCallbackMap", "Ljava/util/HashMap;", "Ljava/util/concurrent/atomic/AtomicInteger;", "callbackKey", "Ljava/util/concurrent/atomic/AtomicInteger;", "<init>", "()V", "MegaCallback", "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class MegaCallbackManager {

    @NotNull
    public static final MegaCallbackManager INSTANCE = new MegaCallbackManager();

    @NotNull
    public static final HashMap<String, MegaCallback> routeCallbackMap = new HashMap<>();

    @NotNull
    public static AtomicInteger callbackKey = new AtomicInteger(1);

    /* JADX INFO: compiled from: MegaCallbackManager.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0005H&¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/route/MegaCallbackManager$MegaCallback;", "", MessageID.onError, "", MediationConstant.KEY_ERROR_MSG, "", "errorCode", "onSuccess", "result", "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface MegaCallback {
        void onError(@Nullable String errorMsg, @Nullable String errorCode);

        void onSuccess(@Nullable String result);

        /* JADX INFO: compiled from: MegaCallbackManager.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class DefaultImpls {
            public static /* synthetic */ void onError$default(MegaCallback megaCallback, String str, String str2, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onError");
                }
                if ((i & 2) != 0) {
                    str2 = null;
                }
                megaCallback.onError(str, str2);
            }
        }
    }

    public final void openUriForResult(@Nullable Context context, @Nullable String path, @Nullable MegaCallback callback, @NotNull Pair<String, ? extends Object>... params) {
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
        Router.INSTANCE.navigation(context, path, bundle, new Function0<Unit>() { // from class: com.tmall.campus.route.MegaCallbackManager.openUriForResult.1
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
                MegaCallback megaCallback;
                if (strValueOf == null || (megaCallback = (MegaCallback) MegaCallbackManager.routeCallbackMap.remove(strValueOf)) == null) {
                    return;
                }
                MegaCallback.DefaultImpls.onError$default(megaCallback, "NAVIGATION_FAILED", null, 2, null);
            }
        });
    }

    @JvmStatic
    public static final void setCallbackResult(@NotNull Intent intent, @Nullable String result) {
        MegaCallback megaCallbackRemove;
        Intrinsics.checkNotNullParameter(intent, "intent");
        String stringExtra = intent.getStringExtra("callback_key");
        if (stringExtra != null) {
            HashMap<String, MegaCallback> map = routeCallbackMap;
            if (map.get(stringExtra) == null || (megaCallbackRemove = map.remove(stringExtra)) == null) {
                return;
            }
            if (result == null) {
                MegaCallback.DefaultImpls.onError$default(megaCallbackRemove, "Result is null", null, 2, null);
            } else {
                megaCallbackRemove.onSuccess(result);
            }
        }
    }
}
