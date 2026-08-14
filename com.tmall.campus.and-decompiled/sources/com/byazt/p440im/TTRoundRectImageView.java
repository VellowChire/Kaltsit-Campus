package com.byazt.p440im;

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

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 148, 1123})
public class TTRoundRectImageView extends ImageView {

    /* JADX INFO: renamed from: a */
    public int f36870a;

    /* JADX INFO: renamed from: dt */
    public Matrix f36871dt;

    /* JADX INFO: renamed from: t */
    public int f36872t;

    /* JADX INFO: renamed from: vf */
    public Paint f36873vf;

    public TTRoundRectImageView(Context context) {
        this(context, null);
    }

    public TTRoundRectImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTRoundRectImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f36870a = 25;
        this.f36872t = 25;
        Paint paint = new Paint();
        this.f36873vf = paint;
        paint.setAntiAlias(true);
        this.f36873vf.setFilterBitmap(true);
        this.f36871dt = new Matrix();
    }

    public TTRoundRectImageView(Context context, int i, int i2) {
        this(context);
        this.f36870a = i;
        this.f36872t = i2;
    }

    public void setXRound(int i) {
        this.f36870a = i;
        postInvalidate();
    }

    public void setYRound(int i) {
        this.f36872t = i;
        postInvalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            Bitmap bitmapM38343vf = m38343vf(drawable);
            if (bitmapM38343vf != null) {
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                BitmapShader bitmapShader = new BitmapShader(bitmapM38343vf, tileMode, tileMode);
                float fMax = (bitmapM38343vf.getWidth() == getWidth() && bitmapM38343vf.getHeight() == getHeight()) ? 1.0f : Math.max((getWidth() * 1.0f) / bitmapM38343vf.getWidth(), (getHeight() * 1.0f) / bitmapM38343vf.getHeight());
                this.f36871dt.setScale(fMax, fMax);
                bitmapShader.setLocalMatrix(this.f36871dt);
                this.f36873vf.setShader(bitmapShader);
                canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.f36870a, this.f36872t, this.f36873vf);
                return;
            }
            super.onDraw(canvas);
            return;
        }
        super.onDraw(canvas);
    }

    /* JADX INFO: renamed from: vf */
    private Bitmap m38343vf(Drawable drawable) {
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
