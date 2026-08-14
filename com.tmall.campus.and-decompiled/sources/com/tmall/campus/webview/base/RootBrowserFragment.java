package com.tmall.campus.webview.base;

import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.webview.IWVWebView;
import com.tmall.campus.route.RouterExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: RootBrowserFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0002J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0006H\u0016¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/webview/base/RootBrowserFragment;", "Lcom/tmall/campus/webview/base/BrowserFragment;", "()V", "areUrlsEqual", "", "url1", "", "url2", "isRootUrl", "url", "overrideUrlLoading", "webView", "Landroid/taobao/windvane/webview/IWVWebView;", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nRootBrowserFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootBrowserFragment.kt\ncom/tmall/campus/webview/base/RootBrowserFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,30:1\n1#2:31\n*E\n"})
public class RootBrowserFragment extends BrowserFragment {
    @Override // com.tmall.campus.webview.base.BrowserFragment
    public boolean overrideUrlLoading(@NotNull IWVWebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        if (isRootUrl(url)) {
            return false;
        }
        Context context = getContext();
        if (context == null) {
            return true;
        }
        RouterExtensionsKt.openWebViewUrl(context, url);
        return true;
    }

    public final boolean isRootUrl(String url) {
        String url2 = getUrl();
        if (url2 != null) {
            return areUrlsEqual(url, url2);
        }
        return false;
    }

    public final boolean areUrlsEqual(String url1, String url2) {
        if (Intrinsics.areEqual(url1, url2)) {
            return true;
        }
        Uri uri = Uri.parse(url1);
        Uri uri2 = Uri.parse(url2);
        return Intrinsics.areEqual(uri.getScheme(), uri2.getScheme()) && Intrinsics.areEqual(uri.getHost(), uri2.getHost()) && uri.getPort() == uri2.getPort() && Intrinsics.areEqual(uri.getPath(), uri2.getPath());
    }
}
