package p007cj.mobile;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import p007cj.mobile.adsdk.lib.utils.dev.ScreenUtils;
import p007cj.mobile.p012fw.component.widgets.PtgShakeView;

/* JADX INFO: loaded from: classes.dex */
public final class _kl implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ int f1638_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ int f1639_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ PtgShakeView f1640_c;

    public _kl(PtgShakeView ptgShakeView, int i, int i2) {
        this.f1640_c = ptgShakeView;
        this.f1638_a = i;
        this.f1639_b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView;
        PtgShakeView ptgShakeView = this.f1640_c;
        if (ptgShakeView.f2889_a == null || ptgShakeView.f2890_b == null) {
            return;
        }
        int i = 0;
        int iDp2px = ScreenUtils.dp2px(ptgShakeView.f2893_e[0]);
        int iDp2px2 = ScreenUtils.dp2px(this.f1640_c.f2893_e[1]);
        PtgShakeView ptgShakeView2 = this.f1640_c;
        int i2 = this.f1638_a;
        int i3 = this.f1639_b;
        int iDp2px3 = ScreenUtils.dp2px(ptgShakeView2.f2894_f[0]);
        int iDp2px4 = ScreenUtils.dp2px(ptgShakeView2.f2894_f[1]);
        int iMax = Math.max(iDp2px, Math.min(iDp2px2, (int) (Math.min(i2, i3) * 0.38f)));
        ptgShakeView2.f2891_c = iMax;
        float f = iDp2px;
        float f2 = iDp2px3;
        float f3 = iDp2px2 - f;
        int i4 = (int) ((((iDp2px4 - f2) * (iMax - f)) / f3) + f2);
        ImageView imageView = ptgShakeView2.f2889_a;
        int i5 = ptgShakeView2.f2891_c;
        imageView.setLayoutParams(new LinearLayout.LayoutParams(i5, i5));
        ptgShakeView2.f2889_a.setPadding(i4, i4, i4, i4);
        PtgShakeView ptgShakeView3 = this.f1640_c;
        int iDp2px5 = ScreenUtils.dp2px(ptgShakeView3.f2895_g[0]);
        int iDp2px6 = ScreenUtils.dp2px(ptgShakeView3.f2895_g[1]);
        int iDp2px7 = ScreenUtils.dp2px(ptgShakeView3.f2896_h[0]);
        int iDp2px8 = ScreenUtils.dp2px(ptgShakeView3.f2896_h[1]);
        float f4 = iDp2px5;
        float f5 = (((iDp2px6 - f4) * (ptgShakeView3.f2891_c - f)) / f3) + f4;
        if (f5 > f4) {
            ptgShakeView3.f2890_b.setTextSize(1, ScreenUtils.px2dp(f5));
            float f6 = iDp2px7;
            ptgShakeView3.f2890_b.setPadding(0, (int) ((((iDp2px8 - f6) * (ptgShakeView3.f2891_c - f)) / f3) + f6), 0, 0);
            textView = ptgShakeView3.f2890_b;
        } else {
            textView = ptgShakeView3.f2890_b;
            i = 8;
        }
        textView.setVisibility(i);
        PtgShakeView ptgShakeView4 = this.f1640_c;
        _mr _mrVar = ptgShakeView4.f2892_d;
        if (_mrVar != null) {
            _mrVar.cancel();
            ptgShakeView4.f2892_d = null;
        }
        float f7 = ptgShakeView4.f2891_c / 2.0f;
        _mr _mrVar2 = new _mr(f7, f7);
        ptgShakeView4.f2892_d = _mrVar2;
        _mrVar2.setDuration(800L);
        ptgShakeView4.f2892_d.setRepeatMode(2);
        ptgShakeView4.f2892_d.setRepeatCount(-1);
        PtgShakeView ptgShakeView5 = this.f1640_c;
        ImageView imageView2 = ptgShakeView5.f2889_a;
        if (imageView2 == null || ptgShakeView5.f2892_d == null) {
            return;
        }
        imageView2.clearAnimation();
        ptgShakeView5.f2889_a.startAnimation(ptgShakeView5.f2892_d);
    }
}
