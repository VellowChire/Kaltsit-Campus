package com.fluid.afm.markdown.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.core.MarkwonTheme;

/* JADX INFO: loaded from: classes4.dex */
public class RoundedBackgroundSpan extends ReplacementSpan {
    private float cornerRadius;
    private final int paddingH;
    private final int paddingV;
    private final MarkwonTheme theme;
    private final Typeface typeface;

    public RoundedBackgroundSpan(MarkwonTheme markwonTheme, float f) {
        this.theme = markwonTheme;
        this.cornerRadius = f;
        this.cornerRadius = markwonTheme.codeStyle().inlineBackgroundRadius();
        this.paddingV = markwonTheme.codeStyle().inlinePaddingVertical();
        this.paddingH = markwonTheme.codeStyle().inlinePaddingHorizontal();
        this.typeface = markwonTheme.codeStyle().codeTypeface();
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        float fMeasureText = paint.measureText(charSequence, i, i2);
        int i3 = this.paddingH;
        return (int) (fMeasureText + i3 + i3);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
        if (isSelf(i, i2, charSequence, this)) {
            int color = paint.getColor();
            float textSize = paint.getTextSize();
            Typeface typeface = paint.getTypeface();
            this.theme.applyInlineCodeBackgroundColor(paint);
            paint.setAntiAlias(true);
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            float f2 = i4;
            float f3 = fontMetrics.ascent + f2;
            int i6 = this.paddingV;
            float f4 = fontMetrics.descent + f2 + i6;
            float fMeasureTextWidth = measureTextWidth(paint, charSequence, i, i2) + f;
            int i7 = this.paddingH;
            RectF rectF = new RectF(f, f3 - i6, fMeasureTextWidth + i7 + i7, f4);
            float f5 = this.cornerRadius;
            canvas.drawRoundRect(rectF, f5, f5, paint);
            Typeface typeface2 = this.typeface;
            if (typeface2 != null) {
                paint.setTypeface(typeface2);
            }
            paint.setColor(this.theme.getInlineCodeTextColor());
            canvas.drawText(charSequence, i, i2, this.paddingH + f, f2, paint);
            paint.setColor(color);
            paint.setTextSize(textSize);
            paint.setTypeface(typeface);
        }
    }

    private static boolean isSelf(int i, int i2, CharSequence charSequence, Object obj) {
        Spanned spanned = (Spanned) charSequence;
        return spanned.getSpanStart(obj) <= i && spanned.getSpanEnd(obj) >= i2 - 1;
    }

    private float measureTextWidth(Paint paint, CharSequence charSequence, int i, int i2) {
        return paint.measureText(charSequence, i, i2);
    }
}
