package p007cj.mobile.p013jt.core.interstitial.api;

import android.view.ViewGroup;
import android.view.ViewParent;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.controller.ViewOnTouchListenerC2417f;
import p007cj.mobile.p013jt.core.interfaces.AbstractC2438n;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b;
import p007cj.mobile.p013jt.core.modle.C2458b0;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.modle.C2500s;
import p007cj.mobile.p013jt.core.p014ui.C2551b;
import p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2595i;
import p007cj.mobile.p013jt.core.p014ui.widget.C2605m;
import p007cj.mobile.p013jt.core.p014ui.widget.C2621u;
import p007cj.mobile.p013jt.core.p014ui.widget.C2623v;
import p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a;

/* JADX INFO: renamed from: cj.mobile.jt.core.interstitial.api.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2449g extends AbstractC2438n {

    /* JADX INFO: renamed from: i */
    public C2551b f3616i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C2450h f3617j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2449g(C2450h c2450h, C2468g0 c2468g0, InterfaceC2426b interfaceC2426b, JuTuiAdSlot juTuiAdSlot) {
        super(c2468g0, interfaceC2426b, juTuiAdSlot);
        this.f3617j = c2450h;
        if (c2468g0 == null) {
            return;
        }
        AbstractC2595i abstractC2595iM1664a = m1664a(c2468g0);
        this.f3598f = abstractC2595iM1664a;
        this.f3600h = abstractC2595iM1664a.getAdView();
        this.f3596d = new ViewOnTouchListenerC2417f(this.f3598f.getRoot(), this.f3593a);
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2438n
    /* JADX INFO: renamed from: a */
    public final void mo1658a(ViewGroup viewGroup) {
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC2595i m1664a(C2468g0 c2468g0) {
        C2458b0 c2458b0 = this.f3617j.f3580d;
        if (c2458b0 != null && c2468g0 != null) {
            c2458b0.f3662f = new C2444b(this, c2468g0);
            C2458b0 c2458b02 = this.f3617j.f3580d;
            c2458b02.f3663g = new C2445c(this);
            c2458b02.f3661e = new C2446d(this, c2468g0);
        }
        C2500s c2500s = c2468g0.f3686c;
        int i = c2500s.f3762k;
        return i == 1 ? new C2623v(JuTuiAdSdk.getAppContext(), c2468g0, this.f3597e, this.f3617j.f3580d) : i == 3 ? c2500s.f3761j == 8 ? new C2605m(JuTuiAdSdk.getAppContext(), c2468g0, this.f3597e, this.f3617j.f3580d) : new C2621u(JuTuiAdSdk.getAppContext(), c2468g0, this.f3597e, this.f3617j.f3580d) : new C2605m(JuTuiAdSdk.getAppContext(), c2468g0, this.f3597e, this.f3617j.f3580d);
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2438n
    /* JADX INFO: renamed from: a */
    public final void mo1657a() {
        InterfaceC2571a interfaceC2571a = this.f3598f;
        if (interfaceC2571a != null) {
            ViewParent parent = interfaceC2571a.getRoot().getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f3598f.getRoot());
            }
        }
        C2551b c2551b = this.f3616i;
        if (c2551b != null) {
            c2551b.m1745a();
        }
    }
}
