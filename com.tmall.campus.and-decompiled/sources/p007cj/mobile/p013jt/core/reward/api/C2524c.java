package p007cj.mobile.p013jt.core.reward.api;

import p007cj.mobile.p013jt.common.utils.C2343q0;
import p007cj.mobile.p013jt.core.interfaces.AbstractC2441q;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b;
import p007cj.mobile.p013jt.core.modle.InterfaceC2507z;

/* JADX INFO: renamed from: cj.mobile.jt.core.reward.api.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2524c implements InterfaceC2507z {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2527f f3864a;

    public C2524c(C2527f c2527f) {
        this.f3864a = c2527f;
    }

    @Override // p007cj.mobile.p013jt.core.modle.InterfaceC2507z
    /* JADX INFO: renamed from: a */
    public final void mo1662a(int i) {
        C2527f c2527f = this.f3864a;
        c2527f.f3599g = true;
        c2527f.f3868i.f3580d.f3663g = null;
        InterfaceC2426b interfaceC2426b = c2527f.f3594b;
        if (interfaceC2426b instanceof AbstractC2441q) {
            AbstractC2441q abstractC2441q = (AbstractC2441q) interfaceC2426b;
            if (i == 2) {
                abstractC2441q.onVideoAdComplete();
            }
            abstractC2441q.onVideoRewarded();
            C2343q0.m1543a(c2527f.f3595c.f3684a, 12);
        }
    }
}
