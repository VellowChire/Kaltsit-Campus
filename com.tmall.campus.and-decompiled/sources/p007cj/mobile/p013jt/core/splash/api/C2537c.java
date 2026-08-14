package p007cj.mobile.p013jt.core.splash.api;

import p007cj.mobile.p013jt.common.utils.C2337n1;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2425a;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b;
import p007cj.mobile.p013jt.core.modle.InterfaceC2507z;
import p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2603l;
import p007cj.mobile.p013jt.core.p014ui.widget.C2617s;
import p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a;

/* JADX INFO: renamed from: cj.mobile.jt.core.splash.api.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2537c implements InterfaceC2507z {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2541g f3900a;

    public C2537c(C2541g c2541g) {
        this.f3900a = c2541g;
    }

    @Override // p007cj.mobile.p013jt.core.modle.InterfaceC2507z
    /* JADX INFO: renamed from: a */
    public final void mo1662a(int i) {
        InterfaceC2426b interfaceC2426b;
        C2541g c2541g = this.f3900a;
        c2541g.f3599g = true;
        InterfaceC2571a interfaceC2571a = c2541g.f3598f;
        if (interfaceC2571a != null) {
            InterfaceC2425a interfaceC2425a = c2541g.f3905j.f3587k;
            boolean zM1541a = C2337n1.m1541a(interfaceC2571a.getRoot());
            if ((interfaceC2425a == null || zM1541a) && (interfaceC2426b = this.f3900a.f3594b) != null) {
                interfaceC2426b.onAdDismissed();
            } else {
                C2541g c2541g2 = this.f3900a;
                if (c2541g2.f3594b != null && (!c2541g2.f3905j.m1652e() || this.f3900a.f3905j.f3588l)) {
                    this.f3900a.f3594b.onAdDismissed();
                }
            }
            C2617s c2617s = ((AbstractC2603l) this.f3900a.f3598f).f4096h;
            if (c2617s != null) {
                c2617s.m1799f();
            }
        }
    }
}
