package com.byazt.p703uo;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 106, 1721})
public class DislikeView extends View {

    /* JADX INFO: renamed from: a */
    public int f46232a;

    /* JADX INFO: renamed from: dt */
    public Paint f46233dt;

    /* JADX INFO: renamed from: i */
    public Paint f46234i;

    /* JADX INFO: renamed from: mj */
    public Paint f46235mj;

    /* JADX INFO: renamed from: t */
    public RectF f46236t;

    /* JADX INFO: renamed from: vf */
    public int f46237vf;

    /* JADX INFO: renamed from: w */
    public int f46238w;

    /* JADX INFO: renamed from: y */
    public int f46239y;

    public void setRadius(int i) {
        this.f46238w = i;
    }

    public void setDislikeColor(int i) {
        this.f46235mj.setColor(i);
    }

    public void setDislikeWidth(int i) {
        this.f46235mj.setStrokeWidth(i);
    }

    public void setStrokeColor(int i) {
        this.f46233dt.setStyle(Paint.Style.STROKE);
        this.f46233dt.setColor(i);
    }

    public void setStrokeWidth(int i) {
        this.f46233dt.setStrokeWidth(i);
        this.f46239y = i;
    }

    public void setBgColor(int i) {
        this.f46234i.setStyle(Paint.Style.FILL);
        this.f46234i.setColor(i);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.f46236t;
        int i = this.f46238w;
        canvas.drawRoundRect(rectF, i, i, this.f46234i);
        RectF rectF2 = this.f46236t;
        int i2 = this.f46238w;
        canvas.drawRoundRect(rectF2, i2, i2, this.f46233dt);
        int i3 = this.f46237vf;
        int i4 = this.f46232a;
        canvas.drawLine(i3 * 0.3f, i4 * 0.3f, i3 * 0.7f, i4 * 0.7f, this.f46235mj);
        int i5 = this.f46237vf;
        int i6 = this.f46232a;
        canvas.drawLine(i5 * 0.7f, i6 * 0.3f, i5 * 0.3f, i6 * 0.7f, this.f46235mj);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f46237vf = i;
        this.f46232a = i2;
        int i5 = this.f46239y;
        this.f46236t = new RectF(i5, i5, this.f46237vf - i5, this.f46232a - i5);
    }
}
