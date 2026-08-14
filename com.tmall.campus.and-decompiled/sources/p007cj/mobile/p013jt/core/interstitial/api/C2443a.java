package p007cj.mobile.p013jt.core.interstitial.api;

import p007cj.mobile.p013jt.core.interfaces.AbstractC2438n;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2425a;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b;

/* JADX INFO: renamed from: cj.mobile.jt.core.interstitial.api.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2443a implements InterfaceC2425a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f3605a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2450h f3606b;

    public C2443a(C2450h c2450h, boolean z) {
        this.f3606b = c2450h;
        this.f3605a = z;
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.InterfaceC2425a
    /* JADX INFO: renamed from: a */
    public final void mo1636a() {
        C2450h c2450h;
        InterfaceC2426b interfaceC2426b;
        AbstractC2438n abstractC2438n;
        InterfaceC2425a interfaceC2425a;
        if (this.f3605a && (interfaceC2425a = this.f3606b.f3587k) != null) {
            interfaceC2425a.mo1636a();
            this.f3606b.f3588l = true;
        }
        if (this.f3605a && (interfaceC2426b = (c2450h = this.f3606b).f3579c) != null && (abstractC2438n = c2450h.f3578b) != null && abstractC2438n.f3599g) {
            interfaceC2426b.onAdDismissed();
        }
        this.f3606b.mo1656i();
    }
}
