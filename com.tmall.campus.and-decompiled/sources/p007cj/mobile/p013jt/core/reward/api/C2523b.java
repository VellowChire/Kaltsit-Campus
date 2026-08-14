package p007cj.mobile.p013jt.core.reward.api;

import android.app.Activity;
import p007cj.mobile.p013jt.common.utils.C2343q0;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.modle.InterfaceC2506y;

/* JADX INFO: renamed from: cj.mobile.jt.core.reward.api.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2523b implements InterfaceC2506y {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2468g0 f3862a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2527f f3863b;

    public C2523b(C2527f c2527f, C2468g0 c2468g0) {
        this.f3863b = c2527f;
        this.f3862a = c2468g0;
    }

    @Override // p007cj.mobile.p013jt.core.modle.InterfaceC2506y
    /* JADX INFO: renamed from: a */
    public final void mo1663a() {
        C2343q0.m1543a(this.f3862a.f3684a, 1);
        Activity activity = this.f3863b.f3868i.f3870r;
        if (activity != null) {
            activity.finish();
        }
    }
}
