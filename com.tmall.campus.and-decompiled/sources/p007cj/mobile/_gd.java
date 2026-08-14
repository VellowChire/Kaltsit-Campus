package p007cj.mobile;

import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile._n8;

/* JADX INFO: loaded from: classes.dex */
public final class _gd implements _n8.InterfaceC1672_b {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _n7 f1135_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _gc f1136_b;

    /* JADX INFO: renamed from: cj.mobile._gd$_a */
    public class RunnableC1551_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _oc f1137_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ float f1138_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ float f1139_c;

        /* JADX INFO: renamed from: _d */
        public final /* synthetic */ float f1140_d;

        /* JADX INFO: renamed from: _e */
        public final /* synthetic */ double f1141_e;

        /* JADX INFO: renamed from: _f */
        public final /* synthetic */ float f1142_f;

        public RunnableC1551_a(_oc _ocVar, float f, float f2, float f3, double d, float f4) {
            this.f1137_a = _ocVar;
            this.f1138_b = f;
            this.f1139_c = f2;
            this.f1140_d = f3;
            this.f1141_e = d;
            this.f1142_f = f4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _oc _ocVar = this.f1137_a;
            if (_ocVar == null || _gd.this.f1135_a == null) {
                return;
            }
            _ocVar.f2241_f = System.currentTimeMillis();
            _gc _gcVar = _gd.this.f1136_b;
            View cView = _gcVar.getCView();
            _n7 _n7Var = _gd.this.f1135_a;
            _gcVar.mo570_b(cView, _n7Var.f2086_c, _ob.m1015_a(this.f1138_b, this.f1139_c, this.f1140_d, this.f1141_e, this.f1142_f, _n7Var.f2087_d));
        }
    }

    public _gd(_gc _gcVar, _n7 _n7Var) {
        this.f1136_b = _gcVar;
        this.f1135_a = _n7Var;
    }

    @Override // p007cj.mobile._n8.InterfaceC1672_b
    /* JADX INFO: renamed from: _a */
    public final void mo713_a(float f, float f2, float f3, double d, float f4) {
        AtomicBoolean atomicBoolean;
        if (this.f1135_a == null) {
            _n8.m999_a(this.f1136_b.f1107_e);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        _gc _gcVar = this.f1136_b;
        if (jCurrentTimeMillis - _gcVar.f1121_s < this.f1135_a.f2088_e) {
            return;
        }
        C1522_f c1522_f = _gcVar.f1105_c;
        if (_lx.m918_a(_gcVar, c1522_f != null ? c1522_f.f889_U : 0.1f) && this.f1136_b.m710_b()) {
            if (this.f1136_b.m711_b(true)) {
                if (!this.f1136_b.f1094_A.get()) {
                    _oc _ocVar = new _oc(this.f1136_b.getCView());
                    _ocVar.f2238_c = System.currentTimeMillis();
                    this.f1136_b.setOnTouchAction(_ocVar);
                    _fv.f1043_a.post(new RunnableC1551_a(_ocVar, f, f2, f3, d, f4));
                }
                atomicBoolean = this.f1136_b.f1094_A;
            } else {
                _gc _gcVar2 = this.f1136_b;
                if (!_gcVar2.f1117_o) {
                    return;
                }
                View cView = _gcVar2.getCView();
                _n7 _n7Var = this.f1135_a;
                _gcVar2.mo569_a(cView, _n7Var.f2086_c, _ob.m1015_a(f, f2, f3, d, f4, _n7Var.f2087_d));
                atomicBoolean = this.f1136_b.f1119_q;
            }
            atomicBoolean.set(true);
        }
    }
}
