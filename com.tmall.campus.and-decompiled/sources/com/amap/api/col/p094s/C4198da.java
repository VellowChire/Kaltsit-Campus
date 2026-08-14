package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Looper;
import com.kwad.components.p890ad.splashscreen.monitor.SplashMonitorInfo;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.amap.api.col.s.da */
/* JADX INFO: compiled from: SDKLogHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4198da extends C4194cx implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: f */
    public static WeakReference<Context> f8683f;

    /* JADX INFO: renamed from: d */
    public Context f8685d;

    /* JADX INFO: renamed from: e */
    public static Set<Integer> f8682e = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: g */
    public static final ThreadFactory f8684g = new ThreadFactory() { // from class: com.amap.api.col.s.da.2

        /* JADX INFO: renamed from: a */
        public final AtomicInteger f8689a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "pama#" + this.f8689a.getAndIncrement()) { // from class: com.amap.api.col.s.da.2.1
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
    public static synchronized C4198da m6314a(Context context, C4173cc c4173cc) throws C4160bq {
        if (c4173cc == null) {
            throw new C4160bq("sdk info is null");
        }
        if (c4173cc.m6130b() == null || "".equals(c4173cc.m6130b())) {
            throw new C4160bq("sdk name is invalid");
        }
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (!f8682e.add(Integer.valueOf(c4173cc.hashCode()))) {
            return (C4198da) C4194cx.f8668a;
        }
        C4194cx c4194cx = C4194cx.f8668a;
        if (c4194cx == null) {
            C4194cx.f8668a = new C4198da(context);
        } else {
            c4194cx.f8670c = false;
        }
        C4194cx c4194cx2 = C4194cx.f8668a;
        c4194cx2.mo6300a(c4173cc, c4194cx2.f8670c);
        return (C4198da) C4194cx.f8668a;
    }

    @Override // com.amap.api.col.p094s.C4194cx
    /* JADX INFO: renamed from: a */
    public final void mo6299a(C4173cc c4173cc, String str, String str2) {
        C4199db.m6330a(c4173cc, this.f8685d, str2, str);
    }

    @Override // com.amap.api.col.p094s.C4194cx
    /* JADX INFO: renamed from: a */
    public final void mo6301a(Throwable th, int i, String str, String str2) {
        C4199db.m6329a(this.f8685d, th, i, str, str2);
    }

    @Override // com.amap.api.col.p094s.C4194cx
    /* JADX INFO: renamed from: a */
    public final void mo6298a() {
        C4195cy.m6304a(this.f8685d);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        if (th == null) {
            return;
        }
        mo6301a(th, 0, null, null);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f8669b;
        if (uncaughtExceptionHandler != null) {
            try {
                Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
            } catch (Throwable unused) {
            }
            this.f8669b.uncaughtException(thread, th);
        }
    }

    @Override // com.amap.api.col.p094s.C4194cx
    /* JADX INFO: renamed from: a */
    public final void mo6300a(final C4173cc c4173cc, final boolean z) {
        try {
            C4242es.m6581a().m6585b(new AbstractRunnableC4243et() { // from class: com.amap.api.col.s.da.1
                @Override // com.amap.api.col.p094s.AbstractRunnableC4243et
                /* JADX INFO: renamed from: a */
                public final void mo5975a() {
                    try {
                        synchronized (Looper.getMainLooper()) {
                            C4195cy.m6306a(c4173cc);
                        }
                        if (z) {
                            C4199db.m6326a(C4198da.this.f8685d);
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

    /* JADX INFO: renamed from: b */
    public final void m6322b(Throwable th, String str, String str2) {
        if (th == null) {
            return;
        }
        try {
            mo6301a(th, 1, str, str2);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public C4198da(Context context) {
        this.f8685d = context;
        try {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            this.f8669b = defaultUncaughtExceptionHandler;
            if (defaultUncaughtExceptionHandler == null) {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.f8670c = true;
                return;
            }
            String string = defaultUncaughtExceptionHandler.toString();
            if (!string.startsWith("com.amap.apis.utils.core.dynamiccore") && (string.indexOf("com.amap.api") != -1 || string.indexOf("com.loc") != -1)) {
                this.f8670c = false;
            } else {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.f8670c = true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m6318b() {
        WeakReference<Context> weakReference = f8683f;
        if (weakReference != null && weakReference.get() != null) {
            C4195cy.m6304a(f8683f.get());
            return;
        }
        C4194cx c4194cx = C4194cx.f8668a;
        if (c4194cx != null) {
            c4194cx.mo6298a();
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m6321c(Throwable th, String str, String str2) {
        try {
            C4194cx c4194cx = C4194cx.f8668a;
            if (c4194cx != null) {
                c4194cx.mo6301a(th, 1, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6316a(C4173cc c4173cc, String str, String str2, String str3, String str4) {
        m6317a(c4173cc, str, str2, str3, "", str4);
    }

    /* JADX INFO: renamed from: a */
    public static void m6317a(C4173cc c4173cc, String str, String str2, String str3, String str4, String str5) {
        try {
            if (C4194cx.f8668a != null) {
                C4194cx.f8668a.mo6299a(c4173cc, "path:" + str + ",type:" + str2 + ",gsid:" + str3 + ",csid:" + str4 + ",code:" + str5, SplashMonitorInfo.ERROR_NET_MSG);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m6319b(C4173cc c4173cc, String str, String str2) {
        try {
            C4194cx c4194cx = C4194cx.f8668a;
            if (c4194cx != null) {
                c4194cx.mo6299a(c4173cc, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6315a(C4173cc c4173cc, String str, C4160bq c4160bq) {
        m6317a(c4173cc, str, c4160bq.m5909c(), c4160bq.m5910d(), c4160bq.m5911e(), c4160bq.m5908b());
    }

    /* JADX INFO: renamed from: c */
    public static synchronized C4198da m6320c() {
        return (C4198da) C4194cx.f8668a;
    }
}
