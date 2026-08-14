package com.tmall.campus.bizwebview.interceptor.impl;

import android.app.Activity;
import android.net.Uri;
import android.taobao.windvane.webview.IWVWebView;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.tmall.campus.bizwebview.interceptor.IUrlInterceptor;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.route.RouterExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NativeStackInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J3\u0010\r\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/interceptor/impl/NativeStackInterceptor;", "Lcom/tmall/campus/bizwebview/interceptor/IUrlInterceptor;", "", "init", "()V", "Landroid/app/Activity;", "activity", "Landroid/taobao/windvane/webview/IWVWebView;", "webview", "", "url", "rootUrl", "", "process", "(Landroid/app/Activity;Landroid/taobao/windvane/webview/IWVWebView;Ljava/lang/String;Ljava/lang/String;)Z", "Landroid/net/Uri;", ContentProviderManager.PROVIDER_URI, "stripUseNativeStack", "(Landroid/net/Uri;)Ljava/lang/String;", "<init>", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nNativeStackInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeStackInterceptor.kt\ncom/tmall/campus/bizwebview/interceptor/impl/NativeStackInterceptor\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,41:1\n29#2:42\n*S KotlinDebug\n*F\n+ 1 NativeStackInterceptor.kt\ncom/tmall/campus/bizwebview/interceptor/impl/NativeStackInterceptor\n*L\n20#1:42\n*E\n"})
public final class NativeStackInterceptor implements IUrlInterceptor {

    @NotNull
    public static final NativeStackInterceptor INSTANCE = new NativeStackInterceptor();

    @Override // com.tmall.campus.bizwebview.interceptor.IUrlInterceptor
    public void init() {
    }

    @Override // com.tmall.campus.bizwebview.interceptor.IUrlInterceptor
    public boolean process(@Nullable Activity activity, @NotNull IWVWebView webview, @NotNull String url, @Nullable String rootUrl) {
        Intrinsics.checkNotNullParameter(webview, "webview");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            String queryParameter = uri.getQueryParameter("useNativeStack");
            if (queryParameter == null || !Boolean.parseBoolean(queryParameter)) {
                return false;
            }
            String strStripUseNativeStack = stripUseNativeStack(uri);
            Logger.d$default(Logger.INSTANCE, "NativeStackInterceptor", "useNativeStack, open new page: " + strStripUseNativeStack, null, 4, null);
            if (activity != null) {
                RouterExtensionsKt.openWebViewUrl(activity, strStripUseNativeStack);
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final String stripUseNativeStack(Uri uri) {
        Uri.Builder builderEncodedQuery = uri.buildUpon().encodedQuery(null);
        for (String str : uri.getQueryParameterNames()) {
            if (!Intrinsics.areEqual(str, "useNativeStack")) {
                builderEncodedQuery.appendQueryParameter(str, uri.getQueryParameter(str));
            }
        }
        String string = builderEncodedQuery.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
