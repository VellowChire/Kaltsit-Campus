package p007cj.mobile.p013jt.core.interstitial.api;

import p007cj.mobile.p013jt.common.utils.C2337n1;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2425a;
import p007cj.mobile.p013jt.core.modle.InterfaceC2507z;
import p007cj.mobile.p013jt.core.p014ui.C2551b;
import p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a;

/* JADX INFO: renamed from: cj.mobile.jt.core.interstitial.api.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2445c implements InterfaceC2507z {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2449g f3610a;

    public C2445c(C2449g c2449g) {
        this.f3610a = c2449g;
    }

    @Override // p007cj.mobile.p013jt.core.modle.InterfaceC2507z
    /* JADX INFO: renamed from: a */
    public final void mo1662a(int i) {
        C2551b c2551b;
        C2449g c2449g = this.f3610a;
        c2449g.f3599g = true;
        if (c2449g.f3617j.f3588l) {
            C2551b c2551b2 = this.f3610a.f3616i;
            if (c2551b2 != null) {
                c2551b2.m1745a();
                return;
            }
            return;
        }
        C2449g c2449g2 = this.f3610a;
        InterfaceC2571a interfaceC2571a = c2449g2.f3598f;
        if (interfaceC2571a != null) {
            InterfaceC2425a interfaceC2425a = c2449g2.f3617j.f3587k;
            boolean zM1541a = C2337n1.m1541a(interfaceC2571a.getRoot());
            if ((interfaceC2425a == null || zM1541a) && (c2551b = this.f3610a.f3616i) != null) {
                c2551b.m1745a();
            }
        }
    }
}
