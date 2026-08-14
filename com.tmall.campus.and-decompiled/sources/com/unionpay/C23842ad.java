package com.unionpay;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.taobao.android.weex_framework.common.expection.WXExceptionConfig;
import com.taobao.android.weex_framework.util.AtomString;
import com.unionpay.utils.C23900j;

/* JADX INFO: renamed from: com.unionpay.ad */
/* JADX INFO: loaded from: classes8.dex */
final class C23842ad extends WebViewClient {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WebViewJavascriptBridge f75375a;

    private C23842ad(WebViewJavascriptBridge webViewJavascriptBridge) {
        this.f75375a = webViewJavascriptBridge;
    }

    public /* synthetic */ C23842ad(WebViewJavascriptBridge webViewJavascriptBridge, byte b) {
        this(webViewJavascriptBridge);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        C23900j.m83304a(AtomString.ATOM_EXT_test, "onPageFinished");
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        C23900j.m83304a("uppay", "shouldOverrideUrlLoading：" + str);
        if (this.f75375a.mAllowScheme && !TextUtils.isEmpty(str) && !str.startsWith("http") && !str.startsWith(WXExceptionConfig.KEY_HTTP)) {
            try {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                this.f75375a.mContext.startActivity(intent);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
