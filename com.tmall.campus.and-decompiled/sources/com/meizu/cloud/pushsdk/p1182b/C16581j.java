package com.meizu.cloud.pushsdk.p1182b;

import java.lang.Thread;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C16581j {

    /* JADX INFO: renamed from: a */
    public String f61599a = null;

    /* JADX INFO: renamed from: b */
    public Boolean f61600b = null;

    /* JADX INFO: renamed from: c */
    public Integer f61601c = null;

    /* JADX INFO: renamed from: d */
    public Thread.UncaughtExceptionHandler f61602d = null;

    /* JADX INFO: renamed from: e */
    public ThreadFactory f61603e = null;

    /* JADX INFO: renamed from: a */
    public static ThreadFactory m72446a(C16581j c16581j) {
        final String str = c16581j.f61599a;
        final Boolean bool = c16581j.f61600b;
        final Integer num = c16581j.f61601c;
        final Thread.UncaughtExceptionHandler uncaughtExceptionHandler = c16581j.f61602d;
        ThreadFactory threadFactoryDefaultThreadFactory = c16581j.f61603e;
        if (threadFactoryDefaultThreadFactory == null) {
            threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        }
        final ThreadFactory threadFactory = threadFactoryDefaultThreadFactory;
        final AtomicLong atomicLong = str != null ? new AtomicLong(0L) : null;
        return new ThreadFactory() { // from class: com.meizu.cloud.pushsdk.b.j.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread threadNewThread = threadFactory.newThread(runnable);
                String str2 = str;
                if (str2 != null) {
                    threadNewThread.setName(String.format(str2, Long.valueOf(atomicLong.getAndIncrement())));
                }
                Boolean bool2 = bool;
                if (bool2 != null) {
                    threadNewThread.setDaemon(bool2.booleanValue());
                }
                Integer num2 = num;
                if (num2 != null) {
                    threadNewThread.setPriority(num2.intValue());
                }
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = uncaughtExceptionHandler;
                if (uncaughtExceptionHandler2 != null) {
                    threadNewThread.setUncaughtExceptionHandler(uncaughtExceptionHandler2);
                }
                return threadNewThread;
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public C16581j m72447a(String str) {
        String.format(str, 0);
        this.f61599a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public ThreadFactory m72448a() {
        return m72446a(this);
    }
}
