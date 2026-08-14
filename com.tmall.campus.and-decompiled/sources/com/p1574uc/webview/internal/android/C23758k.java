package com.p1574uc.webview.internal.android;

import android.annotation.TargetApi;
import android.os.Handler;
import android.webkit.WebMessagePort;
import com.p1574uc.webview.export.WebMessage;
import com.p1574uc.webview.export.WebMessagePort;

/* JADX INFO: renamed from: com.uc.webview.internal.android.k */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@TargetApi(23)
public final class C23758k extends WebMessagePort {

    /* JADX INFO: renamed from: a */
    android.webkit.WebMessagePort f74300a;

    @Override // com.p1574uc.webview.export.WebMessagePort
    public final void postMessage(WebMessage webMessage) {
    }

    public C23758k(android.webkit.WebMessagePort webMessagePort) {
        this.f74300a = webMessagePort;
    }

    @Override // com.p1574uc.webview.export.WebMessagePort
    public final void close() {
        this.f74300a.close();
    }

    @Override // com.p1574uc.webview.export.WebMessagePort
    public final void setWebMessageCallback(WebMessagePort.WebMessageCallback webMessageCallback) {
        setWebMessageCallback(webMessageCallback, null);
    }

    @Override // com.p1574uc.webview.export.WebMessagePort
    public final void setWebMessageCallback(WebMessagePort.WebMessageCallback webMessageCallback, Handler handler) {
        this.f74300a.setWebMessageCallback(new WebMessagePort.WebMessageCallback() { // from class: com.uc.webview.internal.android.k.1
            @Override // android.webkit.WebMessagePort.WebMessageCallback
            public final void onMessage(android.webkit.WebMessagePort webMessagePort, android.webkit.WebMessage webMessage) {
            }
        });
    }
}
