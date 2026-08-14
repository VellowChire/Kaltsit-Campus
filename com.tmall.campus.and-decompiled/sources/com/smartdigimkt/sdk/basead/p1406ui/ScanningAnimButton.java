package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import com.smartdigimkt.p1409t1.AbstractC18949b;
import com.smartdigimkt.p1409t1.C18950c;
import com.smartdigimkt.p1409t1.C18951d;
import com.smartdigimkt.p1409t1.C18953f;
import com.smartdigimkt.p1409t1.C18955h;
import com.smartdigimkt.p1409t1.C18956i;

/* JADX INFO: loaded from: classes6.dex */
public class ScanningAnimButton extends Button {

    /* JADX INFO: renamed from: a */
    public AbstractC18949b f69388a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f69389b;

    /* JADX INFO: renamed from: c */
    public int f69390c;

    public ScanningAnimButton(Context context) {
        this(context, null);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.f69390c;
        if (i != 0) {
            startAnimation(i);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAnimation();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        AbstractC18949b abstractC18949b = this.f69388a;
        if (abstractC18949b != null) {
            abstractC18949b.mo77585a(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        AbstractC18949b abstractC18949b = this.f69388a;
        if (abstractC18949b != null) {
            abstractC18949b.mo77584a(getWidth(), getHeight());
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        AbstractC18949b abstractC18949b = this.f69388a;
        if (abstractC18949b != null) {
            abstractC18949b.mo77584a(i, i2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            AbstractC18949b abstractC18949b = this.f69388a;
            if (abstractC18949b != null) {
                abstractC18949b.mo77583a();
                return;
            }
            return;
        }
        AbstractC18949b abstractC18949b2 = this.f69388a;
        if (abstractC18949b2 != null) {
            abstractC18949b2.pause();
        }
    }

    public void startAnimation(int i) {
        this.f69390c = i;
        if (this.f69389b) {
            return;
        }
        this.f69389b = true;
        AbstractC18949b abstractC18949b = this.f69388a;
        if (abstractC18949b != null) {
            abstractC18949b.stop();
        }
        AbstractC18949b c18955h = i != 2 ? i != 3 ? i != 4 ? i != 5 ? new C18955h(this) : new C18950c(this) : new C18951d(this) : new C18953f(this) : new C18956i(this);
        this.f69388a = c18955h;
        c18955h.start();
    }

    public void stopAnimation() {
        AbstractC18949b abstractC18949b = this.f69388a;
        if (abstractC18949b != null) {
            abstractC18949b.stop();
        }
        this.f69389b = false;
    }

    public ScanningAnimButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScanningAnimButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69390c = 0;
        setGravity(17);
    }
}
