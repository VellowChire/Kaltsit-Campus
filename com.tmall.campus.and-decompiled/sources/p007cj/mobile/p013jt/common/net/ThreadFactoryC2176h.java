package p007cj.mobile.p013jt.common.net;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: cj.mobile.jt.common.net.h */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC2176h implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final AtomicInteger f3067a = new AtomicInteger(0);

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "JuTuiAd-HttpScheduler-" + this.f3067a.getAndIncrement());
    }
}
