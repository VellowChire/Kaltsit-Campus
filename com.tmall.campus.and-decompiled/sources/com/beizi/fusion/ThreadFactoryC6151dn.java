package com.beizi.fusion;

import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.beizi.fusion.dn */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ThreadFactoryC6151dn implements ThreadFactory {

    /* JADX INFO: renamed from: e */
    private static final AtomicInteger f23703e = new AtomicInteger(1);

    /* JADX INFO: renamed from: a */
    private final AtomicInteger f23704a = new AtomicInteger(1);

    /* JADX INFO: renamed from: b */
    private final String f23705b;

    /* JADX INFO: renamed from: c */
    private final int f23706c;

    /* JADX INFO: renamed from: d */
    private final ThreadGroup f23707d;

    public ThreadFactoryC6151dn(int i, String str) {
        this.f23706c = i;
        this.f23707d = m20783a(str);
        this.f23705b = String.format(Locale.ENGLISH, "adScope-%s-%d-thread-", str, Integer.valueOf(f23703e.getAndIncrement()));
    }

    /* JADX INFO: renamed from: a */
    private ThreadGroup m20783a(String str) {
        try {
            return new ThreadGroup(str);
        } catch (SecurityException unused) {
            SecurityManager securityManager = System.getSecurityManager();
            return securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f23707d, runnable, this.f23705b + this.f23704a.getAndIncrement(), 0L);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (this.f23706c == 1) {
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
