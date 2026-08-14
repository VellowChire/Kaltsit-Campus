package com.fluid.afm.markdown.image;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class SuperscriptImageSpan extends ImageSpan {
    public static final int ALIGN_CENTER = 2;
    public static final int ALIGN_TOP = 16;

    public SuperscriptImageSpan(@NonNull Drawable drawable) {
        super(drawable, 16);
    }

    public SuperscriptImageSpan(Drawable drawable, int i) {
        super(drawable, i);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float textSize;
        Drawable drawable = getDrawable();
        canvas.save();
        float f2 = i5 - drawable.getBounds().bottom;
        int i6 = ((ImageSpan) this).mVerticalAlignment;
        if (i6 == 1) {
            textSize = f2 - paint.getFontMetricsInt().descent;
        } else if (i6 == 2) {
            textSize = (i4 - (paint.getTextSize() * 0.8888889f)) - ((drawable.getBounds().height() - paint.getTextSize()) / 2.0f);
        } else {
            textSize = i6 == 0 ? i5 - drawable.getBounds().bottom : i3;
        }
        canvas.translate(f, textSize);
        drawable.draw(canvas);
        canvas.restore();
    }
}
