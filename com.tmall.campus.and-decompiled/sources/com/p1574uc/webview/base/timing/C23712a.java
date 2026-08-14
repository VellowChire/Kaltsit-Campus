package com.p1574uc.webview.base.timing;

import com.p1574uc.webview.base.C23693f;
import com.p1574uc.webview.base.Log;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.uc.webview.base.timing.a */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23712a implements ITimingTracer {

    /* JADX INFO: renamed from: a */
    public static boolean f74156a = true;

    /* JADX INFO: renamed from: b */
    public static boolean f74157b = false;

    /* JADX INFO: renamed from: c */
    private final ConcurrentHashMap<Integer, Object> f74158c;

    /* JADX INFO: renamed from: com.uc.webview.base.timing.a$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {

        /* JADX INFO: renamed from: a */
        static final C23712a f74159a = new C23712a(0);
    }

    public /* synthetic */ C23712a(byte b2) {
        this();
    }

    /* JADX INFO: renamed from: com.uc.webview.base.timing.a$c */
    /* JADX INFO: compiled from: U4Source */
    public static class c {

        /* JADX INFO: renamed from: a */
        public a f74162a;

        /* JADX INFO: renamed from: b */
        public a f74163b;

        /* JADX INFO: renamed from: com.uc.webview.base.timing.a$c$a */
        /* JADX INFO: compiled from: U4Source */
        public class a {

            /* JADX INFO: renamed from: a */
            public final long f74164a = System.currentTimeMillis();

            public a() {
            }
        }

        /* JADX INFO: renamed from: a */
        public final synchronized c m81700a() {
            if (this.f74162a == null) {
                this.f74162a = new a();
            }
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final synchronized c m81701b() {
            if (this.f74163b == null) {
                this.f74163b = new a();
            }
            return this;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m81689a(int i) {
        if (f74156a) {
            return a.f74159a.f74158c.get(Integer.valueOf(i));
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m81696b(int i) {
        return m81689a(i) != null;
    }

    /* JADX INFO: renamed from: c */
    public static void m81697c(int i) {
        if (f74156a) {
            m81695b().mark(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81693a(c cVar) {
        ConcurrentHashMap<Integer, Object> concurrentHashMap;
        if (f74156a) {
            C23712a c23712aM81695b = m81695b();
            if (!f74156a || (concurrentHashMap = c23712aM81695b.f74158c) == null || concurrentHashMap.containsKey(Integer.valueOf(StartupTimingKeys.FIRST_EXPORT_WEBVIEW))) {
                return;
            }
            c23712aM81695b.f74158c.put(Integer.valueOf(StartupTimingKeys.FIRST_EXPORT_WEBVIEW), cVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81691a(int i, long j) {
        if (f74156a) {
            m81695b().mark(i, String.valueOf(j));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81692a(int i, String str) {
        if (f74156a) {
            m81695b().mark(i, str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81694a(String str) {
        if (f74157b) {
            b.m81699a(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81690a() {
        if (f74157b) {
            b.m81698a();
        }
    }

    /* JADX INFO: renamed from: b */
    public static C23712a m81695b() {
        if (f74156a) {
            return a.f74159a;
        }
        return null;
    }

    private C23712a() {
        this.f74158c = f74156a ? new ConcurrentHashMap<>() : null;
        if (f74156a) {
            mark(StartupTimingKeys.START);
        }
    }

    @Override // com.p1574uc.webview.base.timing.ITimingTracer
    public final void mark(int i) {
        ConcurrentHashMap<Integer, Object> concurrentHashMap;
        if (!f74156a || (concurrentHashMap = this.f74158c) == null || concurrentHashMap.containsKey(Integer.valueOf(i))) {
            return;
        }
        this.f74158c.put(Integer.valueOf(i), new c().m81700a());
    }

    @Override // com.p1574uc.webview.base.timing.ITimingTracer
    public final void mark(int i, String str) {
        ConcurrentHashMap<Integer, Object> concurrentHashMap;
        if (!f74156a || (concurrentHashMap = this.f74158c) == null || str == null || concurrentHashMap.containsKey(Integer.valueOf(i))) {
            return;
        }
        this.f74158c.put(Integer.valueOf(i), str);
    }

    @Override // com.p1574uc.webview.base.timing.ITimingTracer
    public final void markBegin(int i) {
        if (f74156a) {
            mark(i);
        }
    }

    @Override // com.p1574uc.webview.base.timing.ITimingTracer
    public final void markEnd(int i) {
        ConcurrentHashMap<Integer, Object> concurrentHashMap;
        c cVar;
        if (!f74156a || (concurrentHashMap = this.f74158c) == null || (cVar = (c) concurrentHashMap.get(Integer.valueOf(i))) == null) {
            return;
        }
        cVar.m81701b();
    }

    /* JADX INFO: renamed from: com.uc.webview.base.timing.a$b */
    /* JADX INFO: compiled from: U4Source */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private static Method f74160a;

        /* JADX INFO: renamed from: b */
        private static Method f74161b;

        static {
            boolean z = C23712a.f74157b;
            if (z && z) {
                try {
                    Class<?> cls = Class.forName("android.os.Trace");
                    Class cls2 = Long.TYPE;
                    f74160a = C23693f.m81564a(cls, "traceBegin", (Class<?>[]) new Class[]{cls2, String.class});
                    f74161b = C23693f.m81564a(cls, "traceEnd", (Class<?>[]) new Class[]{cls2});
                } catch (Throwable th) {
                    Log.m81518e("Timing", "initTraceMethod falied", th);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m81699a(String str) {
            if (C23712a.f74157b) {
                try {
                    Method method = f74160a;
                    if (method != null) {
                        method.invoke(null, 1L, str);
                    }
                } catch (Throwable unused) {
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m81698a() {
            if (C23712a.f74157b) {
                try {
                    Method method = f74161b;
                    if (method != null) {
                        method.invoke(null, 1L);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }
}
