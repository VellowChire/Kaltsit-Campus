package io.noties.markwon.core.spans;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.fluid.afm.icon.DrawableWrapper;
import com.fluid.afm.span.BaseIconTextSpan;
import com.fluid.afm.styles.BulletStyle;
import com.fluid.afm.utils.Utils;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.utils.LeadingMarginUtils;

/* JADX INFO: loaded from: classes8.dex */
public class BulletListItemSpan extends BaseIconTextSpan {
    private final RectF circle;
    private Integer leadingMargin;
    private final int level;
    private final Paint paint;
    private final Rect rectangle;
    private BulletStyle style;
    private final MarkwonTheme theme;
    private static final int DEFAULT_STROKE_WIDTH = Utils.dpToPx(1.0f);
    private static final int DEFAULT_LEADING_MARGIN = Utils.dpToPx(24.0f);
    private static final boolean IS_NOUGAT = false;

    public BulletListItemSpan(@NonNull MarkwonTheme markwonTheme, @IntRange(from = 0) int i) {
        super(markwonTheme.getTextView());
        this.leadingMargin = null;
        this.paint = ObjectsPool.paint();
        this.circle = ObjectsPool.rectF();
        this.rectangle = ObjectsPool.rect();
        this.theme = markwonTheme;
        this.level = i;
        this.style = markwonTheme.getBulletStyle(i);
    }

    @Override // com.fluid.afm.span.BaseIconTextSpan
    public String getImageUrl() {
        BulletStyle bulletStyle = this.style;
        if (bulletStyle != null && bulletStyle.shape() != null) {
            return this.style.shape().icon();
        }
        return "";
    }

    @Override // com.fluid.afm.span.BaseIconTextSpan
    public void applyStyle(TextPaint textPaint) {
        applyStyleInner(textPaint);
    }

    private void applyStyleInner(Paint paint) {
        this.style = this.theme.getBulletStyle(this.level);
        if (TextUtils.isEmpty(getImageUrl())) {
            this.paint.setStrokeWidth(DEFAULT_STROKE_WIDTH);
        }
        if (validShape() && this.style.shape().color() != 0) {
            this.paint.setColor(this.style.shape().color());
        } else {
            this.paint.setColor(paint.getColor());
        }
    }

    public int getLeadingMarginIfUsed() {
        Integer num = this.leadingMargin;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        if (this.style.leadingSpacing() >= 0) {
            this.leadingMargin = Integer.valueOf(this.style.leadingSpacing());
        } else {
            this.leadingMargin = Integer.valueOf(((int) (((double) this.realTextSize) + 0.5d)) / 2);
        }
        if (this.style.leading() > 0) {
            this.leadingMargin = Integer.valueOf(this.leadingMargin.intValue() + this.style.leading());
        } else {
            this.leadingMargin = Integer.valueOf(this.leadingMargin.intValue() + (((int) (((double) this.realTextSize) + 0.5d)) / 2));
        }
        if (this.style.shape() != null && this.style.shape().size() > 0) {
            this.leadingMargin = Integer.valueOf(this.leadingMargin.intValue() + this.style.shape().size());
        } else {
            this.leadingMargin = Integer.valueOf(this.leadingMargin.intValue() + getSpotSize(getSpotSize((int) ((this.paint.descent() - this.paint.ascent()) + 0.5f))) + DEFAULT_LEADING_MARGIN);
        }
        return this.leadingMargin.intValue();
    }

