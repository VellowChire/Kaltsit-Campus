package p007cj.mobile.p013jt.common.utils;

import android.content.Context;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.h1 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2319h1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f3274a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2322i1 f3275b;

    public RunnableC2319h1(C2322i1 c2322i1, Context context) {
        this.f3275b = c2322i1;
        this.f3274a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (C2310e1.m1476a(C2322i1.m1506a(this.f3275b, this.f3274a))) {
            C2358y.f3345a.post(new RunnableC2316g1(this));
        }
    }
}
