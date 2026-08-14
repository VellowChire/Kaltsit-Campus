package com.byazt.p797yu;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 1123})
public class TTRoundRectImageView extends ImageView {

    /* JADX INFO: renamed from: a */
    public int f50368a;

    /* JADX INFO: renamed from: dt */
    public Matrix f50369dt;

    /* JADX INFO: renamed from: t */
    public int f50370t;

    /* JADX INFO: renamed from: vf */
    public Paint f50371vf;

    public TTRoundRectImageView(Context context) {
        this(context, null);
    }

    public TTRoundRectImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTRoundRectImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f50368a = 25;
        this.f50370t = 25;
        Paint paint = new Paint();
        this.f50371vf = paint;
        paint.setAntiAlias(true);
        this.f50371vf.setFilterBitmap(true);
        this.f50369dt = new Matrix();
    }

    public void setXRound(int i) {
        this.f50368a = i;
        postInvalidate();
    }

    public void setYRound(int i) {
        this.f50370t = i;
        postInvalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            Bitmap bitmapM53708vf = m53708vf(drawable);
            if (bitmapM53708vf != null) {
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                BitmapShader bitmapShader = new BitmapShader(bitmapM53708vf, tileMode, tileMode);
                float fMax = (bitmapM53708vf.getWidth() == getWidth() && bitmapM53708vf.getHeight() == getHeight()) ? 1.0f : Math.max((getWidth() * 1.0f) / bitmapM53708vf.getWidth(), (getHeight() * 1.0f) / bitmapM53708vf.getHeight());
                this.f50369dt.setScale(fMax, fMax);
                bitmapShader.setLocalMatrix(this.f50369dt);
                this.f50371vf.setShader(bitmapShader);
                canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.f50368a, this.f50370t, this.f50371vf);
                return;
            }
            super.onDraw(canvas);
            return;
        }
        super.onDraw(canvas);
    }

    /* JADX INFO: renamed from: vf */
    private Bitmap m53708vf(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int width = drawable.getIntrinsicWidth() <= 0 ? getWidth() : drawable.getIntrinsicWidth();
        int height = drawable.getIntrinsicHeight() <= 0 ? getHeight() : drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, width, height);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }
}
