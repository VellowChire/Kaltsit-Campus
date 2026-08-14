package io.noties.markwon.core.spans;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.NonNull;
import com.fluid.afm.utils.MDLogger;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.utils.LeadingMarginUtils;
import io.noties.markwon.utils.SpanUtils;

/* JADX INFO: loaded from: classes8.dex */
public class CodeBlockSpan extends MetricAffectingSpan implements LeadingMarginSpan {
    private static final String TAG = "MYA_CodeBlockSpan";
    private BulletListItemSpan bulletListItemSpan;
    private OrderedListItemSpan orderedListItemSpan;
    private final int radius;
    private final MarkwonTheme theme;
    private final Rect rect = ObjectsPool.rect();
    private final Paint paint = ObjectsPool.paint();
    private int leftOffset = 0;

    public CodeBlockSpan(@NonNull MarkwonTheme markwonTheme) {
        this.theme = markwonTheme;
        this.radius = markwonTheme.getCodeBackgroundRadius();
    }

    public void setListItemSpan(BulletListItemSpan bulletListItemSpan, OrderedListItemSpan orderedListItemSpan) {
        this.bulletListItemSpan = bulletListItemSpan;
        this.orderedListItemSpan = orderedListItemSpan;
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        apply(textPaint);
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        apply(textPaint);
    }

    private void apply(TextPaint textPaint) {
        this.theme.applyCodeBlockTextStyle(textPaint);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        BulletListItemSpan bulletListItemSpan = this.bulletListItemSpan;
        if (bulletListItemSpan != null) {
            this.leftOffset = bulletListItemSpan.getLeadingMarginIfUsed();
        } else {
            OrderedListItemSpan orderedListItemSpan = this.orderedListItemSpan;
            if (orderedListItemSpan != null) {
                this.leftOffset = orderedListItemSpan.getLeadingMarginIfUsed();
            }
        }
        if (this.leftOffset != 0) {
            MDLogger.m55712d(TAG, "getLeadingMargin leftOffset=" + this.leftOffset + ",bulletListItemSpan=" + this.bulletListItemSpan + ",orderedListItemSpan=" + this.orderedListItemSpan);
        }
        return this.theme.codeStyle().blockLeading() - this.leftOffset;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        int width;
        int width2;
        int i8 = i5;
        if (SpanUtils.isSelf(i6, i7, charSequence, this)) {
            Paint paint2 = this.paint;
            Paint.Style style = Paint.Style.FILL;
            paint2.setStyle(style);
            this.paint.setColor(this.theme.getCodeBlockBackgroundColor(paint));
            if (i2 > 0) {
                width2 = layout.getWidth();
                width = 0;
            } else {
                width = i - layout.getWidth();
                width2 = i;
            }
            int iMax = Math.max(0, width - this.leftOffset);
            boolean zSelfEnd = selfEnd(i7, charSequence, this);
            boolean zSelfStart = LeadingMarginUtils.selfStart(i6, charSequence, this);
            if (zSelfEnd) {
                Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                int i9 = fontMetricsInt.bottom - fontMetricsInt.top;
                int i10 = i8 - i3;
                if (i10 < i9) {
                    int i11 = (i9 - (i10 / 2)) + i8;
                    MDLogger.m55712d(TAG, "drawLeadingMargin bottom=" + i11 + ", fontHeight=" + i9 + ", lineHeight=" + i10);
                    i8 = i11;
                }
                i8 -= i10 / 2;
                drawRectWithBottomRound(canvas, this.paint, iMax, i3, width2, i8, this.radius);
            } else if (zSelfStart) {
                if (this.theme.codeStyle().isShowTitle()) {
                    this.rect.set(iMax, MarkwonTheme.CODE_BLOCK_HEADER_HEIGHT + i3, width2, i8);
                    canvas.drawRect(this.rect, this.paint);
                } else {
                    drawRectWithTopRound(canvas, this.paint, iMax, i3, width2, i8, this.radius);
                }
            } else {
                this.rect.set(iMax, i3, width2, i8);
                canvas.drawRect(this.rect, this.paint);
            }
            if (this.theme.codeStyle().isDrawBorder()) {
                this.paint.setStyle(Paint.Style.STROKE);
                this.paint.setColor(this.theme.codeStyle().borderColor());
                this.paint.setStrokeWidth(this.theme.codeStyle().borderWidth());
                float strokeWidth = this.paint.getStrokeWidth() / 2.0f;
                int iSave = canvas.save();
                if (zSelfStart) {
                    if (this.theme.codeStyle().isShowTitle()) {
                        canvas.clipRect(iMax, MarkwonTheme.CODE_BLOCK_HEADER_HEIGHT + i3 + strokeWidth, width2, i8);
                    } else {
                        canvas.clipRect(iMax, this.radius + i3 + strokeWidth, width2, i8);
                    }
                } else {
                    canvas.clipRect(iMax, i3, width2, i8);
                }
                if (zSelfEnd) {
                    float strokeWidth2 = i8 - this.paint.getStrokeWidth();
                    int i12 = this.radius;
                    canvas.drawRoundRect(iMax + strokeWidth, (i3 - this.paint.getStrokeWidth()) - this.radius, width2 - strokeWidth, strokeWidth2, i12, i12, this.paint);
                } else {
                    canvas.drawRect(iMax + strokeWidth, i3 - this.paint.getStrokeWidth(), width2 - strokeWidth, i8 + this.paint.getStrokeWidth(), this.paint);
                }
                canvas.restoreToCount(iSave);
                this.paint.setStyle(style);
            }
        }
    }

    private void drawRectWithTopRound(Canvas canvas, Paint paint, float f, float f2, float f3, float f4, float f5) {
        int iSave = canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        canvas.drawRoundRect(f, f2, f3, f4 + f5, f5, f5, paint);
        canvas.restoreToCount(iSave);
    }

    private void drawRectWithBottomRound(Canvas canvas, Paint paint, float f, float f2, float f3, float f4, float f5) {
        int iSave = canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        canvas.drawRoundRect(f, f2 - f5, f3, f4, f5, f5, paint);
        canvas.restoreToCount(iSave);
    }

    private boolean selfEnd(int i, CharSequence charSequence, Object obj) {
        int spanEnd = ((Spanned) charSequence).getSpanEnd(obj);
        return spanEnd == i || spanEnd == i - 1;
    }
}
