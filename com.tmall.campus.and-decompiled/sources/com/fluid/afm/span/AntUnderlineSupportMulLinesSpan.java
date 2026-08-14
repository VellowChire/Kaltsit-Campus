package com.fluid.afm.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes4.dex */
public class AntUnderlineSupportMulLinesSpan extends ReplacementSpan {
    private final int color;
    private final float thickness;

    public AntUnderlineSupportMulLinesSpan(int i, float f) {
        this.color = i;
        this.thickness = f;
    }

    public int getColor() {
        return this.color;
    }

    public float getThickness() {
        return this.thickness;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) paint.measureText(charSequence, i, i2);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int color = paint.getColor();
        paint.setColor(this.color);
        paint.setStrokeWidth(this.thickness);
        float f2 = i4;
        float textSize = f2 + (paint.getTextSize() * 0.11111111f);
        canvas.drawLine(f, textSize, f + paint.measureText(charSequence, i, i2), textSize, paint);
        paint.setColor(color);
        canvas.drawText(charSequence, i, i2, f, f2, paint);
    }
}
