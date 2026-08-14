package com.fluid.afm.markdown.icon;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.fluid.afm.icon.DrawableWrapper;
import com.fluid.afm.icon.LoadIconUtil;
import com.fluid.afm.icon.LoadImageCallback;

/* JADX INFO: loaded from: classes4.dex */
public class IconSpan extends ReplacementSpan implements View.OnAttachStateChangeListener {
    protected float iconOffset;
    private DrawableWrapper mDrawableWrapper;
    private LoadImageCallback mLoadImageCallback;
    private final String mSrc;
    private final TextView mTextView;

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    public IconSpan(TextView textView, String str) {
        this.mTextView = textView;
        this.mSrc = str;
        textView.addOnAttachStateChangeListener(this);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (TextUtils.isEmpty(this.mSrc)) {
            return 0;
        }
        int i3 = (int) ((paint.getFontMetrics().descent - paint.getFontMetrics().ascent) + 0.5f);
        this.iconOffset = i3 * 0.8888889f;
        fetchImage(i3);
        return this.mDrawableWrapper.getDrawable() != null ? this.mDrawableWrapper.getDrawable().getBounds().width() : i3;
    }

    private void fetchImage(int i) {
        DrawableWrapper icon = LoadIconUtil.getIcon(this.mSrc, i, i, false);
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
        if (this.mDrawableWrapper.getDrawable() != null) {
            canvas.save();
            canvas.translate(f, i4 - Math.min(this.iconOffset, this.mDrawableWrapper.getDrawable().getBounds().height()));
            this.mDrawableWrapper.getDrawable().draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        DrawableWrapper drawableWrapper = this.mDrawableWrapper;
        if (drawableWrapper != null) {
            drawableWrapper.cancel(this.mLoadImageCallback);
        }
        this.mTextView.removeOnAttachStateChangeListener(this);
    }
}
