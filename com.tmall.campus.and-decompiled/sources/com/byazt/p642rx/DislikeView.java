package com.byazt.p642rx;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.byazt.p283bm.InterfaceC7246dt;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1313, 1721})
public class DislikeView extends View {

    /* JADX INFO: renamed from: a */
    public int f44223a;

    /* JADX INFO: renamed from: dt */
    public RectF f44224dt;

    /* JADX INFO: renamed from: g */
    public int f44225g;

    /* JADX INFO: renamed from: i */
    public Paint f44226i;

    /* JADX INFO: renamed from: mj */
    public float f44227mj;

    /* JADX INFO: renamed from: t */
    public int f44228t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC7246dt f44229vf;

    /* JADX INFO: renamed from: w */
    public Paint f44230w;

    /* JADX INFO: renamed from: y */
    public Paint f44231y;

    public DislikeView(Context context) {
        super(context);
        m47329vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m47329vf() {
        Paint paint = new Paint();
        this.f44226i = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f44231y = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f44230w = paint3;
        paint3.setAntiAlias(true);
        setBackgroundColor(0);
    }

    public void setRadius(float f) {
        this.f44227mj = f;
    }

    public void setDislikeColor(int i) {
        this.f44231y.setColor(i);
    }

    public void setDislikeWidth(int i) {
        this.f44231y.setStrokeWidth(i);
    }

    public void setStrokeColor(int i) {
        this.f44226i.setStyle(Paint.Style.STROKE);
        this.f44226i.setColor(i);
    }

    public void setStrokeWidth(int i) {
        this.f44226i.setStrokeWidth(i);
        this.f44225g = i;
    }

    public void setBgColor(int i) {
        this.f44230w.setStyle(Paint.Style.FILL);
        this.f44230w.setColor(i);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        InterfaceC7246dt interfaceC7246dt = this.f44229vf;
        if (interfaceC7246dt != null) {
            int[] iArrMo29955vf = interfaceC7246dt.mo29955vf(i, i2);
            super.onMeasure(iArrMo29955vf[0], iArrMo29955vf[1]);
        } else {
            super.onMeasure(i, i2);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        InterfaceC7246dt interfaceC7246dt = this.f44229vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29950vf(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        setBackgroundColor(0);
        RectF rectF = this.f44224dt;
        float f = this.f44227mj;
        canvas.drawRoundRect(rectF, f, f, this.f44230w);
        RectF rectF2 = this.f44224dt;
        float f2 = this.f44227mj;
        canvas.drawRoundRect(rectF2, f2, f2, this.f44226i);
        int i = this.f44223a;
        int i2 = this.f44228t;
        canvas.drawLine(i * 0.3f, i2 * 0.3f, i * 0.7f, i2 * 0.7f, this.f44231y);
        int i3 = this.f44223a;
        int i4 = this.f44228t;
        canvas.drawLine(i3 * 0.7f, i4 * 0.3f, i3 * 0.3f, i4 * 0.7f, this.f44231y);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f44223a = i;
        this.f44228t = i2;
        int i5 = this.f44225g;
        this.f44224dt = new RectF(i5, i5, this.f44223a - i5, this.f44228t - i5);
        InterfaceC7246dt interfaceC7246dt = this.f44229vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29945a(i, i2, i3, i4);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47330vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        this.f44229vf = abstractViewOnTouchListenerC8137t;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC7246dt interfaceC7246dt = this.f44229vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29948i();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC7246dt interfaceC7246dt = this.f44229vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29956w();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        InterfaceC7246dt interfaceC7246dt = this.f44229vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29954vf(z);
        }
    }
}
