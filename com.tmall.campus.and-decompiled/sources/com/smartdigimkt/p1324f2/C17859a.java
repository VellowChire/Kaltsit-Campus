package com.smartdigimkt.p1324f2;

import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1396r1.RunnableC18693p0;
import com.smartdigimkt.p1403s2.InterfaceC18849k;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.sdk.basead.p1406ui.CloseImageView;
import com.smartdigimkt.sdk.basead.p1406ui.h5template.WTWebViewBaseScreenATView;

/* JADX INFO: renamed from: com.smartdigimkt.f2.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C17859a implements InterfaceC18849k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WTWebViewBaseScreenATView f66057a;

    public C17859a(WTWebViewBaseScreenATView wTWebViewBaseScreenATView) {
        this.f66057a = wTWebViewBaseScreenATView;
    }

    @Override // com.smartdigimkt.p1403s2.InterfaceC18849k
    /* JADX INFO: renamed from: a */
    public final void mo76833a() {
        WTWebViewBaseScreenATView wTWebViewBaseScreenATView = this.f66057a;
        int i = WTWebViewBaseScreenATView.f69795B0;
        CloseImageView closeImageView = wTWebViewBaseScreenATView.f69115k0;
        if (closeImageView != null) {
            closeImageView.setVisibility(8);
        }
        this.f66057a.mo77722a(302);
        WTWebViewBaseScreenATView wTWebViewBaseScreenATView2 = this.f66057a;
        if (3 != wTWebViewBaseScreenATView2.f69084C || AbstractC19080z.m77995e(wTWebViewBaseScreenATView2.f69039c, wTWebViewBaseScreenATView2.f69038b)) {
            return;
        }
        WTWebViewBaseScreenATView wTWebViewBaseScreenATView3 = this.f66057a;
        wTWebViewBaseScreenATView3.m77724a(Math.max(0, wTWebViewBaseScreenATView3.f69038b.f66605r.f66849S), new RunnableC18693p0(wTWebViewBaseScreenATView3));
    }

    @Override // com.smartdigimkt.p1403s2.InterfaceC18849k
    /* JADX INFO: renamed from: a */
    public final void mo76834a(C17633f c17633f) {
        WTWebViewBaseScreenATView wTWebViewBaseScreenATView = this.f66057a;
        C17633f c17633f2 = new C17633f(C4691b.f13856k, C4691b.f13845af + c17633f.m76608a());
        int i = WTWebViewBaseScreenATView.f69795B0;
        wTWebViewBaseScreenATView.m77753a(c17633f2);
        this.f66057a.mo77757c(10);
    }
}
