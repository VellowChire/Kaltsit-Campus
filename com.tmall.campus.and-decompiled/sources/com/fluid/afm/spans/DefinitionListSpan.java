package com.fluid.afm.spans;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import android.text.style.StyleSpan;

/* JADX INFO: loaded from: classes4.dex */
public class DefinitionListSpan implements LeadingMarginSpan {
    private static final int MARGIN = 24;

    public static class DescriptionSpan implements LeadingMarginSpan {
        private static final int DESCRIPTION_MARGIN = 48;

        @Override // android.text.style.LeadingMarginSpan
        public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        }

        @Override // android.text.style.LeadingMarginSpan
        public int getLeadingMargin(boolean z) {
            return 48;
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return 24;
    }

    public static class TermSpan extends StyleSpan {
        public TermSpan() {
            super(1);
        }
    }
}
