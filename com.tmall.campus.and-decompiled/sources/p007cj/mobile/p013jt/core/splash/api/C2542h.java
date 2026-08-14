package p007cj.mobile.p013jt.core.splash.api;

import android.view.View;
import android.view.ViewGroup;
import p007cj.mobile.p013jt.common.lifecycle.C2167f;
import p007cj.mobile.p013jt.common.utils.C2337n1;
import p007cj.mobile.p013jt.common.utils.C2343q0;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.interfaces.AbstractC2437m;
import p007cj.mobile.p013jt.core.interfaces.AbstractC2438n;
import p007cj.mobile.p013jt.core.interfaces.C2428d;
import p007cj.mobile.p013jt.core.interfaces.C2436l;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2603l;
import p007cj.mobile.p013jt.core.p014ui.widget.C2617s;
import p007cj.mobile.p013jt.core.p014ui.widget.C2630y0;
import p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a;

/* JADX INFO: renamed from: cj.mobile.jt.core.splash.api.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2542h extends AbstractC2437m {
    public C2542h(C2468g0 c2468g0, int i, JuTuiAdSlot juTuiAdSlot) {
        super(c2468g0, i, juTuiAdSlot);
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2437m
    /* JADX INFO: renamed from: a */
    public final void mo1647a(C2436l c2436l) {
        this.f3579c = c2436l;
        m1649b();
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2437m
    /* JADX INFO: renamed from: i */
    public final void mo1656i() {
        super.mo1656i();
        if (this.f3579c != null) {
            this.f3579c = null;
        }
        AbstractC2438n abstractC2438n = this.f3578b;
        if (abstractC2438n != null) {
            abstractC2438n.mo1657a();
        }
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2437m
    /* JADX INFO: renamed from: a */
    public final void mo1645a(ViewGroup viewGroup) {
        AbstractC2438n abstractC2438n;
        C2617s c2617s;
        if (this.f3578b == null) {
            this.f3578b = new C2541g(this, this.f3577a, this.f3579c, this.f3581e);
        }
        this.f3578b.mo1658a(viewGroup);
        View view = this.f3578b.f3600h;
        if (view == null) {
            view = viewGroup;
        }
        if (!viewGroup.isShown()) {
            this.f3590n = C2337n1.m1540a(viewGroup, new C2535a(this, view), true, 100L);
        } else {
            InterfaceC2571a interfaceC2571a = this.f3578b.f3598f;
            if ((interfaceC2571a instanceof AbstractC2603l) && (c2617s = ((AbstractC2603l) interfaceC2571a).f4096h) != null) {
                c2617s.m1798e();
            }
            m1655h();
            m1644a(view);
            if (this.f3586j != null && (abstractC2438n = this.f3578b) != null) {
                InterfaceC2571a interfaceC2571a2 = abstractC2438n.f3598f;
                if ((interfaceC2571a2 != null ? interfaceC2571a2.getShakeView() : null) != null) {
                    C2167f c2167fM1329a = C2167f.m1329a();
                    C2428d c2428d = this.f3591o;
                    if (c2428d != null) {
                        if (!c2167fM1329a.f3050d.contains(c2428d)) {
                            c2167fM1329a.f3050d.add(c2428d);
                        }
                    } else {
                        c2167fM1329a.getClass();
                    }
                    this.f3586j.m1811a(this.f3577a, this.f3592p);
                    InterfaceC2571a interfaceC2571a3 = this.f3578b.f3598f;
                    C2630y0 shakeView = interfaceC2571a3 != null ? interfaceC2571a3.getShakeView() : null;
                    if (shakeView.getVisibility() != 0) {
                        shakeView.setVisibility(0);
                        shakeView.m1804c();
                    }
                }
            }
        }
        C2343q0.m1543a(this.f3577a.f3684a, 3);
    }
}
