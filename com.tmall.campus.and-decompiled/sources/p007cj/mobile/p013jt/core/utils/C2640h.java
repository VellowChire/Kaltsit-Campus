package p007cj.mobile.p013jt.core.utils;

import p007cj.mobile.p013jt.common.utils.C2307d1;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.modle.C2500s;

/* JADX INFO: renamed from: cj.mobile.jt.core.utils.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2640h {

    /* JADX INFO: renamed from: e */
    public static volatile float f4203e;

    /* JADX INFO: renamed from: f */
    public static volatile float f4204f;

    /* JADX INFO: renamed from: g */
    public static volatile float f4205g;

    /* JADX INFO: renamed from: c */
    public volatile boolean f4208c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f4209d;

    /* JADX INFO: renamed from: b */
    public double f4207b = 2.147483647E9d;

    /* JADX INFO: renamed from: a */
    public final C2307d1 f4206a = new C2307d1();

    /* JADX INFO: renamed from: a */
    public final void m1811a(C2468g0 c2468g0, InterfaceC2639g interfaceC2639g) {
        C2500s c2500s;
        if (this.f4209d) {
            return;
        }
        this.f4209d = true;
        if (c2468g0 != null && (c2500s = c2468g0.f3686c) != null) {
            this.f4207b = c2500s.f3754c;
        }
        this.f4206a.m1470a(new C2638f(this, interfaceC2639g, c2468g0));
    }

    /* JADX INFO: renamed from: a */
    public final void m1810a() {
        if (this.f4209d) {
            this.f4206a.m1471b();
            this.f4209d = false;
        }
    }
}
