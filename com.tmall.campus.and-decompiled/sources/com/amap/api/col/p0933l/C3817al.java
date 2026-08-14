package com.amap.api.col.p0933l;

import android.graphics.Point;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.autonavi.amap.mapcore.AbstractCameraUpdateMessage;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.VirtualEarthProjection;

/* JADX INFO: renamed from: com.amap.api.col.3l.al */
/* JADX INFO: compiled from: CameraUpdateFactoryDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3817al {
    /* JADX INFO: renamed from: a */
    public static AbstractCameraUpdateMessage m3248a() {
        C3816ak c3816ak = new C3816ak();
        c3816ak.nowType = AbstractCameraUpdateMessage.Type.zoomBy;
        c3816ak.amount = 1.0f;
        return c3816ak;
    }

    /* JADX INFO: renamed from: b */
    public static AbstractCameraUpdateMessage m3259b() {
        C3816ak c3816ak = new C3816ak();
        c3816ak.nowType = AbstractCameraUpdateMessage.Type.zoomBy;
        c3816ak.amount = -1.0f;
        return c3816ak;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractCameraUpdateMessage m3250a(float f, float f2) {
        C3815aj c3815aj = new C3815aj();
        c3815aj.nowType = AbstractCameraUpdateMessage.Type.scrollBy;
        c3815aj.xPixel = f;
        c3815aj.yPixel = f2;
        return c3815aj;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractCameraUpdateMessage m3249a(float f) {
        C3814ai c3814ai = new C3814ai();
        c3814ai.nowType = AbstractCameraUpdateMessage.Type.newCameraPosition;
        c3814ai.zoom = f;
        return c3814ai;
    }

    /* JADX INFO: renamed from: b */
    public static AbstractCameraUpdateMessage m3260b(float f) {
        return m3251a(f, (Point) null);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractCameraUpdateMessage m3251a(float f, Point point) {
        C3816ak c3816ak = new C3816ak();
        c3816ak.nowType = AbstractCameraUpdateMessage.Type.zoomBy;
        c3816ak.amount = f;
        c3816ak.focus = point;
        return c3816ak;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractCameraUpdateMessage m3253a(CameraPosition cameraPosition) {
        LatLng latLng;
        C3814ai c3814ai = new C3814ai();
        c3814ai.nowType = AbstractCameraUpdateMessage.Type.newCameraPosition;
        if (cameraPosition != null && (latLng = cameraPosition.target) != null) {
            DPoint dPointLatLongToPixelsDouble = VirtualEarthProjection.latLongToPixelsDouble(latLng.latitude, latLng.longitude, 20);
            c3814ai.geoPoint = new DPoint(dPointLatLongToPixelsDouble.f20472x, dPointLatLongToPixelsDouble.f20473y);
            c3814ai.zoom = cameraPosition.zoom;
            c3814ai.bearing = cameraPosition.bearing;
            c3814ai.tilt = cameraPosition.tilt;
            c3814ai.cameraPosition = cameraPosition;
        }
        return c3814ai;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractCameraUpdateMessage m3252a(Point point) {
        C3814ai c3814ai = new C3814ai();
        c3814ai.nowType = AbstractCameraUpdateMessage.Type.newCameraPosition;
        c3814ai.geoPoint = new DPoint(point.x, point.y);
        return c3814ai;
    }

    /* JADX INFO: renamed from: c */
    public static AbstractCameraUpdateMessage m3263c(float f) {
        C3814ai c3814ai = new C3814ai();
        c3814ai.nowType = AbstractCameraUpdateMessage.Type.newCameraPosition;
        c3814ai.tilt = f;
        return c3814ai;
    }

    /* JADX INFO: renamed from: d */
    public static AbstractCameraUpdateMessage m3264d(float f) {
        C3814ai c3814ai = new C3814ai();
        c3814ai.nowType = AbstractCameraUpdateMessage.Type.newCameraPosition;
        c3814ai.bearing = f;
        return c3814ai;
    }

    /* JADX INFO: renamed from: b */
    public static AbstractCameraUpdateMessage m3261b(float f, Point point) {
        C3814ai c3814ai = new C3814ai();
        c3814ai.nowType = AbstractCameraUpdateMessage.Type.newCameraPosition;
        c3814ai.geoPoint = new DPoint(point.x, point.y);
        c3814ai.bearing = f;
        return c3814ai;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractCameraUpdateMessage m3254a(LatLng latLng) {
        return m3253a(CameraPosition.builder().target(latLng).zoom(Float.NaN).bearing(Float.NaN).tilt(Float.NaN).build());
    }

    /* JADX INFO: renamed from: a */
    public static AbstractCameraUpdateMessage m3255a(LatLng latLng, float f) {
        return m3253a(CameraPosition.builder().target(latLng).zoom(f).bearing(Float.NaN).tilt(Float.NaN).build());
    }

    /* JADX INFO: renamed from: a */
    public static AbstractCameraUpdateMessage m3256a(LatLngBounds latLngBounds, int i) {
        C3813ah c3813ah = new C3813ah();
        c3813ah.nowType = AbstractCameraUpdateMessage.Type.newLatLngBounds;
        c3813ah.bounds = latLngBounds;
        c3813ah.paddingLeft = i;
        c3813ah.paddingRight = i;
        c3813ah.paddingTop = i;
        c3813ah.paddingBottom = i;
        return c3813ah;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractCameraUpdateMessage m3257a(LatLngBounds latLngBounds, int i, int i2, int i3) {
        C3813ah c3813ah = new C3813ah();
        c3813ah.nowType = AbstractCameraUpdateMessage.Type.newLatLngBoundsWithSize;
        c3813ah.bounds = latLngBounds;
        c3813ah.paddingLeft = i3;
        c3813ah.paddingRight = i3;
        c3813ah.paddingTop = i3;
        c3813ah.paddingBottom = i3;
        c3813ah.width = i;
        c3813ah.height = i2;
        return c3813ah;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractCameraUpdateMessage m3258a(LatLngBounds latLngBounds, int i, int i2, int i3, int i4) {
        C3813ah c3813ah = new C3813ah();
        c3813ah.nowType = AbstractCameraUpdateMessage.Type.newLatLngBounds;
        c3813ah.bounds = latLngBounds;
        c3813ah.paddingLeft = i;
        c3813ah.paddingRight = i2;
        c3813ah.paddingTop = i3;
        c3813ah.paddingBottom = i4;
        return c3813ah;
    }

    /* JADX INFO: renamed from: c */
    public static AbstractCameraUpdateMessage m3262c() {
        return new C3814ai();
    }
}
