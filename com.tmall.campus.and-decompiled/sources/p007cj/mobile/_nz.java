package p007cj.mobile;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class _nz implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ C1587_i f2206_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ View f2207_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ _o0 f2208_c;

    public _nz(_o0 _o0Var, C1587_i c1587_i, View view) {
        this.f2208_c = _o0Var;
        this.f2206_a = c1587_i;
        this.f2207_b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f2208_c.m1011_a(this.f2206_a)) {
            this.f2208_c.f2218_h.set(true);
            _ox.m1074_a(this.f2207_b, 6);
        }
    }
}
