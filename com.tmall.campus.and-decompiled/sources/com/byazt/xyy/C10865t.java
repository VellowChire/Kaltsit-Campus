package com.byazt.xyy;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.byazt.p271az.C7123xj;
import com.byazt.p468js.C8574w;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11113c;

/* JADX INFO: renamed from: com.byazt.xyy.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 357, 15})
public class C10865t extends WebChromeClient {

    /* JADX INFO: renamed from: vf */
    public static final String f49445vf = WebChromeClient.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    public final C9397gn f49446a;

    /* JADX INFO: renamed from: t */
    public C8574w f49447t;

    public C10865t(C9397gn c9397gn) {
        this.f49446a = c9397gn;
    }

    public C10865t(C9397gn c9397gn, C8574w c8574w) {
        this.f49446a = c9397gn;
        this.f49447t = c8574w;
    }

    @Override // android.webkit.WebChromeClient
    public Bitmap getDefaultVideoPoster() {
        return Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888);
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String str, int i, String str2) {
        if (!TextUtils.isEmpty(str)) {
            m53032vf(str);
        }
        super.onConsoleMessage(str, i, str2);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (consoleMessage == null || TextUtils.isEmpty(consoleMessage.message()) || !m53032vf(consoleMessage.message())) {
            return super.onConsoleMessage(consoleMessage);
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m53032vf(String str) {
        C9420y.m44864qa().m44877bp();
        try {
            Uri uri = Uri.parse(str);
            if (!"bytedance".equals(uri.getScheme().toLowerCase())) {
                return false;
            }
            C11113c.m54299vf(uri, this.f49446a);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        C8574w c8574w;
        super.onProgressChanged(webView, i);
        C8574w c8574w2 = this.f49447t;
        if (c8574w2 != null) {
            c8574w2.m39649vf(webView, i);
        }
        if (i <= 90 || (c8574w = this.f49447t) == null) {
            return;
        }
        c8574w.m39648vf(webView);
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, customViewCallback);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        if (!C7123xj.m29007vf(this.f49446a, 1, str2)) {
            return false;
        }
        jsResult.confirm();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        if (!C7123xj.m29007vf(this.f49446a, 2, str2)) {
            return false;
        }
        jsResult.confirm();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (!C7123xj.m29007vf(this.f49446a, 3, str2)) {
            return false;
        }
        jsPromptResult.confirm();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        if (!C7123xj.m29007vf(this.f49446a, 4, str2)) {
            return false;
        }
        jsResult.confirm();
        return true;
    }
}
