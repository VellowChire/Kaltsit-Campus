package com.octopus.p1218ad.internal.p1260c;

import android.annotation.SuppressLint;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.p1574uc.webview.export.media.MessageID;

/* JADX INFO: renamed from: com.octopus.ad.internal.c.t */
/* JADX INFO: compiled from: WebviewUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17252t {
    /* JADX INFO: renamed from: a */
    public static String m75160a() {
        return null;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* JADX INFO: renamed from: a */
    public static void m75161a(WebView webView) {
        if (webView == null) {
            return;
        }
        try {
            webView.getSettings().setBuiltInZoomControls(false);
            webView.getSettings().setSupportZoom(true);
            webView.getSettings().setUseWideViewPort(true);
            webView.getSettings().setJavaScriptEnabled(true);
            webView.getSettings().setMixedContentMode(0);
            webView.getSettings().setDomStorageEnabled(true);
            webView.getSettings().setMediaPlaybackRequiresUserGesture(false);
            webView.getSettings().setAllowFileAccess(true);
            webView.getSettings().setAllowContentAccess(false);
            webView.getSettings().setSavePassword(false);
            webView.getSettings().setAllowFileAccessFromFileURLs(false);
            webView.getSettings().setAllowUniversalAccessFromFileURLs(false);
            CookieManager cookieManager = CookieManager.getInstance();
            if (cookieManager != null) {
                cookieManager.setAcceptThirdPartyCookies(webView, true);
            } else {
                C17238f.m75098b(C17238f.f63732a, "Failed to set Webview to accept 3rd party cookie");
            }
            webView.getSettings().setAppCachePath(webView.getContext().getCacheDir().getAbsolutePath());
            webView.getSettings().setAppCacheEnabled(true);
            webView.getSettings().setCacheMode(-1);
            WebView.setWebContentsDebuggingEnabled(false);
        } catch (Exception e) {
            C17238f.m75102e(C17238f.f63736e, "Unable update webview settings - Exception: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m75162b(WebView webView) {
        if (webView == null) {
            return;
        }
        try {
            WebView.class.getDeclaredMethod("onResume", new Class[0]).invoke(webView, new Object[0]);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m75163c(WebView webView) {
        if (webView == null) {
            return;
        }
        try {
            WebView.class.getDeclaredMethod(MessageID.onPause, new Class[0]).invoke(webView, new Object[0]);
        } catch (Exception unused) {
        }
    }
}
