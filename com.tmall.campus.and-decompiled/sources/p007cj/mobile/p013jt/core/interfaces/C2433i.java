package p007cj.mobile.p013jt.core.interfaces;

import p007cj.mobile.p013jt.common.utils.InterfaceC2320i;

/* JADX INFO: renamed from: cj.mobile.jt.core.interfaces.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2433i implements InterfaceC2320i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2320i f3571a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC2437m f3572b;

    public C2433i(AbstractC2437m abstractC2437m, C2430f c2430f) {
        this.f3572b = abstractC2437m;
        this.f3571a = c2430f;
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2320i
    /* JADX INFO: renamed from: a */
    public final void mo1501a(boolean z) {
        if (z) {
            this.f3571a.mo1501a(true);
        } else {
            this.f3572b.m1650c();
        }
    }
}
