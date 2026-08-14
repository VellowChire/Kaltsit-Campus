package p007cj.mobile;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.doodle.Doodle;
import p007cj.mobile.adsdk.lib.utils.C1973_a;

/* JADX INFO: loaded from: classes.dex */
public final class _cl {

    /* JADX INFO: renamed from: _a */
    public static final AtomicBoolean f623_a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _b */
    public static volatile boolean f624_b = false;

    /* JADX INFO: renamed from: _c */
    public static volatile boolean f625_c = false;

    /* JADX INFO: renamed from: _d */
    public static final Object f626_d = new Object();

    /* JADX INFO: renamed from: _a */
    public static void m526_a() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: cj.mobile._cl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                _cl.m528_c();
            }
        }, 1800L);
    }

    /* JADX INFO: renamed from: _b */
    public static void m527_b() {
        if (!C1973_a.m1226_h() || f625_c || f624_b) {
            return;
        }
        synchronized (f626_d) {
            try {
                if (!f625_c && !f624_b) {
                    f625_c = true;
                    try {
                        System.loadLibrary("jcplayer");
                        f624_b = true;
                    } catch (Throwable unused) {
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: _c */
    public static /* synthetic */ void m528_c() {
        try {
            m527_b();
            if (f624_b && f623_a.get()) {
                Doodle.checkConfigRevert(PtgAdSdk.getContext());
            }
        } catch (Throwable unused) {
        }
    }
}
