package com.byazt.mzf;

import android.app.Activity;
import android.view.View;
import com.byazt.p271az.C7088k;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: renamed from: com.byazt.mzf.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1495, 63})
public class C9041a {

    /* JADX INFO: renamed from: dt */
    public boolean f40186dt;

    /* JADX INFO: renamed from: vf */
    public boolean f40188vf;

    /* JADX INFO: renamed from: a */
    public long f40185a = 0;

    /* JADX INFO: renamed from: t */
    public long f40187t = 0;

    public C9041a(String str) {
        this.f40186dt = "rewarded_video".equalsIgnoreCase(str) || "fullscreen_interstitial_ad".equalsIgnoreCase(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m42518vf(final Activity activity, C7088k c7088k) {
        if (activity == null || c7088k == null || !c7088k.m28197fj()) {
            return;
        }
        C11112ab.m54257t(activity);
        try {
            final View decorView = activity.getWindow().getDecorView();
            decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.byazt.mzf.a.1
                @Override // android.view.View.OnSystemUiVisibilityChangeListener
                public void onSystemUiVisibilityChange(int i) {
                    if (i == 0) {
                        C9041a.this.m42516vf();
                        try {
                            if (activity.isFinishing()) {
                                return;
                            }
                            decorView.postDelayed(new Runnable() { // from class: com.byazt.mzf.a.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    C11112ab.m54257t(activity);
                                }
                            }, 5000L);
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m42517vf(int i) {
        boolean z = i == 4;
        this.f40188vf = z;
        if (z) {
            this.f40185a = System.currentTimeMillis();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m42515a(Activity activity, C7088k c7088k) {
        boolean zM42514vf = false;
        if (activity != null && c7088k != null) {
            boolean z = this.f40188vf;
            this.f40188vf = false;
            if (!c7088k.m28197fj() || !z) {
                return false;
            }
            if (C9042vf.m42524vf(activity) || m42513a()) {
                return true;
            }
            try {
                if (!this.f40186dt || !C9042vf.m42523vf()) {
                    zM42514vf = m42514vf(activity);
                }
            } catch (Throwable unused) {
            }
        }
        return zM42514vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m42516vf() {
        this.f40187t = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: vf */
    private boolean m42514vf(Activity activity) {
        return (activity.getWindow().getDecorView().getSystemUiVisibility() & 2) == 2;
    }

    /* JADX INFO: renamed from: a */
    private boolean m42513a() {
        long j = this.f40185a;
        long jAbs = j > 0 ? Math.abs(j - this.f40187t) : -1L;
        return jAbs >= 0 && jAbs < 300;
    }
}
