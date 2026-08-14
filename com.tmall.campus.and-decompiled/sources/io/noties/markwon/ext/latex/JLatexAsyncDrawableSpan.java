package io.noties.markwon.ext.latex;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.image.AsyncDrawable;
import io.noties.markwon.image.AsyncDrawableSpan;
import ru.noties.jlatexmath.JLatexMathDrawable;
import ru.noties.jlatexmath.awt.Color;

/* JADX INFO: loaded from: classes8.dex */
public class JLatexAsyncDrawableSpan extends AsyncDrawableSpan {
    private boolean appliedTextColor;
    private final int color;
    private final JLatextAsyncDrawable drawable;

    public JLatexAsyncDrawableSpan(@NonNull MarkwonTheme markwonTheme, @NonNull JLatextAsyncDrawable jLatextAsyncDrawable, @ColorInt int i) {
        super(markwonTheme, (AsyncDrawable) jLatextAsyncDrawable, 2, false, false);
        this.drawable = jLatextAsyncDrawable;
        this.color = i;
        this.appliedTextColor = i != 0;
    }

    @Override // io.noties.markwon.image.AsyncDrawableSpan, android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
        if (!this.appliedTextColor && this.drawable.hasResult()) {
            Drawable result = this.drawable.getResult();
            if (result instanceof JLatexMathDrawable) {
                ((JLatexMathDrawable) result).icon().setForeground(new Color(paint.getColor()));
                this.appliedTextColor = true;
            }
        }
        super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
    }

    @NonNull
    public JLatextAsyncDrawable drawable() {
        return this.drawable;
    }

    @ColorInt
    public int color() {
        return this.color;
    }
}
