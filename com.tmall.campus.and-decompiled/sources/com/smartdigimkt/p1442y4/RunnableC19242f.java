package com.smartdigimkt.p1442y4;

import android.content.Context;
import android.webkit.WebView;
import com.smartdigimkt.p1399r4.AbstractC18805b;

/* JADX INFO: renamed from: com.smartdigimkt.y4.f */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19242f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f70922a;

    public RunnableC19242f(Context context) {
        this.f70922a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            WebView webView = new WebView(this.f70922a);
            AbstractC19246j.m78319a(webView);
            AbstractC19244h.f70970k = webView.getSettings().getUserAgentString();
            AbstractC19261y.m78365a(this.f70922a, "sdm_adx_rp_sdk", AbstractC18805b.f68814a, AbstractC19244h.f70970k);
        } catch (Throwable unused) {
        }
    }
}
