package com.amap.api.location;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.autonavi.aps.amapapi.utils.C5630d;
import com.autonavi.aps.amapapi.utils.C5633g;
import com.autonavi.aps.amapapi.utils.C5635i;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CoordinateConverter {

    /* JADX INFO: renamed from: b */
    private static int f9151b = 0;

    /* JADX INFO: renamed from: c */
    private static int f9152c = 1;

    /* JADX INFO: renamed from: d */
    private static int f9153d = 2;

    /* JADX INFO: renamed from: e */
    private static int f9154e = 4;

    /* JADX INFO: renamed from: f */
    private static int f9155f = 8;

    /* JADX INFO: renamed from: g */
    private static int f9156g = 16;

    /* JADX INFO: renamed from: h */
    private static int f9157h = 32;

    /* JADX INFO: renamed from: i */
    private static int f9158i = 64;

    /* JADX INFO: renamed from: j */
    private Context f9160j;

    /* JADX INFO: renamed from: k */
    private CoordType f9161k = null;

    /* JADX INFO: renamed from: l */
    private DPoint f9162l = null;

    /* JADX INFO: renamed from: a */
    DPoint f9159a = null;

    public enum CoordType {
        BAIDU,
        MAPBAR,
        MAPABC,
        SOSOMAP,
        ALIYUN,
        GOOGLE,
        GPS
    }

    public CoordinateConverter(Context context) {
        this.f9160j = context;
    }

    public synchronized CoordinateConverter from(CoordType coordType) {
        this.f9161k = coordType;
        return this;
    }

    public synchronized CoordinateConverter coord(DPoint dPoint) throws Exception {
        if (dPoint == null) {
            throw new IllegalArgumentException("传入经纬度对象为空");
        }
        if (dPoint.getLongitude() > 180.0d || dPoint.getLongitude() < -180.0d) {
            throw new IllegalArgumentException("请传入合理经度");
        }
        if (dPoint.getLatitude() > 90.0d || dPoint.getLatitude() < -90.0d) {
            throw new IllegalArgumentException("请传入合理纬度");
        }
        this.f9162l = dPoint;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized DPoint convert() throws Exception {
        try {
            if (this.f9161k == null) {
                throw new IllegalArgumentException("转换坐标类型不能为空");
            }
            DPoint dPoint = this.f9162l;
            if (dPoint == null) {
                throw new IllegalArgumentException("转换坐标源不能为空");
            }
            if (dPoint.getLongitude() > 180.0d || this.f9162l.getLongitude() < -180.0d) {
                throw new IllegalArgumentException("请传入合理经度");
            }
            if (this.f9162l.getLatitude() > 90.0d || this.f9162l.getLatitude() < -90.0d) {
                throw new IllegalArgumentException("请传入合理纬度");
            }
            boolean z = true;
            String str = null;
            switch (C42721.f9163a[this.f9161k.ordinal()]) {
                case 1:
                    this.f9159a = C5630d.m17669a(this.f9162l);
                    int i = f9151b;
                    int i2 = f9152c;
                    if ((i & i2) != 0) {
                        z = false;
                    } else {
                        str = "baidu";
                        f9151b = i | i2;
                    }
                    break;
                case 2:
                    this.f9159a = C5630d.m17672b(this.f9160j, this.f9162l);
                    int i3 = f9151b;
                    int i4 = f9153d;
                    if ((i3 & i4) == 0) {
                        str = "mapbar";
                        f9151b = i3 | i4;
                        break;
                    }
                    break;
                case 3:
                    int i5 = f9151b;
                    int i6 = f9154e;
                    if ((i5 & i6) == 0) {
                        str = "mapabc";
                        f9151b = i5 | i6;
                    } else {
                        z = false;
                    }
                    this.f9159a = this.f9162l;
                    break;
                case 4:
                    int i7 = f9151b;
                    int i8 = f9155f;
                    if ((i7 & i8) == 0) {
                        str = "sosomap";
                        f9151b = i7 | i8;
                    } else {
                        z = false;
                    }
                    this.f9159a = this.f9162l;
                    break;
                case 5:
                    int i9 = f9151b;
                    int i10 = f9156g;
                    if ((i9 & i10) == 0) {
                        str = "aliyun";
                        f9151b = i9 | i10;
                    } else {
                        z = false;
                    }
                    this.f9159a = this.f9162l;
                    break;
                case 6:
                    int i11 = f9151b;
                    int i12 = f9157h;
                    if ((i11 & i12) == 0) {
                        str = "google";
                        f9151b = i11 | i12;
                    } else {
                        z = false;
                    }
                    this.f9159a = this.f9162l;
                    break;
                case 7:
                    int i13 = f9151b;
                    int i14 = f9158i;
                    if ((i13 & i14) == 0) {
                        str = GeocodeSearch.GPS;
                        f9151b = i13 | i14;
                    } else {
                        z = false;
                    }
                    this.f9159a = C5630d.m17668a(this.f9160j, this.f9162l);
                    break;
                default:
                    z = false;
                    break;
            }
            if (z) {
                JSONObject jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("amap_loc_coordinate", str);
                }
                C5633g.m17708a(this.f9160j, "O021", jSONObject);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f9159a;
    }

    /* JADX INFO: renamed from: com.amap.api.location.CoordinateConverter$1 */
    public static /* synthetic */ class C42721 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f9163a;

        static {
            int[] iArr = new int[CoordType.values().length];
            f9163a = iArr;
            try {
                iArr[CoordType.BAIDU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9163a[CoordType.MAPBAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9163a[CoordType.MAPABC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9163a[CoordType.SOSOMAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9163a[CoordType.ALIYUN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9163a[CoordType.GOOGLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9163a[CoordType.GPS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static boolean isAMapDataAvailable(double d, double d2) {
        return C5628b.m17648a(d, d2);
    }

    public static float calculateLineDistance(DPoint dPoint, DPoint dPoint2) {
        try {
            return C5635i.m17738a(dPoint, dPoint2);
        } catch (Throwable unused) {
            return 0.0f;
        }
    }
}
