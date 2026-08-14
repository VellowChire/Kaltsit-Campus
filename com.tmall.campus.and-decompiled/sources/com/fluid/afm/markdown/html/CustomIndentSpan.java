package com.fluid.afm.markdown.html;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;

/* JADX INFO: loaded from: classes4.dex */
public class CustomIndentSpan implements LeadingMarginSpan {
    private final int firstLineIndent;
    private final int indent;

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }

    public CustomIndentSpan(int i) {
        this.indent = i;
        this.firstLineIndent = i;
    }

    public CustomIndentSpan(int i, int i2) {
        this.indent = i;
        this.firstLineIndent = i2;
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return z ? this.firstLineIndent : this.indent;
    }
}
