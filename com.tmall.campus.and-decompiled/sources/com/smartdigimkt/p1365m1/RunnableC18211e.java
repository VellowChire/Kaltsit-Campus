package com.smartdigimkt.p1365m1;

import com.smartdigimkt.sdk.basead.mraid.MraidBaseWebView;

/* JADX INFO: renamed from: com.smartdigimkt.m1.e */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18211e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MraidBaseWebView f67638a;

    public RunnableC18211e(MraidBaseWebView mraidBaseWebView) {
        this.f67638a = mraidBaseWebView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MraidBaseWebView mraidBaseWebView = this.f67638a;
        mraidBaseWebView.f68986m = true;
        mraidBaseWebView.destroy();
    }
}
