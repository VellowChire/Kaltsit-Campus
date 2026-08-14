package com.kwad.sdk.core.webview.p1133a;

import android.annotation.TargetApi;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.webview.p1134b.C15230a;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.a.a */
/* JADX INFO: loaded from: classes5.dex */
public class C15226a extends WebViewClient {
    private boolean bcl = true;
    protected String mUniqueId = "";

    public final void setNeedHybridLoad(boolean z) {
        this.bcl = z;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (!this.bcl || !C14969e.m68176Kb()) {
            return super.shouldInterceptRequest(webView, str);
        }
        C14994c.m68247d("HybridWebViewClient", "shouldInterceptRequest: " + str);
        WebResourceResponse webResourceResponseM69530ad = C15230a.m69506PH().m69530ad(str, this.mUniqueId);
        return webResourceResponseM69530ad == null ? super.shouldInterceptRequest(webView, str) : webResourceResponseM69530ad;
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (!this.bcl || !C14969e.m68176Kb()) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        String string = webResourceRequest.getUrl().toString();
        C14994c.m68247d("HybridWebViewClient", "shouldInterceptRequestAPI 21: " + string);
        WebResourceResponse webResourceResponseM69530ad = C15230a.m69506PH().m69530ad(string, this.mUniqueId);
        return webResourceResponseM69530ad == null ? super.shouldInterceptRequest(webView, webResourceRequest) : webResourceResponseM69530ad;
    }
}
