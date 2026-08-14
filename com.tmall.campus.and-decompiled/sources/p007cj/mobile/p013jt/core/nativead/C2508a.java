package p007cj.mobile.p013jt.core.nativead;

import p007cj.mobile.p013jt.common.utils.InterfaceC2320i;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;

/* JADX INFO: renamed from: cj.mobile.jt.core.nativead.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2508a implements InterfaceC2320i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2320i f3805a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2517i f3806b;

    public C2508a(C2517i c2517i, C2513e c2513e) {
        this.f3806b = c2517i;
        this.f3805a = c2513e;
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2320i
    /* JADX INFO: renamed from: a */
    public final void mo1501a(boolean z) {
        if (z) {
            this.f3805a.mo1501a(true);
        } else {
            this.f3806b.m1724a(AdErrorCode.RENDER_FAIL);
        }
    }
}
