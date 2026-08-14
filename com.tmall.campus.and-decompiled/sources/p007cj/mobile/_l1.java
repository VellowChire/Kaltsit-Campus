package p007cj.mobile;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alipay.sdk.p048m.p087u.C3774b;
import p007cj.mobile.adsdk.lib.doodle.Doodle;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.dev.ScreenUtils;
import p007cj.mobile.p012fw.component.base.AdvertRatioLayout;
import p007cj.mobile.p012fw.component.video.PtgVideoView;
import p007cj.mobile.p012fw.component.videoplayer2.PtgCoreVideo;

/* JADX INFO: loaded from: classes.dex */
public final class _l1 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: _a */
    public int f1738_a;

    /* JADX INFO: renamed from: _b */
    public int f1739_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ PtgVideoView f1740_c;

    public _l1(PtgVideoView ptgVideoView) {
        this.f1740_c = ptgVideoView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        FrameLayout.LayoutParams layoutParams;
        int i9 = i3 - i;
        int i10 = i4 - i2;
        if ((i9 <= 0 || i10 <= 0 || i9 == this.f1738_a) && i10 == this.f1739_b) {
            return;
        }
        this.f1738_a = i9;
        this.f1739_b = i10;
        PtgVideoView ptgVideoView = this.f1740_c;
        C1522_f c1522_f = ptgVideoView.f2782_l;
        if (c1522_f == null) {
            return;
        }
        _i6 _i6VarM917_a = _lx.m917_a(c1522_f, i9, i10);
        ptgVideoView.f2790_t = _i6VarM917_a;
        if (_i6VarM917_a == null || (layoutParams = _i6VarM917_a.f1377_a) == null) {
            return;
        }
        ImageView imageView = ptgVideoView.f2777_g;
        if (imageView != null) {
            imageView.post(new _l4(ptgVideoView, layoutParams));
        }
        if (ptgVideoView.f2790_t.f1378_b) {
            if (TextUtils.isEmpty(ptgVideoView.f2782_l.m650_n())) {
                AdvertRatioLayout advertRatioLayout = ptgVideoView.f2776_f;
                ImageView imageView2 = ptgVideoView.f2777_g;
                if (advertRatioLayout != null && imageView2 != null) {
                    Drawable drawable = imageView2.getDrawable();
                    if (drawable instanceof BitmapDrawable) {
                        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                        Context context = imageView2.getContext();
                        if (bitmap != null) {
                            C1976_d.m1230_b(new _ab(context, bitmap, advertRatioLayout));
                        }
                    }
                }
            } else {
                _lv _lvVarLoad = Doodle.load(ptgVideoView.f2782_l.m650_n());
                _lvVarLoad.f1825_i = true;
                _lvVarLoad.f1824_h = false;
                _ax.m426_a(ptgVideoView.getContext(), _lvVarLoad.m911_a(C3774b.f5560a), ptgVideoView.f2776_f);
            }
        }
        PtgCoreVideo ptgCoreVideo = ptgVideoView.f2780_j;
        if (ptgCoreVideo != null) {
            ptgCoreVideo.setLayoutParams(layoutParams);
            ptgVideoView.f2780_j.setVisibility(0);
        }
        if (ptgVideoView.f2778_h != null) {
            int iMax = Math.max(ScreenUtils.dp2px(20.0f), Math.min(ScreenUtils.dp2px(50.0f), (int) (Math.min(i9, i10) * 0.35f)));
            ViewGroup.LayoutParams layoutParams2 = ptgVideoView.f2778_h.getLayoutParams();
            layoutParams2.width = iMax;
            layoutParams2.height = iMax;
            ptgVideoView.f2778_h.setLayoutParams(layoutParams2);
        }
        AdvertRatioLayout.InterfaceC2071_a interfaceC2071_a = ptgVideoView.f2791_u;
        if (interfaceC2071_a != null) {
            interfaceC2071_a.mo417_a(i9, i10);
        }
    }
}
