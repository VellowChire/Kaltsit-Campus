package p007cj.mobile.p013jt.common.utils;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.n */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC2335n implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public int f3308a;

    public ThreadFactoryC2335n() {
        this.f3308a = 0;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        C2332m c2332m = new C2332m(runnable);
        StringBuilder sb = new StringBuilder("JuTuiAd-Executor-");
        int i = this.f3308a + 1;
        this.f3308a = i;
        sb.append(i);
        c2332m.setName(sb.toString());
        return c2332m;
    }

    public /* synthetic */ ThreadFactoryC2335n(int i) {
        this();
    }
}
