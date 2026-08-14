package com.amap.api.col.p0933l;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.VirtualEarthProjection;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;

/* JADX INFO: renamed from: com.amap.api.col.3l.ek */
/* JADX INFO: compiled from: ScaleView.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3922ek extends View {

    /* JADX INFO: renamed from: a */
    public String f6454a;

    /* JADX INFO: renamed from: b */
    public int f6455b;

    /* JADX INFO: renamed from: c */
    public IAMapDelegate f6456c;

    /* JADX INFO: renamed from: d */
    public Paint f6457d;

    /* JADX INFO: renamed from: e */
    public Paint f6458e;

    /* JADX INFO: renamed from: f */
    public Rect f6459f;

    /* JADX INFO: renamed from: g */
    public IPoint f6460g;

    /* JADX INFO: renamed from: h */
    public float f6461h;

    /* JADX INFO: renamed from: i */
    public final int[] f6462i;

    /* JADX INFO: renamed from: a */
    public final void m4127a() {
        this.f6457d = null;
        this.f6458e = null;
        this.f6459f = null;
        this.f6454a = null;
        this.f6460g = null;
    }

    public C3922ek(Context context, IAMapDelegate iAMapDelegate) {
        super(context);
        this.f6454a = "";
        this.f6455b = 0;
        this.f6461h = 0.0f;
        this.f6462i = new int[]{10000000, 5000000, 2000000, 1000000, 500000, 200000, 100000, 50000, 30000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 25, 10, 5};
        this.f6456c = iAMapDelegate;
        this.f6457d = new Paint();
        this.f6459f = new Rect();
        this.f6457d.setAntiAlias(true);
        this.f6457d.setColor(-16777216);
        this.f6457d.setStrokeWidth(C4112w.f7976a * 2.0f);
        this.f6457d.setStyle(Paint.Style.STROKE);
        Paint paint = new Paint();
        this.f6458e = paint;
        paint.setAntiAlias(true);
        this.f6458e.setColor(-16777216);
        this.f6458e.setTextSize(C4112w.f7976a * 20.0f);
        this.f6461h = C3902dr.m3889a(context, 1.0f);
        this.f6460g = new IPoint();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Point waterMarkerPositon;
        String str = this.f6454a;
        if (str == null || "".equals(str) || this.f6455b == 0 || (waterMarkerPositon = this.f6456c.getWaterMarkerPositon()) == null) {
            return;
        }
        Paint paint = this.f6458e;
        String str2 = this.f6454a;
        paint.getTextBounds(str2, 0, str2.length(), this.f6459f);
        int i = waterMarkerPositon.x;
        int iHeight = (waterMarkerPositon.y - this.f6459f.height()) + 5;
        canvas.drawText(this.f6454a, ((this.f6455b - this.f6459f.width()) / 2) + i, iHeight, this.f6458e);
        float f = i;
        float fHeight = iHeight + (this.f6459f.height() - 5);
        canvas.drawLine(f, fHeight - (this.f6461h * 2.0f), f, fHeight + C4112w.f7976a, this.f6457d);
        canvas.drawLine(f, fHeight, this.f6455b + i, fHeight, this.f6457d);
        int i2 = this.f6455b;
        canvas.drawLine(i + i2, fHeight - (this.f6461h * 2.0f), i + i2, fHeight + C4112w.f7976a, this.f6457d);
    }

    /* JADX INFO: renamed from: a */
    public final void m4129a(String str) {
        this.f6454a = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m4128a(int i) {
        this.f6455b = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m4130a(boolean z) {
        if (z) {
            setVisibility(0);
            m4131b();
        } else {
            m4129a("");
            m4128a(0);
            setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4131b() {
        IAMapDelegate iAMapDelegate = this.f6456c;
        if (iAMapDelegate == null) {
            return;
        }
        try {
            int engineIDWithType = iAMapDelegate.getGLMapEngine().getEngineIDWithType(1);
            float preciseLevel = this.f6456c.getPreciseLevel(engineIDWithType);
            this.f6456c.getGeoCenter(engineIDWithType, this.f6460g);
            if (this.f6460g == null) {
                return;
            }
            DPoint dPointPixelsToLatLong = VirtualEarthProjection.pixelsToLatLong(((Point) r0).x, ((Point) r0).y, 20);
            float mapZoomScale = this.f6456c.getMapZoomScale();
            double dCos = (float) ((((Math.cos((dPointPixelsToLatLong.f20473y * 3.141592653589793d) / 180.0d) * 2.0d) * 3.141592653589793d) * 6378137.0d) / (Math.pow(2.0d, preciseLevel) * 256.0d));
            int i = this.f6462i[(int) preciseLevel];
            int i2 = (int) (((double) i) / (dCos * ((double) mapZoomScale)));
            String strM3943a = C3908dx.m3943a(i);
            m4128a(i2);
            m4129a(strM3943a);
            dPointPixelsToLatLong.recycle();
            invalidate();
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMapDelegateImpGLSurfaceView", "changeScaleState");
            th.printStackTrace();
        }
    }
}
