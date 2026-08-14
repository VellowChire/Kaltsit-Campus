package p007cj.mobile;

import android.view.View;
import p007cj.mobile._ja;
import p007cj.mobile._n8;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _jc implements _n8.InterfaceC1672_b {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _n7 f1494_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _ja f1495_b;

    /* JADX INFO: renamed from: cj.mobile._jc$_a */
    public class RunnableC1604_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _oc f1496_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ float f1497_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ float f1498_c;

        /* JADX INFO: renamed from: _d */
        public final /* synthetic */ float f1499_d;

        /* JADX INFO: renamed from: _e */
        public final /* synthetic */ double f1500_e;

        /* JADX INFO: renamed from: _f */
        public final /* synthetic */ float f1501_f;

        public RunnableC1604_a(_oc _ocVar, float f, float f2, float f3, double d, float f4) {
            this.f1496_a = _ocVar;
            this.f1497_b = f;
            this.f1498_c = f2;
            this.f1499_d = f3;
            this.f1500_e = d;
            this.f1501_f = f4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _oc _ocVar = this.f1496_a;
            if (_ocVar == null || _jc.this.f1494_a == null) {
                return;
            }
            _ocVar.f2241_f = System.currentTimeMillis();
            _jc _jcVar = _jc.this;
            _ja _jaVar = _jcVar.f1495_b;
            _ja.InterfaceC1602_b interfaceC1602_b = _jaVar.f1481_o;
            if (interfaceC1602_b != null) {
                View view = _jaVar.f1470_d;
                _n7 _n7Var = _jcVar.f1494_a;
                interfaceC1602_b.mo665_b(view, _n7Var.f2086_c, _ob.m1015_a(this.f1497_b, this.f1498_c, this.f1499_d, this.f1500_e, this.f1501_f, _n7Var.f2087_d));
            }
        }
    }

    public _jc(_ja _jaVar, _n7 _n7Var) {
        this.f1495_b = _jaVar;
        this.f1494_a = _n7Var;
    }

    @Override // p007cj.mobile._n8.InterfaceC1672_b
    /* JADX INFO: renamed from: _a */
    public final void mo713_a(float f, float f2, float f3, double d, float f4) {
        _ja.InterfaceC1602_b interfaceC1602_b;
        _ja _jaVar = this.f1495_b;
        if (_jaVar.f1469_c == null || this.f1494_a == null) {
            _n8.m999_a(_jaVar.f1468_b);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        _ja _jaVar2 = this.f1495_b;
        if (jCurrentTimeMillis - _jaVar2.f1471_e >= this.f1494_a.f2088_e && _jaVar2.f1469_c.getWindowVisibility() == 0) {
            if (this.f1495_b.f1484_r.get()) {
                _ja _jaVar3 = this.f1495_b;
                if (!_jaVar3.f1475_i || (interfaceC1602_b = _jaVar3.f1481_o) == null) {
                    return;
                }
                View view = _jaVar3.f1470_d;
                _n7 _n7Var = this.f1494_a;
                interfaceC1602_b.mo663_a(view, _n7Var.f2086_c, _ob.m1015_a(f, f2, f3, d, f4, _n7Var.f2087_d));
                this.f1495_b.f1485_s.set(true);
                return;
            }
            this.f1495_b.f1484_r.set(true);
            View view2 = this.f1495_b.f1470_d;
            if (view2 != null) {
                _oc _ocVar = new _oc(view2);
                _ocVar.f2238_c = System.currentTimeMillis();
                this.f1495_b.f1470_d.setTag(C1244R.id.fw_native_view_tag, _ocVar);
                this.f1495_b.f1470_d.post(new RunnableC1604_a(_ocVar, f, f2, f3, d, f4));
            }
        }
    }
}
