package com.fluid.afm.markdown.iconlink;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;
import android.text.style.ReplacementSpan;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.fluid.afm.icon.DrawableWrapper;
import com.fluid.afm.icon.LoadIconUtil;
import com.fluid.afm.icon.LoadImageCallback;
import com.fluid.afm.markdown.ElementClickEventCallback;
import com.fluid.afm.span.IClickableSpan;
import com.fluid.afm.utils.Utils;
import io.noties.markwon.utils.SpanUtils;

/* JADX INFO: loaded from: classes4.dex */
public class IconLinkSpan extends ReplacementSpan implements LineHeightSpan, View.OnAttachStateChangeListener, IClickableSpan {
    private static final int CORNER_RADIUS;
    private static final int ICON_DISTANCE;
    private static final int LEFT_PADDING;
    private static final int LEFT_RIGHT_MARGIN;
    private static final int RIGHT_PADDING;
    private static final float VERTICAL_PADDING_RATIO = 0.2f;
    private static final int _10_6DP;
    private static final int _1_5DP;
    private static final int _3DP;
    private final int mBackgroundColor;
    private int mBottom;
    private DrawableWrapper mDrawableWrapper;
    private final float mFontSize;
    private float mIconSize;
    private int mInnerLineHeight;
    private final String mLink;
    private LoadImageCallback mLoadImageCallback;
    private final String mSrcUrl;
    private final int mTextColor;
    private final TextView mTextView;
    private int mTop;
    private int mLineHeight = 0;
    private final Path mPath = new Path();
    private boolean mFetched = false;
    private final Rect mBgRect = new Rect();

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@NonNull View view) {
    }

    static {
        int iDpToPx = Utils.dpToPx(10.67f);
        _10_6DP = iDpToPx;
        int iDpToPx2 = Utils.dpToPx(1.5f);
        _1_5DP = iDpToPx2;
        int iDpToPx3 = Utils.dpToPx(3.0f);
        _3DP = iDpToPx3;
        RIGHT_PADDING = iDpToPx3;
        LEFT_PADDING = iDpToPx2;
        ICON_DISTANCE = iDpToPx2;
        CORNER_RADIUS = iDpToPx;
        LEFT_RIGHT_MARGIN = iDpToPx2;
    }

    public IconLinkSpan(TextView textView, String str, int i, int i2, float f, String str2) {
        this.mTextView = textView;
        this.mFontSize = f;
        this.mBackgroundColor = i;
        this.mTextColor = i2;
        this.mSrcUrl = str;
        this.mLink = str2;
        textView.addOnAttachStateChangeListener(this);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (this.mLineHeight == 0) {
            this.mLineHeight = (int) (paint.getFontMetrics().descent - paint.getFontMetrics().ascent);
        }
        float textSize = paint.getTextSize();
        float f = this.mFontSize;
        if (f > 0.0f) {
            paint.setTextSize(f);
            this.mInnerLineHeight = (int) (paint.getFontMetrics().descent - paint.getFontMetrics().ascent);
        } else {
            this.mInnerLineHeight = this.mLineHeight;
        }
        float f2 = this.mInnerLineHeight * 1.05f;
        this.mIconSize = f2;
        if (!this.mFetched) {
            this.mFetched = true;
            fetchImage((int) f2);
        } else if (this.mDrawableWrapper.getDrawable() != null) {
            this.mIconSize = this.mDrawableWrapper.getDrawable().getBounds().width();
        }
        float fMeasureText = paint.measureText(charSequence, i, i2);
        int i3 = LEFT_RIGHT_MARGIN;
        float f3 = this.mIconSize;
        int i4 = ICON_DISTANCE;
        int i5 = (int) (i3 + fMeasureText + f3 + i3 + i4);
        if (this.mBackgroundColor != 0) {
            int i6 = this.mInnerLineHeight;
            int i7 = (int) (i6 * 0.2f);
            int i8 = (int) (LEFT_PADDING + RIGHT_PADDING + fMeasureText + f3 + i4);
            this.mBgRect.set(0, 0, i8, i6 + i7 + i7);
            i5 = i3 + i8 + i3;
        }
        if (this.mFontSize > 0.0f) {
            paint.setTextSize(textSize);
        }
        return i5;
    }

    private void fetchImage(int i) {
        DrawableWrapper icon = LoadIconUtil.getIcon(this.mSrcUrl, i, i, true);
        this.mDrawableWrapper = icon;
        if (icon.getDrawable() == null) {
            if (this.mLoadImageCallback == null) {
                this.mLoadImageCallback = new LoadImageCallback(this.mTextView);
            }
            this.mDrawableWrapper.load(this.mTextView.getContext(), this.mLoadImageCallback);
        }
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
        this.mTop = i3;
        this.mBottom = i4;
        int color = paint.getColor();
        float f2 = f + LEFT_RIGHT_MARGIN;
        this.mPath.reset();
        float f3 = this.mFontSize;
        if (f3 > 0.0f) {
            paint.setTextSize(f3);
        }
        Paint.Style style = paint.getStyle();
        float f4 = i4;
        float f5 = (((this.mInnerLineHeight * 1.0f) / 9.0f) + f4) - this.mIconSize;
        int i6 = this.mBackgroundColor;
        if (i6 != 0) {
            paint.setColor(i6);
            paint.setStyle(Paint.Style.FILL);
            int i7 = CORNER_RADIUS;
            this.mPath.addRoundRect(f2, f5 - ((int) ((this.mBgRect.height() - this.mInnerLineHeight) / 2.0f)), f2 + this.mBgRect.width(), f5 + this.mBgRect.height(), i7, i7, Path.Direction.CW);
            canvas.drawPath(this.mPath, paint);
            paint.setStyle(style);
            f2 += LEFT_PADDING;
        }
        if (this.mDrawableWrapper.getDrawable() != null) {
            canvas.save();
            canvas.translate(f2, f5);
            this.mDrawableWrapper.getDrawable().draw(canvas);
            canvas.restore();
        }
        paint.setStyle(style);
        float textSize = paint.getTextSize();
        int i8 = this.mTextColor;
        if (i8 != 0) {
            paint.setColor(i8);
        } else {
            paint.setColor(color);
        }
        canvas.drawText(charSequence, i, i2, f2 + this.mIconSize + ICON_DISTANCE, f4, paint);
        if (this.mTextColor != 0) {
            paint.setColor(color);
        }
        if (this.mFontSize > 0.0f) {
            paint.setTextSize(textSize);
        }
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        if (this.mBgRect.height() > this.mLineHeight && fontMetricsInt != null && SpanUtils.isSelf(i, i2, charSequence, this) && this.mBgRect.height() > fontMetricsInt.bottom - fontMetricsInt.top) {
            int iHeight = this.mBgRect.height();
            int i5 = fontMetricsInt.bottom;
            int i6 = fontMetricsInt.top;
            int i7 = (iHeight - (i5 - i6)) / 2;
            fontMetricsInt.top = i6 - i7;
            fontMetricsInt.bottom = i5 + i7;
            fontMetricsInt.ascent -= i7;
            fontMetricsInt.descent += i7;
        }
    }

    @Override // android.text.style.ReplacementSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@NonNull View view) {
        DrawableWrapper drawableWrapper = this.mDrawableWrapper;
        if (drawableWrapper != null) {
            drawableWrapper.cancel(this.mLoadImageCallback);
        }
        this.mTextView.removeOnAttachStateChangeListener(this);
    }

    @Override // com.fluid.afm.span.IClickableSpan
    public String getUrl() {
        return this.mLink;
    }

    @Override // com.fluid.afm.span.IClickableSpan
    public String getType() {
        return ElementClickEventCallback.SOURCE_TYPE_ICON_LINK;
    }

    @Override // com.fluid.afm.span.IClickableSpan
    public int getTop() {
        return this.mTop;
    }

    @Override // com.fluid.afm.span.IClickableSpan
    public int getBottom() {
        return this.mBottom;
    }
}
