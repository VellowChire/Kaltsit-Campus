package com.amap.api.col.p0933l;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.maps.model.TextOptions;

/* JADX INFO: renamed from: com.amap.api.col.3l.co */
/* JADX INFO: compiled from: OverlayFormatter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3874co {

    /* JADX INFO: renamed from: a */
    public static Paint f6148a = new Paint();

    /* JADX INFO: renamed from: b */
    public static Rect f6149b = new Rect();

    /* JADX INFO: renamed from: a */
    public static float m3680a(int i, boolean z) {
        if (z) {
            if (i != 1) {
                return i != 2 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }
        if (i != 8) {
            return i != 16 ? 0.5f : 1.0f;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: a */
    public static MarkerOptions m3681a(TextOptions textOptions) {
        if (textOptions == null) {
            return null;
        }
        MarkerOptions markerOptions = new MarkerOptions();
        markerOptions.position(textOptions.getPosition());
        markerOptions.visible(textOptions.isVisible());
        markerOptions.zIndex(textOptions.getZIndex());
        markerOptions.rotateAngle(textOptions.getRotate());
        markerOptions.icon(m3682b(textOptions));
        markerOptions.anchor(m3680a(textOptions.getAlignX(), true), m3680a(textOptions.getAlignY(), false));
        return markerOptions;
    }

    /* JADX INFO: renamed from: b */
    public static BitmapDescriptor m3682b(TextOptions textOptions) {
        if (textOptions == null) {
            return null;
        }
        f6148a.setTypeface(textOptions.getTypeface());
        f6148a.setSubpixelText(true);
        f6148a.setAntiAlias(true);
        f6148a.setStrokeWidth(5.0f);
        f6148a.setStrokeCap(Paint.Cap.ROUND);
        f6148a.setTextSize(textOptions.getFontSize());
        f6148a.setTextAlign(Paint.Align.CENTER);
        f6148a.setColor(textOptions.getFontColor());
        Paint.FontMetrics fontMetrics = f6148a.getFontMetrics();
        int i = (int) (fontMetrics.descent - fontMetrics.ascent);
        int i2 = (int) (((i - fontMetrics.bottom) - fontMetrics.top) / 2.0f);
        if (textOptions.getText() != null) {
            f6148a.getTextBounds(textOptions.getText(), 0, textOptions.getText().length(), f6149b);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(f6149b.width() + 6, i, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(textOptions.getBackgroundColor());
        if (textOptions.getText() != null) {
            canvas.drawText(textOptions.getText(), f6149b.centerX() + 3, i2, f6148a);
        }
        return BitmapDescriptorFactory.fromBitmap(bitmapCreateBitmap);
    }
}
