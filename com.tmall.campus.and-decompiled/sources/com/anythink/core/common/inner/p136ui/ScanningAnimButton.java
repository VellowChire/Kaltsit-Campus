package com.anythink.core.common.inner.p136ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;

/* JADX INFO: loaded from: classes2.dex */
public class ScanningAnimButton extends Button {

    /* JADX INFO: renamed from: a */
    private volatile boolean f14309a;

    /* JADX INFO: renamed from: b */
    private int f14310b;

    /* JADX INFO: renamed from: b */
    private static void m11177b() {
    }

    /* JADX INFO: renamed from: c */
    private static void m11178c() {
    }

    public ScanningAnimButton(Context context) {
        this(context, null);
    }

    public ScanningAnimButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScanningAnimButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14310b = 0;
        setGravity(17);
    }

    /* JADX INFO: renamed from: a */
    private void m11176a() {
        setGravity(17);
    }

    public void startAnimation(int i) {
        this.f14310b = i;
        if (this.f14309a) {
            return;
        }
        this.f14309a = true;
    }

    public void stopAnimation() {
        this.f14309a = false;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.f14310b;
        if (i != 0) {
            startAnimation(i);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAnimation();
    }

    @Override // android.widget.TextView, android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }
}
