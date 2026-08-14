package com.autonavi.aps.amapapi.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.SparseArray;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.amap.api.col.p0933l.C3944ff;
import com.amap.api.col.p0933l.C3987gv;
import com.amap.api.col.p0933l.C4026ig;
import com.amap.api.col.p0933l.C4027ih;
import com.amap.api.col.p0933l.C4028ii;
import com.amap.api.col.p0933l.C4029ij;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.p215e.C5263b;
import com.autonavi.aps.amapapi.C5601a;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.utils.g */
/* JADX INFO: compiled from: ReportUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5633g {

    /* JADX INFO: renamed from: a */
    public SparseArray<Long> f20890a = new SparseArray<>();

    /* JADX INFO: renamed from: b */
    public int f20891b = -1;

    /* JADX INFO: renamed from: c */
    public long f20892c = 0;

    /* JADX INFO: renamed from: d */
    String[] f20893d = {"ol", "cl", "gl", "ha", "bs", "ds"};

    /* JADX INFO: renamed from: e */
    public int f20894e = -1;

    /* JADX INFO: renamed from: f */
    public long f20895f = -1;

    /* JADX INFO: renamed from: i */
    private static List<C4028ii> f20888i = new ArrayList();

    /* JADX INFO: renamed from: j */
    private static JSONArray f20889j = null;

    /* JADX INFO: renamed from: g */
    static AMapLocation f20886g = null;

    /* JADX INFO: renamed from: h */
    static boolean f20887h = false;

    /* JADX INFO: renamed from: a */
    private static boolean m17714a(AMapLocation aMapLocation) {
        return C5635i.m17751a(aMapLocation) ? !C5628b.m17648a(aMapLocation.getLatitude(), aMapLocation.getLongitude()) : "http://abroad.apilocate.amap.com/mobile/binary".equals(C5628b.f20858c);
    }

    /* JADX INFO: renamed from: a */
    public static void m17704a(Context context, AMapLocation aMapLocation, C5601a c5601a) {
        int i;
        if (aMapLocation == null) {
            return;
        }
        try {
            if (!GeocodeSearch.GPS.equalsIgnoreCase(aMapLocation.getProvider()) && aMapLocation.getLocationType() != 1) {
                String str = "domestic";
                if (m17714a(aMapLocation)) {
                    str = "abroad";
                }
                String str2 = str;
                String str3 = "net";
                if (aMapLocation.getErrorCode() != 0) {
                    int errorCode = aMapLocation.getErrorCode();
                    if (errorCode != 4 && errorCode != 5 && errorCode != 6 && errorCode != 11) {
                        str3 = "cache";
                    }
                    i = 0;
                } else {
                    int locationType = aMapLocation.getLocationType();
                    if (locationType != 5 && locationType != 6) {
                        str3 = "cache";
                    }
                    i = 1;
                }
                m17707a(context, "O016", str3, str2, i, aMapLocation.getErrorCode(), c5601a);
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "ReportUtil", "reportBatting");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m17701a(Context context, long j, boolean z) {
        if (context != null) {
            try {
                if (C5627a.m17608a()) {
                    m17702a(context, j, z, "O015");
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, "ReportUtil", "reportGPSLocUseTime");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m17715b(Context context, long j, boolean z) {
        if (context != null) {
            try {
                if (C5627a.m17608a()) {
                    m17702a(context, j, z, "O024");
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, "ReportUtil", "reportCoarseLocUseTime");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m17702a(Context context, long j, boolean z, String str) {
        String str2;
        int iIntValue = Long.valueOf(j).intValue();
        if (z) {
            str2 = "domestic";
        } else {
            str2 = "abroad";
        }
        m17706a(context, str, str2, iIntValue);
    }

    /* JADX INFO: renamed from: a */
    private static void m17707a(Context context, String str, String str2, String str3, int i, int i2, C5601a c5601a) {
        if (context != null) {
            try {
                if (C5627a.m17608a()) {
                    JSONObject jSONObject = new JSONObject();
                    if (!TextUtils.isEmpty(str2)) {
                        jSONObject.put("param_string_first", str2);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        jSONObject.put("param_string_second", str3);
                    }
                    if (i != Integer.MAX_VALUE) {
                        jSONObject.put("param_int_first", i);
                    }
                    if (i2 != Integer.MAX_VALUE) {
                        jSONObject.put("param_int_second", i2);
                    }
                    if (c5601a != null) {
                        if (!TextUtils.isEmpty(c5601a.m17241d())) {
                            jSONObject.put(BaseMonitor.COUNT_POINT_DNS, c5601a.m17241d());
                        }
                        if (!TextUtils.isEmpty(c5601a.m17244e())) {
                            jSONObject.put(C5263b.a.f18272H, c5601a.m17244e());
                        }
                        if (!TextUtils.isEmpty(c5601a.m17246f())) {
                            jSONObject.put("type", c5601a.m17246f());
                        }
                        if (!TextUtils.isEmpty(c5601a.m17248g())) {
                            jSONObject.put("reason", c5601a.m17248g());
                        }
                        if (!TextUtils.isEmpty(c5601a.m17238c())) {
                            jSONObject.put(TbAuthConstants.f4322IP, c5601a.m17238c());
                        }
                        if (!TextUtils.isEmpty(c5601a.m17235b())) {
                            jSONObject.put(AtomString.ATOM_stack, c5601a.m17235b());
                        }
                        if (c5601a.m17249h() > 0) {
                            jSONObject.put("ctime", String.valueOf(c5601a.m17249h()));
                        }
                        if (c5601a.m17232a() > 0) {
                            jSONObject.put("ntime", String.valueOf(c5601a.m17232a()));
                        }
                    }
                    m17708a(context, str, jSONObject);
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, "ReportUtil", "applyStatisticsEx");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m17706a(Context context, String str, String str2, int i) {
        if (context != null) {
            try {
                if (C5627a.m17608a()) {
                    JSONObject jSONObject = new JSONObject();
                    if (!TextUtils.isEmpty(str2)) {
                        jSONObject.put("param_string_first", str2);
                    }
                    if (!TextUtils.isEmpty(null)) {
                        jSONObject.put("param_string_second", (Object) null);
                    }
                    if (i != Integer.MAX_VALUE) {
                        jSONObject.put("param_int_first", i);
                    }
                    m17708a(context, str, jSONObject);
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, "ReportUtil", "applyStatisticsEx");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m17708a(Context context, String str, JSONObject jSONObject) {
        if (context != null) {
            try {
                if (C5627a.m17608a()) {
                    C4028ii c4028ii = new C4028ii(context, "loc", "6.2.0", str);
                    if (jSONObject != null) {
                        c4028ii.m5087a(jSONObject.toString());
                    }
                    f20888i.add(c4028ii);
                    if (f20888i.size() >= 30) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(f20888i);
                        C4029ij.m5097b(arrayList, context);
                        f20888i.clear();
                    }
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, "ReportUtil", "applyStatistics");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m17699a(Context context) {
        if (context != null) {
            try {
                if (C5627a.m17608a()) {
                    List<C4028ii> list = f20888i;
                    if (list != null && list.size() > 0) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(f20888i);
                        C4029ij.m5097b(arrayList, context);
                        f20888i.clear();
                    }
                    m17716f(context);
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, "ReportUtil", "destroy");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m17711a(String str, String str2) {
        try {
            C3987gv.m4788b(C5628b.m17656c(), str2, str);
        } catch (Throwable th) {
            C5628b.m17647a(th, "ReportUtil", "reportLog");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17717a(Context context, int i) {
        try {
            int i2 = this.f20891b;
            if (i2 == i) {
                return;
            }
            if (i2 != -1 && i2 != i) {
                this.f20890a.append(this.f20891b, Long.valueOf((C5635i.m17762b() - this.f20892c) + this.f20890a.get(this.f20891b, 0L).longValue()));
            }
            this.f20892c = C5635i.m17762b() - C5634h.m17724a(context, "pref1", this.f20893d[i], 0L);
            this.f20891b = i;
        } catch (Throwable th) {
            C5628b.m17647a(th, "ReportUtil", "setLocationType");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m17719b(Context context) {
        try {
            long jM17762b = C5635i.m17762b() - this.f20892c;
            int i = this.f20891b;
            if (i != -1) {
                this.f20890a.append(this.f20891b, Long.valueOf(jM17762b + this.f20890a.get(i, 0L).longValue()));
            }
            long jM17762b2 = C5635i.m17762b() - this.f20895f;
            int i2 = this.f20894e;
            if (i2 != -1) {
                this.f20890a.append(this.f20894e, Long.valueOf(jM17762b2 + this.f20890a.get(i2, 0L).longValue()));
            }
            SharedPreferences.Editor editorM17725a = C5634h.m17725a(context, "pref1");
            for (int i3 = 0; i3 < this.f20893d.length; i3++) {
                long jLongValue = this.f20890a.get(i3, 0L).longValue();
                if (jLongValue > 0 && jLongValue > C5634h.m17724a(context, "pref1", this.f20893d[i3], 0L)) {
                    C5634h.m17731a(editorM17725a, this.f20893d[i3], jLongValue);
                }
            }
            C5634h.m17728a(editorM17725a);
        } catch (Throwable th) {
            C5628b.m17647a(th, "ReportUtil", "saveLocationTypeAndMode");
        }
    }

    /* JADX INFO: renamed from: com.autonavi.aps.amapapi.utils.g$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReportUtil.java */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f20896a;

        static {
            int[] iArr = new int[AMapLocationClientOption.AMapLocationMode.values().length];
            f20896a = iArr;
            try {
                iArr[AMapLocationClientOption.AMapLocationMode.Battery_Saving.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20896a[AMapLocationClientOption.AMapLocationMode.Device_Sensors.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20896a[AMapLocationClientOption.AMapLocationMode.Hight_Accuracy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17718a(Context context, AMapLocationClientOption aMapLocationClientOption) {
        int i;
        try {
            int i2 = AnonymousClass1.f20896a[aMapLocationClientOption.getLocationMode().ordinal()];
            if (i2 == 1) {
                i = 4;
            } else if (i2 != 2) {
                i = 3;
                if (i2 != 3) {
                    i = -1;
                }
            } else {
                i = 5;
            }
            int i3 = this.f20894e;
            if (i3 == i) {
                return;
            }
            if (i3 != -1 && i3 != i) {
                this.f20890a.append(this.f20894e, Long.valueOf((C5635i.m17762b() - this.f20895f) + this.f20890a.get(this.f20894e, 0L).longValue()));
            }
            this.f20895f = C5635i.m17762b() - C5634h.m17724a(context, "pref1", this.f20893d[i], 0L);
            this.f20894e = i;
        } catch (Throwable th) {
            C5628b.m17647a(th, "ReportUtil", "setLocationMode");
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m17720c(Context context) {
        try {
            long jM17724a = C5634h.m17724a(context, "pref1", this.f20893d[2], 0L);
            long jM17724a2 = C5634h.m17724a(context, "pref1", this.f20893d[0], 0L);
            long jM17724a3 = C5634h.m17724a(context, "pref1", this.f20893d[1], 0L);
            if (jM17724a == 0 && jM17724a2 == 0 && jM17724a3 == 0) {
                return -1;
            }
            long j = jM17724a2 - jM17724a;
            long j2 = jM17724a3 - jM17724a;
            return jM17724a > j ? jM17724a > j2 ? 2 : 1 : j > j2 ? 0 : 1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m17721d(Context context) {
        try {
            long jM17724a = C5634h.m17724a(context, "pref1", this.f20893d[3], 0L);
            long jM17724a2 = C5634h.m17724a(context, "pref1", this.f20893d[4], 0L);
            long jM17724a3 = C5634h.m17724a(context, "pref1", this.f20893d[5], 0L);
            if (jM17724a == 0 && jM17724a2 == 0 && jM17724a3 == 0) {
                return -1;
            }
            return jM17724a > jM17724a2 ? jM17724a > jM17724a3 ? 3 : 5 : jM17724a2 > jM17724a3 ? 4 : 5;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m17722e(Context context) {
        try {
            SharedPreferences.Editor editorM17725a = C5634h.m17725a(context, "pref1");
            int i = 0;
            while (true) {
                String[] strArr = this.f20893d;
                if (i < strArr.length) {
                    C5634h.m17731a(editorM17725a, strArr[i], 0L);
                    i++;
                } else {
                    C5634h.m17728a(editorM17725a);
                    return;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m17700a(Context context, int i, int i2, long j, long j2) {
        if (i == -1 || i2 == -1) {
            return;
        }
        try {
            m17705a(context, "O012", i, i2, j, j2);
        } catch (Throwable th) {
            C5628b.m17647a(th, "ReportUtil", "reportServiceAliveTime");
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m17705a(Context context, String str, int i, int i2, long j, long j2) {
        if (context != null) {
            try {
                if (C5627a.m17608a()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("param_int_first", i);
                    jSONObject.put("param_int_second", i2);
                    jSONObject.put("param_long_first", j);
                    jSONObject.put("param_long_second", j2);
                    m17708a(context, str, jSONObject);
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, "ReportUtil", "applyStatisticsEx");
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    public static synchronized void m17703a(Context context, AMapLocation aMapLocation) {
        int i;
        try {
            if (C5635i.m17751a(aMapLocation)) {
                int locationType = aMapLocation.getLocationType();
                int i2 = 0;
                if (locationType == 1) {
                    i = i2;
                    i2 = 1;
                } else if (locationType == 2 || locationType == 4) {
                    i = 1;
                    i2 = 1;
                } else {
                    if (locationType == 11) {
                        i = 4;
                    } else if (locationType == 8) {
                        i2 = 3;
                        i = i2;
                    } else if (locationType != 9) {
                        i = 0;
                    } else {
                        i = 2;
                    }
                    i2 = 1;
                }
                if (i2 != 0) {
                    int iM17615c = C5627a.m17615c();
                    if (iM17615c != 0) {
                        if (i == 0 || i == 4) {
                            if (iM17615c == 2) {
                                return;
                            }
                        } else if (iM17615c == 1) {
                            return;
                        }
                    }
                    if (f20889j == null) {
                        f20889j = new JSONArray();
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C4902f.f15101D, C5635i.m17760b(aMapLocation.getLongitude()));
                    jSONObject.put("lat", C5635i.m17760b(aMapLocation.getLatitude()));
                    jSONObject.put("type", i);
                    jSONObject.put("timestamp", C5635i.m17741a());
                    if (aMapLocation.getCoordType().equalsIgnoreCase(AMapLocation.COORD_TYPE_WGS84)) {
                        jSONObject.put("coordType", 1);
                    } else {
                        jSONObject.put("coordType", 2);
                    }
                    if (i == 0) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("accuracy", C5635i.m17769c(aMapLocation.getAccuracy()));
                        jSONObject2.put("altitude", C5635i.m17769c(aMapLocation.getAltitude()));
                        jSONObject2.put("bearing", C5635i.m17769c(aMapLocation.getBearing()));
                        jSONObject2.put("speed", C5635i.m17769c(aMapLocation.getSpeed()));
                        jSONObject.put("extension", jSONObject2);
                    }
                    JSONArray jSONArrayPut = f20889j.put(jSONObject);
                    f20889j = jSONArrayPut;
                    if (jSONArrayPut.length() >= C5627a.m17612b()) {
                        m17716f(context);
                    }
                }
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "ReportUtil", "recordOfflineLocLog");
        }
    }

    /* JADX INFO: renamed from: f */
    private static void m17716f(Context context) {
        try {
            JSONArray jSONArray = f20889j;
            if (jSONArray == null || jSONArray.length() <= 0) {
                return;
            }
            C4027ih.m5084a(new C4026ig(context, C5628b.m17656c(), f20889j.toString()), context);
            f20889j = null;
        } catch (Throwable th) {
            C5628b.m17647a(th, "ReportUtil", "writeOfflineLocLog");
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m17697a(int i) {
        if (i == 2011) {
            return "ContextIsNull";
        }
        if (i == 2031) {
            return "CreateApsReqException";
        }
        if (i == 2041) {
            return "ResponseResultIsNull";
        }
        if (i == 2081) {
            return "LocalLocException";
        }
        if (i == 2091) {
            return "InitException";
        }
        if (i == 2111) {
            return "ErrorCgiInfo";
        }
        if (i == 2121) {
            return "NotLocPermission";
        }
        if (i == 2141) {
            return "NoEnoughStatellites";
        }
        if (i == 2021) {
            return "OnlyMainWifi";
        }
        if (i == 2022) {
            return "OnlyOneWifiButNotMain";
        }
        if (i == 2061) {
            return "ServerRetypeError";
        }
        if (i != 2062) {
            switch (i) {
                case 2051:
                    return "NeedLoginNetWork\t";
                case 2052:
                    return "MaybeIntercepted";
                case 2053:
                    return "DecryptResponseException";
                case 2054:
                    return "ParserDataException";
                default:
                    switch (i) {
                        case 2101:
                            return "BindAPSServiceException";
                        case 2102:
                            return "AuthClientScodeFail";
                        case 2103:
                            return "NotConfigAPSService";
                        default:
                            switch (i) {
                                case 2131:
                                    return "NoCgiOAndWifiInfo";
                                case 2132:
                                    return "AirPlaneModeAndWifiOff";
                                case 2133:
                                    return "NoCgiAndWifiOff";
                                default:
                                    switch (i) {
                                        case 2151:
                                            return "MaybeMockNetLoc";
                                        case 2152:
                                            return "MaybeMockGPSLoc";
                                        case 2153:
                                            return "UNSUPPORT_COARSE_LBSLOC";
                                        case 2154:
                                            return "UNSUPPORT_CONTINUE_LOC";
                                        default:
                                            return "";
                                    }
                            }
                    }
            }
        }
        return "ServerLocFail";
    }

    /* JADX INFO: renamed from: a */
    public static void m17710a(String str, int i) {
        m17712a(str, String.valueOf(i), m17697a(i));
    }

    /* JADX INFO: renamed from: a */
    public static void m17712a(String str, String str2, String str3) {
        try {
            C3987gv.m4784a(C5628b.m17656c(), "/mobile/binary", str3, str, str2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m17713a(String str, Throwable th) {
        try {
            if (th instanceof C3944ff) {
                C3987gv.m4783a(C5628b.m17656c(), str, (C3944ff) th);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m17709a(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        try {
            if (f20886g == null) {
                if (!C5635i.m17751a(aMapLocation)) {
                    f20886g = aMapLocation2;
                    return;
                }
                f20886g = aMapLocation.m86938clone();
            }
            if (C5635i.m17751a(f20886g) && C5635i.m17751a(aMapLocation2)) {
                AMapLocation aMapLocationM86938clone = aMapLocation2.m86938clone();
                if (f20886g.getLocationType() != 1 && f20886g.getLocationType() != 9 && !GeocodeSearch.GPS.equalsIgnoreCase(f20886g.getProvider()) && f20886g.getLocationType() != 7 && aMapLocationM86938clone.getLocationType() != 1 && aMapLocationM86938clone.getLocationType() != 9 && !GeocodeSearch.GPS.equalsIgnoreCase(aMapLocationM86938clone.getProvider()) && aMapLocationM86938clone.getLocationType() != 7) {
                    long jAbs = Math.abs(aMapLocationM86938clone.getTime() - f20886g.getTime()) / 1000;
                    if (jAbs <= 0) {
                        jAbs = 1;
                    }
                    if (jAbs <= 1800) {
                        float fM17737a = C5635i.m17737a(f20886g, aMapLocationM86938clone);
                        float f = fM17737a / jAbs;
                        if (fM17737a > 30000.0f && f > 1000.0f) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(f20886g.getLatitude());
                            sb.append(SymbolExpUtil.SYMBOL_COMMA);
                            sb.append(f20886g.getLongitude());
                            sb.append(SymbolExpUtil.SYMBOL_COMMA);
                            sb.append(f20886g.getAccuracy());
                            sb.append(SymbolExpUtil.SYMBOL_COMMA);
                            sb.append(f20886g.getLocationType());
                            sb.append(SymbolExpUtil.SYMBOL_COMMA);
                            if (aMapLocation.getTime() != 0) {
                                sb.append(C5635i.m17744a(f20886g.getTime(), "yyyyMMdd_HH:mm:ss:SS"));
                            } else {
                                sb.append(f20886g.getTime());
                            }
                            sb.append("#");
                            sb.append(aMapLocationM86938clone.getLatitude());
                            sb.append(SymbolExpUtil.SYMBOL_COMMA);
                            sb.append(aMapLocationM86938clone.getLongitude());
                            sb.append(SymbolExpUtil.SYMBOL_COMMA);
                            sb.append(aMapLocationM86938clone.getAccuracy());
                            sb.append(SymbolExpUtil.SYMBOL_COMMA);
                            sb.append(aMapLocationM86938clone.getLocationType());
                            sb.append(SymbolExpUtil.SYMBOL_COMMA);
                            if (aMapLocationM86938clone.getTime() != 0) {
                                sb.append(C5635i.m17744a(aMapLocationM86938clone.getTime(), "yyyyMMdd_HH:mm:ss:SS"));
                            } else {
                                sb.append(aMapLocationM86938clone.getTime());
                            }
                            m17711a("bigshiftstatistics", sb.toString());
                            sb.delete(0, sb.length());
                        }
                    }
                }
                f20886g = aMapLocationM86938clone;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m17698a(long j, long j2) {
        try {
            if (f20887h) {
                return;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("gpsTime:");
            stringBuffer.append(C5635i.m17744a(j, "yyyy-MM-dd HH:mm:ss.SSS"));
            stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
            stringBuffer.append("sysTime:");
            stringBuffer.append(C5635i.m17744a(j2, "yyyy-MM-dd HH:mm:ss.SSS"));
            stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
            long jM17639t = C5627a.m17639t();
            String strM17744a = "0";
            if (0 != jM17639t) {
                strM17744a = C5635i.m17744a(jM17639t, "yyyy-MM-dd HH:mm:ss.SSS");
            }
            stringBuffer.append("serverTime:");
            stringBuffer.append(strM17744a);
            m17711a("checkgpstime", stringBuffer.toString());
            if (0 != jM17639t && Math.abs(j - jM17639t) < 31536000000L) {
                stringBuffer.append(", correctError");
                m17711a("checkgpstimeerror", stringBuffer.toString());
            }
            stringBuffer.delete(0, stringBuffer.length());
            f20887h = true;
        } catch (Throwable unused) {
        }
    }
}
