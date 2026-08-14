package p007cj.mobile.p013jt.common.track;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: cj.mobile.jt.common.track.c */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC2284c implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final AtomicInteger f3195a = new AtomicInteger(1);

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, "Tracking-Thread#" + this.f3195a.getAndIncrement());
        thread.setPriority(5);
        return thread;
    }
}
