package p007cj.mobile;

import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public final class _nv implements View.OnClickListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _am f2175_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ C1522_f f2176_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ String f2177_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ InterfaceC1577_h f2178_d;

    /* JADX INFO: renamed from: _e */
    public final /* synthetic */ LinearLayout f2179_e;

    /* JADX INFO: renamed from: _f */
    public final /* synthetic */ _o0 f2180_f;

    public _nv(_o0 _o0Var, _an _anVar, C1522_f c1522_f, String str, InterfaceC1577_h interfaceC1577_h, LinearLayout linearLayout) {
        this.f2180_f = _o0Var;
        this.f2175_a = _anVar;
        this.f2176_b = c1522_f;
        this.f2177_c = str;
        this.f2178_d = interfaceC1577_h;
        this.f2179_e = linearLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iM1073_a = _ox.m1073_a(view);
        boolean z = iM1073_a == 6 || iM1073_a == 4;
        _o0.m1010_a(this.f2180_f, this.f2175_a, this.f2176_b, this.f2177_c, view, z ? _ox.m1073_a(view) : 0, null, z, z, this.f2178_d, this.f2179_e);
    }
}
