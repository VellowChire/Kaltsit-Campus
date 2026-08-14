package com.amap.api.col.p0933l;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.location.Location;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.amap.api.maps.model.LatLng;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.amap.api.col.3l.eg */
/* JADX INFO: compiled from: LocationView.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3918eg extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public Bitmap f6407a;

    /* JADX INFO: renamed from: b */
    public Bitmap f6408b;

    /* JADX INFO: renamed from: c */
    public Bitmap f6409c;

    /* JADX INFO: renamed from: d */
    public Bitmap f6410d;

    /* JADX INFO: renamed from: e */
    public Bitmap f6411e;

    /* JADX INFO: renamed from: f */
    public Bitmap f6412f;

    /* JADX INFO: renamed from: g */
    public ImageView f6413g;

    /* JADX INFO: renamed from: h */
    public IAMapDelegate f6414h;

    /* JADX INFO: renamed from: i */
    public boolean f6415i;

    /* JADX INFO: renamed from: a */
    public final void m4073a() {
        try {
            removeAllViews();
            Bitmap bitmap = this.f6407a;
            if (bitmap != null) {
                C3908dx.m3950a(bitmap);
            }
            Bitmap bitmap2 = this.f6408b;
            if (bitmap2 != null) {
                C3908dx.m3950a(bitmap2);
            }
            if (this.f6408b != null) {
                C3908dx.m3950a(this.f6409c);
            }
            this.f6407a = null;
            this.f6408b = null;
            this.f6409c = null;
            Bitmap bitmap3 = this.f6410d;
            if (bitmap3 != null) {
                C3908dx.m3950a(bitmap3);
                this.f6410d = null;
            }
            Bitmap bitmap4 = this.f6411e;
            if (bitmap4 != null) {
                C3908dx.m3950a(bitmap4);
                this.f6411e = null;
            }
            Bitmap bitmap5 = this.f6412f;
            if (bitmap5 != null) {
                C3908dx.m3950a(bitmap5);
                this.f6412f = null;
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "LocationView", "destroy");
            th.printStackTrace();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public C3918eg(Context context, IAMapDelegate iAMapDelegate) {
        super(context);
        this.f6415i = false;
        this.f6414h = iAMapDelegate;
        try {
            Bitmap bitmapM3934a = C3908dx.m3934a(context, "location_selected.png");
            this.f6410d = bitmapM3934a;
            this.f6407a = C3908dx.m3935a(bitmapM3934a, C4112w.f7976a);
            Bitmap bitmapM3934a2 = C3908dx.m3934a(context, "location_pressed.png");
            this.f6411e = bitmapM3934a2;
            this.f6408b = C3908dx.m3935a(bitmapM3934a2, C4112w.f7976a);
            Bitmap bitmapM3934a3 = C3908dx.m3934a(context, "location_unselected.png");
            this.f6412f = bitmapM3934a3;
            this.f6409c = C3908dx.m3935a(bitmapM3934a3, C4112w.f7976a);
            ImageView imageView = new ImageView(context);
            this.f6413g = imageView;
            imageView.setImageBitmap(this.f6407a);
            this.f6413g.setClickable(true);
            this.f6413g.setPadding(0, 20, 20, 0);
            this.f6413g.setOnTouchListener(new View.OnTouchListener() { // from class: com.amap.api.col.3l.eg.1
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    if (!C3918eg.this.f6415i) {
                        return false;
                    }
                    if (motionEvent.getAction() == 0) {
                        C3918eg c3918eg = C3918eg.this;
                        c3918eg.f6413g.setImageBitmap(c3918eg.f6408b);
                    } else if (motionEvent.getAction() == 1) {
                        try {
                            C3918eg c3918eg2 = C3918eg.this;
                            c3918eg2.f6413g.setImageBitmap(c3918eg2.f6407a);
                            C3918eg.this.f6414h.setMyLocationEnabled(true);
                            Location myLocation = C3918eg.this.f6414h.getMyLocation();
                            if (myLocation == null) {
                                return false;
                            }
                            LatLng latLng = new LatLng(myLocation.getLatitude(), myLocation.getLongitude());
                            C3918eg.this.f6414h.showMyLocationOverlay(myLocation);
                            IAMapDelegate iAMapDelegate2 = C3918eg.this.f6414h;
                            iAMapDelegate2.moveCamera(C3817al.m3255a(latLng, iAMapDelegate2.getZoomLevel()));
                        } catch (Throwable th) {
                            C3987gv.m4789b(th, "LocationView", "onTouch");
                            th.printStackTrace();
                        }
                    }
                    return false;
                }
            });
            addView(this.f6413g);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "LocationView", AtomString.ATOM_EXT_create);
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4074a(boolean z) {
        this.f6415i = z;
        try {
            if (z) {
                this.f6413g.setImageBitmap(this.f6407a);
            } else {
                this.f6413g.setImageBitmap(this.f6409c);
            }
            this.f6413g.invalidate();
        } catch (Throwable th) {
            C3987gv.m4789b(th, "LocationView", "showSelect");
            th.printStackTrace();
        }
    }
}
