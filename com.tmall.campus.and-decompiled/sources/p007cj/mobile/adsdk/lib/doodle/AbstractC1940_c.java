package p007cj.mobile.adsdk.lib.doodle;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile._fm;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.doodle._c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1940_c {

    /* JADX INFO: renamed from: _h */
    public static final Handler f2512_h = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: _f */
    public int f2518_f;

    /* JADX INFO: renamed from: _g */
    public boolean f2519_g;

    /* JADX INFO: renamed from: _b */
    public volatile boolean f2514_b = false;

    /* JADX INFO: renamed from: _c */
    public volatile int f2515_c = 1;

    /* JADX INFO: renamed from: _d */
    public final AtomicBoolean f2516_d = new AtomicBoolean();

    /* JADX INFO: renamed from: _e */
    public final AtomicBoolean f2517_e = new AtomicBoolean();

    /* JADX INFO: renamed from: _a */
    public final _a f2513_a = new _a(new Callable() { // from class: cj.mobile.adsdk.lib.doodle._c$$ExternalSyntheticLambda1
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return this.f$0.m1177_b();
        }
    });

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.doodle._c$_a */
    public class _a extends FutureTask<Object> {
        public _a(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            AbstractC1940_c abstractC1940_c;
            AbstractC1940_c.this.f2514_b = true;
            try {
                AbstractC1940_c abstractC1940_c2 = AbstractC1940_c.this;
                Object obj = get();
                if (abstractC1940_c2.f2513_a.isCancelled()) {
                    abstractC1940_c2.f2516_d.set(true);
                }
                if (abstractC1940_c2.f2517_e.get()) {
                    return;
                }
                abstractC1940_c2.m1181_c(obj);
            } catch (CancellationException unused) {
                abstractC1940_c = AbstractC1940_c.this;
                if (abstractC1940_c.f2513_a.isCancelled()) {
                    abstractC1940_c.f2516_d.set(true);
                }
                if (abstractC1940_c.f2517_e.get()) {
                    return;
                }
                abstractC1940_c.m1181_c(null);
            } catch (Throwable th) {
                Log.w("Doodle", th);
                abstractC1940_c = AbstractC1940_c.this;
                if (abstractC1940_c.f2513_a.isCancelled()) {
                    abstractC1940_c.f2516_d.set(true);
                }
                if (abstractC1940_c.f2517_e.get()) {
                    return;
                }
                abstractC1940_c.m1181_c(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _a */
    public void m1176_a(Object obj) {
        int i = this.f2518_f;
        if (i != 0) {
            synchronized (_fm.class) {
                _fm.C1532_a c1532_a = _fm.f1025_a.get(i);
                if (c1532_a != null) {
                    c1532_a.m685_a(this);
                }
            }
        }
        if (this.f2516_d.get()) {
            mo1180_c();
        } else {
            mo1179_b(obj);
        }
        this.f2515_c = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _b */
    public /* synthetic */ Object m1177_b() {
        this.f2517_e.set(true);
        try {
        } catch (Throwable unused) {
            this.f2516_d.set(true);
        }
        Object objMo1178_a = !this.f2516_d.get() ? mo1178_a() : null;
        m1181_c(objMo1178_a);
        return objMo1178_a;
    }

    /* JADX INFO: renamed from: _a */
    public abstract Object mo1178_a();

    /* JADX INFO: renamed from: _b */
    public void mo1179_b(Object obj) {
    }

    /* JADX INFO: renamed from: _c */
    public void mo1180_c() {
    }

    /* JADX INFO: renamed from: _c */
    public final void m1181_c(final Object obj) {
        f2512_h.post(new Runnable() { // from class: cj.mobile.adsdk.lib.doodle._c$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1176_a(obj);
            }
        });
    }
}
