package p007cj.mobile;

import android.app.Activity;
import android.widget.FrameLayout;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile._m7;

/* JADX INFO: loaded from: classes.dex */
public final class _ml implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ FrameLayout f1963_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ Activity f1964_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ _m7 f1965_c;

    public _ml(_m7 _m7Var, FrameLayout frameLayout, Activity activity) {
        this.f1965_c = _m7Var;
        this.f1963_a = frameLayout;
        this.f1964_b = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        _mt.m976_a(this.f1963_a, this.f1965_c.f1905_b);
        AtomicBoolean atomicBoolean = this.f1965_c._a7;
        if (atomicBoolean != null && atomicBoolean.compareAndSet(false, true)) {
            _m1.m922_a().m924_a(this.f1965_c._a4);
        }
        _ja _jaVar = this.f1965_c.f1883_F;
        if (_jaVar != null) {
            _jaVar.m808_a(this.f1964_b);
        }
        _m7 _m7Var = this.f1965_c;
        if (_m7Var._a9 != null || _m7Var._a5 <= 0) {
            return;
        }
        _m7 _m7Var2 = this.f1965_c;
        _m7Var._a9 = new _m7.HandlerC1658_i(_m7Var2, _m7Var2._a5);
        this.f1965_c.m951_a(true);
    }
}
