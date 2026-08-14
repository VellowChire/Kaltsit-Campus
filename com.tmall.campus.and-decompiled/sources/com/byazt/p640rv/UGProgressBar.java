package com.byazt.p640rv;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byazt.p283bm.InterfaceC7246dt;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1309, 2191})
public class UGProgressBar extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public View f44212a;

    /* JADX INFO: renamed from: dt */
    public TextView f44213dt;

    /* JADX INFO: renamed from: i */
    public int f44214i;

    /* JADX INFO: renamed from: t */
    public View f44215t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC7246dt f44216vf;

    public UGProgressBar(Context context) {
        super(context);
        m47326vf(context);
    }

    /* JADX INFO: renamed from: vf */
    private void m47326vf(Context context) {
        this.f44212a = new View(context);
        this.f44215t = new View(context);
        addView(this.f44212a);
        addView(this.f44215t);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f44212a.getLayoutParams();
        layoutParams.width = 0;
        layoutParams.height = -1;
        layoutParams.gravity = 3;
        this.f44212a.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f44215t.getLayoutParams();
        layoutParams2.width = this.f44214i;
        layoutParams2.gravity = 5;
        this.f44215t.setLayoutParams(layoutParams2);
        TextView textView = new TextView(context);
        this.f44213dt = textView;
        textView.setTextColor(-1);
        this.f44213dt.setTextSize(16.0f);
        this.f44213dt.setGravity(17);
        addView(this.f44213dt);
    }

    public void setProgress(float f) {
        int width = getWidth();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f44212a.getLayoutParams();
        float f2 = width;
        float f3 = (f / 100.0f) * f2;
        layoutParams.width = (int) f3;
        this.f44212a.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f44215t.getLayoutParams();
        layoutParams2.width = (int) (f2 - f3);
        this.f44215t.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f44213dt.getLayoutParams();
        layoutParams3.width = width;
        layoutParams3.gravity = 17;
        requestLayout();
    }

    public void setText(String str) {
        this.f44213dt.setText(str);
    }

    public void setTextColor(int i) {
        this.f44213dt.setTextColor(i);
    }

    public void setProgressColor(int i) {
        this.f44212a.setBackgroundColor(i);
    }

    public void setProgressBgColor(int i) {
        this.f44215t.setBackgroundColor(i);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f44214i = i;
        InterfaceC7246dt interfaceC7246dt = this.f44216vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29945a(i, i2, i3, i4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        InterfaceC7246dt interfaceC7246dt = this.f44216vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29955vf(i, i2);
        }
        super.onMeasure(i, i2);
        this.f44214i = m47325vf(0, i);
    }

    /* JADX INFO: renamed from: vf */
    private int m47325vf(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        return mode == 1073741824 ? size : mode == Integer.MIN_VALUE ? Math.min(i, size) : i;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        InterfaceC7246dt interfaceC7246dt = this.f44216vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29950vf(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    /* JADX INFO: renamed from: vf */
    public void m47327vf(InterfaceC7246dt interfaceC7246dt) {
        this.f44216vf = interfaceC7246dt;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC7246dt interfaceC7246dt = this.f44216vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29948i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC7246dt interfaceC7246dt = this.f44216vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29956w();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        InterfaceC7246dt interfaceC7246dt = this.f44216vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29954vf(z);
        }
    }
}
