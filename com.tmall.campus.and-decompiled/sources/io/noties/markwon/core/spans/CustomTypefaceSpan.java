package io.noties.markwon.core.spans;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
public class CustomTypefaceSpan extends MetricAffectingSpan {
    private final boolean mergeStyles;
    private final Typeface typeface;

    @NonNull
    public static CustomTypefaceSpan create(@NonNull Typeface typeface) {
        return create(typeface, false);
    }

    @NonNull
    public static CustomTypefaceSpan create(@NonNull Typeface typeface, boolean z) {
        return new CustomTypefaceSpan(typeface, z);
    }

    @Deprecated
    public CustomTypefaceSpan(@NonNull Typeface typeface) {
        this(typeface, false);
    }

    public CustomTypefaceSpan(@NonNull Typeface typeface, boolean z) {
        this.typeface = typeface;
        this.mergeStyles = z;
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(@NonNull TextPaint textPaint) {
        updatePaint(textPaint);
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@NonNull TextPaint textPaint) {
        updatePaint(textPaint);
    }

    private void updatePaint(@NonNull TextPaint textPaint) {
        Typeface typeface = textPaint.getTypeface();
        if (!this.mergeStyles || typeface == null || typeface.getStyle() == 0) {
            textPaint.setTypeface(this.typeface);
        } else {
            textPaint.setTypeface(Typeface.create(this.typeface, typeface.getStyle() | this.typeface.getStyle()));
        }
    }
}
