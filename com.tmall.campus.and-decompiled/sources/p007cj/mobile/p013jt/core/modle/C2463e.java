package p007cj.mobile.p013jt.core.modle;

import java.util.List;
import p007cj.mobile.p013jt.core.modle.merger.C2494s;
import p007cj.mobile.p013jt.core.modle.merger.InterfaceC2493r;

/* JADX INFO: renamed from: cj.mobile.jt.core.modle.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2463e implements InterfaceC2465f {
    @Override // p007cj.mobile.p013jt.core.modle.InterfaceC2465f
    /* JADX INFO: renamed from: a */
    public final void mo1684a(C2468g0 c2468g0, C2469h c2469h) {
        List<C2498q> list;
        C2494s c2494s = C2467g.f3681d;
        C2501t c2501t = c2468g0.f3687d;
        c2494s.getClass();
        if (c2501t == null || (list = c2469h.f3704o) == null) {
            return;
        }
        for (C2498q c2498q : list) {
            InterfaceC2493r interfaceC2493r = (InterfaceC2493r) c2494s.f3738a.get(c2498q.f3747a);
            if (interfaceC2493r != null) {
                interfaceC2493r.mo1697a(c2501t, c2498q.f3748b);
            }
        }
    }
}
