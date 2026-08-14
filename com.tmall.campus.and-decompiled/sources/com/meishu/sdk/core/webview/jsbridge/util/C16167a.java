package com.meishu.sdk.core.webview.jsbridge.util;

import android.webkit.WebView;

/* JADX INFO: renamed from: com.meishu.sdk.core.webview.jsbridge.util.a */
/* JADX INFO: compiled from: JSBridgeUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16167a {
    /* JADX INFO: renamed from: a */
    public static void m72054a(WebView webView, String str, String str2) {
        if (webView == null) {
            return;
        }
        try {
            webView.evaluateJavascript("ADMateJSBridge." + str + "(" + str2 + ")", null);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
