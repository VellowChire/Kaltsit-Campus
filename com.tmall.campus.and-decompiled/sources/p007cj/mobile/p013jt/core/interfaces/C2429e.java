package p007cj.mobile.p013jt.core.interfaces;

import p007cj.mobile.p013jt.common.lifecycle.C2167f;
import p007cj.mobile.p013jt.core.utils.InterfaceC2639g;

/* JADX INFO: renamed from: cj.mobile.jt.core.interfaces.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2429e implements InterfaceC2639g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC2437m f3566a;

    public C2429e(AbstractC2437m abstractC2437m) {
        this.f3566a = abstractC2437m;
    }

    @Override // p007cj.mobile.p013jt.core.utils.InterfaceC2639g
    /* JADX INFO: renamed from: a */
    public final void mo1639a(float f, float f2, float f3) {
        this.f3566a.mo1641a(f, f2, f3);
        C2167f c2167fM1329a = C2167f.m1329a();
        C2428d c2428d = this.f3566a.f3591o;
        if (c2428d != null) {
            c2167fM1329a.f3050d.remove(c2428d);
        } else {
            c2167fM1329a.getClass();
        }
    }
}
