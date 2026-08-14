package p007cj.mobile.p013jt.core.reward.api;

import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2343q0;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.modle.InterfaceC2456a0;

/* JADX INFO: renamed from: cj.mobile.jt.core.reward.api.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2522a implements InterfaceC2456a0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2468g0 f3860a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2527f f3861b;

    public C2522a(C2527f c2527f, C2468g0 c2468g0) {
        this.f3861b = c2527f;
        this.f3860a = c2468g0;
    }

    @Override // p007cj.mobile.p013jt.core.modle.InterfaceC2456a0
    /* JADX INFO: renamed from: a */
    public final boolean mo1661a() {
        C2168a.m1335a("onSkip hadComplete " + this.f3861b.f3599g);
        C2343q0.m1543a(this.f3860a.f3684a, 2);
        C2527f c2527f = this.f3861b;
        if (c2527f.f3599g && c2527f.f3868i.f3870r != null) {
            C2168a.m1335a("finish reward ");
            this.f3861b.f3868i.f3870r.finish();
        }
        return this.f3861b.f3599g;
    }
}
