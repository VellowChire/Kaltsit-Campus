package com.amap.api.col.p0933l;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.amap.api.col.p0933l.C3919eh;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.amap.api.col.3l.em */
/* JADX INFO: compiled from: ZoomControllerView.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3924em extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public Bitmap f6489a;

    /* JADX INFO: renamed from: b */
    public Bitmap f6490b;

    /* JADX INFO: renamed from: c */
    public Bitmap f6491c;

    /* JADX INFO: renamed from: d */
    public Bitmap f6492d;

    /* JADX INFO: renamed from: e */
    public Bitmap f6493e;

    /* JADX INFO: renamed from: f */
    public Bitmap f6494f;

    /* JADX INFO: renamed from: g */
    public Bitmap f6495g;

    /* JADX INFO: renamed from: h */
    public Bitmap f6496h;

    /* JADX INFO: renamed from: i */
    public Bitmap f6497i;

    /* JADX INFO: renamed from: j */
    public Bitmap f6498j;

    /* JADX INFO: renamed from: k */
    public Bitmap f6499k;

    /* JADX INFO: renamed from: l */
    public Bitmap f6500l;

    /* JADX INFO: renamed from: m */
    public ImageView f6501m;

    /* JADX INFO: renamed from: n */
    public ImageView f6502n;

    /* JADX INFO: renamed from: o */
    public IAMapDelegate f6503o;

    /* JADX INFO: renamed from: a */
    public final void m4160a() {
        try {
            removeAllViews();
            C3908dx.m3950a(this.f6489a);
            C3908dx.m3950a(this.f6490b);
            C3908dx.m3950a(this.f6491c);
            C3908dx.m3950a(this.f6492d);
            C3908dx.m3950a(this.f6493e);
            C3908dx.m3950a(this.f6494f);
            this.f6489a = null;
            this.f6490b = null;
            this.f6491c = null;
            this.f6492d = null;
            this.f6493e = null;
            this.f6494f = null;
            Bitmap bitmap = this.f6495g;
            if (bitmap != null) {
                C3908dx.m3950a(bitmap);
                this.f6495g = null;
            }
            Bitmap bitmap2 = this.f6496h;
            if (bitmap2 != null) {
                C3908dx.m3950a(bitmap2);
                this.f6496h = null;
            }
            Bitmap bitmap3 = this.f6497i;
            if (bitmap3 != null) {
                C3908dx.m3950a(bitmap3);
                this.f6497i = null;
            }
            Bitmap bitmap4 = this.f6498j;
            if (bitmap4 != null) {
                C3908dx.m3950a(bitmap4);
                this.f6495g = null;
            }
            Bitmap bitmap5 = this.f6499k;
            if (bitmap5 != null) {
                C3908dx.m3950a(bitmap5);
                this.f6499k = null;
            }
            Bitmap bitmap6 = this.f6500l;
            if (bitmap6 != null) {
                C3908dx.m3950a(bitmap6);
                this.f6500l = null;
            }
            this.f6501m = null;
            this.f6502n = null;
        } catch (Throwable th) {
            C3987gv.m4789b(th, "ZoomControllerView", "destory");
            th.printStackTrace();
        }
    }

    public C3924em(Context context, IAMapDelegate iAMapDelegate) {
        super(context);
        this.f6503o = iAMapDelegate;
        try {
            Bitmap bitmapM3934a = C3908dx.m3934a(context, "zoomin_selected.png");
            this.f6495g = bitmapM3934a;
            this.f6489a = C3908dx.m3935a(bitmapM3934a, C4112w.f7976a);
            Bitmap bitmapM3934a2 = C3908dx.m3934a(context, "zoomin_unselected.png");
            this.f6496h = bitmapM3934a2;
            this.f6490b = C3908dx.m3935a(bitmapM3934a2, C4112w.f7976a);
            Bitmap bitmapM3934a3 = C3908dx.m3934a(context, "zoomout_selected.png");
            this.f6497i = bitmapM3934a3;
            this.f6491c = C3908dx.m3935a(bitmapM3934a3, C4112w.f7976a);
            Bitmap bitmapM3934a4 = C3908dx.m3934a(context, "zoomout_unselected.png");
            this.f6498j = bitmapM3934a4;
            this.f6492d = C3908dx.m3935a(bitmapM3934a4, C4112w.f7976a);
            Bitmap bitmapM3934a5 = C3908dx.m3934a(context, "zoomin_pressed.png");
            this.f6499k = bitmapM3934a5;
            this.f6493e = C3908dx.m3935a(bitmapM3934a5, C4112w.f7976a);
            Bitmap bitmapM3934a6 = C3908dx.m3934a(context, "zoomout_pressed.png");
            this.f6500l = bitmapM3934a6;
            this.f6494f = C3908dx.m3935a(bitmapM3934a6, C4112w.f7976a);
            ImageView imageView = new ImageView(context);
            this.f6501m = imageView;
            imageView.setImageBitmap(this.f6489a);
            this.f6501m.setClickable(true);
            ImageView imageView2 = new ImageView(context);
            this.f6502n = imageView2;
            imageView2.setImageBitmap(this.f6491c);
            this.f6502n.setClickable(true);
            this.f6501m.setOnTouchListener(new View.OnTouchListener() { // from class: com.amap.api.col.3l.em.1
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    try {
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (C3924em.this.f6503o.getZoomLevel() < C3924em.this.f6503o.getMaxZoomLevel() && C3924em.this.f6503o.isMaploaded()) {
                        if (motionEvent.getAction() == 0) {
                            C3924em.this.f6501m.setImageBitmap(C3924em.this.f6493e);
                        } else if (motionEvent.getAction() == 1) {
                            C3924em.this.f6501m.setImageBitmap(C3924em.this.f6489a);
                            try {
                                C3924em.this.f6503o.animateCamera(C3817al.m3248a());
                            } catch (RemoteException e) {
                                C3987gv.m4789b(e, "ZoomControllerView", "zoomin ontouch");
                                e.printStackTrace();
                            }
                        }
                        return false;
                    }
                    return false;
                }
            });
            this.f6502n.setOnTouchListener(new View.OnTouchListener() { // from class: com.amap.api.col.3l.em.2
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    try {
                    } catch (Throwable th) {
                        C3987gv.m4789b(th, "ZoomControllerView", "zoomout ontouch");
                        th.printStackTrace();
                    }
                    if (C3924em.this.f6503o.getZoomLevel() > C3924em.this.f6503o.getMinZoomLevel() && C3924em.this.f6503o.isMaploaded()) {
                        if (motionEvent.getAction() == 0) {
                            C3924em.this.f6502n.setImageBitmap(C3924em.this.f6494f);
                        } else if (motionEvent.getAction() == 1) {
                            C3924em.this.f6502n.setImageBitmap(C3924em.this.f6491c);
                            C3924em.this.f6503o.animateCamera(C3817al.m3259b());
                        }
                        return false;
                    }
                    return false;
                }
            });
            this.f6501m.setPadding(0, 0, 20, -2);
            this.f6502n.setPadding(0, 0, 20, 20);
            setOrientation(1);
            addView(this.f6501m);
            addView(this.f6502n);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "ZoomControllerView", AtomString.ATOM_EXT_create);
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4161a(float f) {
        try {
            if (f < this.f6503o.getMaxZoomLevel() && f > this.f6503o.getMinZoomLevel()) {
                this.f6501m.setImageBitmap(this.f6489a);
                this.f6502n.setImageBitmap(this.f6491c);
            } else if (f == this.f6503o.getMinZoomLevel()) {
                this.f6502n.setImageBitmap(this.f6492d);
                this.f6501m.setImageBitmap(this.f6489a);
            } else if (f == this.f6503o.getMaxZoomLevel()) {
                this.f6501m.setImageBitmap(this.f6490b);
                this.f6502n.setImageBitmap(this.f6491c);
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "ZoomControllerView", "setZoomBitmap");
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4162a(int i) {
        try {
            C3919eh.a aVar = (C3919eh.a) getLayoutParams();
            if (i == 1) {
                aVar.f6447e = 16;
            } else if (i == 2) {
                aVar.f6447e = 80;
            }
            setLayoutParams(aVar);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "ZoomControllerView", "setZoomPosition");
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4163a(boolean z) {
        if (z) {
            setVisibility(0);
        } else {
            setVisibility(8);
        }
    }
}
