package com.ubix.ssp.p1504ad.p1509e.p1531v;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23308b {

    /* JADX INFO: renamed from: a */
    private static Handler f72760a;

    /* JADX INFO: renamed from: b */
    private static Context f72761b;

    /* JADX INFO: renamed from: a */
    public static synchronized Handler m79949a() {
        return f72760a;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m79950a(Context context) {
        f72761b = context;
        if (f72760a == null) {
            f72760a = new Handler(f72761b.getMainLooper());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m79951a(Runnable runnable) {
        m79949a().post(runnable);
    }

    /* JADX INFO: renamed from: b */
    public static void m79952b(Runnable runnable) {
        if (m79953b()) {
            runnable.run();
        } else {
            m79951a(runnable);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m79953b() {
        return Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId();
    }
}
