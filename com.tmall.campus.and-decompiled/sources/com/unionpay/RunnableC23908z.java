package com.unionpay;

/* JADX INFO: renamed from: com.unionpay.z */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC23908z implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ InterfaceC23843ae f75500a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ String f75501b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ InterfaceC23844af f75502c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ WebViewJavascriptBridge f75503d;

    public RunnableC23908z(WebViewJavascriptBridge webViewJavascriptBridge, InterfaceC23843ae interfaceC23843ae, String str, InterfaceC23844af interfaceC23844af) {
        this.f75503d = webViewJavascriptBridge;
        this.f75500a = interfaceC23843ae;
        this.f75501b = str;
        this.f75502c = interfaceC23844af;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC23843ae interfaceC23843ae = this.f75500a;
        if (interfaceC23843ae != null) {
            interfaceC23843ae.mo83186a(this.f75501b, this.f75502c);
        }
    }
}
