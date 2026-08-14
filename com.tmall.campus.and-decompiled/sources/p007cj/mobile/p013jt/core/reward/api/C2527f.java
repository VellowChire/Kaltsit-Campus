package p007cj.mobile.p013jt.core.reward.api;

import android.view.ViewGroup;
import android.view.ViewParent;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.controller.ViewOnTouchListenerC2417f;
import p007cj.mobile.p013jt.core.interfaces.AbstractC2438n;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b;
import p007cj.mobile.p013jt.core.modle.C2458b0;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.p014ui.widget.C2590g0;
import p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a;

/* JADX INFO: renamed from: cj.mobile.jt.core.reward.api.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2527f extends AbstractC2438n {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C2528g f3868i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2527f(C2528g c2528g, C2468g0 c2468g0, InterfaceC2426b interfaceC2426b, JuTuiAdSlot juTuiAdSlot) {
        super(c2468g0, interfaceC2426b, juTuiAdSlot);
        this.f3868i = c2528g;
        if (c2468g0 == null) {
            C2168a.m1344f("Ad data is null in RewardContainerHolder");
            return;
        }
        C2590g0 c2590g0M1729a = m1729a(c2468g0);
        this.f3598f = c2590g0M1729a;
        if (c2590g0M1729a == null) {
            C2168a.m1338b("Failed to create ad layout");
        } else {
            this.f3600h = c2590g0M1729a.getAdView();
            this.f3596d = new ViewOnTouchListenerC2417f(this.f3598f.getRoot(), this.f3593a);
        }
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2438n
    /* JADX INFO: renamed from: a */
    public final void mo1658a(ViewGroup viewGroup) {
    }

    /* JADX INFO: renamed from: a */
    public final C2590g0 m1729a(C2468g0 c2468g0) {
        if (c2468g0 == null) {
            return null;
        }
        C2458b0 c2458b0 = this.f3868i.f3580d;
        if (c2458b0 != null) {
            c2458b0.f3662f = new C2522a(this, c2468g0);
            c2458b0.f3661e = new C2523b(this, c2468g0);
            c2458b0.f3663g = new C2524c(this);
        }
        return new C2590g0(JuTuiAdSdk.getAppContext(), c2468g0, this.f3597e, this.f3868i.f3580d);
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2438n
    /* JADX INFO: renamed from: a */
    public final void mo1657a() {
        try {
            InterfaceC2571a interfaceC2571a = this.f3598f;
            if (interfaceC2571a instanceof C2590g0) {
                ((C2590g0) interfaceC2571a).m1783d();
                ViewGroup root = this.f3598f.getRoot();
                if (root != null) {
                    ViewParent parent = root.getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(root);
                    }
                }
            }
        } catch (Exception unused) {
            C2168a.m1338b("Error removing ad view");
        }
    }
}
