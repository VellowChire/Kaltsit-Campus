package com.tmall.campus.webview.holder;

import android.content.Context;
import android.graphics.Bitmap;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.extra.p001uc.WVUCWebViewClient;
import android.taobao.windvane.webview.IWVWebView;
import android.taobao.windvane.webview.WVWebView;
import android.taobao.windvane.webview.WVWebViewClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.webview.WebTracker;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebViewClientHolder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\t\u001a\u00020\u0006J\u0006\u0010\n\u001a\u00020\bJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\"\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J(\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0010H\u0016J&\u0010\u001a\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J&\u0010 \u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010\u001c\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u001c\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010#H\u0016J\u001c\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0018\u0010'\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, m86443d2 = {"Lcom/tmall/campus/webview/holder/WebViewClientHolder;", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "ucWebViewClient", "Landroid/taobao/windvane/extra/uc/WVUCWebViewClient;", "webViewClient", "Landroid/taobao/windvane/webview/WVWebViewClient;", "getWVUCWebViewClient", "getWVWebViewClient", "onPageFinished", "", "view", "Landroid/taobao/windvane/webview/IWVWebView;", "url", "", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "onReceivedError", "webView", "errorCode", "", "description", "failingUrl", "onReceivedHttpError", "Landroid/webkit/WebView;", "request", "Landroid/webkit/WebResourceRequest;", "errorResponse", "Landroid/webkit/WebResourceResponse;", "onUCReceivedHttpError", "webview", "Lcom/uc/webview/export/WebView;", "Lcom/uc/webview/export/WebResourceRequest;", "response", "Lcom/uc/webview/export/WebResourceResponse;", "shouldInterceptRequest", "shouldOverrideUrlLoading", "", "s", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nWebViewClientHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewClientHolder.kt\ncom/tmall/campus/webview/holder/WebViewClientHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,136:1\n1#2:137\n*E\n"})
public class WebViewClientHolder {

    @NotNull
    public final Context context;

    @NotNull
    public WVUCWebViewClient ucWebViewClient;

    @NotNull
    public WVWebViewClient webViewClient;

    public void onReceivedHttpError(@Nullable WebView view, @Nullable WebResourceRequest request, @Nullable WebResourceResponse errorResponse) {
    }

    @Nullable
    public com.p1574uc.webview.export.WebResourceResponse shouldInterceptRequest(@NotNull IWVWebView view, @Nullable com.p1574uc.webview.export.WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        return null;
    }

    @Nullable
    public com.p1574uc.webview.export.WebResourceResponse shouldInterceptRequest(@NotNull IWVWebView view, @Nullable String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        return null;
    }

    public WebViewClientHolder(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.webViewClient = new WVWebViewClient(context);
        this.ucWebViewClient = new WVUCWebViewClient(context);
    }

