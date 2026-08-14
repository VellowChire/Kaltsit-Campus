package com.ubix.ssp.p1504ad.p1509e.p1531v;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.p */
/* JADX INFO: loaded from: classes7.dex */
public class C23325p extends BitmapDrawable {

    /* JADX INFO: renamed from: a */
    private final Paint f72932a;

    /* JADX INFO: renamed from: b */
    private final Path f72933b;

    /* JADX INFO: renamed from: c */
    private final float f72934c;

    public C23325p(Context context, Bitmap bitmap, float f, float f2, float f3) {
        super(context.getResources(), bitmap);
        this.f72934c = f3;
        Paint paint = new Paint();
        this.f72932a = paint;
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setScale(f / bitmap.getWidth(), f2 / bitmap.getHeight());
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        Path path = new Path();
        this.f72933b = path;
        path.addRoundRect(new RectF(0.0f, 0.0f, f, f2), f3, f3, Path.Direction.CW);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.drawPath(this.f72933b, this.f72932a);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return getBitmap().getHeight();
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return getBitmap().getWidth();
    }
}
