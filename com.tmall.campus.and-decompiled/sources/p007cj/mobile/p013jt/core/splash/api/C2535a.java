package p007cj.mobile.p013jt.core.splash.api;

import android.view.View;
import p007cj.mobile.p013jt.common.lifecycle.C2167f;
import p007cj.mobile.p013jt.common.utils.InterfaceC2334m1;
import p007cj.mobile.p013jt.core.interfaces.AbstractC2438n;
import p007cj.mobile.p013jt.core.interfaces.C2428d;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;
import p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2603l;
import p007cj.mobile.p013jt.core.p014ui.widget.C2617s;
import p007cj.mobile.p013jt.core.p014ui.widget.C2630y0;
import p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a;

/* JADX INFO: renamed from: cj.mobile.jt.core.splash.api.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2535a implements InterfaceC2334m1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f3895a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2542h f3896b;

    public C2535a(C2542h c2542h, View view) {
        this.f3896b = c2542h;
        this.f3895a = view;
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2334m1
    /* JADX INFO: renamed from: a */
    public final void mo1533a(boolean z, boolean z2) {
        C2617s c2617s;
        AbstractC2438n abstractC2438n;
        C2617s c2617s2;
        if (!z) {
            if (z2) {
                InterfaceC2571a interfaceC2571a = this.f3896b.f3578b.f3598f;
                if ((interfaceC2571a instanceof AbstractC2603l) && (c2617s = ((AbstractC2603l) interfaceC2571a).f4096h) != null) {
                    c2617s.m1798e();
                }
                this.f3896b.f3590n.m1532b();
                InterfaceC2426b interfaceC2426b = this.f3896b.f3579c;
                if (interfaceC2426b != null) {
                    interfaceC2426b.onShowError(new AdError.Builder().fromAdErrorCode(AdErrorCode.RENDER_TIMEOUT).build());
                    return;
                }
                return;
            }
            return;
        }
        C2542h c2542h = this.f3896b;
        View view = this.f3895a;
        InterfaceC2571a interfaceC2571a2 = c2542h.f3578b.f3598f;
        if ((interfaceC2571a2 instanceof AbstractC2603l) && (c2617s2 = ((AbstractC2603l) interfaceC2571a2).f4096h) != null) {
            c2617s2.m1798e();
        }
        c2542h.m1655h();
        c2542h.m1644a(view);
        if (c2542h.f3586j != null && (abstractC2438n = c2542h.f3578b) != null) {
            InterfaceC2571a interfaceC2571a3 = abstractC2438n.f3598f;
            if ((interfaceC2571a3 != null ? interfaceC2571a3.getShakeView() : null) != null) {
                C2167f c2167fM1329a = C2167f.m1329a();
                C2428d c2428d = c2542h.f3591o;
                if (c2428d == null) {
                    c2167fM1329a.getClass();
                } else if (!c2167fM1329a.f3050d.contains(c2428d)) {
                    c2167fM1329a.f3050d.add(c2428d);
                }
                c2542h.f3586j.m1811a(c2542h.f3577a, c2542h.f3592p);
                InterfaceC2571a interfaceC2571a4 = c2542h.f3578b.f3598f;
                C2630y0 shakeView = interfaceC2571a4 != null ? interfaceC2571a4.getShakeView() : null;
                if (shakeView.getVisibility() != 0) {
                    shakeView.setVisibility(0);
                    shakeView.m1804c();
                }
            }
        }
        this.f3896b.f3590n.m1532b();
    }
}
