package com.meizu.cloud.pushsdk.p1182b.p1185c;

import java.lang.Thread;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.c.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C16574c {

    /* JADX INFO: renamed from: a */
    public String f61572a = null;

    /* JADX INFO: renamed from: b */
    public Boolean f61573b = null;

    /* JADX INFO: renamed from: c */
    public Integer f61574c = null;

    /* JADX INFO: renamed from: d */
    public Thread.UncaughtExceptionHandler f61575d = null;

    /* JADX INFO: renamed from: e */
    public ThreadFactory f61576e = null;

    /* JADX INFO: renamed from: a */
    public static ThreadFactory m72430a(C16574c c16574c) {
        final String str = c16574c.f61572a;
        final Boolean bool = c16574c.f61573b;
        final Integer num = c16574c.f61574c;
        final Thread.UncaughtExceptionHandler uncaughtExceptionHandler = c16574c.f61575d;
        ThreadFactory threadFactoryDefaultThreadFactory = c16574c.f61576e;
        if (threadFactoryDefaultThreadFactory == null) {
            threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        }
        final ThreadFactory threadFactory = threadFactoryDefaultThreadFactory;
        final AtomicLong atomicLong = str != null ? new AtomicLong(0L) : null;
        return new ThreadFactory() { // from class: com.meizu.cloud.pushsdk.b.c.c.1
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
    public C16574c m72431a(Integer num) {
        this.f61574c = num;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C16574c m72432a(String str) {
        String.format(str, 0);
        this.f61572a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public ThreadFactory m72433a() {
        return m72430a(this);
    }
}
