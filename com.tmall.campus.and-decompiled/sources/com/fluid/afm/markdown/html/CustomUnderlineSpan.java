package com.fluid.afm.markdown.html;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes4.dex */
public class CustomUnderlineSpan extends ReplacementSpan {
    public static final String TAG = "CustomUnderlineSpan";
    private final int color;
    private final float thickness;

    public CustomUnderlineSpan(int i, float f) {
        this.color = i;
        this.thickness = f;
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
        canvas.drawLine(f, f2, f + paint.measureText(charSequence, i, i2), f2, paint);
        paint.setColor(color);
        canvas.drawText(charSequence, i, i2, f, f2, paint);
    }
}
