package p007cj.mobile;

import android.widget.LinearLayout;
import p007cj.mobile._n8;

/* JADX INFO: loaded from: classes.dex */
public final class _ny implements _n8.InterfaceC1672_b {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ LinearLayout f2196_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _n7 f2197_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ long f2198_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ _am f2199_d;

    /* JADX INFO: renamed from: _e */
    public final /* synthetic */ C1522_f f2200_e;

    /* JADX INFO: renamed from: _f */
    public final /* synthetic */ String f2201_f;

    /* JADX INFO: renamed from: _g */
    public final /* synthetic */ C1587_i f2202_g;

    /* JADX INFO: renamed from: _h */
    public final /* synthetic */ boolean f2203_h;

    /* JADX INFO: renamed from: _i */
    public final /* synthetic */ InterfaceC1577_h f2204_i;

    /* JADX INFO: renamed from: _j */
    public final /* synthetic */ _o0 f2205_j;

    public _ny(_o0 _o0Var, LinearLayout linearLayout, _n7 _n7Var, long j, _am _amVar, C1522_f c1522_f, String str, C1587_i c1587_i, boolean z, InterfaceC1577_h interfaceC1577_h) {
        this.f2205_j = _o0Var;
        this.f2196_a = linearLayout;
        this.f2197_b = _n7Var;
        this.f2198_c = j;
        this.f2199_d = _amVar;
        this.f2200_e = c1522_f;
        this.f2201_f = str;
        this.f2202_g = c1587_i;
        this.f2203_h = z;
        this.f2204_i = interfaceC1577_h;
    }

    @Override // p007cj.mobile._n8.InterfaceC1672_b
    /* JADX INFO: renamed from: _a */
    public final void mo713_a(float f, float f2, float f3, double d, float f4) {
        if (this.f2196_a == null || this.f2197_b == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f2198_c;
        _n7 _n7Var = this.f2197_b;
        if (jCurrentTimeMillis < _n7Var.f2088_e) {
            return;
        }
        _o0.m1010_a(this.f2205_j, this.f2199_d, this.f2200_e, this.f2201_f, this.f2196_a, _n7Var.f2086_c, _ob.m1015_a(f, f2, f3, d, f4, _n7Var.f2087_d), this.f2202_g.m769_d(), this.f2203_h, this.f2204_i, this.f2196_a);
    }
}
