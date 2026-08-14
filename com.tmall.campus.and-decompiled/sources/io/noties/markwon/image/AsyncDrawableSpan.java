package io.noties.markwon.image;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Spanned;
import android.text.style.LineHeightSpan;
import android.text.style.ReplacementSpan;
import android.util.Log;
import android.widget.TextView;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fluid.afm.func.IImageClickCallback;
import com.fluid.afm.span.IClickableSpan;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.core.spans.TextViewSpan;
import io.noties.markwon.utils.SpanUtils;

/* JADX INFO: loaded from: classes8.dex */
public class AsyncDrawableSpan extends ReplacementSpan implements LineHeightSpan, IClickableSpan {
    public static final int ALIGN_BASELINE = 1;
    public static final int ALIGN_BOTTOM = 0;
    public static final int ALIGN_CENTER = 2;
    public static final int ALIGN_TEXT_BOTTOM = 3;
    public static final String TAG = "AsyncDrawableSpan";
    private final int alignment;
    private boolean clickable;
    private final AsyncDrawable drawable;
    private String imageDescription;
    private int mBottom;
    private IImageClickCallback mClickCallback;
    private int mTop;
    private final boolean replacementTextIsLink;
    private final MarkwonTheme theme;

    @Override // com.fluid.afm.span.IClickableSpan
    public String getLiteral() {
        return super.getLiteral();
    }

    public AsyncDrawableSpan(@NonNull MarkwonTheme markwonTheme, @NonNull AsyncDrawable asyncDrawable, int i, boolean z, IImageClickCallback iImageClickCallback) {
        this.clickable = true;
        this.theme = markwonTheme;
        this.drawable = asyncDrawable;
        this.alignment = i;
        this.replacementTextIsLink = z;
        this.mClickCallback = iImageClickCallback;
        Log.d(TAG, "this.replacementTextIsLink = " + z);
    }

    public AsyncDrawableSpan(@NonNull MarkwonTheme markwonTheme, @NonNull AsyncDrawable asyncDrawable, int i, boolean z, boolean z2) {
        this.theme = markwonTheme;
        this.drawable = asyncDrawable;
        this.alignment = i;
        this.replacementTextIsLink = z;
        this.clickable = z2;
        Log.d(TAG, "this.replacementTextIsLink = " + z);
    }

    @Override // com.fluid.afm.span.IClickableSpan
    public String getUrl() {
        AsyncDrawable asyncDrawable;
        return (!this.clickable || (asyncDrawable = this.drawable) == null) ? "" : asyncDrawable.getDestination();
    }

    @Override // com.fluid.afm.span.IClickableSpan
    public String getType() {
        return this.clickable ? "image" : "";
    }

    @Override // com.fluid.afm.span.IClickableSpan
    public int getTop() {
        return this.mTop;
    }

    @Override // com.fluid.afm.span.IClickableSpan
    public int getBottom() {
        return this.mBottom;
    }

    public void click() {
        IImageClickCallback iImageClickCallback;
        if (!this.clickable || (iImageClickCallback = this.mClickCallback) == null) {
            return;
        }
        iImageClickCallback.imageClicked(this.drawable.getDestination(), this.imageDescription);
    }

    public boolean isClickable() {
        return this.clickable;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, @IntRange(from = 0) int i, @IntRange(from = 0) int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        if (this.drawable.hasResult()) {
            Rect bounds = this.drawable.getBounds();
            if (fontMetricsInt != null) {
                int i3 = -bounds.bottom;
                fontMetricsInt.ascent = i3;
                fontMetricsInt.descent = 0;
                fontMetricsInt.top = i3;
                fontMetricsInt.bottom = 0;
            }
            return bounds.right;
        }
        if (this.replacementTextIsLink) {
            this.theme.applyLinkStyle(paint);
        }
        return (int) (paint.measureText(charSequence, i, i2) + 0.5f);
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        TextView textViewTextViewOf;
        if (fontMetricsInt != null && this.drawable.hasResult() && SpanUtils.isSelf(i, i2, charSequence, this)) {
            int iHeight = this.drawable.getBounds().height() + this.theme.getParagraphBreakHeight();
            if ((charSequence instanceof Spanned) && (textViewTextViewOf = TextViewSpan.textViewOf((Spanned) charSequence)) != null) {
                float lineSpacingMultiplier = textViewTextViewOf.getLineSpacingMultiplier();
                if (lineSpacingMultiplier > 0.0f) {
                    iHeight = (int) (iHeight / lineSpacingMultiplier);
                }
            }
            int i5 = fontMetricsInt.descent;
            int i6 = i5 - fontMetricsInt.ascent;
            if (i6 <= 0) {
                return;
            }
            int iRound = Math.round(i5 * ((iHeight * 1.0f) / i6));
            fontMetricsInt.descent = iRound;
            fontMetricsInt.ascent = iRound - iHeight;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, @IntRange(from = 0) int i, @IntRange(from = 0) int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
        this.drawable.initWithKnownDimensions(SpanUtils.width(canvas, charSequence), paint.getTextSize());
        AsyncDrawable asyncDrawable = this.drawable;
        if (asyncDrawable.hasResult()) {
            int iHeight = i5 - asyncDrawable.getBounds().bottom;
            int iSave = canvas.save();
            try {
                int i6 = this.alignment;
                if (2 == i6) {
                    iHeight = (i3 - (paint.getFontMetricsInt().bottom * 2)) + (((((paint.getFontMetricsInt().bottom * 4) + i5) - i3) - asyncDrawable.getBounds().height()) / 2);
                } else if (1 == i6) {
                    iHeight -= paint.getFontMetricsInt().bottom;
                } else if (3 == i6) {
                    iHeight = (iHeight - ((i5 - i3) - (paint.getFontMetricsInt().bottom - paint.getFontMetricsInt().top))) + 5;
                }
                canvas.translate(f, iHeight);
                asyncDrawable.draw(canvas);
                this.mTop = iHeight;
                this.mBottom = iHeight + asyncDrawable.getBounds().height();
                canvas.restoreToCount(iSave);
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        } else {
            float fTextCenterY = textCenterY(i3, i5, paint);
            if (this.replacementTextIsLink) {
                this.theme.applyLinkStyle(paint);
            }
            canvas.drawText(charSequence, i, i2, f, fTextCenterY, paint);
        }
        this.imageDescription = charSequence.subSequence(i, i2).toString();
    }

    @NonNull
    public AsyncDrawable getDrawable() {
        return this.drawable;
    }

    private static float textCenterY(int i, int i2, @NonNull Paint paint) {
        return (int) ((i + ((i2 - i) / 2)) - (((paint.descent() + paint.ascent()) / 2.0f) + 0.5f));
    }
}
