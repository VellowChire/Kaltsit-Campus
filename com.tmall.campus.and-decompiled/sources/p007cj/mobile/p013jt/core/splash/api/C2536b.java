package p007cj.mobile.p013jt.core.splash.api;

import p007cj.mobile.p013jt.common.utils.C2343q0;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.modle.C2500s;
import p007cj.mobile.p013jt.core.modle.InterfaceC2456a0;
import p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2603l;
import p007cj.mobile.p013jt.core.p014ui.widget.C2617s;
import p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a;

/* JADX INFO: renamed from: cj.mobile.jt.core.splash.api.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2536b implements InterfaceC2456a0 {

    /* JADX INFO: renamed from: a */
    public int f3897a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2468g0 f3898b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2541g f3899c;

    public C2536b(C2541g c2541g, C2468g0 c2468g0) {
        this.f3899c = c2541g;
        this.f3898b = c2468g0;
    }

    @Override // p007cj.mobile.p013jt.core.modle.InterfaceC2456a0
    /* JADX INFO: renamed from: a */
    public final boolean mo1661a() {
        C2617s c2617s;
        int i = this.f3897a;
        C2468g0 c2468g0 = this.f3898b;
        C2500s c2500s = c2468g0.f3686c;
        boolean z = i == c2500s.f3753b;
        C2343q0.m1543a(c2468g0.f3684a, (!(c2500s.f3764m == 1) || z) ? 2 : 5);
        if (!z) {
            this.f3897a++;
            if (this.f3898b.f3686c.f3764m == 1) {
                this.f3899c.f3905j.mo1654g();
            }
            return false;
        }
        InterfaceC2426b interfaceC2426b = this.f3899c.f3594b;
        if (interfaceC2426b != null) {
            interfaceC2426b.onAdDismissed();
        }
        InterfaceC2571a interfaceC2571a = this.f3899c.f3598f;
        if (interfaceC2571a != null && (c2617s = ((AbstractC2603l) interfaceC2571a).f4096h) != null) {
            c2617s.m1799f();
        }
        return true;
    }
}