    @NotNull
    public final WVUCWebViewClient getWVUCWebViewClient() {
        return new WVUCWebViewClient(this.context) { // from class: com.tmall.campus.webview.holder.WebViewClientHolder.getWVUCWebViewClient.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
            public boolean shouldOverrideUrlLoading(@NotNull com.p1574uc.webview.export.WebView webView, @NotNull String s) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter(s, "s");
                return WebViewClientHolder.this.shouldOverrideUrlLoading((IWVWebView) webView, s);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
            public void onPageStarted(@NotNull com.p1574uc.webview.export.WebView view, @NotNull String url, @Nullable Bitmap favicon) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                WebViewClientHolder.this.onPageStarted((IWVWebView) view, url, favicon);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
            public void onPageFinished(@Nullable com.p1574uc.webview.export.WebView view, @NotNull String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                WebViewClientHolder webViewClientHolder = WebViewClientHolder.this;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.taobao.windvane.webview.IWVWebView");
                webViewClientHolder.onPageFinished((IWVWebView) view, url);
            }

            @Override // com.p1574uc.webview.export.WebViewClient
            public void onReceivedHttpError(@Nullable com.p1574uc.webview.export.WebView webview, @Nullable com.p1574uc.webview.export.WebResourceRequest request, @Nullable com.p1574uc.webview.export.WebResourceResponse response) {
                WebViewClientHolder.this.onUCReceivedHttpError(webview, request, response);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
            public void onReceivedError(@Nullable com.p1574uc.webview.export.WebView view, int errorCode, @NotNull String description, @NotNull String failingUrl) {
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
                WebViewClientHolder webViewClientHolder = WebViewClientHolder.this;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.taobao.windvane.webview.IWVWebView");
                webViewClientHolder.onReceivedError((IWVWebView) view, errorCode, description, failingUrl);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
            @Nullable
            public com.p1574uc.webview.export.WebResourceResponse shouldInterceptRequest(@Nullable com.p1574uc.webview.export.WebView view, @Nullable com.p1574uc.webview.export.WebResourceRequest request) {
                Map<String, String> requestHeaders;
                if (request != null && (requestHeaders = request.getRequestHeaders()) != null) {
                    requestHeaders.put("Referer", "https://www.taobao.com");
                }
                WebViewClientHolder webViewClientHolder = WebViewClientHolder.this;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.taobao.windvane.webview.IWVWebView");
                com.p1574uc.webview.export.WebResourceResponse webResourceResponseShouldInterceptRequest = webViewClientHolder.shouldInterceptRequest((IWVWebView) view, request);
                return webResourceResponseShouldInterceptRequest != null ? webResourceResponseShouldInterceptRequest : super.shouldInterceptRequest(view, request);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
            @Nullable
            public com.p1574uc.webview.export.WebResourceResponse shouldInterceptRequest(@Nullable com.p1574uc.webview.export.WebView view, @Nullable String url) {
                WebViewClientHolder webViewClientHolder = WebViewClientHolder.this;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.taobao.windvane.webview.IWVWebView");
                com.p1574uc.webview.export.WebResourceResponse webResourceResponseShouldInterceptRequest = webViewClientHolder.shouldInterceptRequest((IWVWebView) view, url);
                return webResourceResponseShouldInterceptRequest != null ? webResourceResponseShouldInterceptRequest : super.shouldInterceptRequest(view, url);
            }
        };
    }

    @NotNull
    public final WVWebViewClient getWVWebViewClient() {
        return new WVWebViewClient(this.context) { // from class: com.tmall.campus.webview.holder.WebViewClientHolder.getWVWebViewClient.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.taobao.windvane.webview.WVWebViewClient, android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(@NotNull WebView view, @NotNull String s) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(s, "s");
                return WebViewClientHolder.this.shouldOverrideUrlLoading((IWVWebView) view, s);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.taobao.windvane.webview.WVWebViewClient, android.webkit.WebViewClient
            public void onPageStarted(@NotNull WebView view, @NotNull String url, @Nullable Bitmap favicon) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                WebViewClientHolder.this.onPageStarted((IWVWebView) view, url, favicon);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.taobao.windvane.webview.WVWebViewClient, android.webkit.WebViewClient
            public void onPageFinished(@NotNull WebView view, @NotNull String url) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                WebViewClientHolder.this.onPageFinished((IWVWebView) view, url);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.taobao.windvane.webview.WVWebViewClient, android.webkit.WebViewClient
            public void onReceivedError(@Nullable WebView view, int errorCode, @NotNull String description, @NotNull String failingUrl) {
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
                WebViewClientHolder webViewClientHolder = WebViewClientHolder.this;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.taobao.windvane.webview.IWVWebView");
                webViewClientHolder.onReceivedError((IWVWebView) view, errorCode, description, failingUrl);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(@Nullable WebView view, @Nullable WebResourceRequest request, @Nullable WebResourceResponse errorResponse) {
                WebViewClientHolder.this.onReceivedHttpError(view, request, errorResponse);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPageStarted(@NotNull IWVWebView view, @NotNull String url, @Nullable Bitmap favicon) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        if (view instanceof WVWebView) {
            this.webViewClient.onPageStarted((WebView) view, url, favicon);
        } else {
            this.ucWebViewClient.onPageStarted((WVUCWebView) view, url, favicon);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPageFinished(@NotNull IWVWebView view, @NotNull String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        if (view instanceof WVWebView) {
            this.webViewClient.onPageFinished((WebView) view, url);
        } else {
            this.ucWebViewClient.onPageFinished((WVUCWebView) view, url);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean shouldOverrideUrlLoading(@NotNull IWVWebView webView, @NotNull String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        if (webView instanceof WVWebView) {
            return this.webViewClient.shouldOverrideUrlLoading((WebView) webView, s);
        }
        return this.ucWebViewClient.shouldOverrideUrlLoading((com.p1574uc.webview.export.WebView) webView, s);
    }

    public void onUCReceivedHttpError(@Nullable com.p1574uc.webview.export.WebView webview, @Nullable com.p1574uc.webview.export.WebResourceRequest request, @Nullable com.p1574uc.webview.export.WebResourceResponse response) {
        this.ucWebViewClient.onReceivedHttpError(webview, request, response);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onReceivedError(@NotNull IWVWebView webView, int errorCode, @NotNull String description, @NotNull String failingUrl) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
        WebTracker.INSTANCE.reportError("loadFailed", failingUrl, String.valueOf(errorCode), description);
        if (webView instanceof WVWebView) {
            this.webViewClient.onReceivedError((WebView) webView, errorCode, description, failingUrl);
        } else {
            this.ucWebViewClient.onReceivedError((com.p1574uc.webview.export.WebView) webView, errorCode, description, failingUrl);
        }
    }
}
