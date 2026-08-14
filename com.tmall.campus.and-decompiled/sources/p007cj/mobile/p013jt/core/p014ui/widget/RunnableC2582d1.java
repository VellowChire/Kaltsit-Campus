package p007cj.mobile.p013jt.core.p014ui.widget;

import p007cj.mobile.p013jt.common.video.C2390k;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2582d1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2390k f4034a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2594h1 f4035b;

    public RunnableC2582d1(C2594h1 c2594h1, C2390k c2390k) {
        this.f4035b = c2594h1;
        this.f4034a = c2390k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4034a.m1590a((((int) (this.f4035b.f4096h.getHeight() / this.f4035b.f4096h.getContext().getResources().getDisplayMetrics().density)) * 2) + 11, 20);
    }
}
