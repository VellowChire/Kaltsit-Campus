package com.smartdigimkt.p1443z;

import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;

/* JADX INFO: renamed from: com.smartdigimkt.z.r */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19282r implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WTWebView f71088a;

    public RunnableC19282r(WTWebView wTWebView) {
        this.f71088a = wTWebView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WTWebView wTWebView = this.f71088a;
        if (wTWebView != null) {
            wTWebView.release();
        }
    }
}
