package com.byazt.p510lt;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.ScrollView;
import com.byazt.p283bm.InterfaceC7246dt;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1998, 1999})
public class UGScrollView extends ScrollView {

    /* JADX INFO: renamed from: vf */
    public InterfaceC7246dt f39264vf;

    public UGScrollView(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: vf */
    public void m41267vf(InterfaceC7246dt interfaceC7246dt) {
        this.f39264vf = interfaceC7246dt;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        InterfaceC7246dt interfaceC7246dt = this.f39264vf;
        if (interfaceC7246dt != null) {
            int[] iArrMo29955vf = interfaceC7246dt.mo29955vf(i, i2);
            super.onMeasure(iArrMo29955vf[0], iArrMo29955vf[1]);
        } else {
            super.onMeasure(i, i2);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        InterfaceC7246dt interfaceC7246dt = this.f39264vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29950vf(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC7246dt interfaceC7246dt = this.f39264vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29948i();
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC7246dt interfaceC7246dt = this.f39264vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29956w();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        InterfaceC7246dt interfaceC7246dt = this.f39264vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29954vf(z);
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        InterfaceC7246dt interfaceC7246dt = this.f39264vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29945a(i, i2, i3, i4);
        }
    }
}
