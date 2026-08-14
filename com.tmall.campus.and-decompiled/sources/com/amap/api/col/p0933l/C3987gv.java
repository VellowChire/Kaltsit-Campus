package com.amap.api.col.p0933l;

import android.content.Context;
import android.os.Looper;
import com.kwad.components.p890ad.splashscreen.monitor.SplashMonitorInfo;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.amap.api.col.3l.gv */
/* JADX INFO: compiled from: SDKLogHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3987gv extends C3984gs implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: e */
    public static ExecutorService f7111e;

    /* JADX INFO: renamed from: g */
    public static WeakReference<Context> f7113g;

    /* JADX INFO: renamed from: d */
    public Context f7115d;

    /* JADX INFO: renamed from: f */
    public static Set<Integer> f7112f = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: h */
    public static final ThreadFactory f7114h = new ThreadFactory() { // from class: com.amap.api.col.3l.gv.2

        /* JADX INFO: renamed from: a */
        public final AtomicInteger f7119a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "pama#" + this.f7119a.getAndIncrement()) { // from class: com.amap.api.col.3l.gv.2.1
                @Override // java.lang.Thread, java.lang.Runnable
                public final void run() {
                    try {
                        super.run();
                    } catch (Throwable unused) {
                    }
                }
            };
        }
    };

    /* JADX INFO: renamed from: a */
    public static void m4781a(Context context) {
        if (context == null) {
            return;
        }
        try {
            f7113g = new WeakReference<>(context.getApplicationContext());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C3987gv m4780a(Context context, C3956fr c3956fr) throws C3944ff {
        if (c3956fr == null) {
            throw new C3944ff("sdk info is null");
        }
        if (c3956fr.m4505a() == null || "".equals(c3956fr.m4505a())) {
            throw new C3944ff("sdk name is invalid");
        }
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (!f7112f.add(Integer.valueOf(c3956fr.hashCode()))) {
            return (C3987gv) C3984gs.f7095a;
        }
        C3984gs c3984gs = C3984gs.f7095a;
        if (c3984gs == null) {
            C3984gs.f7095a = new C3987gv(context);
        } else {
            c3984gs.f7097c = false;
        }
        C3984gs c3984gs2 = C3984gs.f7095a;
        c3984gs2.mo4768a(c3956fr, c3984gs2.f7097c);
        return (C3987gv) C3984gs.f7095a;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m4786b() {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        try {
            ExecutorService executorService = f7111e;
            if (executorService != null) {
                executorService.shutdown();
            }
            C4009hq.m4909a();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            if (C3984gs.f7095a != null) {
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                C3984gs c3984gs = C3984gs.f7095a;
                if (defaultUncaughtExceptionHandler == c3984gs && (uncaughtExceptionHandler = c3984gs.f7096b) != null) {
                    Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
                }
            }
            C3984gs.f7095a = null;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // com.amap.api.col.p0933l.C3984gs
    /* JADX INFO: renamed from: a */
    public final void mo4767a(C3956fr c3956fr, String str, String str2) {
        C3988gw.m4803a(c3956fr, this.f7115d, str2, str);
    }

    @Override // com.amap.api.col.p0933l.C3984gs
    /* JADX INFO: renamed from: a */
    public final void mo4769a(Throwable th, int i, String str, String str2) {
        C3988gw.m4802a(this.f7115d, th, i, str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m4782a(Context context, C3956fr c3956fr, String str, String str2, String str3) {
        C3988gw.m4798a(context, c3956fr, str, 0, str2, str3);
    }

    /* JADX INFO: renamed from: b */
    public static void m4787b(Context context, C3956fr c3956fr, String str, String str2, String str3) {
        C3988gw.m4798a(context, c3956fr, str, 1, str2, str3);
    }

    @Override // com.amap.api.col.p0933l.C3984gs
    /* JADX INFO: renamed from: a */
    public final void mo4766a() {
        C3985gt.m4772a(this.f7115d);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        if (th == null) {
            return;
        }
        mo4769a(th, 0, null, null);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f7096b;
        if (uncaughtExceptionHandler != null) {
            try {
                Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
            } catch (Throwable unused) {
            }
            this.f7096b.uncaughtException(thread, th);
        }
    }

    @Override // com.amap.api.col.p0933l.C3984gs
    /* JADX INFO: renamed from: a */
    public final void mo4768a(final C3956fr c3956fr, final boolean z) {
        try {
            C4047ja.m5149a().m5156a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.gv.1
                @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
                public final void runTask() {
                    try {
                        synchronized (Looper.getMainLooper()) {
                            C3985gt.m4774a(c3956fr);
                        }
                        if (z) {
                            C3988gw.m4796a(C3987gv.this.f7115d);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public C3987gv(Context context) {
        this.f7115d = context;
        try {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            this.f7096b = defaultUncaughtExceptionHandler;
            if (defaultUncaughtExceptionHandler == null) {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.f7097c = true;
                return;
            }
            String string = defaultUncaughtExceptionHandler.toString();
            if (!string.startsWith("com.amap.apis.utils.core.dynamiccore") && (string.indexOf("com.amap.api") != -1 || string.indexOf("com.loc") != -1)) {
                this.f7097c = false;
            } else {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.f7097c = true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m4790c() {
        WeakReference<Context> weakReference = f7113g;
        if (weakReference != null && weakReference.get() != null) {
            C3985gt.m4772a(f7113g.get());
            return;
        }
        C3984gs c3984gs = C3984gs.f7095a;
        if (c3984gs != null) {
            c3984gs.mo4766a();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m4789b(Throwable th, String str, String str2) {
        try {
            C3984gs c3984gs = C3984gs.f7095a;
            if (c3984gs != null) {
                c3984gs.mo4769a(th, 1, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4784a(C3956fr c3956fr, String str, String str2, String str3, String str4) {
        m4785a(c3956fr, str, str2, str3, "", str4);
    }

    /* JADX INFO: renamed from: a */
    public static void m4785a(C3956fr c3956fr, String str, String str2, String str3, String str4, String str5) {
        try {
            if (C3984gs.f7095a != null) {
                C3984gs.f7095a.mo4767a(c3956fr, "path:" + str + ",type:" + str2 + ",gsid:" + str3 + ",csid:" + str4 + ",code:" + str5, SplashMonitorInfo.ERROR_NET_MSG);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m4788b(C3956fr c3956fr, String str, String str2) {
        try {
            C3984gs c3984gs = C3984gs.f7095a;
            if (c3984gs != null) {
                c3984gs.mo4767a(c3956fr, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4783a(C3956fr c3956fr, String str, C3944ff c3944ff) {
        if (c3944ff != null) {
            m4785a(c3956fr, str, c3944ff.m4276c(), c3944ff.m4277d(), c3944ff.m4278e(), c3944ff.m4275b());
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public static synchronized ExecutorService m4791d() {
        try {
            ExecutorService executorService = f7111e;
            if (executorService == null || executorService.isShutdown()) {
                f7111e = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(256), f7114h);
            }
        } catch (Throwable unused) {
        }
        return f7111e;
    }
}
