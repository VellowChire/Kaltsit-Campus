package com.smartdigimkt.p1324f2;

import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1403s2.InterfaceC18849k;
import com.smartdigimkt.sdk.basead.p1406ui.h5template.WTWebViewSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.f2.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C17863e implements InterfaceC18849k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WTWebViewSplashATView f66061a;

    public C17863e(WTWebViewSplashATView wTWebViewSplashATView) {
        this.f66061a = wTWebViewSplashATView;
    }

    @Override // com.smartdigimkt.p1403s2.InterfaceC18849k
    /* JADX INFO: renamed from: a */
    public final void mo76833a() {
        this.f66061a.mo77722a(302);
        WTWebViewSplashATView wTWebViewSplashATView = this.f66061a;
        int i = wTWebViewSplashATView.f69038b.f66605r.f66849S;
        if (i < 0) {
            i = 100;
        }
        wTWebViewSplashATView.m77724a(i, new RunnableC17862d(this));
    }

    @Override // com.smartdigimkt.p1403s2.InterfaceC18849k
    /* JADX INFO: renamed from: a */
    public final void mo76834a(C17633f c17633f) {
        WTWebViewSplashATView wTWebViewSplashATView = this.f66061a;
        C17633f c17633f2 = new C17633f(C4691b.f13856k, C4691b.f13845af + c17633f.m76608a());
        int i = WTWebViewSplashATView.f69797j0;
        wTWebViewSplashATView.m77781a(c17633f2);
        this.f66061a.mo77742a(10, true);
    }
}
