package com.fluid.afm.span;

import android.graphics.Paint;
import android.text.Spanned;
import android.text.style.LineHeightSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Px;

/* JADX INFO: loaded from: classes4.dex */
public class HeadingTopOrBottomSpacingSpan implements LineHeightSpan {
    private int spacing;

    @NonNull
    public static HeadingTopOrBottomSpacingSpan create(@Px int i) {
        return new HeadingTopOrBottomSpacingSpan(i);
    }

    public HeadingTopOrBottomSpacingSpan(@Px int i) {
        this.spacing = i;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5;
        int i6;
        if (!selfEnd(i2, charSequence, this) || (i6 = (i5 = fontMetricsInt.descent) - fontMetricsInt.ascent) <= 0) {
            return;
        }
        int iRound = Math.round(i5 * ((this.spacing * 1.0f) / i6));
        fontMetricsInt.descent = iRound;
        fontMetricsInt.ascent = iRound - this.spacing;
    }

    private static boolean selfEnd(int i, CharSequence charSequence, Object obj) {
        int spanEnd = ((Spanned) charSequence).getSpanEnd(obj);
        return spanEnd == i || spanEnd == i - 1;
    }
}
