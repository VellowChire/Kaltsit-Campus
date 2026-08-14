package com.byazt.p605qh;

import android.os.Handler;
import android.os.Looper;
import com.byazt.p505ln.C8811fo;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.qh.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2342, 63})
public class C9579a {

    /* JADX INFO: renamed from: vf */
    public static final Handler f42963vf = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: vf */
    public static void m45926vf(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            f42963vf.post(runnable);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m45924a(Runnable runnable) {
        f42963vf.post(runnable);
    }

    /* JADX INFO: renamed from: t */
    public static void m45925t(Runnable runnable) {
        C8811fo.m40999t().post(runnable);
    }
}
