package com.smartdigimkt.p1403s2;

import com.smartdigimkt.p1411t3.InterfaceRunnableC18964b;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;

/* JADX INFO: renamed from: com.smartdigimkt.s2.n */
/* JADX INFO: loaded from: classes6.dex */
public final class C18852n implements InterfaceRunnableC18964b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WTWebView f68847a;

    public C18852n(WTWebView wTWebView) {
        this.f68847a = wTWebView;
    }

    @Override // com.smartdigimkt.p1411t3.InterfaceRunnableC18964b
    /* JADX INFO: renamed from: a */
    public final boolean mo76481a() {
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f68847a.h5ShowException("{\"error_code\":-999,\"error_message\":\"render timeout\"}");
    }
}
