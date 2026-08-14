package io.noties.markwon.ext.latex;

import android.graphics.Paint;
import android.graphics.Rect;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.image.AsyncDrawable;

/* JADX INFO: loaded from: classes8.dex */
class JLatexInlineAsyncDrawableSpan extends JLatexAsyncDrawableSpan {
    private final AsyncDrawable drawable;

    public JLatexInlineAsyncDrawableSpan(@NonNull MarkwonTheme markwonTheme, @NonNull JLatextAsyncDrawable jLatextAsyncDrawable, @ColorInt int i) {
        super(markwonTheme, jLatextAsyncDrawable, i);
        this.drawable = jLatextAsyncDrawable;
    }

    @Override // io.noties.markwon.image.AsyncDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, @IntRange(from = 0) int i, @IntRange(from = 0) int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        if (this.drawable.hasResult()) {
            Rect bounds = this.drawable.getBounds();
            if (fontMetricsInt != null) {
                int i3 = bounds.bottom / 2;
                int i4 = -i3;
                fontMetricsInt.ascent = i4;
                fontMetricsInt.descent = i3;
                fontMetricsInt.top = i4;
                fontMetricsInt.bottom = 0;
            }
            return bounds.right;
        }
        return (int) (paint.measureText(charSequence, i, i2) + 0.5f);
    }
}
