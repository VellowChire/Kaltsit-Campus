package p007cj.mobile.p013jt.core.utils;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.modle.InterfaceC2507z;
import p007cj.mobile.p013jt.core.p014ui.widget.C2617s;
import p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2609o;

/* JADX INFO: renamed from: cj.mobile.jt.core.utils.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2643k implements InterfaceC2609o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2468g0 f4215a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewGroup f4216b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2617s f4217c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2644l f4218d;

    public C2643k(C2644l c2644l, C2468g0 c2468g0, FrameLayout frameLayout, C2617s c2617s) {
        this.f4218d = c2644l;
        this.f4215a = c2468g0;
        this.f4216b = frameLayout;
        this.f4217c = c2617s;
    }

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2609o
    /* JADX INFO: renamed from: a */
    public final void mo1770a(int i, boolean z) {
        InterfaceC2507z interfaceC2507z;
        if (z) {
            if (this.f4215a.f3686c.f3758g != 0 || (interfaceC2507z = this.f4218d.f4220b.f3663g) == null) {
                this.f4218d.m1814a(this.f4216b, 22);
            } else {
                interfaceC2507z.mo1662a(0);
            }
            this.f4216b.removeView(this.f4217c);
        }
    }
}
