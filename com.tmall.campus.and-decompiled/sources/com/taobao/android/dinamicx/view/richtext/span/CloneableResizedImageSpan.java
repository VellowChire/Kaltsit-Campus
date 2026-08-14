package com.taobao.android.dinamicx.view.richtext.span;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.style.DynamicDrawableSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class CloneableResizedImageSpan extends DynamicDrawableSpan implements PublicCloneable {
    private int mAppendTransX;
    private int mAppendTransY;
    private Drawable mDefaultDrawable;
    private int mHeight;
    private Drawable mShowingDrawable;
    private int mWidth;

    public CloneableResizedImageSpan(int i, int i2) {
        this.mWidth = i;
        this.mHeight = i2;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        Rect bounds = getDrawable().getBounds();
        if (fontMetricsInt != null) {
            int i3 = -bounds.bottom;
            fontMetricsInt.ascent = i3;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i3;
            fontMetricsInt.bottom = 0;
        }
        return bounds.right;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
        Drawable drawable = getDrawable();
        canvas.save();
        int iHeight = i5 - drawable.getBounds().bottom;
        int i6 = ((DynamicDrawableSpan) this).mVerticalAlignment;
        if (i6 == 1) {
            iHeight -= paint.getFontMetricsInt().descent;
        } else if (i6 == 2) {
            iHeight = ((i5 - i3) / 2) - (drawable.getBounds().height() / 2);
        }
        canvas.translate(f + this.mAppendTransX, iHeight + this.mAppendTransY);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.DynamicDrawableSpan
    public Drawable getDrawable() {
        Drawable drawable = this.mShowingDrawable;
        if (drawable == null) {
            return getDefaultDrawable();
        }
        this.mDefaultDrawable = null;
        return drawable;
    }

    public void refreshDrawable(Bitmap bitmap, int i) {
        if (i >= 0) {
            this.mShowingDrawable = new BitmapDrawable(getRoundedCornerBitmap(Bitmap.createScaledBitmap(bitmap, this.mWidth, this.mHeight, false), i));
        } else {
            this.mShowingDrawable = new BitmapDrawable(Bitmap.createScaledBitmap(bitmap, this.mWidth, this.mHeight, false));
        }
        this.mShowingDrawable.setBounds(0, 0, this.mWidth, this.mHeight);
    }

    public Bitmap getRoundedCornerBitmap(Bitmap bitmap, int i) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        float f = i;
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    private Drawable getDefaultDrawable() {
        if (this.mDefaultDrawable == null) {
            this.mDefaultDrawable = new EmptyDrawable(this.mWidth, this.mHeight);
        }
        return this.mDefaultDrawable;
    }

    @Override // com.taobao.android.dinamicx.view.richtext.span.PublicCloneable
    @NonNull
    public Object clone() {
        CloneableResizedImageSpan cloneableResizedImageSpan = new CloneableResizedImageSpan(this.mWidth, this.mHeight);
        cloneableResizedImageSpan.mDefaultDrawable = this.mDefaultDrawable;
        cloneableResizedImageSpan.mShowingDrawable = this.mShowingDrawable;
        return cloneableResizedImageSpan;
    }

    public static class EmptyDrawable extends Drawable {
        @Override // android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
        }

        public EmptyDrawable(int i, int i2) {
            setBounds(0, 0, i, i2);
        }
    }

    public int getAppendTransX() {
        return this.mAppendTransX;
    }

    public void setAppendTransX(int i) {
        this.mAppendTransX = i;
    }

    public int getAppendTransY() {
        return this.mAppendTransY;
    }

    public void setAppendTransY(int i) {
        this.mAppendTransY = i;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public void setWidth(int i) {
        this.mWidth = i;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public void setHeight(int i) {
        this.mHeight = i;
    }
}
