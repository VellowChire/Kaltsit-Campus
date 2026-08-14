package p007cj.mobile.p013jt.core.splash;

import android.content.Context;
import p007cj.mobile.p013jt.core.modle.C2455a;
import p007cj.mobile.p013jt.core.modle.C2458b0;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.p014ui.widget.C2576b1;
import p007cj.mobile.p013jt.core.p014ui.widget.C2579c1;
import p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a;

/* JADX INFO: renamed from: cj.mobile.jt.core.splash.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2545d implements InterfaceC2534a {
    @Override // p007cj.mobile.p013jt.core.splash.InterfaceC2534a
    /* JADX INFO: renamed from: a */
    public final InterfaceC2571a mo1736a(Context context, C2468g0 c2468g0, C2458b0 c2458b0) {
        C2576b1 c2576b1 = new C2576b1();
        c2576b1.f4083a = true;
        c2576b1.f4087e = c2458b0;
        C2455a c2455a = c2468g0.f3685b;
        c2576b1.f4085c = c2455a.f3647h;
        c2576b1.f4084b = c2455a.f3651l;
        c2576b1.f4086d = c2455a.f3650k;
        return new C2579c1(context, c2576b1);
    }
}
