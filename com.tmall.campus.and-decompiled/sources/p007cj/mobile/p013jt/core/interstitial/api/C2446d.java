package p007cj.mobile.p013jt.core.interstitial.api;

import p007cj.mobile.p013jt.common.utils.C2343q0;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.modle.InterfaceC2506y;
import p007cj.mobile.p013jt.core.p014ui.C2551b;

/* JADX INFO: renamed from: cj.mobile.jt.core.interstitial.api.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2446d implements InterfaceC2506y {

    /* JADX INFO: renamed from: a */
    public int f3611a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2468g0 f3612b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2449g f3613c;

    public C2446d(C2449g c2449g, C2468g0 c2468g0) {
        this.f3613c = c2449g;
        this.f3612b = c2468g0;
        this.f3611a = c2468g0.m1694h().m1699a();
    }

    @Override // p007cj.mobile.p013jt.core.modle.InterfaceC2506y
    /* JADX INFO: renamed from: a */
    public final void mo1663a() {
        C2551b c2551b;
        int i = this.f3611a - 1;
        this.f3611a = i;
        boolean z = i <= 0;
        C2468g0 c2468g0 = this.f3612b;
        C2343q0.m1543a(c2468g0.f3684a, (!(c2468g0.f3686c.f3763l == 1) || z) ? 1 : 6);
        if (z && (c2551b = this.f3613c.f3616i) != null) {
            c2551b.m1745a();
            return;
        }
        if (this.f3612b.f3686c.f3763l == 1) {
            C2449g c2449g = this.f3613c;
            if (c2449g.f3600h == null || z) {
                return;
            }
            c2449g.f3617j.mo1654g();
        }
    }
}
