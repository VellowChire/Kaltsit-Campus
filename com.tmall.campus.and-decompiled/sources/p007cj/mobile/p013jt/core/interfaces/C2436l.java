package p007cj.mobile.p013jt.core.interfaces;

import p007cj.mobile.p013jt.common.utils.C2358y;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.C2470h0;

/* JADX INFO: renamed from: cj.mobile.jt.core.interfaces.l */
/* JADX INFO: loaded from: classes.dex */
public final class C2436l implements InterfaceC2426b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2426b f3575a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC2437m f3576b;

    public C2436l(AbstractC2437m abstractC2437m, InterfaceC2426b interfaceC2426b) {
        this.f3576b = abstractC2437m;
        this.f3575a = interfaceC2426b;
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b
    /* JADX INFO: renamed from: a */
    public final void mo1638a(C2470h0 c2470h0) {
        this.f3575a.mo1638a(c2470h0);
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
    public final void onAdClicked() {
        this.f3575a.onAdClicked();
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
    public final void onAdDismissed() {
        this.f3575a.onAdDismissed();
        AbstractC2437m abstractC2437m = this.f3576b;
        C2435k c2435k = abstractC2437m.f3589m;
        if (c2435k != null) {
            C2358y.f3345a.removeCallbacks(c2435k);
            abstractC2437m.f3589m = null;
        }
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
    public final void onAdPresent() {
        this.f3575a.onAdPresent();
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
    public final void onShowError(AdError adError) {
        this.f3575a.onShowError(adError);
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b
    /* JADX INFO: renamed from: a */
    public final void mo1637a(AdError adError) {
        this.f3575a.mo1637a(adError);
    }
}
