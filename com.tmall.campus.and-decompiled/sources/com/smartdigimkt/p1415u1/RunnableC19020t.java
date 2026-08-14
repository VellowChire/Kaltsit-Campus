package com.smartdigimkt.p1415u1;

import com.smartdigimkt.p1343i3.C18082k;
import com.smartdigimkt.p1437y.AbstractC19210e;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.WebLandpagePlayerView;

/* JADX INFO: renamed from: com.smartdigimkt.u1.t */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19020t implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WebLandpagePlayerView f70169a;

    public RunnableC19020t(WebLandpagePlayerView webLandpagePlayerView) {
        this.f70169a = webLandpagePlayerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebLandpagePlayerView webLandpagePlayerView = this.f70169a;
        if (webLandpagePlayerView.f69538F != null) {
            C18082k c18082kM78187d = AbstractC19210e.m78187d(webLandpagePlayerView.f69545M);
            WebLandpagePlayerView webLandpagePlayerView2 = this.f70169a;
            webLandpagePlayerView2.f69539G = c18082kM78187d.f67088a;
            webLandpagePlayerView2.f69538F.loadUrl(c18082kM78187d.f67091d);
            WebLandpagePlayerView webLandpagePlayerView3 = this.f70169a;
            webLandpagePlayerView3.recordRedirectUrl(webLandpagePlayerView3.f69538F.getUrl());
            if (this.f70169a.f69534B.getAnimation() != null) {
                this.f70169a.f69534B.getAnimation().cancel();
            }
            WebLandpagePlayerView webLandpagePlayerView4 = this.f70169a;
            webLandpagePlayerView4.f69534B.startAnimation(webLandpagePlayerView4.f69536D);
            WebLandpagePlayerView webLandpagePlayerView5 = this.f70169a;
            webLandpagePlayerView5.f69538F.startAnimation(webLandpagePlayerView5.f69537E);
        }
    }
}
