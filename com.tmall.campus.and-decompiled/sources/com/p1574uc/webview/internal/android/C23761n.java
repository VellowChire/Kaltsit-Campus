package com.p1574uc.webview.internal.android;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebViewClient;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.export.WebResourceError;
import com.p1574uc.webview.export.WebView;
import com.p1574uc.webview.internal.stats.C23829i;

/* JADX INFO: renamed from: com.uc.webview.internal.android.n */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23761n extends WebViewClient {

    /* JADX INFO: renamed from: a */
    private WebView f74305a;

    /* JADX INFO: renamed from: b */
    private com.p1574uc.webview.export.WebViewClient f74306b;

    public C23761n(WebView webView, com.p1574uc.webview.export.WebViewClient webViewClient) {
        this.f74305a = webView;
        this.f74306b = webViewClient;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(android.webkit.WebView webView, String str) {
        return this.f74306b.shouldOverrideUrlLoading(this.f74305a, str);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public final boolean shouldOverrideUrlLoading(android.webkit.WebView webView, WebResourceRequest webResourceRequest) {
        return this.f74306b.shouldOverrideUrlLoading(this.f74305a, new com.p1574uc.webview.export.WebResourceRequest(webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders(), webResourceRequest.getUrl().toString(), webResourceRequest.hasGesture(), webResourceRequest.isForMainFrame()));
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(26)
    public final boolean onRenderProcessGone(android.webkit.WebView webView, final RenderProcessGoneDetail renderProcessGoneDetail) {
        boolean zOnRenderProcessGone = this.f74306b.onRenderProcessGone(this.f74305a, new com.p1574uc.webview.export.extension.RenderProcessGoneDetail() { // from class: com.uc.webview.internal.android.n.1
            @Override // com.p1574uc.webview.export.extension.RenderProcessGoneDetail
            public final boolean didCrash() {
                return renderProcessGoneDetail.didCrash();
            }

            @Override // com.p1574uc.webview.export.extension.RenderProcessGoneDetail
            public final int rendererPriorityAtExit() {
                return renderProcessGoneDetail.rendererPriorityAtExit();
            }
        });
        Log.m81521w("WebViewClientAndroid", "onRenderProcessGone, res: ".concat(String.valueOf(zOnRenderProcessGone)));
        return zOnRenderProcessGone;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(android.webkit.WebView webView, String str, Bitmap bitmap) {
        this.f74306b.onPageStarted(this.f74305a, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(android.webkit.WebView webView, String str) {
        this.f74306b.onPageFinished(this.f74305a, str);
        C23829i.m82347a().m82362a(0, str, true);
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(android.webkit.WebView webView, String str) {
        this.f74306b.onLoadResource(this.f74305a, str);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(11)
    public final WebResourceResponse shouldInterceptRequest(android.webkit.WebView webView, String str) {
        com.p1574uc.webview.export.WebResourceResponse webResourceResponseShouldInterceptRequest = this.f74306b.shouldInterceptRequest(this.f74305a, str);
        if (webResourceResponseShouldInterceptRequest == null) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse(webResourceResponseShouldInterceptRequest.getMimeType(), webResourceResponseShouldInterceptRequest.getEncoding(), webResourceResponseShouldInterceptRequest.getData());
        webResourceResponse.setResponseHeaders(webResourceResponseShouldInterceptRequest.getResponseHeaders());
        if (webResourceResponseShouldInterceptRequest.getReasonPhrase() != null) {
            webResourceResponse.setStatusCodeAndReasonPhrase(webResourceResponseShouldInterceptRequest.getStatusCode(), webResourceResponseShouldInterceptRequest.getReasonPhrase());
        }
        return webResourceResponse;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(android.webkit.WebView webView, WebResourceRequest webResourceRequest) {
        try {
            com.p1574uc.webview.export.WebResourceResponse webResourceResponseShouldInterceptRequest = this.f74306b.shouldInterceptRequest(this.f74305a, new com.p1574uc.webview.export.WebResourceRequest(webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders(), webResourceRequest.getUrl().toString(), webResourceRequest.hasGesture(), webResourceRequest.isForMainFrame(), webResourceRequest.isRedirect()));
            if (webResourceResponseShouldInterceptRequest == null) {
                return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
            }
            WebResourceResponse webResourceResponse = new WebResourceResponse(webResourceResponseShouldInterceptRequest.getMimeType(), webResourceResponseShouldInterceptRequest.getEncoding(), webResourceResponseShouldInterceptRequest.getData());
            webResourceResponse.setResponseHeaders(webResourceResponseShouldInterceptRequest.getResponseHeaders());
            if (webResourceResponseShouldInterceptRequest.getReasonPhrase() != null) {
                webResourceResponse.setStatusCodeAndReasonPhrase(webResourceResponseShouldInterceptRequest.getStatusCode(), webResourceResponseShouldInterceptRequest.getReasonPhrase());
            }
            return webResourceResponse;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(android.webkit.WebView webView, int i, String str, String str2) {
        this.f74306b.onReceivedError(this.f74305a, i, str, str2);
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.android.n$a */
    /* JADX INFO: compiled from: U4Source */
    @TargetApi(23)
    public static class a extends WebResourceError {

        /* JADX INFO: renamed from: a */
        private final android.webkit.WebResourceError f74309a;

        public a(android.webkit.WebResourceError webResourceError) {
            this.f74309a = webResourceError;
        }

        @Override // com.p1574uc.webview.export.WebResourceError
        public final int getErrorCode() {
            return this.f74309a.getErrorCode();
        }

        @Override // com.p1574uc.webview.export.WebResourceError
        public final CharSequence getDescription() {
            return this.f74309a.getDescription();
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(23)
    public final void onReceivedError(android.webkit.WebView webView, WebResourceRequest webResourceRequest, android.webkit.WebResourceError webResourceError) {
        if (webResourceRequest.isForMainFrame()) {
            this.f74306b.onReceivedError(this.f74305a, new com.p1574uc.webview.export.WebResourceRequest(webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders(), webResourceRequest.getUrl(), webResourceRequest.hasGesture(), webResourceRequest.isForMainFrame()), new a(webResourceError));
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public final void onReceivedHttpError(android.webkit.WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        com.p1574uc.webview.export.WebResourceRequest webResourceRequest2 = new com.p1574uc.webview.export.WebResourceRequest(webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders(), webResourceRequest.getUrl(), webResourceRequest.hasGesture(), webResourceRequest.isForMainFrame());
        com.p1574uc.webview.export.WebResourceResponse webResourceResponse2 = new com.p1574uc.webview.export.WebResourceResponse(webResourceResponse.getMimeType(), webResourceResponse.getEncoding(), webResourceResponse.getData());
        webResourceResponse2.setStatusCodeAndReasonPhrase(webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase());
        webResourceResponse2.setResponseHeaders(webResourceResponse.getResponseHeaders());
        this.f74306b.onReceivedHttpError(this.f74305a, webResourceRequest2, webResourceResponse2);
    }

    @Override // android.webkit.WebViewClient
    public final void onFormResubmission(android.webkit.WebView webView, Message message, Message message2) {
        this.f74306b.onFormResubmission(this.f74305a, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(android.webkit.WebView webView, String str, boolean z) {
        this.f74306b.doUpdateVisitedHistory(this.f74305a, str, z);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(android.webkit.WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.f74306b.onReceivedSslError(this.f74305a, new SslErrorHandlerAndroid(sslErrorHandler), sslError);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(android.webkit.WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        com.p1574uc.webview.export.WebViewClient webViewClient = this.f74306b;
        if (webViewClient != null) {
            webViewClient.onReceivedHttpAuthRequest(this.f74305a, new HandlerC23750c(httpAuthHandler), str, str2);
        } else {
            httpAuthHandler.cancel();
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(android.webkit.WebView webView, KeyEvent keyEvent) {
        return this.f74306b.shouldOverrideKeyEvent(this.f74305a, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public final void onUnhandledKeyEvent(android.webkit.WebView webView, KeyEvent keyEvent) {
        this.f74306b.onUnhandledKeyEvent(this.f74305a, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public final void onScaleChanged(android.webkit.WebView webView, float f, float f2) {
        this.f74306b.onScaleChanged(this.f74305a, f, f2);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedLoginRequest(android.webkit.WebView webView, String str, String str2, String str3) {
        this.f74306b.onReceivedLoginRequest(this.f74305a, str, str2, str3);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(android.webkit.WebView webView, String str) {
        this.f74306b.onPageCommitVisible(this.f74305a, str);
    }
}
