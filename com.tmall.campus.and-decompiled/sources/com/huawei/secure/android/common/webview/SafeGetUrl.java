package com.huawei.secure.android.common.webview;

import android.util.Log;
import android.webkit.WebView;
import com.huawei.secure.android.common.util.C12784b;
import com.huawei.secure.android.common.util.C12785c;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes5.dex */
public class SafeGetUrl {

    /* JADX INFO: renamed from: D */
    private static final long f53955D = 200;
    private static final String TAG = "SafeGetUrl";

    /* JADX INFO: renamed from: E */
    private String f53956E;

    /* JADX INFO: renamed from: F */
    private WebView f53957F;

    public SafeGetUrl() {
    }

    public SafeGetUrl(WebView webView) {
        this.f53957F = webView;
    }

    public String getUrlMethod() {
        if (this.f53957F == null) {
            return "";
        }
        if (C12784b.isMainThread()) {
            return this.f53957F.getUrl();
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        C12785c.m57622a(new Runnable() { // from class: com.huawei.secure.android.common.webview.SafeGetUrl.1
            @Override // java.lang.Runnable
            public void run() {
                SafeGetUrl safeGetUrl = SafeGetUrl.this;
                safeGetUrl.setUrl(safeGetUrl.f53957F.getUrl());
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            Log.e(TAG, "getUrlMethod: InterruptedException " + e.getMessage(), e);
        }
        return this.f53956E;
    }

    public void setWebView(WebView webView) {
        this.f53957F = webView;
    }

    public WebView getWebView() {
        return this.f53957F;
    }

    public void setUrl(String str) {
        this.f53956E = str;
    }
}
