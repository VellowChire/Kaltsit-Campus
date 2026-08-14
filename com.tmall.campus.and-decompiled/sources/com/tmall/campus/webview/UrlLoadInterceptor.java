package com.tmall.campus.webview;

import android.app.Activity;
import android.taobao.windvane.webview.IWVWebView;
import com.p1574uc.webview.export.WebResourceResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UrlLoadInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J,\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007H&¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/webview/UrlLoadInterceptor;", "", "intercept", "Lcom/uc/webview/export/WebResourceResponse;", "view", "Landroid/taobao/windvane/webview/IWVWebView;", "url", "", "process", "", "activity", "Landroid/app/Activity;", "webview", "rootUrl", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface UrlLoadInterceptor {
    @Nullable
    WebResourceResponse intercept(@NotNull IWVWebView view, @Nullable String url);

    boolean process(@Nullable Activity activity, @NotNull IWVWebView webview, @NotNull String url, @Nullable String rootUrl);
}
