package p007cj.mobile.p013jt.common.utils;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.s */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2346s implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3331a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String[] f3332b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f3333c = 3000;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC2320i f3334d;

    public RunnableC2346s(int i, String[] strArr, InterfaceC2320i interfaceC2320i) {
        this.f3331a = i;
        this.f3332b = strArr;
        this.f3334d = interfaceC2320i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        C2168a.m1335a("start checkUrlValid, urlCount=" + this.f3331a);
        for (int i = 0; i < this.f3331a; i++) {
            String str = this.f3332b[i];
            int i2 = C2340p.f3319b;
            AbstractC2338o.f3314a.f3322a.execute(new RunnableC2342q(this, str, i, atomicBoolean, countDownLatch, atomicInteger));
        }
        try {
            countDownLatch.await(this.f3333c, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            C2168a.m1338b("checkUrlValid interrupted");
        }
        boolean z = atomicBoolean.get();
        C2168a.m1335a("end checkUrlValid " + z);
        C2358y.f3345a.post(new RunnableC2344r(this, z));
    }
}
