package p007cj.mobile.p013jt.core.interfaces;

import p007cj.mobile.p013jt.common.track.event.C2288b;
import p007cj.mobile.p013jt.common.utils.AbstractRunnableC2298a1;
import p007cj.mobile.p013jt.common.utils.C2343q0;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.utils.C2640h;

/* JADX INFO: renamed from: cj.mobile.jt.core.interfaces.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2435k extends AbstractRunnableC2298a1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC2437m f3574a;

    public C2435k(AbstractC2437m abstractC2437m) {
        this.f3574a = abstractC2437m;
    }

    @Override // p007cj.mobile.p013jt.common.utils.AbstractRunnableC2298a1
    /* JADX INFO: renamed from: a */
    public final void mo1463a() {
        C2288b c2288b;
        synchronized (this.f3574a) {
            if (!this.f3574a.f3583g && !this.f3574a.f3584h && !this.f3574a.f3585i) {
                this.f3574a.f3585i = true;
                C2468g0 c2468g0 = this.f3574a.f3577a;
                if (c2468g0 == null) {
                    return;
                }
                C2343q0.m1543a(c2468g0.f3684a, 10);
                AbstractC2438n abstractC2438n = this.f3574a.f3578b;
                if (abstractC2438n != null && (c2288b = abstractC2438n.f3593a) != null) {
                    c2288b.m1458a(abstractC2438n.f3598f.getAdView(), this.f3574a.f3577a);
                }
                this.f3574a.mo1654g();
                C2640h c2640h = this.f3574a.f3586j;
                if (c2640h != null) {
                    c2640h.m1810a();
                }
            }
        }
    }
}
