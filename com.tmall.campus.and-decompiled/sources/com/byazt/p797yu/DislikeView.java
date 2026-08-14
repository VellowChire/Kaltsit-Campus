package com.byazt.p797yu;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 1721})
public class DislikeView extends View {

    /* JADX INFO: renamed from: a */
    public int f50157a;

    /* JADX INFO: renamed from: dt */
    public Paint f50158dt;

    /* JADX INFO: renamed from: i */
    public Paint f50159i;

    /* JADX INFO: renamed from: mj */
    public Paint f50160mj;

    /* JADX INFO: renamed from: t */
    public final RectF f50161t;

    /* JADX INFO: renamed from: vf */
    public int f50162vf;

    /* JADX INFO: renamed from: w */
    public int f50163w;

    /* JADX INFO: renamed from: y */
    public int f50164y;

    public DislikeView(Context context) {
        super(context);
        this.f50161t = new RectF();
        m53602vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m53602vf() {
        Paint paint = new Paint();
        this.f50158dt = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f50160mj = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f50159i = paint3;
        paint3.setAntiAlias(true);
    }

    public void setRadius(int i) {
        this.f50163w = i;
    }

    public void setDislikeColor(int i) {
        this.f50160mj.setColor(i);
    }

    public void setDislikeWidth(int i) {
        this.f50160mj.setStrokeWidth(i);
    }

    public void setStrokeColor(int i) {
        this.f50158dt.setStyle(Paint.Style.STROKE);
        this.f50158dt.setColor(i);
    }

    public void setStrokeWidth(int i) {
        this.f50158dt.setStrokeWidth(i);
        this.f50164y = i;
    }

    public void setBgColor(int i) {
        this.f50159i.setStyle(Paint.Style.FILL);
        this.f50159i.setColor(i);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.f50161t;
        int i = this.f50163w;
        canvas.drawRoundRect(rectF, i, i, this.f50159i);
        RectF rectF2 = this.f50161t;
        int i2 = this.f50163w;
        canvas.drawRoundRect(rectF2, i2, i2, this.f50158dt);
        int i3 = this.f50162vf;
        int i4 = this.f50157a;
        canvas.drawLine(i3 * 0.3f, i4 * 0.3f, i3 * 0.7f, i4 * 0.7f, this.f50160mj);
        int i5 = this.f50162vf;
        int i6 = this.f50157a;
        canvas.drawLine(i5 * 0.7f, i6 * 0.3f, i5 * 0.3f, i6 * 0.7f, this.f50160mj);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f50162vf = i;
        this.f50157a = i2;
        RectF rectF = this.f50161t;
        int i5 = this.f50164y;
        rectF.set(i5, i5, i - i5, i2 - i5);
    }
}
