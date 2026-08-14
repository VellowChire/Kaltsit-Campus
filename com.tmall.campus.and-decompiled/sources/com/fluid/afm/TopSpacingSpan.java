package com.fluid.afm;

import android.graphics.Paint;
import android.text.Spanned;
import android.text.style.LineHeightSpan;

/* JADX INFO: loaded from: classes4.dex */
public class TopSpacingSpan implements LineHeightSpan {
    private final int height;

    public TopSpacingSpan(int i) {
        this.height = i;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        if (selfStart(i, charSequence, this)) {
            int i5 = fontMetricsInt.top;
            int i6 = this.height;
            fontMetricsInt.top = i5 - i6;
            fontMetricsInt.ascent -= i6;
        }
    }

    public boolean selfStart(int i, CharSequence charSequence, Object obj) {
        return ((Spanned) charSequence).getSpanStart(obj) == i;
    }
}
