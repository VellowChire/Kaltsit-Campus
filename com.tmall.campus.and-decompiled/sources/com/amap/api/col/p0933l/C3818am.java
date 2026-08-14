package com.amap.api.col.p0933l;

import android.content.Context;
import com.amap.api.maps.model.LatLng;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.util.C5661a;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.3l.am */
/* JADX INFO: compiled from: OffsetUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3818am {

    /* JADX INFO: renamed from: a */
    public static double f5843a = 3.141592653589793d;

    /* JADX INFO: renamed from: d */
    public static boolean f5846d = false;

    /* JADX INFO: renamed from: e */
    public static final double[] f5847e = {25.575374d, 120.391111d};

    /* JADX INFO: renamed from: f */
    public static final double[] f5848f = {21.405235d, 121.649046d};

    /* JADX INFO: renamed from: g */
    public static final List<LatLng> f5849g = new ArrayList(Arrays.asList(new LatLng(23.379947d, 119.757001d), new LatLng(24.983296d, 120.474496d), new LatLng(25.518722d, 121.359866d), new LatLng(25.41329d, 122.443582d), new LatLng(24.862708d, 122.288354d), new LatLng(24.461292d, 122.188319d), new LatLng(21.584761d, 120.968923d), new LatLng(21.830837d, 120.654445d)));

    /* JADX INFO: renamed from: b */
    public static double f5844b = 6378245.0d;

    /* JADX INFO: renamed from: c */
    public static double f5845c = 0.006693421622965943d;

    /* JADX INFO: renamed from: a */
    public static LatLng m3267a(Context context, LatLng latLng) {
        if (context == null) {
            return null;
        }
        if (!C3901dq.m3885a(latLng.latitude, latLng.longitude)) {
            return latLng;
        }
        DPoint dPointM3270a = m3270a(DPoint.obtain(latLng.longitude, latLng.latitude), f5846d);
        LatLng latLng2 = new LatLng(dPointM3270a.f20473y, dPointM3270a.f20472x, false);
        dPointM3270a.recycle();
        return latLng2;
    }

    /* JADX INFO: renamed from: a */
    public static DPoint m3270a(DPoint dPoint, boolean z) {
        try {
            if (!C3901dq.m3885a(dPoint.f20473y, dPoint.f20472x)) {
                return dPoint;
            }
            double[] dArrM17810a = new double[2];
            if (!z) {
                dArrM17810a = C5661a.m17810a(dPoint.f20472x, dPoint.f20473y);
            }
            dPoint.recycle();
            return DPoint.obtain(dArrM17810a[0], dArrM17810a[1]);
        } catch (Throwable unused) {
            return dPoint;
        }
    }

    /* JADX INFO: renamed from: b */
    public static LatLng m3273b(Context context, LatLng latLng) {
        try {
            if (!C3901dq.m3885a(latLng.latitude, latLng.longitude)) {
                return latLng;
            }
            DPoint dPointM3275c = m3275c(latLng.longitude, latLng.latitude);
            LatLng latLngM3267a = m3267a(context, new LatLng(dPointM3275c.f20473y, dPointM3275c.f20472x, false));
            dPointM3275c.recycle();
            return latLngM3267a;
        } catch (Throwable th) {
            th.printStackTrace();
            return latLng;
        }
    }

    /* JADX INFO: renamed from: a */
    public static double m3266a(double d, double d2) {
        return (Math.cos(d2 / 100000.0d) * (d / 18000.0d)) + (Math.sin(d / 100000.0d) * (d2 / 9000.0d));
    }

    /* JADX INFO: renamed from: b */
    public static double m3272b(double d, double d2) {
        return (Math.sin(d2 / 100000.0d) * (d / 18000.0d)) + (Math.cos(d / 100000.0d) * (d2 / 9000.0d));
    }

    /* JADX INFO: renamed from: c */
    public static DPoint m3275c(double d, double d2) {
        double d3 = ((long) (d * 100000.0d)) % 36000000;
        double d4 = ((long) (d2 * 100000.0d)) % 36000000;
        double d5 = (int) ((-m3266a(d3, d4)) + d3);
        double d6 = (int) ((-m3272b(d3, d4)) + d4);
        double d7 = (int) ((-m3266a(d5, d6)) + d3 + ((double) (d3 > 0.0d ? 1 : -1)));
        return DPoint.obtain(d7 / 100000.0d, ((double) ((int) (((-m3272b(d7, d6)) + d4) + ((double) (d4 > 0.0d ? 1 : -1))))) / 100000.0d);
    }

    /* JADX INFO: renamed from: a */
    public static LatLng m3268a(LatLng latLng) {
        if (latLng != null) {
            try {
                if (C3901dq.m3885a(latLng.latitude, latLng.longitude)) {
                    DPoint dPointM3277e = m3277e(latLng.longitude, latLng.latitude);
                    LatLng latLng2 = new LatLng(dPointM3277e.f20473y, dPointM3277e.f20472x, false);
                    dPointM3277e.recycle();
                    return latLng2;
                }
                if (!m3278f(latLng.latitude, latLng.longitude)) {
                    return latLng;
                }
                DPoint dPointM3277e2 = m3277e(latLng.longitude, latLng.latitude);
                return m3279g(dPointM3277e2.f20473y, dPointM3277e2.f20472x);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return latLng;
    }

    /* JADX INFO: renamed from: a */
    public static double m3265a(double d) {
        return Math.sin(d * 3000.0d * (f5843a / 180.0d)) * 2.0E-5d;
    }

    /* JADX INFO: renamed from: b */
    public static double m3271b(double d) {
        return Math.cos(d * 3000.0d * (f5843a / 180.0d)) * 3.0E-6d;
    }

    /* JADX INFO: renamed from: d */
    public static DPoint m3276d(double d, double d2) {
        DPoint dPointObtain = DPoint.obtain();
        double d3 = (d * d) + (d2 * d2);
        double dCos = (Math.cos(m3271b(d) + Math.atan2(d2, d)) * (m3265a(d2) + Math.sqrt(d3))) + 0.0065d;
        double dSin = (Math.sin(m3271b(d) + Math.atan2(d2, d)) * (m3265a(d2) + Math.sqrt(d3))) + 0.006d;
        dPointObtain.f20472x = m3274c(dCos);
        dPointObtain.f20473y = m3274c(dSin);
        return dPointObtain;
    }

    /* JADX INFO: renamed from: c */
    public static double m3274c(double d) {
        return new BigDecimal(d).setScale(8, 4).doubleValue();
    }

    /* JADX INFO: renamed from: e */
    public static DPoint m3277e(double d, double d2) {
        DPoint dPointM3269a = null;
        double d3 = 0.006401062d;
        double d4 = 0.0060424805d;
        for (int i = 0; i < 2; i++) {
            dPointM3269a = m3269a(d, d2, d3, d4);
            d3 = d - dPointM3269a.f20472x;
            d4 = d2 - dPointM3269a.f20473y;
        }
        return dPointM3269a;
    }

    /* JADX INFO: renamed from: a */
    public static DPoint m3269a(double d, double d2, double d3, double d4) {
        DPoint dPointObtain = DPoint.obtain();
        double d5 = d - d3;
        double d6 = d2 - d4;
        DPoint dPointM3276d = m3276d(d5, d6);
        dPointObtain.f20472x = m3274c((d + d5) - dPointM3276d.f20472x);
        dPointObtain.f20473y = m3274c((d2 + d6) - dPointM3276d.f20473y);
        return dPointObtain;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m3278f(double d, double d2) {
        return C3908dx.m3961a(new LatLng(d, d2), f5849g);
    }

    /* JADX INFO: renamed from: g */
    public static LatLng m3279g(double d, double d2) {
        LatLng latLngM3280h = m3280h(d, d2);
        return new LatLng((d * 2.0d) - latLngM3280h.latitude, (d2 * 2.0d) - latLngM3280h.longitude);
    }

    /* JADX INFO: renamed from: h */
    public static LatLng m3280h(double d, double d2) {
        double d3 = d2 - 105.0d;
        double d4 = d - 35.0d;
        double dM3281i = m3281i(d3, d4);
        double dM3282j = m3282j(d3, d4);
        double d5 = (d / 180.0d) * f5843a;
        double dSin = Math.sin(d5);
        double d6 = 1.0d - ((f5845c * dSin) * dSin);
        double dSqrt = Math.sqrt(d6);
        double d7 = f5844b;
        return new LatLng(d + ((dM3281i * 180.0d) / ((((1.0d - f5845c) * d7) / (d6 * dSqrt)) * f5843a)), d2 + ((dM3282j * 180.0d) / (((d7 / dSqrt) * Math.cos(d5)) * f5843a)));
    }

    /* JADX INFO: renamed from: i */
    public static double m3281i(double d, double d2) {
        double d3 = d * 2.0d;
        return (-100.0d) + d3 + (d2 * 3.0d) + (d2 * 0.2d * d2) + (0.1d * d * d2) + (Math.sqrt(Math.abs(d)) * 0.2d) + ((((Math.sin((d * 6.0d) * f5843a) * 20.0d) + (Math.sin(d3 * f5843a) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(f5843a * d2) * 20.0d) + (Math.sin((d2 / 3.0d) * f5843a) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d2 / 12.0d) * f5843a) * 160.0d) + (Math.sin((d2 * f5843a) / 30.0d) * 320.0d)) * 2.0d) / 3.0d);
    }

    /* JADX INFO: renamed from: j */
    public static double m3282j(double d, double d2) {
        double d3 = d * 0.1d;
        return d + 300.0d + (d2 * 2.0d) + (d3 * d) + (d3 * d2) + (Math.sqrt(Math.abs(d)) * 0.1d) + ((((Math.sin((6.0d * d) * f5843a) * 20.0d) + (Math.sin((d * 2.0d) * f5843a) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(f5843a * d) * 20.0d) + (Math.sin((d / 3.0d) * f5843a) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d / 12.0d) * f5843a) * 150.0d) + (Math.sin((d / 30.0d) * f5843a) * 300.0d)) * 2.0d) / 3.0d);
    }
}
