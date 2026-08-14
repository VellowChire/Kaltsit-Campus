package com.baidu.oauth.sdkbqt.auth;

import android.app.AlertDialog;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.baidu.oauth.sdkbqt.p233a.C5832d;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.u */
/* JADX INFO: loaded from: classes2.dex */
public class C5858u extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5846i f21999a;

    public C5858u(C5846i c5846i) {
        this.f21999a = c5846i;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        AlertDialog.Builder positiveButton = new AlertDialog.Builder(this.f21999a.getContext()).setTitle("JavaScript Message").setMessage(str2).setPositiveButton(AtomString.ATOM_ok, new DialogInterfaceOnClickListenerC5859v(this, jsResult));
        positiveButton.setCancelable(false);
        positiveButton.create();
        positiveButton.show();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String str, int i, String str2) {
        C5832d.m18729a(str + " -- From line " + i + " of " + str2, new Object[0]);
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        if (this.f21999a.f21963l != null) {
            if (i == 100) {
                this.f21999a.f21963l.setVisibility(8);
            } else {
                if (this.f21999a.f21963l.getVisibility() == 8) {
                    this.f21999a.f21963l.setVisibility(0);
                }
                this.f21999a.f21963l.setProgress(i);
            }
        }
        super.onProgressChanged(webView, i);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        this.f21999a.post(new RunnableC5860w(this, str2, jsPromptResult, new String[]{""}));
        return true;
    }
}
