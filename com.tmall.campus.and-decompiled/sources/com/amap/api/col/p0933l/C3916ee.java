package com.amap.api.col.p0933l;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.amap.api.maps.model.CameraPosition;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.amap.api.col.3l.ee */
/* JADX INFO: compiled from: CompassView.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3916ee extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public Bitmap f6373a;

    /* JADX INFO: renamed from: b */
    public Bitmap f6374b;

    /* JADX INFO: renamed from: c */
    public Bitmap f6375c;

    /* JADX INFO: renamed from: d */
    public ImageView f6376d;

    /* JADX INFO: renamed from: e */
    public IAMapDelegate f6377e;

    /* JADX INFO: renamed from: f */
    public Matrix f6378f;

    /* JADX INFO: renamed from: a */
    public final void m4036a() {
        try {
            removeAllViews();
            Bitmap bitmap = this.f6373a;
            if (bitmap != null) {
                C3908dx.m3950a(bitmap);
            }
            Bitmap bitmap2 = this.f6374b;
            if (bitmap2 != null) {
                C3908dx.m3950a(bitmap2);
            }
            Bitmap bitmap3 = this.f6375c;
            if (bitmap3 != null) {
                C3908dx.m3950a(bitmap3);
            }
            Matrix matrix = this.f6378f;
            if (matrix != null) {
                matrix.reset();
                this.f6378f = null;
            }
            this.f6375c = null;
            this.f6373a = null;
            this.f6374b = null;
        } catch (Throwable th) {
            C3987gv.m4789b(th, "CompassView", "destroy");
            th.printStackTrace();
        }
    }

    public C3916ee(Context context, IAMapDelegate iAMapDelegate) {
        super(context);
        this.f6378f = new Matrix();
        this.f6377e = iAMapDelegate;
        try {
            Bitmap bitmapM3934a = C3908dx.m3934a(context, "maps_dav_compass_needle_large.png");
            this.f6375c = bitmapM3934a;
            this.f6374b = C3908dx.m3935a(bitmapM3934a, C4112w.f7976a * 0.8f);
            Bitmap bitmapM3935a = C3908dx.m3935a(this.f6375c, C4112w.f7976a * 0.7f);
            this.f6375c = bitmapM3935a;
            Bitmap bitmap = this.f6374b;
            if (bitmap != null && bitmapM3935a != null) {
                this.f6373a = Bitmap.createBitmap(bitmap.getWidth(), this.f6374b.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(this.f6373a);
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setFilterBitmap(true);
                canvas.drawBitmap(this.f6375c, (this.f6374b.getWidth() - this.f6375c.getWidth()) / 2.0f, (this.f6374b.getHeight() - this.f6375c.getHeight()) / 2.0f, paint);
                ImageView imageView = new ImageView(context);
                this.f6376d = imageView;
                imageView.setScaleType(ImageView.ScaleType.MATRIX);
                this.f6376d.setImageBitmap(this.f6373a);
                this.f6376d.setClickable(true);
                m4038b();
                this.f6376d.setOnTouchListener(new View.OnTouchListener() { // from class: com.amap.api.col.3l.ee.1
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        try {
                            if (!C3916ee.this.f6377e.isMaploaded()) {
                                return false;
                            }
                            if (motionEvent.getAction() == 0) {
                                C3916ee c3916ee = C3916ee.this;
                                c3916ee.f6376d.setImageBitmap(c3916ee.f6374b);
                            } else if (motionEvent.getAction() == 1) {
                                C3916ee c3916ee2 = C3916ee.this;
                                c3916ee2.f6376d.setImageBitmap(c3916ee2.f6373a);
                                CameraPosition cameraPosition = C3916ee.this.f6377e.getCameraPosition();
                                C3916ee.this.f6377e.animateCamera(C3817al.m3253a(new CameraPosition(cameraPosition.target, cameraPosition.zoom, 0.0f, 0.0f)));
                            }
                        } catch (Throwable th) {
                            C3987gv.m4789b(th, "CompassView", "onTouch");
                            th.printStackTrace();
                        }
                        return false;
                    }
                });
                addView(this.f6376d);
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "CompassView", AtomString.ATOM_EXT_create);
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4038b() {
        try {
            IAMapDelegate iAMapDelegate = this.f6377e;
            if (iAMapDelegate == null || this.f6376d == null) {
                return;
            }
            int engineIDWithType = iAMapDelegate.getGLMapEngine().getEngineIDWithType(1);
            float cameraDegree = this.f6377e.getCameraDegree(engineIDWithType);
            float mapAngle = this.f6377e.getMapAngle(engineIDWithType);
            if (this.f6378f == null) {
                this.f6378f = new Matrix();
            }
            this.f6378f.reset();
            this.f6378f.postRotate(-mapAngle, this.f6376d.getDrawable().getBounds().width() / 2.0f, this.f6376d.getDrawable().getBounds().height() / 2.0f);
            this.f6378f.postScale(1.0f, (float) Math.cos((((double) cameraDegree) * 3.141592653589793d) / 180.0d), this.f6376d.getDrawable().getBounds().width() / 2.0f, this.f6376d.getDrawable().getBounds().height() / 2.0f);
            this.f6376d.setImageMatrix(this.f6378f);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "CompassView", "invalidateAngle");
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4037a(boolean z) {
        if (z) {
            setVisibility(0);
            m4038b();
        } else {
            setVisibility(8);
        }
    }
}
