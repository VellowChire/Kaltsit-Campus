package com.fluid.afm.span;

import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.fluid.afm.icon.DrawableWrapper;
import com.fluid.afm.icon.LoadIconUtil;
import com.fluid.afm.icon.LoadImageCallback;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseIconTextSpan extends MetricAffectingSpan implements LeadingMarginSpan {
    protected float iconOffset;
    protected DrawableWrapper mDrawableWrapper;
    private LoadImageCallback mLoadImageCallback;
    protected TextView mTextView;
    protected int realTextSize;

    public abstract void applyStyle(TextPaint textPaint);

    public abstract String getImageUrl();

    public BaseIconTextSpan(TextView textView) {
        this.mTextView = textView;
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(@NonNull TextPaint textPaint) {
        handleStyle(textPaint);
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        handleStyle(textPaint);
    }

    private void handleStyle(TextPaint textPaint) {
        applyStyle(textPaint);
        this.realTextSize = (int) (textPaint.getTextSize() + 0.5f);
        if (!TextUtils.isEmpty(getImageUrl())) {
            fetchImage();
        }
        this.iconOffset = (getIconSize() * 8) / 9.0f;
    }

    private void fetchImage() {
        if (this.mTextView == null) {
            return;
        }
        if (this.mDrawableWrapper == null) {
            int iconSize = getIconSize();
            this.mDrawableWrapper = LoadIconUtil.getIcon(getImageUrl(), iconSize, iconSize);
        }
        if (this.mDrawableWrapper.getDrawable() == null) {
            if (this.mLoadImageCallback == null) {
                this.mLoadImageCallback = new LoadImageCallback(this.mTextView);
            }
            this.mDrawableWrapper.load(this.mTextView.getContext(), this.mLoadImageCallback);
        }
    }

    public int getIconSize() {
        return this.realTextSize;
    }
}
