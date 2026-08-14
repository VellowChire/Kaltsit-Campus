package p007cj.mobile;

import android.view.View;
import java.util.List;
import p007cj.mobile._n8;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _gr implements _n8.InterfaceC1672_b {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _n7 f1251_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ boolean f1252_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ _gq f1253_c;

    /* JADX INFO: renamed from: cj.mobile._gr$_a */
    public class RunnableC1569_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _oc f1254_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ View f1255_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ float f1256_c;

        /* JADX INFO: renamed from: _d */
        public final /* synthetic */ float f1257_d;

        /* JADX INFO: renamed from: _e */
        public final /* synthetic */ float f1258_e;

        /* JADX INFO: renamed from: _f */
        public final /* synthetic */ double f1259_f;

        /* JADX INFO: renamed from: _g */
        public final /* synthetic */ float f1260_g;

        public RunnableC1569_a(_oc _ocVar, View view, float f, float f2, float f3, double d, float f4) {
            this.f1254_a = _ocVar;
            this.f1255_b = view;
            this.f1256_c = f;
            this.f1257_d = f2;
            this.f1258_e = f3;
            this.f1259_f = d;
            this.f1260_g = f4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _oc _ocVar = this.f1254_a;
            if (_ocVar == null || _gr.this.f1251_a == null) {
                return;
            }
            _ocVar.f2241_f = System.currentTimeMillis();
            _gr _grVar = _gr.this;
            _gq _gqVar = _grVar.f1253_c;
            View view = this.f1255_b;
            _n7 _n7Var = _grVar.f1251_a;
            _gqVar.m724_b(view, _n7Var.f2086_c, _ob.m1015_a(this.f1256_c, this.f1257_d, this.f1258_e, this.f1259_f, this.f1260_g, _n7Var.f2087_d), _gr.this.f1253_c.f1214_e);
        }
    }

    public _gr(_gq _gqVar, _n7 _n7Var, boolean z) {
        this.f1253_c = _gqVar;
        this.f1251_a = _n7Var;
        this.f1252_b = z;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p007cj.mobile._n8.InterfaceC1672_b
    /* JADX INFO: renamed from: _a */
    public final void mo713_a(float f, float f2, float f3, double d, float f4) {
        if (this.f1251_a == null) {
            _n8.m999_a(this.f1253_c.f1213_d);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        _gq _gqVar = this.f1253_c;
        if (jCurrentTimeMillis - _gqVar.f1226_q < this.f1251_a.f2088_e) {
            return;
        }
        List<View> list = _gqVar.f1217_h;
        View view = (list == null || list.isEmpty()) ? null : _gqVar.f1217_h.get(0);
        if (view == null) {
            return;
        }
        C1522_f c1522_f = this.f1253_c.f1212_c;
        if (_lx.m918_a(view, c1522_f != null ? c1522_f.f889_U : 0.1f) && view.hasWindowFocus()) {
            if (!this.f1252_b) {
                _gq _gqVar2 = this.f1253_c;
                _n7 _n7Var = this.f1251_a;
                _gqVar2.m721_a(view, _n7Var.f2086_c, _ob.m1015_a(f, f2, f3, d, f4, _n7Var.f2087_d), this.f1253_c.f1214_e);
                this.f1253_c.f1231_v.set(true);
                return;
            }
            if (this.f1253_c.f1230_u.get()) {
                return;
            }
            this.f1253_c.f1230_u.set(true);
            _oc _ocVar = new _oc(view);
            _ocVar.f2238_c = System.currentTimeMillis();
            view.setTag(C1244R.id.fw_native_view_tag, _ocVar);
            _fv.f1043_a.post(new RunnableC1569_a(_ocVar, view, f, f2, f3, d, f4));
        }
    }
}
