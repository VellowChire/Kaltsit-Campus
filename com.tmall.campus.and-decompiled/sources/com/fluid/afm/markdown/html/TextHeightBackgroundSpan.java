package com.fluid.afm.markdown.html;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class TextHeightBackgroundSpan extends ReplacementSpan {
    private final int backgroundColor;

    public TextHeightBackgroundSpan(int i) {
        this.backgroundColor = i;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        return (int) paint.measureText(charSequence, i, i2);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
        int color = paint.getColor();
        Paint.Style style = paint.getStyle();
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f2 = i4;
        float f3 = fontMetrics.ascent + f2;
        float f4 = fontMetrics.descent + f2;
        paint.setColor(this.backgroundColor);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawRect(new RectF(f, f3, paint.measureText(charSequence, i, i2) + f, f4), paint);
        paint.setColor(color);
        paint.setStyle(style);
        canvas.drawText(charSequence, i, i2, f, f2, paint);
    }
}
