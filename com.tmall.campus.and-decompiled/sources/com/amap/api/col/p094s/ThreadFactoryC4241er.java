package com.amap.api.col.p094s;

import android.text.TextUtils;
import java.lang.Thread;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.amap.api.col.s.er */
/* JADX INFO: compiled from: BasicThreadFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ThreadFactoryC4241er implements ThreadFactory {

    /* JADX INFO: renamed from: k */
    public static final int f8946k;

    /* JADX INFO: renamed from: l */
    public static final int f8947l;

    /* JADX INFO: renamed from: m */
    public static final int f8948m;

    /* JADX INFO: renamed from: a */
    public final AtomicLong f8949a;

    /* JADX INFO: renamed from: b */
    public final ThreadFactory f8950b;

    /* JADX INFO: renamed from: c */
    public final Thread.UncaughtExceptionHandler f8951c;

    /* JADX INFO: renamed from: d */
    public final String f8952d;

    /* JADX INFO: renamed from: e */
    public final Integer f8953e;

    /* JADX INFO: renamed from: f */
    public final Boolean f8954f;

    /* JADX INFO: renamed from: g */
    public final int f8955g;

    /* JADX INFO: renamed from: h */
    public final int f8956h;

    /* JADX INFO: renamed from: i */
    public final BlockingQueue<Runnable> f8957i;

    /* JADX INFO: renamed from: j */
    public final int f8958j;

    public /* synthetic */ ThreadFactoryC4241er(a aVar, byte b) {
        this(aVar);
    }

    public ThreadFactoryC4241er(a aVar) {
        if (aVar.f8961a == null) {
            this.f8950b = Executors.defaultThreadFactory();
        } else {
            this.f8950b = aVar.f8961a;
        }
        int i = aVar.f8966f;
        this.f8955g = i;
        int i2 = f8948m;
        this.f8956h = i2;
        if (i2 < i) {
            throw new NullPointerException("maxPoolSize must > corePoolSize!");
        }
        this.f8958j = aVar.f8968h;
        if (aVar.f8969i == null) {
            this.f8957i = new LinkedBlockingQueue(256);
        } else {
            this.f8957i = aVar.f8969i;
        }
        if (TextUtils.isEmpty(aVar.f8963c)) {
            this.f8952d = "amap-threadpool";
        } else {
            this.f8952d = aVar.f8963c;
        }
        this.f8953e = aVar.f8964d;
        this.f8954f = aVar.f8965e;
        this.f8951c = aVar.f8962b;
        this.f8949a = new AtomicLong();
    }

    /* JADX INFO: renamed from: g */
    public final ThreadFactory m6565g() {
        return this.f8950b;
    }

    /* JADX INFO: renamed from: h */
    public final String m6566h() {
        return this.f8952d;
    }

    /* JADX INFO: renamed from: i */
    public final Boolean m6567i() {
        return this.f8954f;
    }

    /* JADX INFO: renamed from: j */
    public final Integer m6568j() {
        return this.f8953e;
    }

    /* JADX INFO: renamed from: a */
    public final int m6561a() {
        return this.f8955g;
    }

    /* JADX INFO: renamed from: b */
    public final int m6562b() {
        return this.f8956h;
    }

    /* JADX INFO: renamed from: c */
    public final BlockingQueue<Runnable> m6563c() {
        return this.f8957i;
    }

    /* JADX INFO: renamed from: d */
    public final int m6564d() {
        return this.f8958j;
    }

    /* JADX INFO: renamed from: k */
    public final Thread.UncaughtExceptionHandler m6569k() {
        return this.f8951c;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(final Runnable runnable) {
        new Runnable() { // from class: com.amap.api.col.s.er.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    runnable.run();
                } catch (Throwable unused) {
                }
            }
        };
        Thread threadNewThread = m6565g().newThread(runnable);
        if (m6566h() != null) {
            threadNewThread.setName(String.format(m6566h() + "-%d", Long.valueOf(this.f8949a.incrementAndGet())));
        }
        if (m6569k() != null) {
            threadNewThread.setUncaughtExceptionHandler(m6569k());
        }
        if (m6568j() != null) {
            threadNewThread.setPriority(m6568j().intValue());
        }
        if (m6567i() != null) {
            threadNewThread.setDaemon(m6567i().booleanValue());
        }
        return threadNewThread;
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f8946k = iAvailableProcessors;
        f8947l = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        f8948m = (iAvailableProcessors * 2) + 1;
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.er$a */
    /* JADX INFO: compiled from: BasicThreadFactory.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public ThreadFactory f8961a;

        /* JADX INFO: renamed from: b */
        public Thread.UncaughtExceptionHandler f8962b;

        /* JADX INFO: renamed from: c */
        public String f8963c;

        /* JADX INFO: renamed from: d */
        public Integer f8964d;

        /* JADX INFO: renamed from: e */
        public Boolean f8965e;

        /* JADX INFO: renamed from: f */
        public int f8966f = ThreadFactoryC4241er.f8947l;

        /* JADX INFO: renamed from: g */
        public int f8967g = ThreadFactoryC4241er.f8948m;

        /* JADX INFO: renamed from: h */
        public int f8968h = 30;

        /* JADX INFO: renamed from: i */
        public BlockingQueue<Runnable> f8969i;

        /* JADX INFO: renamed from: a */
        public final a m6578a(String str) {
            this.f8963c = str;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final void m6580b() {
            this.f8961a = null;
            this.f8962b = null;
            this.f8963c = null;
            this.f8964d = null;
            this.f8965e = null;
        }

        /* JADX INFO: renamed from: a */
        public final ThreadFactoryC4241er m6579a() {
            ThreadFactoryC4241er threadFactoryC4241er = new ThreadFactoryC4241er(this, (byte) 0);
            m6580b();
            return threadFactoryC4241er;
        }
    }
}
