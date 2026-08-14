package com.autonavi.aps.amapapi.utils;

import android.content.Context;
import com.amap.api.location.DPoint;
import com.autonavi.util.C5661a;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.utils.d */
/* JADX INFO: compiled from: OffsetUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5630d {

    /* JADX INFO: renamed from: a */
    static double f20875a = 3.141592653589793d;

    /* JADX INFO: renamed from: b */
    private static final List<DPoint> f20876b = new ArrayList(Arrays.asList(new DPoint(23.379947d, 119.757001d), new DPoint(24.983296d, 120.474496d), new DPoint(25.518722d, 121.359866d), new DPoint(25.41329d, 122.443582d), new DPoint(24.862708d, 122.288354d), new DPoint(24.461292d, 122.188319d), new DPoint(21.584761d, 120.968923d), new DPoint(21.830837d, 120.654445d)));

    /* JADX INFO: renamed from: a */
    public static DPoint m17668a(Context context, DPoint dPoint) {
        if (context == null) {
            return null;
        }
        return m17673b(dPoint);
    }

    /* JADX INFO: renamed from: b */
    private static DPoint m17673b(DPoint dPoint) {
        try {
            if (!C5628b.m17648a(dPoint.getLatitude(), dPoint.getLongitude())) {
                return dPoint;
            }
            double[] dArrM17810a = C5661a.m17810a(dPoint.getLongitude(), dPoint.getLatitude());
            return new DPoint(dArrM17810a[1], dArrM17810a[0]);
        } catch (Throwable th) {
            C5628b.m17647a(th, "OffsetUtil", "cover part2");
            return dPoint;
        }
    }

    /* JADX INFO: renamed from: b */
    public static DPoint m17672b(Context context, DPoint dPoint) {
        try {
            return !C5628b.m17648a(dPoint.getLatitude(), dPoint.getLongitude()) ? dPoint : m17668a(context, m17675c(dPoint.getLongitude(), dPoint.getLatitude()));
        } catch (Throwable th) {
            C5628b.m17647a(th, "OffsetUtil", "marbar2G");
            return dPoint;
        }
    }

    /* JADX INFO: renamed from: a */
    private static double m17666a(double d, double d2) {
        return (Math.cos(d2 / 100000.0d) * (d / 18000.0d)) + (Math.sin(d / 100000.0d) * (d2 / 9000.0d));
    }

    /* JADX INFO: renamed from: b */
    private static double m17671b(double d, double d2) {
        return (Math.sin(d2 / 100000.0d) * (d / 18000.0d)) + (Math.cos(d / 100000.0d) * (d2 / 9000.0d));
    }

    /* JADX INFO: renamed from: c */
    private static DPoint m17675c(double d, double d2) {
        double d3 = ((long) (d * 100000.0d)) % 36000000;
        double d4 = ((long) (d2 * 100000.0d)) % 36000000;
        double d5 = (int) ((-m17666a(d3, d4)) + d3);
        double d6 = (int) ((-m17671b(d3, d4)) + d4);
        double d7 = (int) ((-m17666a(d5, d6)) + d3 + ((double) (d3 > 0.0d ? 1 : -1)));
        return new DPoint(((double) ((int) (((-m17671b(d7, d6)) + d4) + ((double) (d4 > 0.0d ? 1 : -1))))) / 100000.0d, d7 / 100000.0d);
    }

    /* JADX INFO: renamed from: a */
    public static DPoint m17669a(DPoint dPoint) {
        if (dPoint != null) {
            try {
                if (C5628b.m17648a(dPoint.getLatitude(), dPoint.getLongitude())) {
                    return m17676c(dPoint);
                }
                if (!m17678e(dPoint.getLatitude(), dPoint.getLongitude())) {
                    return dPoint;
                }
                DPoint dPointM17676c = m17676c(dPoint);
                return m17679f(dPointM17676c.getLatitude(), dPointM17676c.getLongitude());
            } catch (Throwable th) {
                C5628b.m17647a(th, "OffsetUtil", "b2G");
            }
        }
        return dPoint;
    }

    /* JADX INFO: renamed from: a */
    private static double m17665a(double d) {
        return Math.sin(d * 3000.0d * (f20875a / 180.0d)) * 2.0E-5d;
    }

    /* JADX INFO: renamed from: b */
    private static double m17670b(double d) {
        return Math.cos(d * 3000.0d * (f20875a / 180.0d)) * 3.0E-6d;
    }

    /* JADX INFO: renamed from: d */
    private static DPoint m17677d(double d, double d2) {
        DPoint dPoint = new DPoint();
        double d3 = (d * d) + (d2 * d2);
        double dCos = (Math.cos(m17670b(d) + Math.atan2(d2, d)) * (m17665a(d2) + Math.sqrt(d3))) + 0.0065d;
        double dSin = (Math.sin(m17670b(d) + Math.atan2(d2, d)) * (m17665a(d2) + Math.sqrt(d3))) + 0.006d;
        dPoint.setLongitude(m17674c(dCos));
        dPoint.setLatitude(m17674c(dSin));
        return dPoint;
    }

    /* JADX INFO: renamed from: c */
    private static double m17674c(double d) {
        return new BigDecimal(d).setScale(8, 4).doubleValue();
    }

    /* JADX INFO: renamed from: c */
    private static DPoint m17676c(DPoint dPoint) {
        DPoint dPointM17667a = null;
        double longitude = 0.006401062d;
        double latitude = 0.0060424805d;
        for (int i = 0; i < 2; i++) {
            dPointM17667a = m17667a(dPoint.getLongitude(), dPoint.getLatitude(), longitude, latitude);
            longitude = dPoint.getLongitude() - dPointM17667a.getLongitude();
            latitude = dPoint.getLatitude() - dPointM17667a.getLatitude();
        }
        return dPointM17667a;
    }

    /* JADX INFO: renamed from: a */
    private static DPoint m17667a(double d, double d2, double d3, double d4) {
        DPoint dPoint = new DPoint();
        double d5 = d - d3;
        double d6 = d2 - d4;
        DPoint dPointM17677d = m17677d(d5, d6);
        dPoint.setLongitude(m17674c((d + d5) - dPointM17677d.getLongitude()));
        dPoint.setLatitude(m17674c((d2 + d6) - dPointM17677d.getLatitude()));
        return dPoint;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m17678e(double d, double d2) {
        return C5628b.m17651a(new DPoint(d, d2), f20876b);
    }

    /* JADX INFO: renamed from: f */
    private static DPoint m17679f(double d, double d2) {
        DPoint dPointM17680g = m17680g(d, d2);
        return new DPoint((d * 2.0d) - dPointM17680g.getLatitude(), (d2 * 2.0d) - dPointM17680g.getLongitude());
    }

    /* JADX INFO: renamed from: g */
    private static DPoint m17680g(double d, double d2) {
        double d3 = d2 - 105.0d;
        double d4 = d - 35.0d;
        double dM17681h = m17681h(d3, d4);
        double dM17682i = m17682i(d3, d4);
        double d5 = (d / 180.0d) * f20875a;
        double dSin = Math.sin(d5);
        double d6 = 1.0d - ((0.006693421622965943d * dSin) * dSin);
        double dSqrt = Math.sqrt(d6);
        return new DPoint(d + ((dM17681h * 180.0d) / ((6335552.717000426d / (d6 * dSqrt)) * f20875a)), d2 + ((dM17682i * 180.0d) / (((6378245.0d / dSqrt) * Math.cos(d5)) * f20875a)));
    }

    /* JADX INFO: renamed from: h */
    private static double m17681h(double d, double d2) {
        double d3 = d * 2.0d;
        return (-100.0d) + d3 + (d2 * 3.0d) + (d2 * 0.2d * d2) + (0.1d * d * d2) + (Math.sqrt(Math.abs(d)) * 0.2d) + ((((Math.sin((d * 6.0d) * f20875a) * 20.0d) + (Math.sin(d3 * f20875a) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(f20875a * d2) * 20.0d) + (Math.sin((d2 / 3.0d) * f20875a) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d2 / 12.0d) * f20875a) * 160.0d) + (Math.sin((d2 * f20875a) / 30.0d) * 320.0d)) * 2.0d) / 3.0d);
    }

    /* JADX INFO: renamed from: i */
    private static double m17682i(double d, double d2) {
        double d3 = d * 0.1d;
        return d + 300.0d + (d2 * 2.0d) + (d3 * d) + (d3 * d2) + (Math.sqrt(Math.abs(d)) * 0.1d) + ((((Math.sin((6.0d * d) * f20875a) * 20.0d) + (Math.sin((d * 2.0d) * f20875a) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(f20875a * d) * 20.0d) + (Math.sin((d / 3.0d) * f20875a) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d / 12.0d) * f20875a) * 150.0d) + (Math.sin((d / 30.0d) * f20875a) * 300.0d)) * 2.0d) / 3.0d);
    }
}
