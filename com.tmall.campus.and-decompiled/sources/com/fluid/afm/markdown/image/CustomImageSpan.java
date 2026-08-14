package com.fluid.afm.markdown.image;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Spanned;

/* JADX INFO: loaded from: classes4.dex */
public class CustomImageSpan extends SuperscriptImageSpan {
    public CustomImageSpan(Drawable drawable) {
        super(drawable, 2);
    }

    @Override // com.fluid.afm.markdown.image.SuperscriptImageSpan, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        if (isSelf(i, i2, charSequence, this)) {
            super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
        }
    }

    private static boolean isSelf(int i, int i2, CharSequence charSequence, Object obj) {
        Spanned spanned = (Spanned) charSequence;
        return spanned.getSpanStart(obj) <= i && spanned.getSpanEnd(obj) >= i2 - 1;
    }
}
