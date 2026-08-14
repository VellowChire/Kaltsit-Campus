package com.taobao.monitor.impl.data;

import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultWebView extends AbsWebView {
    public static final DefaultWebView INSTANCE = new DefaultWebView();
    public String lastUrl;

    @Override // com.taobao.monitor.impl.data.IWebView
    public boolean isWebView(View view) {
        return view instanceof WebView;
    }

    @Override // com.taobao.monitor.impl.data.AbsWebView
    public int getProgress(View view) {
        WebView webView = (WebView) view;
        String url = webView.getUrl();
        if (!TextUtils.equals(this.lastUrl, url)) {
            this.lastUrl = url;
            return 0;
        }
        return webView.getProgress();
    }
}
