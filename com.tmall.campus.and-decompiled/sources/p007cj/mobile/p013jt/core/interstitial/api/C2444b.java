package p007cj.mobile.p013jt.core.interstitial.api;

import p007cj.mobile.p013jt.common.utils.C2343q0;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.modle.InterfaceC2456a0;

/* JADX INFO: renamed from: cj.mobile.jt.core.interstitial.api.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2444b implements InterfaceC2456a0 {

    /* JADX INFO: renamed from: a */
    public int f3607a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2468g0 f3608b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2449g f3609c;

    public C2444b(C2449g c2449g, C2468g0 c2468g0) {
        this.f3609c = c2449g;
        this.f3608b = c2468g0;
        this.f3607a = c2468g0.m1694h().m1701c();
    }

    @Override // p007cj.mobile.p013jt.core.modle.InterfaceC2456a0
    /* JADX INFO: renamed from: a */
    public final boolean mo1661a() {
        int i = this.f3607a - 1;
        this.f3607a = i;
        boolean z = i <= 0;
        if (!z && this.f3608b.f3686c.f3764m == 1) {
            C2449g c2449g = this.f3609c;
            if (c2449g.f3600h != null) {
                c2449g.f3617j.mo1654g();
            }
        }
        C2468g0 c2468g0 = this.f3608b;
        C2343q0.m1543a(c2468g0.f3684a, (!(c2468g0.f3686c.f3764m == 1) || z) ? 2 : 5);
        return z;
    }
}
