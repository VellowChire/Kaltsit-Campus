package io.noties.markwon.core.spans;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.NonNull;
import com.fluid.afm.styles.BlockQuoteStyle;
import io.noties.markwon.core.MarkwonTheme;

/* JADX INFO: loaded from: classes8.dex */
public class BlockQuoteSpan implements LeadingMarginSpan {
    private int mBottomDistance;
    private int mLineColor;
    private int mLineCornerRadius;
    private int mLineWidth;
    private int mSpace;
    private final MarkwonTheme theme;
    private final Rect rect = ObjectsPool.rect();
    private final Paint paint = ObjectsPool.paint();

    public BlockQuoteSpan(@NonNull MarkwonTheme markwonTheme) {
        this.theme = markwonTheme;
        applyStyles();
    }

    private void applyStyles() {
        BlockQuoteStyle blockQuoteStyle = this.theme.blockQuoteStyle();
        this.mLineWidth = blockQuoteStyle.lineWidth();
        this.mSpace = blockQuoteStyle.lineMargin() + blockQuoteStyle.lineWidth() + blockQuoteStyle.leftMargin();
        this.mLineCornerRadius = blockQuoteStyle.lineCornerRadius();
        this.mLineColor = blockQuoteStyle.lineColor();
        this.mBottomDistance = blockQuoteStyle.bottomMargin();
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return this.mSpace;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        int i8 = this.mLineWidth;
        this.paint.set(paint);
        int i9 = this.mLineColor;
        if (i9 != 0) {
            this.paint.setColor(i9);
        } else {
            this.theme.applyBlockQuoteStyle(this.paint);
        }
        int iLeftMargin = this.theme.blockQuoteStyle().leftMargin() + i;
        int i10 = (i8 * i2) + iLeftMargin;
        int iMin = Math.min(iLeftMargin, i10);
        int iMax = Math.max(iLeftMargin, i10);
        if (selfEnd(i7, charSequence, this)) {
            this.rect.set(iMin, i3, iMax, Math.max((i5 - this.theme.getParagraphBreakHeight()) + this.mBottomDistance, i3));
        } else if (i5 > i3) {
            this.rect.set(iMin, i3, iMax, i5);
        }
        Spanned spanned = (Spanned) charSequence;
        int spanStart = spanned.getSpanStart(this);
        int spanEnd = spanned.getSpanEnd(this);
        boolean z2 = layout.getLineForOffset(i6) == layout.getLineForOffset(spanStart);
        boolean z3 = layout.getLineForOffset(i7) == layout.getLineForOffset(spanEnd);
        Rect rect = this.rect;
        RectF rectF = new RectF(rect.left, rect.top, rect.right, rect.bottom);
        this.paint.setAlpha(153);
        if (this.mLineCornerRadius > 0 && (z2 || z3)) {
            int iSave = canvas.save();
            if (z2) {
                canvas.clipRect(rectF);
                float f = rectF.left;
                float f2 = rectF.top;
                float f3 = rectF.right;
                float f4 = rectF.bottom;
                int i11 = this.mLineCornerRadius;
                canvas.drawRoundRect(f, f2, f3, f4 + i11, i11, i11, this.paint);
            } else {
                float f5 = rectF.bottom;
                float f6 = rectF.top;
                if (f5 < f6) {
                    rectF.set(rectF.left, f6, rectF.right, this.mLineCornerRadius + f6);
                }
                canvas.clipRect(rectF);
                float f7 = rectF.left;
                float f8 = rectF.top;
                int i12 = this.mLineCornerRadius;
                canvas.drawRoundRect(f7, f8 - i12, rectF.right, rectF.bottom, i12, i12, this.paint);
            }
            canvas.restoreToCount(iSave);
            return;
        }
        canvas.drawRect(rectF, this.paint);
    }

    private static boolean selfEnd(int i, CharSequence charSequence, Object obj) {
        int spanEnd = ((Spanned) charSequence).getSpanEnd(obj);
        return spanEnd == i || spanEnd == i - 1;
    }
}
