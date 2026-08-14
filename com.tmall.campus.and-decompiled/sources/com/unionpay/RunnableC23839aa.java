package com.unionpay;

/* JADX INFO: renamed from: com.unionpay.aa */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC23839aa implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String f75370a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ WebViewJavascriptBridge f75371b;

    public RunnableC23839aa(WebViewJavascriptBridge webViewJavascriptBridge, String str) {
        this.f75371b = webViewJavascriptBridge;
        this.f75370a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f75371b.mWebView.loadUrl(this.f75370a);
    }
}
