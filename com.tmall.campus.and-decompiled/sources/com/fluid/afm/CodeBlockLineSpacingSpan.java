package com.fluid.afm;

import android.graphics.Paint;
import android.text.Spanned;

/* JADX INFO: loaded from: classes4.dex */
public class CodeBlockLineSpacingSpan extends TopSpacingSpan {
    private final int firstLastLineReducedHeight;
    private final int reducedLineHeight;

    public CodeBlockLineSpacingSpan(int i, int i2) {
        super(i);
        this.reducedLineHeight = i2;
        this.firstLastLineReducedHeight = (int) ((i2 - 0.5f) * 6.0f);
    }

    @Override // com.fluid.afm.TopSpacingSpan, android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        super.chooseHeight(charSequence, i, i2, i3, i4, fontMetricsInt);
        int i5 = fontMetricsInt.ascent;
        int i6 = this.reducedLineHeight;
        fontMetricsInt.ascent = i5 + (i6 / 2);
        fontMetricsInt.descent -= i6 / 2;
        if (selfStart(i, charSequence, this)) {
            int i7 = fontMetricsInt.top;
            int i8 = this.firstLastLineReducedHeight;
            fontMetricsInt.top = i7 + i8;
            fontMetricsInt.ascent += i8;
            return;
        }
        if (selfEnd(i, charSequence, this)) {
            int i9 = fontMetricsInt.bottom;
            int i10 = this.firstLastLineReducedHeight;
            fontMetricsInt.bottom = i9 - i10;
            fontMetricsInt.descent -= i10;
        }
    }

    private boolean selfEnd(int i, CharSequence charSequence, Object obj) {
        int spanEnd = ((Spanned) charSequence).getSpanEnd(obj);
        return spanEnd == i || spanEnd == i - 1;
    }
}