    private boolean validShape() {
        if (this.style.shape() == null) {
            return false;
        }
        return (this.style.shape().type() == 0 || this.style.shape().type() == 1 || this.style.shape().type() == 3 || this.style.shape().type() == 4) ? this.style.shape().size() > 0 : this.style.shape().type() == 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x015c A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:17:0x004d, B:19:0x006a, B:23:0x0078, B:26:0x007e, B:28:0x008d, B:33:0x00a7, B:35:0x00c5, B:37:0x00d2, B:40:0x00df, B:42:0x00eb, B:44:0x00f8, B:46:0x0109, B:48:0x0128, B:47:0x0111, B:49:0x0130, B:52:0x0149, B:55:0x014f, B:54:0x014d, B:56:0x015c, B:60:0x0163, B:61:0x0177, B:63:0x0184, B:65:0x0189, B:64:0x0187, B:27:0x0089, B:30:0x00a0, B:32:0x00a5, B:31:0x00a3, B:22:0x0074), top: B:71:0x004d }] */
    @Override // android.text.style.LeadingMarginSpan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        int iMin;
        int iMax;
        int width;
        if (z && LeadingMarginUtils.selfStart(i6, charSequence, this)) {
            this.paint.set(paint);
            applyStyleInner(this.paint);
            boolean zValidShape = validShape();
            if (zValidShape && this.style.shape().type() == 2) {
                DrawableWrapper drawableWrapper = this.mDrawableWrapper;
                if (drawableWrapper == null || drawableWrapper.getDrawable() == null) {
                    return;
                }
                canvas.save();
                canvas.translate(i, i4 - this.iconOffset);
                this.mDrawableWrapper.getDrawable().draw(canvas);
                canvas.restore();
                return;
            }
            int iSave = canvas.save();
            try {
                int iIntValue = this.leadingMargin.intValue();
                int spotSize = getSpotSize((int) ((this.paint.descent() - this.paint.ascent()) + 0.5f));
                int iLeading = zValidShape ? this.style.leading() : (iIntValue - spotSize) / 2;
                if (IS_NOUGAT) {
                    if (i2 < 0) {
                        width = i - (layout.getWidth() - (iIntValue * this.level));
                    } else {
                        width = (iIntValue * this.level) - i;
                    }
                    int i8 = i + (iLeading * i2);
                    int i9 = (i2 * spotSize) + i8;
                    int i10 = i2 * width;
                    iMin = Math.min(i8, i9) + i10;
                    iMax = Math.max(i8, i9) + i10;
                } else {
                    if (i2 <= 0) {
                        i -= iIntValue;
                    }
                    iMin = i + iLeading;
                    iMax = iMin + spotSize;
                }
                int iDescent = (i4 + ((int) ((((this.paint.descent() + this.paint.ascent()) / 2.0f) + 0.5f) * 1.1111112f))) - (spotSize / 2);
                int i11 = spotSize + iDescent;
                if (zValidShape) {
                    if (this.style.shape().type() == 0 || this.style.shape().type() == 3) {
                        this.circle.set(iMin, iDescent, iMax, i11);
                        Paint.Style style = Paint.Style.FILL;
                        if (this.style.shape().type() == 3 || (!zValidShape && this.level == 0)) {
                            style = Paint.Style.STROKE;
                        }
                        this.paint.setStyle(style);
                        canvas.drawOval(this.circle, this.paint);
                    } else if (this.style.shape().type() == 1 || this.style.shape().type() == 4) {
                        this.rectangle.set(iMin, iDescent, iMax, i11);
                        if (this.style.shape().type() == 1) {
                            this.paint.setStyle(Paint.Style.FILL);
                        } else {
                            this.paint.setStyle(Paint.Style.STROKE);
                            this.paint.setStrokeWidth(this.style.shape().lineWidth());
                        }
                        canvas.drawRect(this.rectangle, this.paint);
                    }
                } else {
                    int i12 = this.level;
                    if (i12 == 0 || i12 == 1) {
                        this.circle.set(iMin, iDescent, iMax, i11);
                        this.paint.setStyle(this.level == 0 ? Paint.Style.FILL : Paint.Style.STROKE);
                        canvas.drawOval(this.circle, this.paint);
                    } else {
                        this.rectangle.set(iMin, iDescent, iMax, i11);
                        this.paint.setStyle(Paint.Style.FILL);
                        canvas.drawRect(this.rectangle, this.paint);
                    }
                }
                canvas.restoreToCount(iSave);
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        }
    }

    private int getSpotSize(int i) {
        if (validShape() && this.style.shape().size() > 0) {
            return this.style.shape().size();
        }
        return i / 3;
    }
}
