package com.taobao.themis.web.cache;

import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.view.View;
import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.abilityidl.ability.AbsCacheTrackerAbility;
import com.taobao.android.abilityidl.ability.CacheTrackerCacheStatParams;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.utils.CommonExtKt;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CacheTrackerAbility.kt */
/* JADX INFO: loaded from: classes7.dex */
public class CacheTrackerAbility extends AbsCacheTrackerAbility {
    @Override // com.taobao.android.abilityidl.ability.AbsCacheTrackerAbility
    public void report(@NotNull IAbilityContext context, @NotNull CacheTrackerCacheStatParams params, @NotNull IAbilityCallback callback) {
        String url;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        CachePageExtension cachePageExtension = tMSPage == null ? null : (CachePageExtension) tMSPage.getExtension(CachePageExtension.class);
        WeakReference<View> invokeViewRef = context.getInvokeViewRef();
        View view = invokeViewRef == null ? null : invokeViewRef.get();
        WVUCWebView wVUCWebView = view instanceof WVUCWebView ? (WVUCWebView) view : null;
        String str = "";
        if (wVUCWebView != null && (url = wVUCWebView.getUrl()) != null) {
            str = url;
        }
        if (str.length() == 0 || cachePageExtension == null) {
            return;
        }
        cachePageExtension.cacheTrackerMergeAndReport(params.resources, str);
    }
}
