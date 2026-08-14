package io.noties.markwon.utils;

import android.graphics.Canvas;
import android.text.Layout;
import android.text.Spanned;
import android.widget.TextView;
import androidx.annotation.NonNull;
import io.noties.markwon.core.spans.TextLayoutSpan;
import io.noties.markwon.core.spans.TextViewSpan;

/* JADX INFO: loaded from: classes8.dex */
public abstract class SpanUtils {
    public static int width(Canvas canvas, @NonNull CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            Layout layoutLayoutOf = TextLayoutSpan.layoutOf(spanned);
            if (layoutLayoutOf != null) {
                return layoutLayoutOf.getWidth();
            }
            TextView textViewTextViewOf = TextViewSpan.textViewOf(spanned);
            if (textViewTextViewOf != null) {
                return (textViewTextViewOf.getWidth() - textViewTextViewOf.getPaddingLeft()) - textViewTextViewOf.getPaddingRight();
            }
        }
        if (canvas != null) {
            return canvas.getWidth();
        }
        return 0;
    }

    public static boolean isSelfEnd(int i, CharSequence charSequence, Object obj) {
        int spanEnd = ((Spanned) charSequence).getSpanEnd(obj);
        return spanEnd == i || spanEnd == i - 1;
    }

    public static boolean isSelfStart(int i, CharSequence charSequence, Object obj) {
        return ((Spanned) charSequence).getSpanStart(obj) == i;
    }

    public static boolean isSelf(int i, int i2, CharSequence charSequence, Object obj) {
        Spanned spanned = (Spanned) charSequence;
        return spanned.getSpanStart(obj) <= i && spanned.getSpanEnd(obj) >= i2 - 1;
    }
}
