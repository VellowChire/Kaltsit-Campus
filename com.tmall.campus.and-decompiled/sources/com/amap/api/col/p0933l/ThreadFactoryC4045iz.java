package com.amap.api.col.p0933l;

import android.text.TextUtils;
import java.lang.Thread;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.amap.api.col.3l.iz */
/* JADX INFO: compiled from: BasicThreadFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ThreadFactoryC4045iz implements ThreadFactory {

    /* JADX INFO: renamed from: k */
    public static final int f7457k;

    /* JADX INFO: renamed from: l */
    public static final int f7458l;

    /* JADX INFO: renamed from: m */
    public static final int f7459m;

    /* JADX INFO: renamed from: a */
    public final AtomicLong f7460a;

    /* JADX INFO: renamed from: b */
    public final ThreadFactory f7461b;

    /* JADX INFO: renamed from: c */
    public final Thread.UncaughtExceptionHandler f7462c;

    /* JADX INFO: renamed from: d */
    public final String f7463d;

    /* JADX INFO: renamed from: e */
    public final Integer f7464e;

    /* JADX INFO: renamed from: f */
    public final Boolean f7465f;

    /* JADX INFO: renamed from: g */
    public final int f7466g;

    /* JADX INFO: renamed from: h */
    public final int f7467h;

    /* JADX INFO: renamed from: i */
    public final BlockingQueue<Runnable> f7468i;

    /* JADX INFO: renamed from: j */
    public final int f7469j;

    public /* synthetic */ ThreadFactoryC4045iz(a aVar, byte b) {
        this(aVar);
    }

    public ThreadFactoryC4045iz(a aVar) {
        if (aVar.f7472a == null) {
            this.f7461b = Executors.defaultThreadFactory();
        } else {
            this.f7461b = aVar.f7472a;
        }
        int i = aVar.f7477f;
        this.f7466g = i;
        int i2 = f7459m;
        this.f7467h = i2;
        if (i2 < i) {
            throw new NullPointerException("maxPoolSize must > corePoolSize!");
        }
        this.f7469j = aVar.f7479h;
        if (aVar.f7480i == null) {
            this.f7468i = new LinkedBlockingQueue(256);
        } else {
            this.f7468i = aVar.f7480i;
        }
        if (TextUtils.isEmpty(aVar.f7474c)) {
            this.f7463d = "amap-threadpool";
        } else {
            this.f7463d = aVar.f7474c;
        }
        this.f7464e = aVar.f7475d;
        this.f7465f = aVar.f7476e;
        this.f7462c = aVar.f7473b;
        this.f7460a = new AtomicLong();
    }

    /* JADX INFO: renamed from: g */
    public final ThreadFactory m5122g() {
        return this.f7461b;
    }

    /* JADX INFO: renamed from: h */
    public final String m5123h() {
        return this.f7463d;
    }

    /* JADX INFO: renamed from: i */
    public final Boolean m5124i() {
        return this.f7465f;
    }

    /* JADX INFO: renamed from: j */
    public final Integer m5125j() {
        return this.f7464e;
    }

    /* JADX INFO: renamed from: a */
    public final int m5118a() {
        return this.f7466g;
    }

    /* JADX INFO: renamed from: b */
    public final int m5119b() {
        return this.f7467h;
    }

    /* JADX INFO: renamed from: c */
    public final BlockingQueue<Runnable> m5120c() {
        return this.f7468i;
    }

    /* JADX INFO: renamed from: d */
    public final int m5121d() {
        return this.f7469j;
    }

    /* JADX INFO: renamed from: k */
    public final Thread.UncaughtExceptionHandler m5126k() {
        return this.f7462c;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(final Runnable runnable) {
        new Runnable() { // from class: com.amap.api.col.3l.iz.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    runnable.run();
                } catch (Throwable unused) {
                }
            }
        };
        Thread threadNewThread = m5122g().newThread(runnable);
        if (m5123h() != null) {
            threadNewThread.setName(String.format(m5123h() + "-%d", Long.valueOf(this.f7460a.incrementAndGet())));
        }
        if (m5126k() != null) {
            threadNewThread.setUncaughtExceptionHandler(m5126k());
        }
        if (m5125j() != null) {
            threadNewThread.setPriority(m5125j().intValue());
        }
        if (m5124i() != null) {
            threadNewThread.setDaemon(m5124i().booleanValue());
        }
        return threadNewThread;
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f7457k = iAvailableProcessors;
        f7458l = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        f7459m = (iAvailableProcessors * 2) + 1;
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.iz$a */
    /* JADX INFO: compiled from: BasicThreadFactory.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public ThreadFactory f7472a;

        /* JADX INFO: renamed from: b */
        public Thread.UncaughtExceptionHandler f7473b;

        /* JADX INFO: renamed from: c */
        public String f7474c;

        /* JADX INFO: renamed from: d */
        public Integer f7475d;

        /* JADX INFO: renamed from: e */
        public Boolean f7476e;

        /* JADX INFO: renamed from: f */
        public int f7477f = ThreadFactoryC4045iz.f7458l;

        /* JADX INFO: renamed from: g */
        public int f7478g = ThreadFactoryC4045iz.f7459m;

        /* JADX INFO: renamed from: h */
        public int f7479h = 30;

        /* JADX INFO: renamed from: i */
        public BlockingQueue<Runnable> f7480i;

        /* JADX INFO: renamed from: a */
        public final a m5137a(String str) {
            if (str == null) {
                throw new NullPointerException("Naming pattern must not be null!");
            }
            this.f7474c = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m5135a() {
            this.f7477f = 1;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m5136a(int i) {
            if (this.f7477f <= 0) {
                throw new NullPointerException("corePoolSize  must > 0!");
            }
            this.f7478g = i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m5138a(BlockingQueue<Runnable> blockingQueue) {
            this.f7480i = blockingQueue;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final void m5140c() {
            this.f7472a = null;
            this.f7473b = null;
            this.f7474c = null;
            this.f7475d = null;
            this.f7476e = null;
        }

        /* JADX INFO: renamed from: b */
        public final ThreadFactoryC4045iz m5139b() {
            ThreadFactoryC4045iz threadFactoryC4045iz = new ThreadFactoryC4045iz(this, (byte) 0);
            m5140c();
            return threadFactoryC4045iz;
        }
    }
}
