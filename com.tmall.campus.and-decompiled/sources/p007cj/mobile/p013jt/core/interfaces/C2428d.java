package p007cj.mobile.p013jt.core.interfaces;

import p007cj.mobile.p013jt.common.lifecycle.InterfaceC2162a;
import p007cj.mobile.p013jt.core.utils.C2640h;

/* JADX INFO: renamed from: cj.mobile.jt.core.interfaces.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2428d implements InterfaceC2162a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC2437m f3565a;

    public C2428d(AbstractC2437m abstractC2437m) {
        this.f3565a = abstractC2437m;
    }

    @Override // p007cj.mobile.p013jt.common.lifecycle.InterfaceC2162a
    /* JADX INFO: renamed from: a */
    public final void mo1325a() {
        C2640h c2640h;
        AbstractC2437m abstractC2437m = this.f3565a;
        if (abstractC2437m.f3577a == null || abstractC2437m.f3584h || (c2640h = this.f3565a.f3586j) == null) {
            return;
        }
        c2640h.m1810a();
    }

    @Override // p007cj.mobile.p013jt.common.lifecycle.InterfaceC2162a
    /* JADX INFO: renamed from: b */
    public final void mo1326b() {
        AbstractC2437m abstractC2437m = this.f3565a;
        if (abstractC2437m.f3577a == null || abstractC2437m.f3584h) {
            return;
        }
        AbstractC2437m abstractC2437m2 = this.f3565a;
        if (abstractC2437m2.f3586j == null || abstractC2437m2.f3583g) {
            return;
        }
        AbstractC2437m abstractC2437m3 = this.f3565a;
        abstractC2437m3.f3586j.m1811a(abstractC2437m3.f3577a, abstractC2437m3.f3592p);
    }
}
