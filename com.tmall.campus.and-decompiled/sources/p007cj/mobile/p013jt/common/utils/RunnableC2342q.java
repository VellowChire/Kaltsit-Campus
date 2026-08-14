package p007cj.mobile.p013jt.common.utils;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.q */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2342q implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f3323a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f3324b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AtomicBoolean f3325c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ CountDownLatch f3326d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AtomicInteger f3327e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ RunnableC2346s f3328f;

    public RunnableC2342q(RunnableC2346s runnableC2346s, String str, int i, AtomicBoolean atomicBoolean, CountDownLatch countDownLatch, AtomicInteger atomicInteger) {
        this.f3328f = runnableC2346s;
        this.f3323a = str;
        this.f3324b = i;
        this.f3325c = atomicBoolean;
        this.f3326d = countDownLatch;
        this.f3327e = atomicInteger;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (C2356x.m1553a(this.f3324b, this.f3323a) && this.f3325c.compareAndSet(false, true)) {
                C2168a.m1336a("FileUtil", "checkUrlValid success at index=" + this.f3324b);
                this.f3326d.countDown();
            }
        } finally {
            if (this.f3327e.incrementAndGet() == this.f3328f.f3331a && !this.f3325c.get()) {
                C2168a.m1336a("FileUtil", "checkUrlValid all failed");
                this.f3326d.countDown();
            }
        }
    }
}
