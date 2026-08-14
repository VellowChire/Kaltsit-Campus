package com.tmall.campus.bizwebview.interceptor.impl;

import android.app.Activity;
import android.content.Context;
import android.taobao.windvane.webview.IWVWebView;
import com.p1574uc.webview.export.WebResourceResponse;
import com.tmall.campus.bizwebview.interceptor.Interceptors;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.webview.UrlLoadInterceptor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebHookInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J,\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/interceptor/impl/WebHookInterceptor;", "Lcom/tmall/campus/webview/UrlLoadInterceptor;", "()V", "intercept", "Lcom/uc/webview/export/WebResourceResponse;", "view", "Landroid/taobao/windvane/webview/IWVWebView;", "url", "", "process", "", "activity", "Landroid/app/Activity;", "webview", "rootUrl", "Companion", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class WebHookInterceptor implements UrlLoadInterceptor {
    @Override // com.tmall.campus.webview.UrlLoadInterceptor
    public boolean process(@Nullable Activity activity, @NotNull IWVWebView webview, @NotNull String url, @Nullable String rootUrl) {
        Intrinsics.checkNotNullParameter(webview, "webview");
        Intrinsics.checkNotNullParameter(url, "url");
        Logger.d$default(Logger.INSTANCE, "WebHookInterceptor", "process: " + url, null, 4, null);
        if (activity == null) {
            return false;
        }
        return Interceptors.INSTANCE.process(activity, webview, url, rootUrl);
    }

    @Override // com.tmall.campus.webview.UrlLoadInterceptor
    @Nullable
    public WebResourceResponse intercept(@NotNull IWVWebView view, @Nullable String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Logger.d$default(Logger.INSTANCE, "WebHookInterceptor", "intercept: " + url, null, 4, null);
        Context context = view.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return null;
        }
        com.tmall.campus.user.webview.WebTaoBaoLoginInterceptor.INSTANCE.handleTaoBaoLogin(activity, view, url, false);
        return null;
    }
}
