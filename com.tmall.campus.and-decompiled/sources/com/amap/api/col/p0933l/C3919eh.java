package com.amap.api.col.p0933l;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import com.amap.api.col.p0933l.C3917ef;
import com.amap.api.maps.MapsInitializer;
import com.amap.api.maps.interfaces.IGlOverlayLayer;
import com.amap.api.maps.model.BasePointOverlay;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.base.amap.api.mapcore.BaseOverlayImp;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.IGLSurfaceView;
import com.autonavi.base.amap.mapcore.FPoint;
import com.autonavi.base.amap.mapcore.MapConfig;
import com.autonavi.base.p230ae.gmap.GLMapState;
import com.autonavi.base.p230ae.gmap.listener.AMapWidgetListener;

/* JADX INFO: renamed from: com.amap.api.col.3l.eh */
/* JADX INFO: compiled from: MapOverlayViewGroup.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3919eh extends ViewGroup implements InterfaceC3920ei {

    /* JADX INFO: renamed from: a */
    public C3921ej f6417a;

    /* JADX INFO: renamed from: b */
    public C3827av f6418b;

    /* JADX INFO: renamed from: c */
    public IAMapDelegate f6419c;

    /* JADX INFO: renamed from: d */
    public IGlOverlayLayer f6420d;

    /* JADX INFO: renamed from: e */
    public Context f6421e;

    /* JADX INFO: renamed from: f */
    public C3923el f6422f;

    /* JADX INFO: renamed from: g */
    public C3918eg f6423g;

    /* JADX INFO: renamed from: h */
    public C3916ee f6424h;

    /* JADX INFO: renamed from: i */
    public C3922ek f6425i;

    /* JADX INFO: renamed from: j */
    public C3915ed f6426j;

    /* JADX INFO: renamed from: k */
    public C3917ef f6427k;

    /* JADX INFO: renamed from: l */
    public C3924em f6428l;

    /* JADX INFO: renamed from: m */
    public View f6429m;

    /* JADX INFO: renamed from: n */
    public BasePointOverlay f6430n;

    /* JADX INFO: renamed from: o */
    public Drawable f6431o;

    /* JADX INFO: renamed from: p */
    public boolean f6432p;

    /* JADX INFO: renamed from: q */
    public View f6433q;

    /* JADX INFO: renamed from: r */
    public boolean f6434r;

    /* JADX INFO: renamed from: s */
    public boolean f6435s;

    /* JADX INFO: renamed from: t */
    public boolean f6436t;

    @Override // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public final boolean isInfoWindowShown() {
        return false;
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: j */
    public final View mo4118j() {
        return this;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ View m4080f(C3919eh c3919eh) {
        c3919eh.f6429m = null;
        return null;
    }

    public C3919eh(Context context, IAMapDelegate iAMapDelegate, IGlOverlayLayer iGlOverlayLayer) {
        super(context);
        this.f6431o = null;
        int i = 1;
        this.f6432p = true;
        this.f6435s = true;
        this.f6436t = true;
        try {
            this.f6420d = iGlOverlayLayer;
            this.f6419c = iAMapDelegate;
            this.f6421e = context;
            this.f6417a = new C3921ej();
            this.f6426j = new C3915ed(context);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (this.f6419c.getGLMapView() != null) {
                addView(this.f6419c.getGLMapView(), 0, layoutParams);
            } else {
                i = 0;
            }
            addView(this.f6426j, i, layoutParams);
            if (this.f6435s) {
                return;
            }
            m4084a(context);
        } catch (Throwable th) {
            th.printStackTrace();
            C3908dx.m3952a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4084a(Context context) {
        C3923el c3923el = new C3923el(context);
        this.f6422f = c3923el;
        c3923el.m4145c(this.f6436t);
        this.f6425i = new C3922ek(context, this.f6419c);
        this.f6427k = new C3917ef(context);
        this.f6428l = new C3924em(context, this.f6419c);
        this.f6423g = new C3918eg(context, this.f6419c);
        this.f6424h = new C3916ee(context, this.f6419c);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        addView(this.f6422f, layoutParams);
        addView(this.f6425i, layoutParams);
        addView(this.f6427k, new ViewGroup.LayoutParams(-2, -2));
        addView(this.f6428l, new a(new FPoint(0.0f, 0.0f), 83));
        addView(this.f6423g, new a(FPoint.obtain(0.0f, 0.0f), 83));
        addView(this.f6424h, new a(FPoint.obtain(0.0f, 0.0f), 51));
        this.f6424h.setVisibility(8);
        this.f6419c.setMapWidgetListener(new AMapWidgetListener() { // from class: com.amap.api.col.3l.eh.1
            @Override // com.autonavi.base.p230ae.gmap.listener.AMapWidgetListener
            public final void setFrontViewVisibility(boolean z) {
            }

            @Override // com.autonavi.base.p230ae.gmap.listener.AMapWidgetListener
            public final void invalidateScaleView() {
                if (C3919eh.this.f6425i == null) {
                    return;
                }
                C3919eh.this.f6425i.post(new Runnable() { // from class: com.amap.api.col.3l.eh.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C3919eh.this.f6425i.m4131b();
                    }
                });
            }

            @Override // com.autonavi.base.p230ae.gmap.listener.AMapWidgetListener
            public final void invalidateCompassView() {
                if (C3919eh.this.f6424h == null) {
                    return;
                }
                C3919eh.this.f6424h.post(new Runnable() { // from class: com.amap.api.col.3l.eh.1.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C3919eh.this.f6424h.m4038b();
                    }
                });
            }

            @Override // com.autonavi.base.p230ae.gmap.listener.AMapWidgetListener
            public final void invalidateZoomController(final float f) {
                if (C3919eh.this.f6428l == null) {
                    return;
                }
                C3919eh.this.f6428l.post(new Runnable() { // from class: com.amap.api.col.3l.eh.1.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C3919eh.this.f6428l.m4161a(f);
                    }
                });
            }
        });
        try {
            if (this.f6419c.getUiSettings().isMyLocationButtonEnabled()) {
                return;
            }
            this.f6423g.setVisibility(8);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMapDelegateImpGLSurfaceView", "locationView gone");
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: a */
    public final void mo4093a(Boolean bool) {
        C3917ef c3917ef = this.f6427k;
        if (c3917ef == null) {
            this.f6417a.m4122a(this, bool);
        } else if (c3917ef != null && bool.booleanValue() && this.f6419c.canShowIndoorSwitch()) {
            this.f6427k.m4060a(true);
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: b */
    public final void mo4099b(Boolean bool) {
        C3924em c3924em = this.f6428l;
        if (c3924em == null) {
            this.f6417a.m4122a(this, bool);
        } else {
            c3924em.m4163a(bool.booleanValue());
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: c */
    public final void mo4103c(Boolean bool) {
        if (this.f6423g == null) {
            this.f6417a.m4122a(this, bool);
        } else if (bool.booleanValue()) {
            this.f6423g.setVisibility(0);
        } else {
            this.f6423g.setVisibility(8);
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: d */
    public final void mo4106d(Boolean bool) {
        C3916ee c3916ee = this.f6424h;
        if (c3916ee == null) {
            this.f6417a.m4122a(this, bool);
        } else {
            c3916ee.m4037a(bool.booleanValue());
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: e */
    public final void mo4109e(Boolean bool) {
        C3922ek c3922ek = this.f6425i;
        if (c3922ek == null) {
            this.f6417a.m4122a(this, bool);
        } else {
            c3922ek.m4130a(bool.booleanValue());
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: f */
    public final void mo4111f(Boolean bool) {
        C3923el c3923el = this.f6422f;
        if (c3923el == null) {
            this.f6417a.m4122a(this, bool);
        } else {
            c3923el.setVisibility(bool.booleanValue() ? 0 : 8);
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: a */
    public final void mo4097a(String str, Boolean bool, Integer num) {
        if (this.f6422f == null) {
            this.f6417a.m4122a(this, str, bool, num);
            return;
        }
        if (num.intValue() == 2) {
            this.f6422f.m4142b(bool.booleanValue());
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f6422f.m4138a(str, num.intValue());
            this.f6422f.m4147d(bool.booleanValue());
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: a */
    public final void mo4094a(Float f) {
        C3924em c3924em = this.f6428l;
        if (c3924em == null) {
            this.f6417a.m4122a(this, f);
        } else if (c3924em != null) {
            c3924em.m4161a(f.floatValue());
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: a */
    public final void mo4095a(Integer num) {
        C3924em c3924em = this.f6428l;
        if (c3924em == null) {
            this.f6417a.m4122a(this, num);
        } else if (c3924em != null) {
            c3924em.m4162a(num.intValue());
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: b */
    public final void mo4100b(Integer num) {
        C3923el c3923el = this.f6422f;
        if (c3923el == null) {
            this.f6417a.m4122a(this, num);
        } else if (c3923el != null) {
            c3923el.m4136a(num.intValue());
            this.f6422f.postInvalidate();
            m4119k();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m4119k() {
        C3922ek c3922ek = this.f6425i;
        if (c3922ek == null) {
            this.f6417a.m4122a(this, new Object[0]);
        } else {
            if (c3922ek == null || c3922ek.getVisibility() != 0) {
                return;
            }
            this.f6425i.postInvalidate();
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: c */
    public final void mo4104c(Integer num) {
        C3923el c3923el = this.f6422f;
        if (c3923el == null) {
            this.f6417a.m4122a(this, num);
        } else if (c3923el != null) {
            c3923el.m4141b(num.intValue());
            m4119k();
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: d */
    public final void mo4107d(Integer num) {
        C3923el c3923el = this.f6422f;
        if (c3923el == null) {
            this.f6417a.m4122a(this, num);
        } else if (c3923el != null) {
            c3923el.m4144c(num.intValue());
            m4119k();
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: a */
    public final float mo4081a(int i) {
        if (this.f6422f == null) {
            return 0.0f;
        }
        m4119k();
        return this.f6422f.m4146d(i);
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: a */
    public final void mo4096a(Integer num, Float f) {
        C3923el c3923el = this.f6422f;
        if (c3923el == null) {
            this.f6417a.m4122a(this, num, f);
        } else if (c3923el != null) {
            c3923el.m4137a(num.intValue(), f.floatValue());
            m4119k();
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public final void setInfoWindowAdapterManager(C3827av c3827av) {
        this.f6418b = c3827av;
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: a */
    public final Point mo4082a() {
        C3923el c3923el = this.f6422f;
        if (c3923el == null) {
            return null;
        }
        return c3923el.m4140b();
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: g */
    public final void mo4113g(Boolean bool) {
        C3923el c3923el = this.f6422f;
        if (c3923el == null) {
            this.f6417a.m4122a(this, bool);
            return;
        }
        if (c3923el != null && bool.booleanValue()) {
            this.f6422f.m4139a(true);
            return;
        }
        C3923el c3923el2 = this.f6422f;
        if (c3923el2 != null) {
            c3923el2.m4139a(false);
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: b */
    public final boolean mo4101b() {
        C3923el c3923el = this.f6422f;
        if (c3923el != null) {
            return c3923el.m4148d();
        }
        return false;
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: c */
    public final void mo4102c() {
        C3923el c3923el = this.f6422f;
        if (c3923el == null) {
            this.f6417a.m4122a(this, new Object[0]);
        } else if (c3923el != null) {
            c3923el.m4143c();
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: d */
    public final C3915ed mo4105d() {
        return this.f6426j;
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: e */
    public final C3917ef mo4108e() {
        return this.f6427k;
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: f */
    public final C3923el mo4110f() {
        return this.f6422f;
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: a */
    public final void mo4092a(CameraPosition cameraPosition) {
        if (this.f6422f == null) {
            this.f6417a.m4122a(this, cameraPosition);
            return;
        }
        if (this.f6419c.getUiSettings().isLogoEnable()) {
            if (MapsInitializer.isLoadWorldGridMap() && cameraPosition.zoom >= 6.0f) {
                LatLng latLng = cameraPosition.target;
                if (!C3901dq.m3885a(latLng.latitude, latLng.longitude)) {
                    this.f6422f.setVisibility(8);
                    return;
                }
            }
            if (this.f6419c.getMaskLayerType() == -1) {
                this.f6422f.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m4120l() {
        C3924em c3924em = this.f6428l;
        if (c3924em != null) {
            c3924em.m4160a();
        }
        C3922ek c3922ek = this.f6425i;
        if (c3922ek != null) {
            c3922ek.m4127a();
        }
        C3923el c3923el = this.f6422f;
        if (c3923el != null) {
            c3923el.m4135a();
        }
        C3918eg c3918eg = this.f6423g;
        if (c3918eg != null) {
            c3918eg.m4073a();
        }
        C3916ee c3916ee = this.f6424h;
        if (c3916ee != null) {
            c3916ee.m4036a();
        }
        C3917ef c3917ef = this.f6427k;
        if (c3917ef != null) {
            c3917ef.m4055a();
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: a */
    public final void mo4098a(boolean z) {
        C3923el c3923el = this.f6422f;
        if (c3923el != null) {
            c3923el.m4145c(z);
        }
        this.f6436t = z;
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.eh$a */
    /* JADX INFO: compiled from: MapOverlayViewGroup.java */
    public static class a extends ViewGroup.LayoutParams {

        /* JADX INFO: renamed from: a */
        public FPoint f6443a;

        /* JADX INFO: renamed from: b */
        public boolean f6444b;

        /* JADX INFO: renamed from: c */
        public int f6445c;

        /* JADX INFO: renamed from: d */
        public int f6446d;

        /* JADX INFO: renamed from: e */
        public int f6447e;

        public a(FPoint fPoint, int i) {
            this(-2, -2, ((PointF) fPoint).x, ((PointF) fPoint).y, 0, 0, i);
        }

        public a(int i, int i2, float f, float f2, int i3, int i4, int i5) {
            super(i, i2);
            FPoint fPoint = new FPoint();
            this.f6443a = fPoint;
            this.f6444b = false;
            ((PointF) fPoint).x = f;
            ((PointF) fPoint).y = f2;
            this.f6445c = i3;
            this.f6446d = i4;
            this.f6447e = i5;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        try {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt != null) {
                    if (childAt.getLayoutParams() instanceof a) {
                        m4090a(childAt, (a) childAt.getLayoutParams());
                    } else {
                        m4089a(childAt, childAt.getLayoutParams());
                    }
                }
            }
            C3923el c3923el = this.f6422f;
            if (c3923el != null) {
                c3923el.m4143c();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4089a(View view, ViewGroup.LayoutParams layoutParams) {
        int[] iArr = new int[2];
        m4088a(view, layoutParams.width, layoutParams.height, iArr);
        if (view instanceof C3917ef) {
            m4087a(view, iArr[0], iArr[1], 20, (this.f6419c.getWaterMarkerPositon().y - 80) - iArr[1], 51);
        } else {
            m4087a(view, iArr[0], iArr[1], 0, 0, 51);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4090a(View view, a aVar) {
        int[] iArr = new int[2];
        m4088a(view, ((ViewGroup.LayoutParams) aVar).width, ((ViewGroup.LayoutParams) aVar).height, iArr);
        if (view instanceof C3924em) {
            m4087a(view, iArr[0], iArr[1], getWidth() - iArr[0], getHeight(), aVar.f6447e);
            return;
        }
        if (view instanceof C3918eg) {
            m4087a(view, iArr[0], iArr[1], getWidth() - iArr[0], iArr[1], aVar.f6447e);
            return;
        }
        if (view instanceof C3916ee) {
            m4087a(view, iArr[0], iArr[1], 0, 0, aVar.f6447e);
            return;
        }
        if (aVar.f6443a != null) {
            IPoint iPointObtain = IPoint.obtain();
            MapConfig mapConfig = this.f6419c.getMapConfig();
            GLMapState mapProjection = this.f6419c.getMapProjection();
            if (mapConfig != null && mapProjection != null) {
                FPoint fPoint = aVar.f6443a;
                ((Point) iPointObtain).x = (int) ((PointF) fPoint).x;
                ((Point) iPointObtain).y = (int) ((PointF) fPoint).y;
            }
            int i = ((Point) iPointObtain).x + aVar.f6445c;
            ((Point) iPointObtain).x = i;
            int i2 = ((Point) iPointObtain).y + aVar.f6446d;
            ((Point) iPointObtain).y = i2;
            m4087a(view, iArr[0], iArr[1], i, i2, aVar.f6447e);
            iPointObtain.recycle();
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public final void showInfoWindow(BasePointOverlay basePointOverlay) {
        if (basePointOverlay == null) {
            return;
        }
        try {
            C3827av c3827av = this.f6418b;
            if (!(c3827av != null && c3827av.m3350a() && basePointOverlay.getTitle() == null && basePointOverlay.getSnippet() == null) && basePointOverlay.isInfoWindowEnable()) {
                BasePointOverlay basePointOverlay2 = this.f6430n;
                if (basePointOverlay2 != null && !basePointOverlay2.getId().equals(basePointOverlay.getId())) {
                    hideInfoWindow();
                }
                if (this.f6418b != null) {
                    this.f6430n = basePointOverlay;
                    this.f6434r = true;
                    this.f6420d.getNativeProperties(basePointOverlay.getId(), "setInfoWindowShown", new Object[]{Boolean.TRUE});
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public final void showInfoWindow(BaseOverlayImp baseOverlayImp) {
        if (baseOverlayImp == null) {
            return;
        }
        try {
            C3827av c3827av = this.f6418b;
            if (!(c3827av != null && c3827av.m3350a() && baseOverlayImp.getTitle() == null && baseOverlayImp.getSnippet() == null) && baseOverlayImp.isInfoWindowEnable()) {
                BasePointOverlay basePointOverlay = this.f6430n;
                if (basePointOverlay != null && !basePointOverlay.getId().equals(baseOverlayImp.getId())) {
                    hideInfoWindow();
                }
                if (this.f6418b != null) {
                    baseOverlayImp.setInfoWindowShown(true);
                    this.f6434r = true;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final View m4083a(BasePointOverlay basePointOverlay) throws RemoteException {
        View viewM3342a;
        View viewM3342a2;
        View viewM3342a3 = null;
        if (basePointOverlay instanceof Marker) {
            try {
                if (this.f6431o == null) {
                    this.f6431o = C3897dm.m3856a(this.f6421e, "infowindow_bg.9.png");
                }
            } catch (Throwable th) {
                C3987gv.m4789b(th, "MapOverlayViewGroup", "showInfoWindow decodeDrawableFromAsset");
                th.printStackTrace();
            }
            try {
                if (this.f6434r) {
                    viewM3342a = this.f6418b.m3342a(basePointOverlay);
                    if (viewM3342a == null) {
                        try {
                            viewM3342a = this.f6418b.m3351b(basePointOverlay);
                        } catch (Throwable th2) {
                            th = th2;
                            viewM3342a3 = viewM3342a;
                            C3987gv.m4789b(th, "MapOverlayViewGroup", "getInfoWindow or getInfoContents");
                            th.printStackTrace();
                        }
                    }
                    this.f6433q = viewM3342a;
                    this.f6434r = false;
                } else {
                    viewM3342a = this.f6433q;
                }
                if (viewM3342a != null) {
                    viewM3342a3 = viewM3342a;
                } else {
                    if (!this.f6418b.m3350a()) {
                        return null;
                    }
                    viewM3342a3 = this.f6418b.m3342a(basePointOverlay);
                }
                if (viewM3342a3 != null && viewM3342a3.getBackground() == null) {
                    viewM3342a3.setBackground(this.f6431o);
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            try {
                if (this.f6431o == null) {
                    this.f6431o = C3897dm.m3856a(this.f6421e, "infowindow_bg.9.png");
                }
            } catch (Throwable th4) {
                C3987gv.m4789b(th4, "MapOverlayViewGroup", "showInfoWindow decodeDrawableFromAsset");
                th4.printStackTrace();
            }
            try {
                if (this.f6434r) {
                    viewM3342a2 = this.f6418b.m3342a(basePointOverlay);
                    if (viewM3342a2 == null) {
                        try {
                            viewM3342a2 = this.f6418b.m3351b(basePointOverlay);
                        } catch (Throwable th5) {
                            th = th5;
                            viewM3342a3 = viewM3342a2;
                            C3987gv.m4789b(th, "MapOverlayViewGroup", "getInfoWindow or getInfoContents");
                            th.printStackTrace();
                            return viewM3342a3;
                        }
                    }
                    this.f6433q = viewM3342a2;
                    this.f6434r = false;
                } else {
                    viewM3342a2 = this.f6433q;
                }
                if (viewM3342a2 != null) {
                    viewM3342a3 = viewM3342a2;
                } else {
                    if (!this.f6418b.m3350a()) {
                        return null;
                    }
                    viewM3342a3 = this.f6418b.m3342a(basePointOverlay);
                }
                if (viewM3342a3.getBackground() == null) {
                    viewM3342a3.setBackground(this.f6431o);
                }
                return viewM3342a3;
            } catch (Throwable th6) {
                th = th6;
            }
        }
        return viewM3342a3;
    }

    @Override // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public final void redrawInfoWindow() {
        try {
            BasePointOverlay basePointOverlay = this.f6430n;
            if (basePointOverlay != null && this.f6420d.checkInBounds(basePointOverlay.getId())) {
                if (this.f6432p) {
                    FPoint fPointObtain = FPoint.obtain();
                    this.f6420d.getMarkerInfoWindowOffset(this.f6430n.getId(), fPointObtain);
                    int i = (int) ((PointF) fPointObtain).x;
                    int i2 = (int) (((PointF) fPointObtain).y + 2.0f);
                    fPointObtain.recycle();
                    View viewM4083a = m4083a(this.f6430n);
                    if (viewM4083a == null) {
                        View view = this.f6429m;
                        if (view == null || view.getVisibility() != 0) {
                            return;
                        }
                        hideInfoWindow();
                        return;
                    }
                    FPoint fPointObtain2 = FPoint.obtain();
                    this.f6420d.getOverlayScreenPos(this.f6430n.getId(), fPointObtain2);
                    m4086a(viewM4083a, (int) ((PointF) fPointObtain2).x, (int) ((PointF) fPointObtain2).y, i, i2);
                    View view2 = this.f6429m;
                    if (view2 != null) {
                        a aVar = (a) view2.getLayoutParams();
                        if (aVar != null) {
                            aVar.f6443a = FPoint.obtain(((PointF) fPointObtain2).x, ((PointF) fPointObtain2).y);
                            aVar.f6445c = i;
                            aVar.f6446d = i2;
                        }
                        onLayout(false, 0, 0, 0, 0);
                        if (this.f6418b.m3350a()) {
                            this.f6418b.m3349a(this.f6430n.getTitle(), this.f6430n.getSnippet());
                        }
                        if (this.f6429m.getVisibility() == 8) {
                            this.f6429m.setVisibility(0);
                        }
                    }
                    fPointObtain2.recycle();
                    return;
                }
                return;
            }
            View view3 = this.f6429m;
            if (view3 == null || view3.getVisibility() != 0) {
                return;
            }
            this.f6429m.setVisibility(8);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "MapOverlayViewGroup", "redrawInfoWindow");
            C3908dx.m3952a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4086a(View view, int i, int i2, int i3, int i4) throws RemoteException {
        int i5;
        int i6;
        if (view == null) {
            return;
        }
        View view2 = this.f6429m;
        if (view2 != null) {
            if (view == view2) {
                return;
            }
            view2.clearFocus();
            removeView(this.f6429m);
        }
        this.f6429m = view;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        this.f6429m.setDrawingCacheEnabled(true);
        this.f6429m.setDrawingCacheQuality(0);
        if (layoutParams != null) {
            int i7 = layoutParams.width;
            i6 = layoutParams.height;
            i5 = i7;
        } else {
            i5 = -2;
            i6 = -2;
        }
        addView(this.f6429m, new a(i5, i6, i, i2, i3, i4, 81));
    }

    @Override // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public final void hideInfoWindow() {
        try {
            IAMapDelegate iAMapDelegate = this.f6419c;
            if (iAMapDelegate == null || iAMapDelegate.getMainHandler() == null) {
                return;
            }
            this.f6419c.getMainHandler().post(new Runnable() { // from class: com.amap.api.col.3l.eh.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (C3919eh.this.f6429m != null) {
                        C3919eh.this.f6429m.clearFocus();
                        C3919eh c3919eh = C3919eh.this;
                        c3919eh.removeView(c3919eh.f6429m);
                        C3908dx.m3951a(C3919eh.this.f6429m.getBackground());
                        C3908dx.m3951a(C3919eh.this.f6431o);
                        C3919eh.m4080f(C3919eh.this);
                    }
                }
            });
            BasePointOverlay basePointOverlay = this.f6430n;
            if (basePointOverlay != null) {
                this.f6420d.getNativeProperties(basePointOverlay.getId(), "setInfoWindowShown", new Object[]{Boolean.FALSE});
            }
            this.f6430n = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4088a(View view, int i, int i2, int[] iArr) {
        View view2;
        if ((view instanceof ListView) && (view2 = (View) view.getParent()) != null) {
            iArr[0] = view2.getWidth();
            iArr[1] = view2.getHeight();
        }
        if (i <= 0 || i2 <= 0) {
            view.measure(0, 0);
        }
        if (i == -2) {
            iArr[0] = view.getMeasuredWidth();
        } else if (i == -1) {
            iArr[0] = getMeasuredWidth();
        } else {
            iArr[0] = i;
        }
        if (i2 == -2) {
            iArr[1] = view.getMeasuredHeight();
        } else if (i2 == -1) {
            iArr[1] = getMeasuredHeight();
        } else {
            iArr[1] = i2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4087a(View view, int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7 = i5 & 7;
        int i8 = i5 & 112;
        if (i7 == 5) {
            i3 -= i;
        } else if (i7 == 1) {
            i3 -= i / 2;
        }
        if (i8 == 80) {
            i4 -= i2;
        } else {
            if (i8 == 17) {
                i6 = i2 / 2;
            } else if (i8 == 16) {
                i4 /= 2;
                i6 = i2 / 2;
            }
            i4 -= i6;
        }
        view.layout(i3, i4, i3 + i, i4 + i2);
        if (view instanceof IGLSurfaceView) {
            this.f6419c.changeSize(i, i2);
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: g */
    public final void mo4112g() {
        hideInfoWindow();
        C3908dx.m3951a(this.f6431o);
        m4120l();
        removeAllViews();
        this.f6433q = null;
    }

    @Override // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public final boolean onInfoWindowTap(MotionEvent motionEvent) {
        return (this.f6429m == null || this.f6430n == null || !C3908dx.m3958a(new Rect(this.f6429m.getLeft(), this.f6429m.getTop(), this.f6429m.getRight(), this.f6429m.getBottom()), (int) motionEvent.getX(), (int) motionEvent.getY())) ? false : true;
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: a */
    public final void mo4085a(Canvas canvas) {
        Bitmap drawingCache;
        View view = this.f6429m;
        if (view == null || this.f6430n == null || (drawingCache = view.getDrawingCache(true)) == null) {
            return;
        }
        canvas.drawBitmap(drawingCache, this.f6429m.getLeft(), this.f6429m.getTop(), new Paint());
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: a */
    public final void mo4091a(C3917ef.a aVar) {
        C3917ef c3917ef = this.f6427k;
        if (c3917ef == null) {
            this.f6417a.m4122a(this, aVar);
        } else {
            c3917ef.m4058a(aVar);
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: h */
    public final void mo4114h() {
        C3916ee c3916ee = this.f6424h;
        if (c3916ee == null) {
            this.f6417a.m4122a(this, new Object[0]);
        } else {
            c3916ee.m4038b();
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: h */
    public final void mo4115h(Boolean bool) {
        C3918eg c3918eg = this.f6423g;
        if (c3918eg == null) {
            this.f6417a.m4122a(this, bool);
        } else {
            c3918eg.m4074a(bool.booleanValue());
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: i */
    public final void mo4117i(Boolean bool) {
        C3917ef c3917ef = this.f6427k;
        if (c3917ef == null) {
            this.f6417a.m4122a(this, bool);
        } else {
            c3917ef.m4060a(bool.booleanValue());
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3920ei
    /* JADX INFO: renamed from: i */
    public final void mo4116i() {
        Context context;
        if (!this.f6435s || (context = this.f6421e) == null) {
            return;
        }
        m4084a(context);
        C3921ej c3921ej = this.f6417a;
        if (c3921ej != null) {
            c3921ej.m4121a();
        }
    }
}
