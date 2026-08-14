package com.beizi.fusion;

import android.text.TextUtils;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.beizi.fusion.m4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ThreadFactoryC6383m4 implements ThreadFactory {

    /* JADX INFO: renamed from: e */
    private static final AtomicInteger f25175e = new AtomicInteger(1);

    /* JADX INFO: renamed from: a */
    private final ThreadGroup f25176a;

    /* JADX INFO: renamed from: b */
    private final AtomicInteger f25177b = new AtomicInteger(1);

    /* JADX INFO: renamed from: c */
    private final String f25178c;

    /* JADX INFO: renamed from: d */
    private final int f25179d;

    public ThreadFactoryC6383m4(int i, String str) {
        this.f25179d = i;
        SecurityManager securityManager = System.getSecurityManager();
        this.f25176a = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
        if (TextUtils.isEmpty(str)) {
            this.f25178c = "BeiZi-adsdk-background-" + f25175e.getAndIncrement() + "-thread-";
            return;
        }
        this.f25178c = str + f25175e.getAndIncrement() + "-thread-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f25176a, runnable, this.f25178c + this.f25177b.getAndIncrement(), 0L);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (this.f25179d == 1) {
            thread.setPriority(1);
            return thread;
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(3);
            return thread;
        }
        thread.setPriority(5);
        return thread;
    }
}
