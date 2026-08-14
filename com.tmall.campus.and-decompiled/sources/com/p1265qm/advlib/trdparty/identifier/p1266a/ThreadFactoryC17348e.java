package com.p1265qm.advlib.trdparty.identifier.p1266a;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.a.e */
/* JADX INFO: loaded from: classes6.dex */
public class ThreadFactoryC17348e implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    private static final AtomicInteger f64387a = new AtomicInteger(10);

    /* JADX INFO: renamed from: b */
    private final AtomicInteger f64388b = new AtomicInteger(3);

    /* JADX INFO: renamed from: c */
    private final String f64389c;

    public ThreadFactoryC17348e(String str) {
        this.f64389c = "innosdk" + f64387a.getAndIncrement() + "-thread-" + str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(runnable, this.f64389c + this.f64388b.getAndIncrement());
    }
}
