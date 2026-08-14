package com.byazt.xyy;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.byazt.p399gv.C8075y;
import com.byazt.p505ln.C8826qa;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.byazt.xyy.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 357, 63})
public class C10863a {

    /* JADX INFO: renamed from: vf */
    public WeakReference<Context> f49424vf;

    /* JADX INFO: renamed from: a */
    public boolean f49419a = true;

    /* JADX INFO: renamed from: t */
    public boolean f49423t = true;

    /* JADX INFO: renamed from: dt */
    public boolean f49420dt = true;

    /* JADX INFO: renamed from: i */
    public boolean f49421i = true;

    /* JADX INFO: renamed from: w */
    public boolean f49425w = true;

    /* JADX INFO: renamed from: mj */
    public boolean f49422mj = true;

    /* JADX INFO: renamed from: y */
    public boolean f49426y = true;

    /* JADX INFO: renamed from: vf */
    public static C10863a m53018vf(Context context) {
        return new C10863a(context);
    }

    private C10863a(Context context) {
        this.f49424vf = new WeakReference<>(context);
    }

    /* JADX INFO: renamed from: vf */
    public C10863a m53022vf(boolean z) {
        this.f49426y = z;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C10863a m53021a(boolean z) {
        this.f49423t = z;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public void m53024vf(final InterfaceC9139dt interfaceC9139dt) {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.xyy.a.1
            @Override // java.lang.Runnable
            public void run() {
                C10863a.this.m53023vf(interfaceC9139dt.getWebView());
            }
        });
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* JADX INFO: renamed from: vf */
    public void m53023vf(WebView webView) {
        if (webView == null || this.f49424vf.get() == null) {
            return;
        }
        m53017a(webView);
        WebSettings settings = webView.getSettings();
        m53020vf(settings);
        if (settings == null) {
            return;
        }
        try {
            settings.setJavaScriptEnabled(true);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        try {
            if (this.f49423t) {
                settings.setSupportZoom(true);
                settings.setBuiltInZoomControls(true);
            } else {
                settings.setSupportZoom(false);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(this.f49420dt);
        settings.setDomStorageEnabled(this.f49421i);
        settings.setAllowFileAccess(false);
        settings.setBlockNetworkImage(true ^ this.f49422mj);
        settings.setDisplayZoomControls(false);
        if (Build.VERSION.SDK_INT < 28) {
            this.f49426y = false;
        }
        try {
            boolean z = this.f49426y;
            if (!z) {
                webView.setLayerType(0, null);
            } else if (z) {
                webView.setLayerType(2, null);
            }
        } catch (Throwable th2) {
            C8826qa.m41139vf(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m53017a(WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            C8826qa.m41126t(th.toString());
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m53020vf(WebSettings webSettings) {
        try {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        } catch (Throwable th) {
            C8826qa.m41126t(th.toString());
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m53019vf(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || "0".equals(str2) || !str.contains("{{ad_id}}")) {
            return null;
        }
        return "javascript:(function () {    var JS_ACTLOG_URL = '" + str.replace("{{ad_id}}", str2) + "';    var head = document.getElementsByTagName('head')[0];    var script = document.createElement('script');    script.type = 'text/javascript';    script.src = JS_ACTLOG_URL;    head?.appendChild(script);})();";
    }
}
