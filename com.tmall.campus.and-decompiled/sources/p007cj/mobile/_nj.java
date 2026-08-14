package p007cj.mobile;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.TextUtil;
import p007cj.mobile.p012fw.component.widgets.PtgShakeView;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _nj extends _an {

    /* JADX INFO: renamed from: _f */
    public FrameLayout f2116_f;

    /* JADX INFO: renamed from: _g */
    public ImageView f2117_g;

    /* JADX INFO: renamed from: _h */
    public LinearLayout f2118_h;

    /* JADX INFO: renamed from: _i */
    public PtgShakeView f2119_i;

    /* JADX INFO: renamed from: _j */
    public TextView f2120_j;

    public _nj(Context context) {
        super(context);
    }

    @Override // p007cj.mobile._an
    /* JADX INFO: renamed from: _a */
    public final void mo407_a(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C1244R.layout.fw_splash_image_layout, (ViewGroup) null);
        this.f277_a = viewInflate;
        this.f2116_f = (FrameLayout) viewInflate.findViewById(C1244R.id.ptgAdvertLayout);
        this.f2117_g = (ImageView) this.f277_a.findViewById(C1244R.id.ptgSplashIv);
        this.f2120_j = (TextView) this.f277_a.findViewById(C1244R.id.ptgSplashHotArea);
        this.f2118_h = (LinearLayout) this.f277_a.findViewById(C1244R.id.ptgSplashShakeLayout);
        this.f2119_i = (PtgShakeView) this.f277_a.findViewById(C1244R.id.ptgSplashShakeIv);
        _db.m558_a(this.f2120_j);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.f277_a, layoutParams);
        setGravity(17);
    }

    @Override // p007cj.mobile._an
    /* JADX INFO: renamed from: _c */
    public final void mo408_c() {
        super.mo408_c();
        PtgShakeView ptgShakeView = this.f2119_i;
        if (ptgShakeView != null) {
            ImageView imageView = ptgShakeView.f2889_a;
            if (imageView != null) {
                imageView.clearAnimation();
            }
            _mr _mrVar = ptgShakeView.f2892_d;
            if (_mrVar != null) {
                _mrVar.cancel();
                ptgShakeView.f2892_d = null;
            }
        }
    }

    @Override // p007cj.mobile._an
    public void setAd(C1522_f c1522_f) {
        String str = c1522_f.m642_f() != null ? c1522_f.m642_f().f1547_a : "";
        _ni _niVar = new _ni(this, c1522_f);
        AtomicBoolean atomicBoolean = _ev.f853_a;
        if (TextUtil.isEmpty(str)) {
            return;
        }
        C1976_d.m1230_b(new _ex(str, _niVar));
    }
}
