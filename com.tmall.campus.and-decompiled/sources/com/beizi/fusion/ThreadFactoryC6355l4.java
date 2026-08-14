package com.beizi.fusion;

import android.text.TextUtils;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.beizi.fusion.l4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ThreadFactoryC6355l4 implements ThreadFactory {

    /* JADX INFO: renamed from: e */
    private static final AtomicInteger f24950e = new AtomicInteger(1);

    /* JADX INFO: renamed from: a */
    private final ThreadGroup f24951a;

    /* JADX INFO: renamed from: b */
    private final AtomicInteger f24952b = new AtomicInteger(1);

    /* JADX INFO: renamed from: c */
    private final String f24953c;

    /* JADX INFO: renamed from: d */
    private final int f24954d;

    public ThreadFactoryC6355l4(int i, String str) {
        this.f24954d = i;
        SecurityManager securityManager = System.getSecurityManager();
        this.f24951a = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
        if (TextUtils.isEmpty(str)) {
            this.f24953c = "afBg-" + f24950e.getAndIncrement() + "Td-";
            return;
        }
        this.f24953c = str + f24950e.getAndIncrement() + "Td-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f24951a, runnable, this.f24953c + this.f24952b.getAndIncrement(), 0L);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (this.f24954d == 1) {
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
