package p007cj.mobile.p013jt.core.modle;

import java.util.Iterator;
import java.util.List;
import p007cj.mobile.p013jt.core.modle.merger.C2478c;
import p007cj.mobile.p013jt.core.modle.merger.InterfaceC2477b;

/* JADX INFO: renamed from: cj.mobile.jt.core.modle.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2459c implements InterfaceC2465f {
    @Override // p007cj.mobile.p013jt.core.modle.InterfaceC2465f
    /* JADX INFO: renamed from: a */
    public final void mo1684a(C2468g0 c2468g0, C2469h c2469h) {
        List<C2472j> list = c2469h.f3694e;
        if (list == null || list.isEmpty()) {
            return;
        }
        C2478c c2478c = C2467g.f3682e;
        C2455a c2455a = c2468g0.f3685b;
        c2478c.getClass();
        if (c2455a != null) {
            for (C2472j c2472j : list) {
                if (c2472j != null) {
                    Iterator it = c2478c.f3737a.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            InterfaceC2477b interfaceC2477b = (InterfaceC2477b) it.next();
                            if (interfaceC2477b.mo1696a(c2472j)) {
                                interfaceC2477b.mo1695a(c2455a, c2472j);
                                break;
                            }
                        }
                    }
                }
            }
        }
    }
}
