package com.tmall.campus.bizwebview.interceptor.impl;

import android.app.Activity;
import android.net.Uri;
import android.taobao.windvane.webview.IWVWebView;
import com.tmall.campus.bizwebview.interceptor.IUrlInterceptor;
import com.tmall.campus.bizwebview.plugin.Navigator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NavigatorInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J,\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/interceptor/impl/NavigatorInterceptor;", "Lcom/tmall/campus/bizwebview/interceptor/IUrlInterceptor;", "()V", "init", "", "process", "", "activity", "Landroid/app/Activity;", "webview", "Landroid/taobao/windvane/webview/IWVWebView;", "url", "", "rootUrl", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class NavigatorInterceptor implements IUrlInterceptor {

    @NotNull
    public static final NavigatorInterceptor INSTANCE = new NavigatorInterceptor();

    @Override // com.tmall.campus.bizwebview.interceptor.IUrlInterceptor
    public void init() {
    }

    @Override // com.tmall.campus.bizwebview.interceptor.IUrlInterceptor
    public boolean process(@Nullable Activity activity, @NotNull IWVWebView webview, @NotNull String url, @Nullable String rootUrl) {
        Intrinsics.checkNotNullParameter(webview, "webview");
        Intrinsics.checkNotNullParameter(url, "url");
        Navigator navigator = Navigator.INSTANCE;
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return Navigator.openNativeUri$default(navigator, activity, uri, null, 4, null);
    }
}
