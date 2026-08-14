package com.taobao.android.dinamicx.view.richtext.span;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PathEffect;
import android.graphics.RectF;
import android.text.Spanned;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.view.richtext.CanvasHelper;

/* JADX INFO: loaded from: classes6.dex */
public class RoundedBackgroundReplacementSpan extends ReplacementSpan {
    public static final int BORDER_TYPE_DASH = 1;
    public static final int BORDER_TYPE_NORMAL = 0;
    private final int mBackgroundColor;
    private final int mBorderColor;
    private final int mBorderDashGap;
    private final int mBorderDashWidth;
    private final int mBorderType;
    private final int[] mBorderWidths;
    private final int[] mCornerRadii;
    private final int mPaddingBottom;
    private final int mPaddingLeft;
    private final int mPaddingRight;
    private final int mPaddingTop;
    private int mSize;
    private final Integer mTextColor;

    public RoundedBackgroundReplacementSpan(Integer num, int[] iArr, int i, int i2, int i3, int i4, int i5, int[] iArr2, int i6, int i7, int i8, int i9) {
        this.mBorderWidths = iArr;
        this.mBorderColor = i;
        this.mBorderType = i2;
        this.mBorderDashWidth = i3;
        this.mBorderDashGap = i4;
        this.mBackgroundColor = i5;
        this.mCornerRadii = iArr2;
        this.mPaddingLeft = i6;
        this.mPaddingRight = i7;
        this.mPaddingTop = i8;
        this.mPaddingBottom = i9;
        this.mTextColor = num;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        int iMeasureText = ((int) paint.measureText(charSequence, i, i2)) + getLeftBorderWidth() + getRightBorderWidth();
        this.mSize = iMeasureText;
        return iMeasureText;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
        int i6;
        canvas.save();
        int baselineShift = getBaselineShift(paint, charSequence, i, i2);
        if (baselineShift != 0) {
            canvas.translate(0.0f, baselineShift);
        }
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        boolean zIsAntiAlias = paint.isAntiAlias();
        paint.setAntiAlias(true);
        if (this.mBackgroundColor != 0) {
            int color = paint.getColor();
            paint.setColor(this.mBackgroundColor);
            float f2 = i4;
            CanvasHelper.drawRoundedRectBackground(canvas, paint, new RectF(f - Math.max(0, this.mPaddingLeft), ((fontMetrics.ascent + f2) - (getTopBorderWidth() / 2.0f)) - Math.max(0, this.mPaddingTop), f + this.mSize + Math.max(0, this.mPaddingRight), f2 + fontMetrics.descent + (getBottomBorderWidth() / 2.0f) + Math.max(0, this.mPaddingBottom)), this.mCornerRadii);
            paint.setColor(color);
        }
        int color2 = paint.getColor();
        Integer num = this.mTextColor;
        if (num != null) {
            paint.setColor(num.intValue());
        }
        float f3 = i4;
        canvas.drawText(charSequence, i, i2, f + getLeftBorderWidth(), f3, paint);
        paint.setColor(color2);
        int borderWidth = getBorderWidth();
        if (borderWidth > 0) {
            float strokeWidth = paint.getStrokeWidth();
            int color3 = paint.getColor();
            PathEffect pathEffect = paint.getPathEffect();
            paint.setStrokeWidth(borderWidth);
            paint.setColor(this.mBorderColor);
            if (this.mBorderType != 1 || this.mBorderDashWidth <= 0) {
                i6 = 0;
            } else {
                i6 = 0;
                paint.setPathEffect(new DashPathEffect(new float[]{this.mBorderDashWidth, this.mBorderDashGap}, 0.0f));
            }
            CanvasHelper.drawRoundedRectBorder(canvas, paint, new RectF((f - Math.max(i6, this.mPaddingLeft)) + (getLeftBorderWidth() / 2.0f), ((fontMetrics.ascent + f3) - (getTopBorderWidth() / 2.0f)) - Math.max(0, this.mPaddingTop), ((f + this.mSize) + Math.max(0, this.mPaddingRight)) - (getRightBorderWidth() / 2.0f), f3 + fontMetrics.descent + (getBottomBorderWidth() / 2.0f) + Math.max(0, this.mPaddingBottom)), this.mCornerRadii, this.mBorderWidths);
            paint.setStrokeWidth(strokeWidth);
            paint.setColor(color3);
            paint.setPathEffect(pathEffect);
        }
        paint.setAntiAlias(zIsAntiAlias);
        canvas.restore();
    }

    private int getBaselineShift(Paint paint, CharSequence charSequence, int i, int i2) {
        if (!(charSequence instanceof Spanned)) {
            return 0;
        }
        Spanned spanned = (Spanned) charSequence;
        VerticalCenterSpan[] verticalCenterSpanArr = (VerticalCenterSpan[]) spanned.getSpans(i, i2, VerticalCenterSpan.class);
        if (verticalCenterSpanArr != null && verticalCenterSpanArr.length > 0) {
            return verticalCenterSpanArr[0].getBaseLineShift(paint);
        }
        VerticalTopSpan[] verticalTopSpanArr = (VerticalTopSpan[]) spanned.getSpans(i, i2, VerticalTopSpan.class);
        if (verticalTopSpanArr != null && verticalTopSpanArr.length > 0) {
            return verticalTopSpanArr[0].getBaseLineShift(paint);
        }
        VerticalDescentSpan[] verticalDescentSpanArr = (VerticalDescentSpan[]) spanned.getSpans(i, i2, VerticalDescentSpan.class);
        if (verticalDescentSpanArr == null || verticalDescentSpanArr.length <= 0) {
            return 0;
        }
        return verticalDescentSpanArr[0].getBaseLineShift(paint);
    }

    public int getLeftBorderWidth() {
        return CanvasHelper.getLeftBorderWidth(this.mBorderWidths);
    }

    public int getTopBorderWidth() {
        return CanvasHelper.getTopBorderWidth(this.mBorderWidths);
    }

    public int getRightBorderWidth() {
        return CanvasHelper.getRightBorderWidth(this.mBorderWidths);
    }

    public int getBottomBorderWidth() {
        return CanvasHelper.getBottomBorderWidth(this.mBorderWidths);
    }

    public int getBorderWidth() {
        return CanvasHelper.getBorderWidth(this.mBorderWidths);
    }
}
