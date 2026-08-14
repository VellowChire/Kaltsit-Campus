package com.smartdigimkt.p1407t;

import android.webkit.WebView;

/* JADX INFO: renamed from: com.smartdigimkt.t.j */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18930j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18932l f69934a;

    public RunnableC18930j(C18932l c18932l) {
        this.f69934a = c18932l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView;
        String str = this.f69934a.f69936a;
        try {
            webView = new WebView(this.f69934a.f69942g);
        } catch (Throwable unused) {
            webView = null;
        }
        if (webView != null) {
            try {
                webView.destroy();
            } catch (Throwable unused2) {
            }
            this.f69934a.f69949n = Boolean.TRUE;
        } else {
            this.f69934a.f69949n = Boolean.FALSE;
        }
        String str2 = this.f69934a.f69936a;
    }
}
