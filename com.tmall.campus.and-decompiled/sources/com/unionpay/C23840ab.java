package com.unionpay;

/* JADX INFO: renamed from: com.unionpay.ab */
/* JADX INFO: loaded from: classes8.dex */
final class C23840ab implements InterfaceC23844af {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WebViewJavascriptBridge f75372a;

    /* JADX INFO: renamed from: b */
    private final String f75373b;

    public C23840ab(WebViewJavascriptBridge webViewJavascriptBridge, String str) {
        this.f75372a = webViewJavascriptBridge;
        this.f75373b = str;
    }

    @Override // com.unionpay.InterfaceC23844af
    /* JADX INFO: renamed from: a */
    public final void mo83185a(String str) {
        this.f75372a._callbackJs(this.f75373b, str);
    }
}
