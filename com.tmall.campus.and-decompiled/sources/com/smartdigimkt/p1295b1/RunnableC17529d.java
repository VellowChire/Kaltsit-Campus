package com.smartdigimkt.p1295b1;

import com.smartdigimkt.sdk.basead.express.web.BaseWebView;

/* JADX INFO: renamed from: com.smartdigimkt.b1.d */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17529d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseWebView f65091a;

    public RunnableC17529d(BaseWebView baseWebView) {
        this.f65091a = baseWebView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseWebView baseWebView = this.f65091a;
        baseWebView.f68975b = true;
        baseWebView.destroy();
    }
}
