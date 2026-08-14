package com.amap.api.col.p0933l;

import com.amap.api.maps.model.LatLng;

/* JADX INFO: renamed from: com.amap.api.col.3l.ds */
/* JADX INFO: compiled from: SegmentsIntersect.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3903ds {
    /* JADX INFO: renamed from: a */
    public static double m3891a(LatLng latLng, LatLng latLng2, LatLng latLng3) {
        double d = latLng.latitude;
        double d2 = d - latLng3.latitude;
        double d3 = latLng.longitude;
        return ((d3 - latLng3.longitude) * (d - latLng2.latitude)) - ((d3 - latLng2.longitude) * d2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3893b(LatLng latLng, LatLng latLng2, LatLng latLng3) {
        double d = latLng.longitude;
        double d2 = latLng2.longitude;
        double d3 = d - d2 > 0.0d ? d : d2;
        if (d - d2 >= 0.0d) {
            d = d2;
        }
        double d4 = latLng.latitude;
        double d5 = latLng2.latitude;
        double d6 = d4 - d5 > 0.0d ? d4 : d5;
        if (d4 - d5 >= 0.0d) {
            d4 = d5;
        }
        double d7 = latLng3.longitude;
        if (d > d7 || d7 > d3) {
            return false;
        }
        double d8 = latLng3.latitude;
        return d4 <= d8 && d8 <= d6;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3892a(LatLng latLng, LatLng latLng2, LatLng latLng3, LatLng latLng4) {
        double dM3891a = m3891a(latLng3, latLng4, latLng);
        double dM3891a2 = m3891a(latLng3, latLng4, latLng2);
        double dM3891a3 = m3891a(latLng, latLng2, latLng3);
        double dM3891a4 = m3891a(latLng, latLng2, latLng4);
        if (((dM3891a > 0.0d && dM3891a2 < 0.0d) || (dM3891a < 0.0d && dM3891a2 > 0.0d)) && ((dM3891a3 > 0.0d && dM3891a4 < 0.0d) || (dM3891a3 < 0.0d && dM3891a4 > 0.0d))) {
            return true;
        }
        if (dM3891a == 0.0d && m3893b(latLng3, latLng4, latLng)) {
            return true;
        }
        if (dM3891a2 == 0.0d && m3893b(latLng3, latLng4, latLng2)) {
            return true;
        }
        if (dM3891a3 == 0.0d && m3893b(latLng, latLng2, latLng3)) {
            return true;
        }
        return dM3891a4 == 0.0d && m3893b(latLng, latLng2, latLng4);
    }
}
