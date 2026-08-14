package com.fluid.afm;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: loaded from: classes4.dex */
public class TableLineSpacingSpan implements LineHeightSpan {
    private final boolean header;
    private final int reducedLineHeight;

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
    }

    public TableLineSpacingSpan(boolean z, int i) {
        this.header = z;
        this.reducedLineHeight = i;
    }
}
