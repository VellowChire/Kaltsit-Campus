package p007cj.mobile;

import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public final class _nw implements View.OnClickListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _am f2181_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ C1522_f f2182_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ String f2183_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ InterfaceC1577_h f2184_d;

    /* JADX INFO: renamed from: _e */
    public final /* synthetic */ LinearLayout f2185_e;

    /* JADX INFO: renamed from: _f */
    public final /* synthetic */ _o0 f2186_f;

    public _nw(_o0 _o0Var, _an _anVar, C1522_f c1522_f, String str, InterfaceC1577_h interfaceC1577_h, LinearLayout linearLayout) {
        this.f2186_f = _o0Var;
        this.f2181_a = _anVar;
        this.f2182_b = c1522_f;
        this.f2183_c = str;
        this.f2184_d = interfaceC1577_h;
        this.f2185_e = linearLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        _o0 _o0Var = this.f2186_f;
        if (_o0Var.f2212_b) {
            _o0.m1010_a(_o0Var, this.f2181_a, this.f2182_b, this.f2183_c, view, 4, null, true, false, this.f2184_d, this.f2185_e);
        }
    }
}
