package p007cj.mobile;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executors;
import p007cj.mobile.C1444_5;

/* JADX INFO: loaded from: classes.dex */
public final class _e3 implements _eg {

    /* JADX INFO: renamed from: _a */
    public final Context f794_a;

    /* JADX INFO: renamed from: _b */
    public final Handler f795_b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: cj.mobile._e3$_a */
    public class RunnableC1508_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _a4 f796_a;

        public RunnableC1508_a(_a4 _a4Var) {
            this.f796_a = _a4Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C1444_5._a _aVarM370_a;
            _e3 _e3Var = _e3.this;
            _a4 _a4Var = this.f796_a;
            _e3Var.getClass();
            try {
                try {
                    _aVarM370_a = C1444_5.m370_a(_e3Var.f794_a);
                } catch (Throwable unused) {
                    _aVarM370_a = null;
                }
                _e3Var.f795_b.post(new _e4(_a4Var, (_aVarM370_a == null || _aVarM370_a.f209_b) ? "" : _aVarM370_a.f208_a));
            } catch (Exception unused2) {
                _e3Var.f795_b.post(new _e4(_a4Var, ""));
            }
        }
    }

    public _e3(Context context) {
        this.f794_a = context;
    }

    @Override // p007cj.mobile._eg
    /* JADX INFO: renamed from: _a */
    public final void mo371_a(_a4 _a4Var) {
        if (this.f794_a == null || _a4Var == null) {
            return;
        }
        Executors.newSingleThreadExecutor().execute(new RunnableC1508_a(_a4Var));
    }

    /* JADX INFO: renamed from: _a */
    public final boolean m593_a() {
        Context context = this.f794_a;
        if (context == null) {
            return false;
        }
        try {
            new _e5();
            return _e5.m594_a(context);
        } catch (Throwable unused) {
            return false;
        }
    }
}
