package com.amap.api.maps;

import android.content.Context;
import com.amap.api.col.p0933l.C3818am;
import com.amap.api.col.p0933l.C3901dq;
import com.amap.api.col.p0933l.C3905du;
import com.amap.api.col.p0933l.C3987gv;
import com.amap.api.maps.model.LatLng;
import com.amap.api.services.geocoder.GeocodeSearch;

/* JADX INFO: loaded from: classes2.dex */
public class CoordinateConverter {
    private static final String TAG = "CoordinateConverter";
    private Context ctx;
    private CoordType coordType = null;
    private LatLng sourceLatLng = null;

    public enum CoordType {
        BAIDU,
        MAPBAR,
        GPS,
        MAPABC,
        SOSOMAP,
        ALIYUN,
        GOOGLE
    }

    public CoordinateConverter(Context context) {
        this.ctx = context;
    }

    public CoordinateConverter from(CoordType coordType) {
        this.coordType = coordType;
        return this;
    }

    public CoordinateConverter coord(LatLng latLng) {
        this.sourceLatLng = latLng;
        return this;
    }

    public LatLng convert() {
        CoordType coordType = this.coordType;
        LatLng latLngM3268a = null;
        if (coordType == null || this.sourceLatLng == null) {
            return null;
        }
        try {
            String str = "";
            switch (C42821.f9211a[coordType.ordinal()]) {
                case 1:
                    latLngM3268a = C3818am.m3268a(this.sourceLatLng);
                    str = "baidu";
                    break;
                case 2:
                    latLngM3268a = C3818am.m3273b(this.ctx, this.sourceLatLng);
                    str = "mapbar";
                    break;
                case 3:
                    str = "mapabc";
                    latLngM3268a = this.sourceLatLng;
                    break;
                case 4:
                    str = "sosomap";
                    latLngM3268a = this.sourceLatLng;
                    break;
                case 5:
                    str = "aliyun";
                    latLngM3268a = this.sourceLatLng;
                    break;
                case 6:
                    str = "google";
                    latLngM3268a = this.sourceLatLng;
                    break;
                case 7:
                    str = GeocodeSearch.GPS;
                    latLngM3268a = C3818am.m3267a(this.ctx, this.sourceLatLng);
                    break;
            }
            C3905du.m3903a(this.ctx, str);
            return latLngM3268a;
        } catch (Throwable th) {
            th.printStackTrace();
            C3987gv.m4789b(th, TAG, "convert");
            return this.sourceLatLng;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.maps.CoordinateConverter$1 */
    public static /* synthetic */ class C42821 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f9211a;

        static {
            int[] iArr = new int[CoordType.values().length];
            f9211a = iArr;
            try {
                iArr[CoordType.BAIDU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9211a[CoordType.MAPBAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9211a[CoordType.MAPABC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9211a[CoordType.SOSOMAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9211a[CoordType.ALIYUN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9211a[CoordType.GOOGLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9211a[CoordType.GPS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static boolean isAMapDataAvailable(double d, double d2) {
        return C3901dq.m3885a(d, d2);
    }
}
