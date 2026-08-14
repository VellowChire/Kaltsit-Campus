package p007cj.mobile.p013jt.core.p014ui.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.material.badge.BadgeDrawable;
import p007cj.mobile.p013jt.common.utils.C2325j1;
import p007cj.mobile.p013jt.common.video.C2390k;
import p007cj.mobile.p013jt.core.JuTuiAssets;
import p007cj.mobile.p013jt.core.p014ui.gif.RunnableC2567k;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.c1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2579c1 extends AbstractC2603l {

    /* JADX INFO: renamed from: i */
    public RelativeLayout f4029i;

    /* JADX INFO: renamed from: j */
    public C2589g f4030j;

    public C2579c1(Context context) {
        super(context);
    }

    private int getBottomLogoHeight() {
        return 0;
    }

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2603l
    /* JADX INFO: renamed from: b */
    public final void mo1779b() {
        View view;
        setClipChildren(false);
        if (!TextUtils.isEmpty(this.f4091c)) {
            RunnableC2567k runnableC2567k = new RunnableC2567k(getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            runnableC2567k.setScaleType(ImageView.ScaleType.FIT_XY);
            runnableC2567k.setLayoutParams(layoutParams);
            addView(runnableC2567k);
            this.f4093e = runnableC2567k;
        }
        m1787a();
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setClipChildren(false);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, C2325j1.m1518a(getContext(), 70.0f));
        layoutParams2.gravity = 81;
        layoutParams2.leftMargin = C2325j1.m1518a(getContext(), 25.0f);
        layoutParams2.rightMargin = C2325j1.m1518a(getContext(), 25.0f);
        layoutParams2.bottomMargin = C2325j1.m1518a(getContext(), 77.5f) + getBottomLogoHeight();
        if (this.f4089a) {
            C2589g c2589g = new C2589g(getContext());
            this.f4030j = c2589g;
            relativeLayout.setBackground(c2589g);
            this.f4030j.start();
        } else {
            relativeLayout.setBackgroundResource(C1244R.drawable.jutui_region_bg_80);
        }
        TextView textView = new TextView(getContext());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(13);
        textView.setId(1002);
        textView.setLayoutParams(layoutParams3);
        textView.setText("点击查看详情");
        textView.setTextColor(-1);
        textView.setTextSize(2, 23.0f);
        textView.setGravity(17);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(C2325j1.m1518a(getContext(), 42.0f), -1);
        layoutParams4.addRule(1, 1002);
        layoutParams4.addRule(12);
        layoutParams4.leftMargin = C2325j1.m1518a(getContext(), 12.0f);
        if (this.f4089a) {
            C2610o0 c2610o0 = new C2610o0(getContext());
            c2610o0.setLayoutParams(layoutParams4);
            c2610o0.m1790a();
            view = c2610o0;
        } else {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageBitmap(JuTuiAssets.getAsset2Bitmap(getContext(), JuTuiAssets.IC_HAND));
            imageView.setLayoutParams(layoutParams4);
            view = imageView;
        }
        relativeLayout.addView(textView);
        relativeLayout.addView(view);
        addView(relativeLayout, layoutParams2);
        this.f4029i = relativeLayout;
        C2617s c2617s = new C2617s(getContext());
        this.f4096h = c2617s;
        c2617s.setTextColor(Color.parseColor("#FFFFFFFF"));
        this.f4096h.setTextSize(14.0f);
        this.f4096h.setBgColor(Color.parseColor("#80000000"));
        this.f4096h.setOnTouchListener(this.f4095g.f3664h);
        this.f4096h.setOnClickListener(new ViewOnClickListenerC2632z0(this));
        this.f4096h.setCountdownListener(new C2573a1(this));
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams5.gravity = BadgeDrawable.BOTTOM_END;
        layoutParams5.rightMargin = C2325j1.m1518a(getContext(), 20.0f);
        layoutParams5.bottomMargin = C2325j1.m1518a(getContext(), 20.0f) + getBottomLogoHeight();
        addView(this.f4096h, layoutParams5);
        C2574b c2574b = new C2574b();
        c2574b.f4019a = 31;
        c2574b.f4021c = null;
        View c2577c = new C2577c(getContext(), c2574b);
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) c2577c.getLayoutParams();
        layoutParams6.gravity = 80;
        layoutParams6.leftMargin = C2325j1.m1518a(getContext(), 20.0f);
        layoutParams6.bottomMargin = C2325j1.m1518a(getContext(), 20.0f) + getBottomLogoHeight();
        c2577c.setLayoutParams(layoutParams6);
        addView(c2577c);
        C2390k videoView = getVideoView();
        if (videoView != null) {
            videoView.m1590a(60, 0);
        }
    }

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2603l, p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a
    public View getHotRegionView() {
        return this.f4029i;
    }

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2603l, p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a
    public C2630y0 getShakeView() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2589g c2589g = this.f4030j;
        if (c2589g != null) {
            c2589g.stop();
        }
    }

    public C2579c1(Context context, C2576b1 c2576b1) {
        super(context, c2576b1);
    }
}
