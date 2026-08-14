package p007cj.mobile;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;

/* JADX INFO: loaded from: classes.dex */
public abstract class _an extends LinearLayout implements _am {

    /* JADX INFO: renamed from: _a */
    public View f277_a;

    /* JADX INFO: renamed from: _b */
    public InterfaceC1577_h f278_b;

    /* JADX INFO: renamed from: _c */
    public InterfaceC1695_v f279_c;

    /* JADX INFO: renamed from: _d */
    public PtgVideoAdListener f280_d;

    /* JADX INFO: renamed from: _e */
    public InterfaceC1459_a f281_e;

    /* JADX INFO: renamed from: cj.mobile._an$_a */
    public interface InterfaceC1459_a {
    }

    public _an(Context context) {
        super(context);
        mo407_a(context);
    }

    /* JADX INFO: renamed from: _a */
    public abstract void mo407_a(Context context);

    @Override // p007cj.mobile._am
    /* JADX INFO: renamed from: _a */
    public final boolean mo405_a() {
        return !hasWindowFocus();
    }

    @Override // p007cj.mobile._am
    /* JADX INFO: renamed from: _b */
    public final boolean mo406_b() {
        return _fl.m682_a(getContext());
    }

    /* JADX INFO: renamed from: _c */
    public void mo408_c() {
        this.f278_b = null;
        this.f279_c = null;
        this.f281_e = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        _o0 _o0Var;
        Context context;
        C1522_f c1522_f;
        _am _amVar;
        LinearLayout linearLayout;
        InterfaceC1577_h interfaceC1577_h;
        String str;
        C1587_i c1587_i;
        long j;
        boolean z;
        super.onWindowVisibilityChanged(i);
        InterfaceC1459_a interfaceC1459_a = this.f281_e;
        if (interfaceC1459_a != null) {
            _nx _nxVar = (_nx) interfaceC1459_a;
            if (i != 0) {
                _n8.m999_a(_nxVar.f2193_g);
                return;
            }
            if (_nxVar.f2195_i.m1011_a(_nxVar.f2187_a)) {
                _o0Var = _nxVar.f2195_i;
                z = true;
                if (1 != _o0Var.f2215_e) {
                    return;
                }
                context = _nxVar.f2188_b;
                c1522_f = _nxVar.f2189_c;
                _amVar = _nxVar.f2190_d;
                linearLayout = _nxVar.f2191_e;
                interfaceC1577_h = _nxVar.f2192_f;
                str = _nxVar.f2193_g;
                c1587_i = _nxVar.f2187_a;
                j = _nxVar.f2194_h;
            } else {
                _o0Var = _nxVar.f2195_i;
                if (!_o0Var.f2216_f && !_o0Var.f2214_d) {
                    return;
                }
                context = _nxVar.f2188_b;
                c1522_f = _nxVar.f2189_c;
                _amVar = _nxVar.f2190_d;
                linearLayout = _nxVar.f2191_e;
                interfaceC1577_h = _nxVar.f2192_f;
                str = _nxVar.f2193_g;
                c1587_i = _nxVar.f2187_a;
                j = _nxVar.f2194_h;
                z = false;
            }
            _o0 _o0Var2 = _o0Var;
            C1522_f c1522_f2 = c1522_f;
            _am _amVar2 = _amVar;
            LinearLayout linearLayout2 = linearLayout;
            InterfaceC1577_h interfaceC1577_h2 = interfaceC1577_h;
            long j2 = j;
            _n7 _n7VarM997_a = _n7.m997_a(str, z, c1587_i);
            _n8.m998_a(context, new _ny(_o0Var2, linearLayout2, _n7VarM997_a, j2, _amVar2, c1522_f2, str, c1587_i, z, interfaceC1577_h2), _n7VarM997_a);
        }
    }

    public abstract void setAd(C1522_f c1522_f);

    public void setAdClickListener(InterfaceC1577_h interfaceC1577_h) {
        this.f278_b = interfaceC1577_h;
    }

    public void setAdRenderListener(InterfaceC1695_v interfaceC1695_v) {
        this.f279_c = interfaceC1695_v;
    }

    public void setVideoAdListener(PtgVideoAdListener ptgVideoAdListener) {
        this.f280_d = ptgVideoAdListener;
    }

    public void setVisibilityChanged(InterfaceC1459_a interfaceC1459_a) {
        this.f281_e = interfaceC1459_a;
    }
}
