package p007cj.mobile.p013jt.common.utils;

import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.net.AbstractC2171c;
import p007cj.mobile.p013jt.common.task.InterfaceC2281f;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2351u0 implements InterfaceC2281f {
    @Override // p007cj.mobile.p013jt.common.task.InterfaceC2281f
    /* JADX INFO: renamed from: a */
    public final void mo1443a() {
        C2168a.m1335a("SDK init task started");
    }

    @Override // p007cj.mobile.p013jt.common.task.InterfaceC2281f
    /* JADX INFO: renamed from: b */
    public final void mo1445b() {
        C2168a.m1335a("SDK init task completed successfully");
    }

    @Override // p007cj.mobile.p013jt.common.task.InterfaceC2281f
    /* JADX INFO: renamed from: a */
    public final void mo1444a(int i) {
        C2168a.m1338b("SDK init task failed with exception: ".concat(AbstractC2171c.m1352b(i)));
    }
}
