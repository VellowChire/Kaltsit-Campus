package com.fluid.afm.network;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
public class CircleDrawable {
    public static Drawable createCircleDrawable(Context context, int i) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-16776961);
        float f = i / 2.0f;
        canvas.drawCircle(f, f, f, paint);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(-1);
        paint2.setTextSize(f);
        paint2.setTextAlign(Paint.Align.CENTER);
        canvas.drawText("1", f, f - ((paint2.descent() + paint2.ascent()) / 2.0f), paint2);
        return new BitmapDrawable(context.getResources(), bitmapCreateBitmap);
    }
}
