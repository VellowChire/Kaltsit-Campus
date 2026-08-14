package p007cj.mobile.p013jt.core.p014ui.widget;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import p007cj.mobile.p013jt.common.utils.C2325j1;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.JuTuiAssets;
import p007cj.mobile.p013jt.core.modle.C2458b0;
import p007cj.mobile.p013jt.core.modle.C2468g0;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.u */
/* JADX INFO: loaded from: classes.dex */
public final class C2621u extends AbstractC2595i {

    /* JADX INFO: renamed from: f */
    public RelativeLayout f4161f;

    /* JADX INFO: renamed from: g */
    public C2589g f4162g;

    public C2621u(Context context, C2468g0 c2468g0, JuTuiAdSlot juTuiAdSlot, C2458b0 c2458b0) {
        super(context, c2468g0, juTuiAdSlot, c2458b0);
    }

    private int getBottomLogoHeight() {
        return 0;
    }

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2595i
    /* JADX INFO: renamed from: c */
    public final void mo1784c() {
        View view;
        super.mo1784c();
        setClipChildren(false);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setClipChildren(false);
        relativeLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC2619t(this, relativeLayout));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C2325j1.m1518a(getContext(), 56.0f / this.f4076c.f4219a));
        layoutParams.gravity = 81;
        layoutParams.leftMargin = C2325j1.m1518a(getContext(), 13.0f / this.f4076c.f4219a);
        layoutParams.rightMargin = C2325j1.m1518a(getContext(), 13.0f / this.f4076c.f4219a);
        layoutParams.bottomMargin = C2325j1.m1518a(getContext(), 99.5f / this.f4076c.f4219a) + getBottomLogoHeight();
        TextView textView = new TextView(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        textView.setId(1002);
        textView.setLayoutParams(layoutParams2);
        textView.setText("点击查看详情");
        textView.setTextColor(-1);
        textView.setTextSize(2, 20.0f / this.f4076c.f4219a);
        textView.setGravity(17);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(C2325j1.m1518a(getContext(), 42.0f), -1);
        layoutParams3.addRule(1, 1002);
        layoutParams3.addRule(12);
        layoutParams3.leftMargin = C2325j1.m1518a(getContext(), 12.0f);
        if (this.f4074a) {
            C2610o0 c2610o0 = new C2610o0(getContext());
            c2610o0.setLayoutParams(layoutParams3);
            c2610o0.m1790a();
            view = c2610o0;
        } else {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageBitmap(JuTuiAssets.getAsset2Bitmap(getContext(), JuTuiAssets.IC_HAND));
            imageView.setLayoutParams(layoutParams3);
            view = imageView;
        }
        relativeLayout.addView(textView);
        relativeLayout.addView(view);
        addView(relativeLayout, layoutParams);
        this.f4161f = relativeLayout;
    }

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2595i, p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a
    public View getHotRegionView() {
        return this.f4161f;
    }

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2595i, p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a
    public C2630y0 getShakeView() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2589g c2589g = this.f4162g;
        if (c2589g != null) {
            c2589g.stop();
        }
    }
}
