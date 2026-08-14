package com.taobao.android.weex_framework.devtool;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class TagDrawable extends Drawable {
    private int mHeight;
    private StaticLayout mStaticLayout;
    private String mText;
    private TextPaint mTextPaint;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
    }

    public TagDrawable(String str, int i, int i2) {
        this.mText = str;
        TextPaint textPaint = new TextPaint();
        this.mTextPaint = textPaint;
        textPaint.setColor(i);
        this.mTextPaint.setTextSize(i2);
        this.mTextPaint.setAntiAlias(true);
        makeLayout(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.mHeight = rect.height();
        makeLayout(this.mText);
    }

    private void makeLayout(String str) {
        this.mStaticLayout = new StaticLayout(str, this.mTextPaint, getBounds().width(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.mHeight - (this.mTextPaint.getTextSize() * 1.2f));
        this.mStaticLayout.draw(canvas);
        canvas.restore();
    }

    public void setMsg(String str) {
        if (TextUtils.equals(str, this.mText)) {
            return;
        }
        this.mText = str;
        makeLayout(str);
        invalidateSelf();
    }
}
