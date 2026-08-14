package p007cj.mobile.p013jt.core.p014ui.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import p007cj.mobile.p013jt.common.utils.C2325j1;
import p007cj.mobile.p013jt.common.video.C2390k;
import p007cj.mobile.p013jt.core.p014ui.gif.RunnableC2567k;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.h1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2594h1 extends AbstractC2603l {

    /* JADX INFO: renamed from: i */
    public C2630y0 f4073i;

    public C2594h1(Context context) {
        super(context);
    }

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2603l
    /* JADX INFO: renamed from: b */
    public final void mo1779b() {
        int identifier;
        int identifier2;
        int dimensionPixelSize = 0;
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
        C2630y0 c2630y0 = new C2630y0(getContext());
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C2325j1.m1518a(getContext(), 110.0f), C2325j1.m1518a(getContext(), 110.0f));
        layoutParams2.gravity = 81;
        layoutParams2.bottomMargin = C2325j1.m1518a(getContext(), 82.0f);
        c2630y0.setLayoutParams(layoutParams2);
        addView(c2630y0);
        if (this.f4089a) {
            c2630y0.m1804c();
        }
        this.f4073i = c2630y0;
        C2574b c2574b = new C2574b();
        c2574b.f4019a = 31;
        c2574b.f4021c = null;
        View c2577c = new C2577c(getContext(), c2574b);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) c2577c.getLayoutParams();
        layoutParams3.leftMargin = C2325j1.m1518a(getContext(), 20.0f);
        int iM1518a = C2325j1.m1518a(getContext(), 11.0f);
        Context context = getContext();
        layoutParams3.topMargin = ((context != null && (identifier2 = context.getResources().getIdentifier("status_bar_height", "dimen", "android")) > 0) ? context.getResources().getDimensionPixelSize(identifier2) : 0) + iM1518a;
        c2577c.setLayoutParams(layoutParams3);
        addView(c2577c);
        C2617s c2617s = new C2617s(getContext());
        this.f4096h = c2617s;
        c2617s.setTextColor(Color.parseColor("#FFFFFFFF"));
        this.f4096h.setTextSize(14.0f);
        this.f4096h.setBgColor(Color.parseColor("#80000000"));
        this.f4096h.setOnTouchListener(this.f4095g.f3664h);
        this.f4096h.setOnClickListener(new ViewOnClickListenerC2585e1(this));
        this.f4096h.setCountdownListener(new C2588f1(this));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 5;
        layoutParams4.rightMargin = C2325j1.m1518a(getContext(), 20.0f);
        int iM1518a2 = C2325j1.m1518a(getContext(), 11.0f);
        Context context2 = getContext();
        if (context2 != null && (identifier = context2.getResources().getIdentifier("status_bar_height", "dimen", "android")) > 0) {
            dimensionPixelSize = context2.getResources().getDimensionPixelSize(identifier);
        }
        layoutParams4.topMargin = dimensionPixelSize + iM1518a2;
        addView(this.f4096h, layoutParams4);
        C2390k videoView = getVideoView();
        if (videoView != null) {
            this.f4096h.post(new RunnableC2582d1(this, videoView));
        }
    }

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2603l, p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a
    public View getHotRegionView() {
        return null;
    }

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2603l, p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a
    public C2630y0 getShakeView() {
        return this.f4073i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2630y0 c2630y0 = this.f4073i;
        if (c2630y0 == null || !this.f4089a) {
            return;
        }
        c2630y0.m1804c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2630y0 c2630y0 = this.f4073i;
        if (c2630y0 == null || !this.f4089a) {
            return;
        }
        c2630y0.m1802a();
    }

    public C2594h1(Context context, C2591g1 c2591g1) {
        super(context, c2591g1);
    }
}
