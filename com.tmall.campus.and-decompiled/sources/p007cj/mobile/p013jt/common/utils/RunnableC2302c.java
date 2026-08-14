package p007cj.mobile.p013jt.common.utils;

import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.c */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2302c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2305d f3225a;

    public RunnableC2302c(C2305d c2305d) {
        this.f3225a = c2305d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f3225a.f3233e.mo1636a();
        } catch (Exception e) {
            C2168a.m1338b("onNavigationFinished callback error: " + e.getMessage());
        }
    }
}
