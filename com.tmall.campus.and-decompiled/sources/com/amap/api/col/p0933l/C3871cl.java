package com.amap.api.col.p0933l;

import android.animation.Animator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.location.Location;
import android.os.RemoteException;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.Circle;
import com.amap.api.maps.model.CircleOptions;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.maps.model.MyLocationStyle;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.p230ae.gmap.GLMapState;

/* JADX INFO: renamed from: com.amap.api.col.3l.cl */
/* JADX INFO: compiled from: MyLocationOverlay.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3871cl {

    /* JADX INFO: renamed from: b */
    public ValueAnimator f6119b;

    /* JADX INFO: renamed from: e */
    public IAMapDelegate f6122e;

    /* JADX INFO: renamed from: f */
    public Marker f6123f;

    /* JADX INFO: renamed from: g */
    public Circle f6124g;

    /* JADX INFO: renamed from: i */
    public LatLng f6126i;

    /* JADX INFO: renamed from: j */
    public double f6127j;

    /* JADX INFO: renamed from: k */
    public Context f6128k;

    /* JADX INFO: renamed from: l */
    public C3810ae f6129l;

    /* JADX INFO: renamed from: h */
    public MyLocationStyle f6125h = new MyLocationStyle();

    /* JADX INFO: renamed from: m */
    public int f6130m = 4;

    /* JADX INFO: renamed from: n */
    public boolean f6131n = false;

    /* JADX INFO: renamed from: o */
    public boolean f6132o = false;

    /* JADX INFO: renamed from: p */
    public boolean f6133p = false;

    /* JADX INFO: renamed from: q */
    public boolean f6134q = false;

    /* JADX INFO: renamed from: r */
    public boolean f6135r = false;

    /* JADX INFO: renamed from: s */
    public boolean f6136s = false;

    /* JADX INFO: renamed from: a */
    public a f6118a = null;

    /* JADX INFO: renamed from: c */
    public Animator.AnimatorListener f6120c = new Animator.AnimatorListener() { // from class: com.amap.api.col.3l.cl.1
        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            C3871cl.this.m3670k();
        }
    };

    /* JADX INFO: renamed from: d */
    public ValueAnimator.AnimatorUpdateListener f6121d = new ValueAnimator.AnimatorUpdateListener() { // from class: com.amap.api.col.3l.cl.2
        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            try {
                if (C3871cl.this.f6124g != null) {
                    LatLng latLng = (LatLng) valueAnimator.getAnimatedValue();
                    C3871cl.this.f6124g.setCenter(latLng);
                    C3871cl.this.f6123f.setPosition(latLng);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    };

    public C3871cl(IAMapDelegate iAMapDelegate, Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f6128k = applicationContext;
        this.f6122e = iAMapDelegate;
        this.f6129l = new C3810ae(applicationContext, iAMapDelegate);
        m3654a(4, true);
    }

    /* JADX INFO: renamed from: a */
    public final void m3657a(MyLocationStyle myLocationStyle) {
        try {
            this.f6125h = myLocationStyle;
            m3658a(myLocationStyle.isMyLocationShowing());
            if (!this.f6125h.isMyLocationShowing()) {
                this.f6129l.m3233a(false);
                this.f6130m = this.f6125h.getMyLocationType();
                return;
            }
            m3671l();
            Marker marker = this.f6123f;
            if (marker == null && this.f6124g == null) {
                return;
            }
            this.f6129l.m3232a(marker);
            m3653a(this.f6125h.getMyLocationType());
        } catch (Throwable th) {
            C3987gv.m4789b(th, "MyLocationOverlay", "setMyLocationStyle");
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final MyLocationStyle m3651a() {
        return this.f6125h;
    }

    /* JADX INFO: renamed from: a */
    public final void m3653a(int i) {
        m3654a(i, false);
    }

    /* JADX INFO: renamed from: a */
    public final void m3654a(int i, boolean z) {
        this.f6130m = i;
        this.f6131n = false;
        this.f6133p = false;
        this.f6132o = false;
        this.f6135r = false;
        this.f6136s = false;
        if (i == 1) {
            this.f6132o = true;
            this.f6133p = true;
            this.f6134q = true;
        } else if (i == 2) {
            this.f6132o = true;
            this.f6134q = true;
        } else {
            if (i == 3) {
                this.f6132o = true;
            } else if (i == 4) {
                this.f6132o = true;
                this.f6135r = true;
                this.f6134q = false;
            } else if (i == 5) {
                this.f6135r = true;
                this.f6134q = false;
            } else if (i == 7) {
            }
            this.f6136s = true;
        }
        if (this.f6135r || this.f6136s) {
            if (this.f6136s) {
                this.f6129l.m3233a(true);
                if (!z) {
                    try {
                        this.f6122e.moveCamera(C3817al.m3249a(17.0f));
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                m3660b(45.0f);
            } else {
                this.f6129l.m3233a(false);
            }
            this.f6129l.m3231a();
            Marker marker = this.f6123f;
            if (marker != null) {
                marker.setFlat(true);
                return;
            }
            return;
        }
        Marker marker2 = this.f6123f;
        if (marker2 != null) {
            marker2.setFlat(false);
        }
        m3668i();
        m3667h();
        m3666g();
    }

    /* JADX INFO: renamed from: b */
    public final void m3659b() {
        C3810ae c3810ae;
        if (this.f6130m != 3 || (c3810ae = this.f6129l) == null) {
            return;
        }
        c3810ae.m3231a();
    }

    /* JADX INFO: renamed from: g */
    public final void m3666g() {
        this.f6129l.m3235b();
    }

    /* JADX INFO: renamed from: h */
    public final void m3667h() {
        m3660b(0.0f);
    }

    /* JADX INFO: renamed from: i */
    public final void m3668i() {
        m3669j();
    }

    /* JADX INFO: renamed from: b */
    public final void m3660b(float f) {
        IAMapDelegate iAMapDelegate = this.f6122e;
        if (iAMapDelegate == null) {
            return;
        }
        try {
            iAMapDelegate.moveCamera(C3817al.m3263c(f));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m3669j() {
        IAMapDelegate iAMapDelegate = this.f6122e;
        if (iAMapDelegate == null) {
            return;
        }
        try {
            iAMapDelegate.moveCamera(C3817al.m3264d(0.0f));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3655a(Location location) {
        if (location == null) {
            return;
        }
        m3658a(this.f6125h.isMyLocationShowing());
        if (this.f6125h.isMyLocationShowing()) {
            this.f6126i = new LatLng(location.getLatitude(), location.getLongitude());
            this.f6127j = location.getAccuracy();
            if (this.f6123f == null && this.f6124g == null) {
                m3671l();
            }
            Circle circle = this.f6124g;
            if (circle != null) {
                try {
                    double d = this.f6127j;
                    if (d != -1.0d) {
                        circle.setRadius(d);
                    }
                } catch (Throwable th) {
                    C3987gv.m4789b(th, "MyLocationOverlay", "setCentAndRadius");
                    th.printStackTrace();
                }
            }
            m3662c(location.getBearing());
            if (!this.f6126i.equals(this.f6123f.getPosition())) {
                m3656a(this.f6126i);
            } else {
                m3670k();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3662c(float f) {
        if (this.f6134q) {
            float f2 = f % 360.0f;
            if (f2 > 180.0f) {
                f2 -= 360.0f;
            } else if (f2 < -180.0f) {
                f2 += 360.0f;
            }
            Marker marker = this.f6123f;
            if (marker != null) {
                marker.setRotateAngle(-f2);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m3670k() {
        if (this.f6126i != null && this.f6132o) {
            if (this.f6133p && this.f6131n) {
                return;
            }
            this.f6131n = true;
            try {
                IPoint iPointObtain = IPoint.obtain();
                LatLng latLng = this.f6126i;
                GLMapState.lonlat2Geo(latLng.longitude, latLng.latitude, iPointObtain);
                this.f6122e.animateCamera(C3817al.m3252a(iPointObtain));
            } catch (Throwable th) {
                C3987gv.m4789b(th, "MyLocationOverlay", "moveMapToLocation");
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m3671l() {
        MyLocationStyle myLocationStyle = this.f6125h;
        if (myLocationStyle == null) {
            MyLocationStyle myLocationStyle2 = new MyLocationStyle();
            this.f6125h = myLocationStyle2;
            myLocationStyle2.myLocationIcon(BitmapDescriptorFactory.fromAsset("location_map_gps_locked.png"));
        } else if (myLocationStyle.getMyLocationIcon() == null || this.f6125h.getMyLocationIcon().getBitmap() == null) {
            this.f6125h.myLocationIcon(BitmapDescriptorFactory.fromAsset("location_map_gps_locked.png"));
        }
        m3673n();
    }

    /* JADX INFO: renamed from: c */
    public final void m3661c() throws RemoteException {
        m3672m();
        if (this.f6129l != null) {
            m3666g();
            this.f6129l = null;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m3672m() {
        Circle circle = this.f6124g;
        if (circle != null) {
            try {
                this.f6122e.removeGLOverlay(circle.getId());
            } catch (Throwable th) {
                C3987gv.m4789b(th, "MyLocationOverlay", "locationIconRemove");
                th.printStackTrace();
            }
            this.f6124g = null;
        }
        Marker marker = this.f6123f;
        if (marker != null) {
            marker.remove();
            this.f6123f = null;
            this.f6129l.m3232a((Marker) null);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3658a(boolean z) {
        Circle circle = this.f6124g;
        if (circle != null && circle.isVisible() != z) {
            this.f6124g.setVisible(z);
        }
        Marker marker = this.f6123f;
        if (marker == null || marker.isVisible() == z) {
            return;
        }
        this.f6123f.setVisible(z);
    }

    /* JADX INFO: renamed from: n */
    public final void m3673n() {
        try {
            if (this.f6124g == null) {
                this.f6124g = this.f6122e.addCircle(new CircleOptions().zIndex(1.0f));
            }
            Circle circle = this.f6124g;
            if (circle != null) {
                if (circle.getStrokeWidth() != this.f6125h.getStrokeWidth()) {
                    this.f6124g.setStrokeWidth(this.f6125h.getStrokeWidth());
                }
                if (this.f6124g.getFillColor() != this.f6125h.getRadiusFillColor()) {
                    this.f6124g.setFillColor(this.f6125h.getRadiusFillColor());
                }
                if (this.f6124g.getStrokeColor() != this.f6125h.getStrokeColor()) {
                    this.f6124g.setStrokeColor(this.f6125h.getStrokeColor());
                }
                LatLng latLng = this.f6126i;
                if (latLng != null) {
                    this.f6124g.setCenter(latLng);
                }
                this.f6124g.setRadius(this.f6127j);
                this.f6124g.setVisible(true);
            }
            if (this.f6123f == null) {
                this.f6123f = this.f6122e.addMarker(new MarkerOptions().visible(false));
            }
            Marker marker = this.f6123f;
            if (marker != null) {
                if (marker.getAnchorU() != this.f6125h.getAnchorU() || this.f6123f.getAnchorV() != this.f6125h.getAnchorV()) {
                    this.f6123f.setAnchor(this.f6125h.getAnchorU(), this.f6125h.getAnchorV());
                }
                if (this.f6123f.getIcons() == null || this.f6123f.getIcons().size() == 0) {
                    this.f6123f.setIcon(this.f6125h.getMyLocationIcon());
                } else if (this.f6125h.getMyLocationIcon() != null && !this.f6123f.getIcons().get(0).equals(this.f6125h.getMyLocationIcon())) {
                    this.f6123f.setIcon(this.f6125h.getMyLocationIcon());
                }
                LatLng latLng2 = this.f6126i;
                if (latLng2 != null) {
                    this.f6123f.setPosition(latLng2);
                    this.f6123f.setVisible(true);
                }
            }
            m3670k();
            this.f6129l.m3232a(this.f6123f);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "MyLocationOverlay", "myLocStyle");
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3652a(float f) {
        Marker marker = this.f6123f;
        if (marker != null) {
            marker.setRotateAngle(f);
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m3663d() {
        Marker marker = this.f6123f;
        if (marker != null) {
            return marker.getId();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final String m3664e() throws RemoteException {
        Circle circle = this.f6124g;
        if (circle != null) {
            return circle.getId();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final void m3665f() {
        this.f6124g = null;
        this.f6123f = null;
    }

    /* JADX INFO: renamed from: a */
    public final void m3656a(LatLng latLng) {
        LatLng position = this.f6123f.getPosition();
        if (position == null) {
            position = new LatLng(0.0d, 0.0d);
        }
        if (this.f6118a == null) {
            this.f6118a = new a();
        }
        ValueAnimator valueAnimator = this.f6119b;
        if (valueAnimator == null) {
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new a(), position, latLng);
            this.f6119b = valueAnimatorOfObject;
            valueAnimatorOfObject.addListener(this.f6120c);
            this.f6119b.addUpdateListener(this.f6121d);
        } else {
            valueAnimator.setObjectValues(position, latLng);
            this.f6119b.setEvaluator(this.f6118a);
        }
        if (position.latitude == 0.0d && position.longitude == 0.0d) {
            this.f6119b.setDuration(1L);
        } else {
            this.f6119b.setDuration(1000L);
        }
        this.f6119b.start();
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.cl$a */
    /* JADX INFO: compiled from: MyLocationOverlay.java */
    public static class a implements TypeEvaluator {
        @Override // android.animation.TypeEvaluator
        public final Object evaluate(float f, Object obj, Object obj2) {
            LatLng latLng = (LatLng) obj;
            LatLng latLng2 = (LatLng) obj2;
            double d = latLng.latitude;
            double d2 = f;
            double d3 = d + ((latLng2.latitude - d) * d2);
            double d4 = latLng.longitude;
            return new LatLng(d3, d4 + (d2 * (latLng2.longitude - d4)));
        }
    }
}
