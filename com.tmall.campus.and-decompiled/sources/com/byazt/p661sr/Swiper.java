package com.byazt.p661sr;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.byazt.p283bm.InterfaceC7246dt;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 864, 1543})
public class Swiper extends BaseSwiper<AbstractViewOnTouchListenerC8137t> {

    /* JADX INFO: renamed from: dt */
    public InterfaceC7246dt f45000dt;

    public Swiper(Context context) {
        super(context);
    }

    @Override // com.byazt.p661sr.BaseSwiper
    /* JADX INFO: renamed from: z */
    public View mo47135z(int i) {
        return ((AbstractViewOnTouchListenerC8137t) this.f44989vf.get(i)).m36677g();
    }

    /* JADX INFO: renamed from: vf */
    public void m48292vf(InterfaceC7246dt interfaceC7246dt) {
        this.f45000dt = interfaceC7246dt;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        InterfaceC7246dt interfaceC7246dt = this.f45000dt;
        if (interfaceC7246dt != null) {
            int[] iArrMo29955vf = interfaceC7246dt.mo29955vf(i, i2);
            super.onMeasure(iArrMo29955vf[0], iArrMo29955vf[1]);
        } else {
            super.onMeasure(i, i2);
        }
        InterfaceC7246dt interfaceC7246dt2 = this.f45000dt;
        if (interfaceC7246dt2 != null) {
            interfaceC7246dt2.mo29949t();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        InterfaceC7246dt interfaceC7246dt = this.f45000dt;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29947dt();
        }
        super.onLayout(z, i, i2, i3, i4);
        InterfaceC7246dt interfaceC7246dt2 = this.f45000dt;
        if (interfaceC7246dt2 != null) {
            interfaceC7246dt2.mo29950vf(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC7246dt interfaceC7246dt = this.f45000dt;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29948i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC7246dt interfaceC7246dt = this.f45000dt;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29956w();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        InterfaceC7246dt interfaceC7246dt = this.f45000dt;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29945a(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        InterfaceC7246dt interfaceC7246dt = this.f45000dt;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29954vf(z);
        }
    }
}
