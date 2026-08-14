package p007cj.mobile;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile._ja;
import p007cj.mobile.adsdk.lib.interf.PtgInteractionAd;
import p007cj.mobile.adsdk.lib.model.AdSlot;

/* JADX INFO: loaded from: classes.dex */
public final class _fc {

    /* JADX INFO: renamed from: _c */
    public String f968_c;

    /* JADX INFO: renamed from: _d */
    public C1522_f f969_d;

    /* JADX INFO: renamed from: _e */
    public AdSlot f970_e;

    /* JADX INFO: renamed from: _f */
    public boolean f971_f;

    /* JADX INFO: renamed from: _g */
    public _ja f972_g;

    /* JADX INFO: renamed from: _h */
    public boolean f973_h;

    /* JADX INFO: renamed from: _k */
    public FrameLayout f976_k;

    /* JADX INFO: renamed from: _l */
    public _f5 f977_l;

    /* JADX INFO: renamed from: _m */
    public View f978_m;

    /* JADX INFO: renamed from: _a */
    public int f966_a = 0;

    /* JADX INFO: renamed from: _b */
    public int f967_b = 0;

    /* JADX INFO: renamed from: _i */
    public AtomicBoolean f974_i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _j */
    public final C1529_a f975_j = new C1529_a();

    /* JADX INFO: renamed from: cj.mobile._fc$_a */
    public class C1529_a implements _ja.InterfaceC1602_b {
        public C1529_a() {
        }

        @Override // p007cj.mobile._ja.InterfaceC1602_b
        /* JADX INFO: renamed from: _a */
        public final void mo663_a(View view, int i, _ob _obVar) {
            _fc.this.m662_a(view, i, _obVar, false);
        }

        @Override // p007cj.mobile._ja.InterfaceC1602_b
        /* JADX INFO: renamed from: _b */
        public final void mo665_b(View view, int i, _ob _obVar) {
            _fc _fcVar = _fc.this;
            _fcVar.m662_a(view, i, _obVar, true);
            _mt.m975_a(_fcVar.f978_m, view, (View) null);
        }

        @Override // p007cj.mobile._ja.InterfaceC1602_b
        /* JADX INFO: renamed from: _a */
        public final void mo664_a(boolean z) {
            _f5 _f5Var = _fc.this.f977_l;
            if (_f5Var != null) {
                _f5Var.setShakeLayoutVisible(z);
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m662_a(View view, int i, _ob _obVar, boolean z) {
        PtgInteractionAd.AdInteractionListener adInteractionListener;
        C1522_f c1522_f;
        if (view == null || this.f969_d == null) {
            return;
        }
        AdSlot adSlot = this.f970_e;
        if (adSlot != null) {
            adSlot.mo1123_e(i);
        }
        C1522_f c1522_f2 = this.f969_d;
        if (c1522_f2 != null) {
            c1522_f2.f913_v = _obVar;
        }
        this.f973_h = true;
        _de.m560_a(c1522_f2);
        boolean z2 = z && (c1522_f = this.f969_d) != null && c1522_f.m653_q();
        C1522_f c1522_f3 = this.f969_d;
        if (z2) {
            i = 0;
        }
        _mt.m977_a(view, c1522_f3, i);
        _fg _fgVarM667_a = _fg.m667_a();
        String str = this.f968_c;
        _fgVarM667_a.getClass();
        if (!TextUtils.isEmpty(str) && (adInteractionListener = _fgVarM667_a.f990_d.get(str)) != null) {
            adInteractionListener.onAdClicked();
        }
        _b3.m448_a(view.getContext(), this.f969_d, this.f970_e);
        _ja _jaVar = this.f972_g;
        if (_jaVar != null) {
            _kj.m844_a(_jaVar.f1476_j, _jaVar.f1478_l);
            this.f972_g.m812_c();
        }
    }
}
