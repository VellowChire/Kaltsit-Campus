package p007cj.mobile.p013jt.core.utils;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.modle.InterfaceC2456a0;
import p007cj.mobile.p013jt.core.modle.InterfaceC2507z;
import p007cj.mobile.p013jt.core.p014ui.widget.C2617s;

/* JADX INFO: renamed from: cj.mobile.jt.core.utils.j */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC2642j implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2468g0 f4211a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewGroup f4212b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2617s f4213c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2644l f4214d;

    public ViewOnClickListenerC2642j(C2644l c2644l, C2468g0 c2468g0, FrameLayout frameLayout, C2617s c2617s) {
        this.f4214d = c2644l;
        this.f4211a = c2468g0;
        this.f4212b = frameLayout;
        this.f4213c = c2617s;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC2507z interfaceC2507z;
        InterfaceC2456a0 interfaceC2456a0 = this.f4214d.f4220b.f3662f;
        if (interfaceC2456a0 == null || !interfaceC2456a0.mo1661a()) {
            return;
        }
        if (this.f4211a.f3686c.f3758g != 0 || (interfaceC2507z = this.f4214d.f4220b.f3663g) == null) {
            this.f4214d.m1814a(this.f4212b, 22);
        } else {
            interfaceC2507z.mo1662a(0);
        }
        this.f4212b.removeView(this.f4213c);
    }
}
