package com.p1574uc.crashsdk.p1575a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* JADX INFO: renamed from: com.uc.crashsdk.a.f */
/* JADX INFO: compiled from: ProGuard */
/* JADX INFO: loaded from: classes8.dex */
public class C23670f {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f73838a = true;

    /* JADX INFO: renamed from: b */
    private static volatile HandlerThread f73839b;

    /* JADX INFO: renamed from: c */
    private static volatile HandlerThread f73840c;

    /* JADX INFO: renamed from: d */
    private static volatile HandlerThread f73841d;

    /* JADX INFO: renamed from: e */
    private static Handler f73842e;

    /* JADX INFO: renamed from: f */
    private static Handler f73843f;

    /* JADX INFO: renamed from: g */
    private static Handler f73844g;

    /* JADX INFO: renamed from: h */
    private static Handler f73845h;

    /* JADX INFO: renamed from: i */
    private static final HashMap<Object, Object[]> f73846i = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public static Handler m81064a(int i) {
        if (i == 0) {
            if (f73839b == null) {
                m81065a();
            }
            return f73842e;
        }
        if (i == 1) {
            if (f73840c == null) {
                m81070b();
            }
            return f73843f;
        }
        if (i == 2) {
            if (f73844g == null) {
                f73844g = new Handler(Looper.getMainLooper());
            }
            return f73844g;
        }
        if (i == 3) {
            if (f73845h == null) {
                m81072c();
            }
            return f73845h;
        }
        throw new RuntimeException("unknown thread type: " + i);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81069a(int i, Runnable runnable, long j) {
        Handler handlerM81064a;
        if (runnable == null || (handlerM81064a = m81064a(i)) == null) {
            return false;
        }
        RunnableC23669e runnableC23669e = new RunnableC23669e(10, new Object[]{runnable});
        HashMap<Object, Object[]> map = f73846i;
        synchronized (map) {
            map.put(runnable, new Object[]{runnableC23669e, Integer.valueOf(i)});
        }
        return handlerM81064a.postDelayed(runnableC23669e, j);
    }

    /* JADX INFO: renamed from: a */
    public static void m81066a(int i, Object[] objArr) {
        if (i == 10) {
            if (!f73838a && objArr == null) {
                throw new AssertionError();
            }
            Runnable runnable = (Runnable) objArr[0];
            HashMap<Object, Object[]> map = f73846i;
            synchronized (map) {
                try {
                    if (map.get(runnable) != null) {
                        map.remove(runnable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            runnable.run();
            return;
        }
        if (!f73838a) {
            throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81068a(int i, Runnable runnable) {
        return m81069a(i, runnable, 0L);
    }

    /* JADX INFO: renamed from: a */
    public static void m81067a(Runnable runnable) {
        Object[] objArr;
        Handler handler;
        if (runnable == null) {
            return;
        }
        HashMap<Object, Object[]> map = f73846i;
        synchronized (map) {
            objArr = map.get(runnable);
        }
        if (objArr == null) {
            return;
        }
        int iIntValue = ((Integer) objArr[1]).intValue();
        if (iIntValue == 0) {
            handler = f73842e;
        } else if (iIntValue == 1) {
            handler = f73843f;
        } else {
            handler = iIntValue != 2 ? null : f73844g;
        }
        if (handler != null) {
            handler.removeCallbacks((Runnable) objArr[0]);
        }
        synchronized (map) {
            try {
                if (map.get(runnable) != null) {
                    map.remove(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m81071b(Runnable runnable) {
        Object[] objArr;
        if (runnable == null) {
            return false;
        }
        HashMap<Object, Object[]> map = f73846i;
        synchronized (map) {
            objArr = map.get(runnable);
        }
        return objArr != null;
    }

    /* JADX INFO: renamed from: a */
    private static synchronized void m81065a() {
        if (f73839b == null) {
            HandlerThread handlerThread = new HandlerThread("CrashSDKBkgdHandler", 10);
            f73839b = handlerThread;
            handlerThread.start();
            f73842e = new Handler(f73839b.getLooper());
        }
    }

    /* JADX INFO: renamed from: b */
    private static synchronized void m81070b() {
        if (f73840c == null) {
            HandlerThread handlerThread = new HandlerThread("CrashSDKNormalHandler", 0);
            f73840c = handlerThread;
            handlerThread.start();
            f73843f = new Handler(f73840c.getLooper());
        }
    }

    /* JADX INFO: renamed from: c */
    private static synchronized void m81072c() {
        if (f73841d == null) {
            HandlerThread handlerThread = new HandlerThread("CrashSDKAnrHandler", 0);
            f73841d = handlerThread;
            handlerThread.start();
            f73845h = new Handler(f73841d.getLooper());
        }
    }
}
