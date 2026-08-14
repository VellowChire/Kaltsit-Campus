package android.taobao.windvane.service;

import android.content.Context;
import android.taobao.windvane.webview.IWVWebView;

/* JADX INFO: loaded from: classes.dex */
public class WVEventContext {
    public Context context = null;
    public String url;
    public IWVWebView webView;

    public WVEventContext(IWVWebView iWVWebView, String str) {
        this.webView = iWVWebView;
        this.url = str;
    }
}
