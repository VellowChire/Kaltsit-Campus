package com.fluid.afm.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fluid.afm.icon.DrawableWrapper;
import com.fluid.afm.icon.LoadIconUtil;
import com.fluid.afm.icon.LoadImageCallback;
import com.fluid.afm.styles.LinkStyle;
import io.noties.markwon.core.MarkwonTheme;

/* JADX INFO: loaded from: classes4.dex */
public class LinkWithIconSpan extends ReplacementSpan {
    protected DrawableWrapper mDrawableWrapper;
    protected float mIconStart;
    protected float mIconTop;
    private LoadImageCallback mLoadImageCallback;
    private final MarkwonTheme mMarkwonTheme;
    protected float mRealTextSize;
    private LinkStyle mStyle;

    public LinkWithIconSpan(@NonNull MarkwonTheme markwonTheme) {
        this.mMarkwonTheme = markwonTheme;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        applyStyle(paint);
        int iMeasureText = (int) (paint.measureText(charSequence, i, i2) + 0.5f);
        LinkStyle linkStyle = this.mStyle;
        if (linkStyle == null || TextUtils.isEmpty(linkStyle.icon())) {
            return iMeasureText;
        }
        float fSpace = iMeasureText + this.mStyle.space();
        this.mIconStart = fSpace;
        return (int) (fSpace + this.mRealTextSize);
    }

    private void applyStyle(Paint paint) {
        this.mStyle = this.mMarkwonTheme.getLinkStyles();
        if (paint instanceof TextPaint) {
            this.mMarkwonTheme.applyLinkStyle((TextPaint) paint, 0, false, null);
        } else {
            this.mMarkwonTheme.applyLinkStyle(paint);
        }
        float textSize = paint.getTextSize();
        this.mRealTextSize = textSize;
        this.mIconTop = textSize * 0.8888889f;
        fetchImage();
    }

    private void fetchImage() {
        if (this.mMarkwonTheme.getTextView() == null) {
            return;
        }
        if (this.mDrawableWrapper == null) {
            int i = (int) this.mRealTextSize;
            this.mDrawableWrapper = LoadIconUtil.getIcon(this.mStyle.icon(), i, i);
        }
        if (this.mDrawableWrapper.getDrawable() == null) {
            if (this.mLoadImageCallback == null) {
                this.mLoadImageCallback = new LoadImageCallback(this.mMarkwonTheme.getTextView());
            }
            this.mDrawableWrapper.load(this.mMarkwonTheme.getTextView().getContext(), this.mLoadImageCallback);
        }
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
        applyStyle(paint);
        float f2 = i4;
        canvas.drawText(charSequence, i, i2, f, f2, paint);
        DrawableWrapper drawableWrapper = this.mDrawableWrapper;
        if (drawableWrapper == null || drawableWrapper.getDrawable() == null) {
            return;
        }
        canvas.save();
        canvas.translate(this.mIconStart + f, f2 - this.mIconTop);
        this.mDrawableWrapper.getDrawable().draw(canvas);
        canvas.restore();
    }
}
