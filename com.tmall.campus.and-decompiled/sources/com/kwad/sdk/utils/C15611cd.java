package com.kwad.sdk.utils;

import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.MainThread;

/* JADX INFO: renamed from: com.kwad.sdk.utils.cd */
/* JADX INFO: loaded from: classes5.dex */
public final class C15611cd {
    @MainThread
    /* JADX INFO: renamed from: b */
    public static WebSettings m71323b(WebView webView) {
        webView.getSettings().setAllowFileAccess(false);
        return m71324c(webView);
    }

    /* JADX INFO: renamed from: c */
    private static WebSettings m71324c(WebView webView) {
        WebSettings settings = webView.getSettings();
        settings.setAllowContentAccess(false);
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        settings.setTextZoom(100);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
        webView.setSaveEnabled(false);
        return settings;
    }
}
