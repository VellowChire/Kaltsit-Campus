package p007cj.mobile.p013jt.core.p014ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import p007cj.mobile.p013jt.common.utils.C2325j1;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.modle.C2458b0;
import p007cj.mobile.p013jt.core.modle.C2468g0;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.v */
/* JADX INFO: loaded from: classes.dex */
public final class C2623v extends AbstractC2595i {

    /* JADX INFO: renamed from: f */
    public C2630y0 f4167f;

    /* JADX INFO: renamed from: g */
    public float f4168g;

    /* JADX INFO: renamed from: h */
    public float f4169h;

    public C2623v(Context context, C2468g0 c2468g0, JuTuiAdSlot juTuiAdSlot, C2458b0 c2458b0) {
        super(context, c2468g0, juTuiAdSlot, c2458b0);
    }

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2595i
    /* JADX INFO: renamed from: c */
    public final void mo1784c() {
        float f;
        int i;
        super.mo1784c();
        setClipChildren(false);
        C2468g0 c2468g0 = this.f4075b;
        int i2 = c2468g0.f3685b.f3641b;
        if (i2 == 2) {
            int i3 = c2468g0.f3686c.f3761j;
            f = (i3 != 8 && (i3 == 9 || i3 == 10)) ? 131.0f : 151.0f;
        } else {
            f = 0.0f;
        }
        this.f4168g = f;
        this.f4169h = (i2 == 2 && (i = c2468g0.f3686c.f3761j) != 8 && (i == 9 || i == 10)) ? 110.0f : 90.0f;
        C2628x0 c2628x0 = new C2628x0();
        c2628x0.f4173a = 30.68f;
        c2628x0.f4174b = 12.0f;
        C2630y0 c2630y0 = new C2630y0(getContext(), (AttributeSet) null, false);
        c2630y0.f4180e = c2628x0.f4173a;
        c2630y0.f4181f = c2628x0.f4174b;
        c2630y0.m1803b();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C2325j1.m1518a(getContext(), this.f4169h), C2325j1.m1518a(getContext(), this.f4169h));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = C2325j1.m1518a(getContext(), this.f4168g);
        c2630y0.setLayoutParams(layoutParams);
        addView(c2630y0);
        c2630y0.m1804c();
        this.f4167f = c2630y0;
    }

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2595i, p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a
    public View getHotRegionView() {
        return null;
    }

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2595i, p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a
    public C2630y0 getShakeView() {
        return this.f4167f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2630y0 c2630y0 = this.f4167f;
        if (c2630y0 != null) {
            c2630y0.m1804c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2630y0 c2630y0 = this.f4167f;
        if (c2630y0 != null) {
            c2630y0.m1802a();
        }
    }
}
