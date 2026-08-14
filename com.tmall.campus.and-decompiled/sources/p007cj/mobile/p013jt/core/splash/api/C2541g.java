package p007cj.mobile.p013jt.core.splash.api;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import p007cj.mobile.p013jt.common.utils.C2324j0;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.controller.ViewOnTouchListenerC2417f;
import p007cj.mobile.p013jt.core.interfaces.AbstractC2438n;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b;
import p007cj.mobile.p013jt.core.modle.C2458b0;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.p014ui.gif.RunnableC2567k;
import p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2603l;
import p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a;
import p007cj.mobile.p013jt.core.splash.C2545d;
import p007cj.mobile.p013jt.core.splash.C2546e;

/* JADX INFO: renamed from: cj.mobile.jt.core.splash.api.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2541g extends AbstractC2438n {

    /* JADX INFO: renamed from: i */
    public final ImageView f3904i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C2542h f3905j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2541g(C2542h c2542h, C2468g0 c2468g0, InterfaceC2426b interfaceC2426b, JuTuiAdSlot juTuiAdSlot) {
        super(c2468g0, interfaceC2426b, juTuiAdSlot);
        this.f3905j = c2542h;
        if (c2468g0 == null) {
            return;
        }
        InterfaceC2571a interfaceC2571aM1737a = m1737a(c2468g0);
        this.f3598f = interfaceC2571aM1737a;
        if (interfaceC2571aM1737a != null) {
            this.f3600h = interfaceC2571aM1737a.getAdView();
            this.f3904i = ((AbstractC2603l) this.f3598f).getImageView();
            this.f3596d = new ViewOnTouchListenerC2417f(this.f3598f.getRoot(), this.f3593a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC2571a m1737a(C2468g0 c2468g0) {
        C2458b0 c2458b0 = this.f3905j.f3580d;
        c2458b0.f3664h = this.f3596d;
        c2458b0.f3662f = new C2536b(this, c2468g0);
        c2458b0.f3663g = new C2537c(this);
        return (c2458b0.f3658b ? new C2546e() : new C2545d()).mo1736a(JuTuiAdSdk.getAppContext(), c2468g0, this.f3905j.f3580d);
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2438n
    /* JADX INFO: renamed from: a */
    public final void mo1658a(ViewGroup viewGroup) {
        viewGroup.setOnTouchListener(this.f3596d);
        viewGroup.setOnClickListener(new ViewOnClickListenerC2540f(this));
        try {
            if (this.f3598f.getRoot().getParent() != null) {
                ((ViewGroup) this.f3598f.getRoot().getParent()).removeAllViews();
            }
            viewGroup.addView(this.f3598f.getRoot(), new FrameLayout.LayoutParams(-1, -1));
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.f3904i != null) {
            C2324j0.m1511a().m1514a(this.f3905j.f3580d.f3660d, this.f3904i, new C2539e(this));
        }
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.AbstractC2438n
    /* JADX INFO: renamed from: a */
    public final void mo1657a() {
        ImageView imageView = this.f3904i;
        if (imageView != null && (imageView instanceof RunnableC2567k)) {
            RunnableC2567k runnableC2567k = (RunnableC2567k) imageView;
            runnableC2567k.f3996e = false;
            runnableC2567k.f3997f = true;
            runnableC2567k.f3995d = false;
            Thread thread = runnableC2567k.f3998g;
            if (thread != null) {
                thread.interrupt();
                runnableC2567k.f3998g = null;
            }
            runnableC2567k.f3994c.post(runnableC2567k.f4002k);
        }
        InterfaceC2571a interfaceC2571a = this.f3598f;
        if (interfaceC2571a == null || interfaceC2571a.getRoot() == null) {
            return;
        }
        ViewParent parent = this.f3598f.getRoot().getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f3598f.getRoot());
        }
    }
}
