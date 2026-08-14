package p007cj.mobile;

import android.widget.ImageView;
import com.alipay.sdk.p048m.p087u.C3774b;
import p007cj.mobile.adsdk.lib.doodle.Doodle;
import p007cj.mobile.p012fw.component.base.AdvertRatioLayout;
import p007cj.mobile.p012fw.component.video.PtgVideoView;
import p007cj.mobile.p012fw.component.widgets.PtgShakeView;

/* JADX INFO: loaded from: classes.dex */
public final class _ar implements AdvertRatioLayout.InterfaceC2071_a {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ C1522_f f306_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ ImageView f307_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ String f308_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ int f309_d;

    /* JADX INFO: renamed from: _e */
    public final /* synthetic */ int f310_e;

    /* JADX INFO: renamed from: _f */
    public final /* synthetic */ AdvertRatioLayout f311_f;

    /* JADX INFO: renamed from: _g */
    public final /* synthetic */ _d0 f312_g;

    /* JADX INFO: renamed from: _h */
    public final /* synthetic */ _aq f313_h;

    public _ar(_aq _aqVar, C1522_f c1522_f, ImageView imageView, String str, int i, int i2, AdvertRatioLayout advertRatioLayout, _d0 _d0Var) {
        this.f313_h = _aqVar;
        this.f306_a = c1522_f;
        this.f307_b = imageView;
        this.f308_c = str;
        this.f309_d = i;
        this.f310_e = i2;
        this.f311_f = advertRatioLayout;
        this.f312_g = _d0Var;
    }

    @Override // p007cj.mobile.p012fw.component.base.AdvertRatioLayout.InterfaceC2071_a
    /* JADX INFO: renamed from: _a */
    public final void mo417_a(int i, int i2) {
        ImageView imageView;
        _aq _aqVar;
        PtgVideoView ptgVideoView;
        this.f313_h.f297_n = _lx.m917_a(this.f306_a, i, i2);
        _i6 _i6Var = this.f313_h.f297_n;
        if (_i6Var != null) {
            ImageView imageView2 = this.f307_b;
            if (imageView2 != null) {
                imageView2.setLayoutParams(_i6Var.f1377_a);
            }
            if (this.f306_a.m656_t() && (ptgVideoView = (_aqVar = this.f313_h).f293_j) != null) {
                ptgVideoView.setVideoLayoutParams(_aqVar.f297_n.f1377_a);
                this.f313_h.f293_j.setVisibility(0);
            }
            if (this.f313_h.f297_n.f1378_b) {
                _lv _lvVarLoad = Doodle.load(this.f308_c);
                int i3 = this.f309_d;
                int i4 = this.f310_e;
                _lvVarLoad.f1820_d = i3;
                _lvVarLoad.f1821_e = i4;
                _lvVarLoad.f1825_i = true;
                _lvVarLoad.f1824_h = false;
                _ax.m426_a(this.f313_h.getContext(), _lvVarLoad.m911_a(C3774b.f5560a), this.f311_f);
            }
            PtgShakeView ptgShakeView = this.f313_h.f295_l;
            if (ptgShakeView == null || this.f312_g == null || (imageView = ptgShakeView.f2889_a) == null) {
                return;
            }
            imageView.post(new _kl(ptgShakeView, i, i2));
        }
    }
}
