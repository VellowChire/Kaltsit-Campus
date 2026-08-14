package com.fluid.afm.markdown.image;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fluid.afm.styles.FootnoteStyle;
import com.fluid.afm.utils.Utils;
import io.noties.markwon.utils.SpanUtils;

/* JADX INFO: loaded from: classes4.dex */
public class FootnoteSpan extends ReplacementSpan {
    private final String mIndexSequence;
    private final FootnoteStyle mStyle;
    private static final int SPACE = Utils.dpToPx(2.0f);
    private static final int SIZE = Utils.dpToPx(16.0f);

    public FootnoteSpan(String str, FootnoteStyle footnoteStyle) {
        this.mIndexSequence = str;
        this.mStyle = footnoteStyle;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        if (this.mStyle.style() != 1) {
            if (this.mStyle.size() > 0.0f) {
                float size = this.mStyle.size();
                int i3 = SPACE;
                return (int) (size + i3 + i3);
            }
            int i4 = SIZE;
            int i5 = SPACE;
            return i4 + i5 + i5;
        }
        float textSize = paint.getTextSize();
        boolean zIsFakeBoldText = paint.isFakeBoldText();
        paint.setTextSize(this.mStyle.fontSize());
        paint.setFakeBoldText(this.mStyle.isBold());
        float fMeasureText = paint.measureText(this.mIndexSequence);
        float size2 = this.mStyle.size();
        if (fMeasureText > SIZE) {
            int i6 = SPACE;
            size2 = i6 + fMeasureText + i6;
        }
        paint.setTextSize(textSize);
        paint.setFakeBoldText(zIsFakeBoldText);
        return (int) (size2 + 0.5f);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
        int i6;
        float f2;
        if (SpanUtils.isSelf(i, i2, charSequence, this)) {
            float textSize = paint.getTextSize();
            int color = paint.getColor();
            int iSave = canvas.save();
            boolean zIsFakeBoldText = paint.isFakeBoldText();
            if (this.mStyle.backgroundColor() != 0) {
                paint.setColor(this.mStyle.backgroundColor());
            }
            float size = this.mStyle.size() > 0.0f ? this.mStyle.size() : SIZE;
            float f3 = paint.getFontMetrics().descent - paint.getFontMetrics().ascent;
            float f4 = i4;
            float f5 = size / 2.0f;
            int i7 = SPACE;
            canvas.translate(f + i7, ((f4 - (f3 / 2.0f)) + (0.11111111f * f3)) - f5);
            if (this.mStyle.fontSize() > 0.0f) {
                paint.setTextSize(this.mStyle.fontSize());
            }
            float fMeasureText = paint.measureText(this.mIndexSequence);
            if (this.mStyle.style() == 1) {
                if (fMeasureText > size) {
                    size = fMeasureText + i7 + i7;
                }
                float f6 = size;
                i6 = i7;
                f2 = f4;
                canvas.drawRoundRect(0.0f, 0.0f, f6, f6, this.mStyle.radius(), this.mStyle.radius(), paint);
                size = f6;
            } else {
                i6 = i7;
                f2 = f4;
                canvas.drawCircle(f5, f5, f5, paint);
            }
            canvas.restoreToCount(iSave);
            if (this.mStyle.textColor() != 0) {
                paint.setColor(this.mStyle.textColor());
            } else {
                paint.setColor(color);
            }
            if (this.mStyle.isBold()) {
                paint.setFakeBoldText(true);
            }
            canvas.drawText(this.mIndexSequence, i6 + f + ((size - fMeasureText) / 2.0f), f2 - ((f3 - (paint.descent() - paint.ascent())) / 2.0f), paint);
            paint.setTextSize(textSize);
            paint.setColor(color);
            paint.setFakeBoldText(zIsFakeBoldText);
        }
    }
}
