package p007cj.mobile;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.LinearLayout;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile._np;
import p007cj.mobile.adsdk.lib.interf.PtgSplashAd;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.utils.C1973_a;

/* JADX INFO: loaded from: classes.dex */
public final class _o0 {

    /* JADX INFO: renamed from: _f */
    public boolean f2216_f;

    /* JADX INFO: renamed from: _j */
    public _nz f2220_j;

    /* JADX INFO: renamed from: _a */
    public boolean f2211_a = false;

    /* JADX INFO: renamed from: _b */
    public boolean f2212_b = false;

    /* JADX INFO: renamed from: _c */
    public boolean f2213_c = false;

    /* JADX INFO: renamed from: _d */
    public boolean f2214_d = false;

    /* JADX INFO: renamed from: _e */
    public int f2215_e = 0;

    /* JADX INFO: renamed from: _g */
    public boolean f2217_g = false;

    /* JADX INFO: renamed from: _h */
    public final AtomicBoolean f2218_h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _i */
    public final Handler f2219_i = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: _k */
    public final AtomicBoolean f2221_k = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _a */
    public static void m1010_a(_o0 _o0Var, _am _amVar, C1522_f c1522_f, String str, View view, int i, _ob _obVar, boolean z, boolean z2, InterfaceC1577_h interfaceC1577_h, LinearLayout linearLayout) {
        _np.C1681_d c1681_d;
        _np _npVar;
        AdSlot adSlot;
        C1522_f c1522_f2;
        _o0Var.getClass();
        if (_amVar == null || _amVar.mo406_b() || _amVar.mo405_a() || C1973_a.m1224_f()) {
            return;
        }
        if (z) {
            if (_o0Var.f2221_k.get()) {
                return;
            } else {
                _o0Var.f2221_k.set(true);
            }
        }
        _o0Var.f2218_h.set(true);
        _o0Var.f2216_f = false;
        _o0Var.f2214_d = false;
        _o0Var.f2212_b = false;
        if (linearLayout != null && linearLayout.getVisibility() == 0 && !_o0Var.f2217_g) {
            linearLayout.setVisibility(8);
        }
        _de.m560_a(c1522_f);
        _n8.m999_a(str);
        _nz _nzVar = _o0Var.f2220_j;
        if (_nzVar != null) {
            _o0Var.f2219_i.removeCallbacks(_nzVar);
        }
        _kj.m844_a(z, z2);
        if (view != null) {
            _ox.m1076_b(view);
        }
        if (interfaceC1577_h == null || (adSlot = (_npVar = _np.this).f2141_n) == null || (c1522_f2 = _npVar.f2140_m) == null || !c1522_f2.f869_A) {
            return;
        }
        adSlot.mo1123_e(i);
        C1522_f c1522_f3 = _np.this.f2140_m;
        c1522_f3.f913_v = _obVar;
        _mt.m977_a(view, c1522_f3, i);
        PtgSplashAd.AdInteractionListener adInteractionListener = _np.this.f2136_i;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClicked();
        }
        Context context = _np.this.getContext();
        _np _npVar2 = _np.this;
        _b3.m448_a(context, _npVar2.f2140_m, _npVar2.f2141_n);
    }

    /* JADX INFO: renamed from: _a */
    public final boolean m1011_a(C1587_i c1587_i) {
        return c1587_i != null && c1587_i.m769_d() && !this.f2218_h.get() && c1587_i.m768_c(true);
    }
}
