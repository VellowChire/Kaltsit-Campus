package p007cj.mobile;

import android.app.Activity;
import p007cj.mobile.p012fw.activity.PtgInteractionPortraitActivity;

/* JADX INFO: loaded from: classes.dex */
public final class _fe implements InterfaceC1443_4 {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _f2 f982_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ Activity f983_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ _fc f984_c;

    public _fe(_fc _fcVar, PtgInteractionPortraitActivity.C2061_a c2061_a, Activity activity) {
        this.f984_c = _fcVar;
        this.f982_a = c2061_a;
        this.f983_b = activity;
    }

    /* JADX INFO: renamed from: _a */
    public final void m666_a(String str) {
        _fc _fcVar = this.f984_c;
        _f2 _f2Var = this.f982_a;
        _fcVar.getClass();
        try {
            _fg.m667_a().m669_a(_fcVar.f968_c, str);
            _fcVar.f971_f = true;
            if (_f2Var != null) {
                PtgInteractionPortraitActivity.this.onBackPressed();
            }
            _ja _jaVar = _fcVar.f972_g;
            if (_jaVar != null) {
                _jaVar.m812_c();
                _jaVar.f1469_c = null;
                _jaVar.f1470_d = null;
                _jaVar.f1481_o = null;
                _fcVar.f972_g = null;
            }
        } catch (Exception unused) {
        }
    }
}
