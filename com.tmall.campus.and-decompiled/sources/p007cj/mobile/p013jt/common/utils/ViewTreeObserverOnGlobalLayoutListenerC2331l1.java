package p007cj.mobile.p013jt.common.utils;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.l1 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC2331l1 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener {

    /* JADX INFO: renamed from: d */
    public final View f3298d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC2334m1 f3299e;

    /* JADX INFO: renamed from: g */
    public String f3301g;

    /* JADX INFO: renamed from: i */
    public RunnableC2328k1 f3303i;

    /* JADX INFO: renamed from: a */
    public int f3295a = 1;

    /* JADX INFO: renamed from: b */
    public boolean f3296b = false;

    /* JADX INFO: renamed from: c */
    public long f3297c = 0;

    /* JADX INFO: renamed from: f */
    public boolean f3300f = false;

    /* JADX INFO: renamed from: j */
    public boolean f3304j = false;

    /* JADX INFO: renamed from: k */
    public long f3305k = 100;

    /* JADX INFO: renamed from: h */
    public Handler f3302h = new Handler(Looper.getMainLooper());

    public ViewTreeObserverOnGlobalLayoutListenerC2331l1(View view, InterfaceC2334m1 interfaceC2334m1) {
        this.f3298d = view;
        this.f3299e = interfaceC2334m1;
    }

    /* JADX INFO: renamed from: a */
    public final void m1531a(long j) {
        RunnableC2328k1 runnableC2328k1;
        if (this.f3300f) {
            Log.w("ViewVisibleListener", "Listener already released, cannot enable polling");
            return;
        }
        this.f3304j = true;
        this.f3305k = Math.max(j, 100L);
        Handler handler = this.f3302h;
        if (handler != null && (runnableC2328k1 = this.f3303i) != null) {
            handler.removeCallbacks(runnableC2328k1);
        }
        if (this.f3303i == null) {
            this.f3303i = new RunnableC2328k1(this);
        }
        Handler handler2 = this.f3302h;
        if (handler2 != null) {
            handler2.postDelayed(this.f3303i, this.f3305k);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1532b() {
        RunnableC2328k1 runnableC2328k1;
        if (this.f3300f) {
            return;
        }
        Log.d("ViewVisibleListener", "do release ");
        this.f3300f = true;
        try {
            Handler handler = this.f3302h;
            if (handler != null && (runnableC2328k1 = this.f3303i) != null) {
                handler.removeCallbacks(runnableC2328k1);
            }
            View view = this.f3298d;
            if (view != null) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this);
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
            }
            Handler handler2 = this.f3302h;
            if (handler2 != null) {
                handler2.removeCallbacksAndMessages(null);
                this.f3302h = null;
            }
            this.f3303i = null;
        } catch (Exception e) {
            Log.e("ViewVisibleListener", "Error releasing listener", e);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        m1530a();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        m1530a();
    }

    /* JADX INFO: renamed from: a */
    public final void m1530a() {
        if (this.f3300f) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f3297c >= 100 || this.f3304j) {
            this.f3297c = jCurrentTimeMillis;
            try {
                View view = this.f3298d;
                InterfaceC2334m1 interfaceC2334m1 = this.f3299e;
                if (view != null && interfaceC2334m1 != null) {
                    boolean zM1541a = C2337n1.m1541a(view);
                    if (zM1541a != this.f3296b) {
                        C2168a.m1335a("check polling " + this.f3295a + "; currentState " + zM1541a);
                        this.f3296b = zM1541a;
                        interfaceC2334m1.mo1533a(zM1541a, false);
                        return;
                    }
                    return;
                }
                m1532b();
            } catch (Exception e) {
                Log.e("ViewVisibleListener", "Error checking visibility", e);
                m1532b();
            }
        }
    }
}
