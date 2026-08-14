package p007cj.mobile.p013jt.common.net;

import android.content.Context;
import android.os.Build;
import com.amap.api.services.district.DistrictSearchQuery;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import p007cj.mobile.p013jt.common.cryptor.C2148d;
import p007cj.mobile.p013jt.common.cryptor.C2149e;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2310e1;
import p007cj.mobile.p013jt.common.utils.C2313f1;
import p007cj.mobile.p013jt.common.utils.C2317h;
import p007cj.mobile.p013jt.common.utils.C2323j;
import p007cj.mobile.p013jt.common.utils.C2326k;
import p007cj.mobile.p013jt.common.utils.C2336n0;
import p007cj.mobile.p013jt.common.utils.C2345r0;
import p007cj.mobile.p013jt.common.utils.C2359y0;
import p007cj.mobile.p013jt.core.AdSettings;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;

/* JADX INFO: renamed from: cj.mobile.jt.common.net.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2181m {
    /* JADX INFO: renamed from: a */
    public static String m1358a(String str, HashMap map) {
        if (C2310e1.m1476a(str)) {
            return "";
        }
        if (map.size() == 0) {
            return str;
        }
        if (str.endsWith("?")) {
            return str + m1359a(map);
        }
        if (str.indexOf(63) != -1) {
            return str + "&" + m1359a(map);
        }
        if (str.endsWith("/")) {
            return str + "?" + m1359a(map);
        }
        return str + "/?" + m1359a(map);
    }

    /* JADX INFO: renamed from: a */
    public static String m1359a(Map map) {
        StringBuffer stringBuffer = new StringBuffer();
        int i = 0;
        for (String str : map.keySet()) {
            stringBuffer.append(str);
            stringBuffer.append("=");
            stringBuffer.append((String) map.get(str));
            if (i < map.size() - 1) {
                stringBuffer.append("&");
            }
            i++;
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x0240 A[Catch: Exception -> 0x007c, TryCatch #2 {Exception -> 0x007c, blocks: (B:7:0x0013, B:12:0x0028, B:13:0x0068, B:15:0x006b, B:16:0x006c, B:18:0x0077, B:21:0x007f, B:23:0x008e, B:24:0x0098, B:26:0x00cb, B:27:0x00ce, B:29:0x00d4, B:31:0x00e5, B:32:0x00e9, B:34:0x00ff, B:35:0x0103, B:68:0x019b, B:70:0x01a3, B:85:0x01e1, B:84:0x01de, B:67:0x0198, B:90:0x0203, B:92:0x0225, B:95:0x028a, B:94:0x0240, B:89:0x0200, B:97:0x02a6, B:98:0x02a7, B:11:0x0025, B:86:0x01f1, B:71:0x01a8, B:73:0x01b0, B:75:0x01b8, B:80:0x01c9, B:82:0x01cf, B:78:0x01c1, B:79:0x01c7, B:14:0x0069, B:36:0x0108, B:38:0x0110, B:40:0x011b, B:42:0x0123, B:45:0x0136, B:48:0x013e, B:50:0x0146, B:52:0x0151, B:54:0x0159, B:56:0x0161, B:57:0x0171, B:59:0x0179, B:60:0x017f, B:63:0x0187, B:65:0x018d, B:62:0x0185, B:47:0x013c, B:8:0x0019), top: B:105:0x0013, inners: #0, #1, #3, #4, #5 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HashMap m1360a() {
        C2323j c2323j;
        String strM1482a;
        String str;
        String str2;
        Context appContext = JuTuiAdSdk.getAppContext();
        if (appContext == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        try {
            C2326k.f3291a = System.currentTimeMillis();
            try {
                map.put("ua", C2313f1.m1489f(appContext));
            } catch (Exception e) {
                e.printStackTrace();
            }
            map.put("appId", AdSettings.getAppId());
            map.put("appVersion", C2317h.m1499d(appContext));
            map.put("sdkVersion", JuTuiAdSdk.getVersionName());
            map.put("appName", C2317h.m1495b(appContext));
            map.put("packageName", C2317h.m1497c(appContext));
            map.put("deviceType", "1");
            map.put("os", "1");
            synchronized (C2323j.class) {
                c2323j = C2323j.f3283b;
            }
            c2323j.getClass();
            if (C2310e1.m1476a(C2313f1.f3254f)) {
                C2313f1.f3254f = Build.VERSION.RELEASE;
            }
            map.put("osVersion", C2313f1.f3254f);
            if (C2310e1.m1476a(C2313f1.f3258j)) {
                C2313f1.f3258j = Locale.getDefault().getLanguage();
            }
            map.put("language", C2313f1.f3258j);
            map.put("deviceWidth", String.valueOf(C2313f1.m1488e(appContext)));
            map.put("deviceHeight", String.valueOf(C2313f1.m1487d(appContext)));
            map.put("screenDensity", String.valueOf(C2313f1.m1485c(appContext)));
            if (C2323j.m1510b() == null) {
                C2323j.m1509a(appContext);
            }
            if (C2323j.m1510b() != null) {
                C2323j.m1510b().getClass();
                if (C2310e1.m1476a(C2313f1.f3256h)) {
                    C2313f1.f3256h = Build.MODEL;
                }
                map.put("model", C2313f1.f3256h);
                C2323j.m1510b().getClass();
                if (C2310e1.m1476a(C2313f1.f3257i)) {
                    C2313f1.f3257i = Build.BRAND;
                }
                map.put("brand", C2313f1.f3257i);
                try {
                    if (C2310e1.m1476a(AdSettings.f3491p)) {
                        C2323j.m1510b().getClass();
                        if (AdSettings.f3483h) {
                            if (C2310e1.m1476a(C2313f1.f3250b)) {
                                C2313f1.f3250b = C2148d.m1315a(C2359y0.m1560a(JuTuiAdSdk.getAppContext(), "last_oaid_encode"));
                            }
                            str = C2313f1.f3250b;
                        } else {
                            str = "";
                        }
                    } else {
                        str = AdSettings.f3491p;
                    }
                    if (C2310e1.m1476a(AdSettings.f3492q)) {
                        C2323j.m1510b().getClass();
                        if (AdSettings.f3483h) {
                            if (C2310e1.m1476a(C2313f1.f3251c)) {
                                if (C2310e1.m1476a(C2313f1.f3250b)) {
                                    C2313f1.f3250b = C2148d.m1315a(C2359y0.m1560a(JuTuiAdSdk.getAppContext(), "last_oaid_encode"));
                                }
                                String str3 = C2313f1.f3250b;
                                if (!C2310e1.m1476a(str3)) {
                                    C2313f1.f3251c = C2149e.m1317a(str3);
                                }
                            }
                            str2 = C2313f1.f3251c;
                        } else {
                            str2 = "";
                        }
                    } else {
                        str2 = AdSettings.f3492q;
                    }
                    if (!C2310e1.m1476a(str)) {
                        map.put("oaid", str);
                        map.put("oaidMd5", str2);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                String str4 = AdSettings.f3489n;
                if (!C2310e1.m1476a(str4)) {
                    map.put("mac", str4);
                }
                try {
                    if (C2310e1.m1476a(AdSettings.f3490o)) {
                        C2323j c2323jM1510b = C2323j.m1510b();
                        if (AdSettings.f3482g) {
                            strM1482a = C2313f1.m1482a(c2323jM1510b.f3285a);
                        } else {
                            c2323jM1510b.getClass();
                            strM1482a = "";
                        }
                    } else {
                        strM1482a = AdSettings.f3490o;
                    }
                    if (!C2310e1.m1476a(strM1482a)) {
                        map.put("androidId", strM1482a);
                        map.put("androidIdMd5", C2149e.m1317a(strM1482a));
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                C2323j.m1510b().getClass();
                map.put("networkType", C2345r0.m1545b());
            }
            try {
                map.put("operatorType", String.valueOf(C2313f1.m1483b(appContext)));
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            C2336n0.m1536b().m1539e();
            C2336n0.m1536b().getClass();
            if (C2310e1.m1476a(C2148d.m1315a(C2359y0.m1560a(JuTuiAdSdk.getAppContext(), "last_longitude_encode")))) {
                C2336n0.m1536b().getClass();
                if (!C2310e1.m1476a(C2148d.m1315a(C2359y0.m1560a(JuTuiAdSdk.getAppContext(), "last_latitude_encode")))) {
                    C2336n0.m1536b().getClass();
                    map.put("lng", C2148d.m1315a(C2359y0.m1560a(JuTuiAdSdk.getAppContext(), "last_longitude_encode")));
                    C2336n0.m1536b().getClass();
                    map.put("lat", C2148d.m1315a(C2359y0.m1560a(JuTuiAdSdk.getAppContext(), "last_latitude_encode")));
                    C2336n0.m1536b().getClass();
                    map.put(DistrictSearchQuery.KEYWORDS_COUNTRY, C2359y0.m1560a(JuTuiAdSdk.getAppContext(), "last_country_code"));
                }
                C2326k.f3292b = System.currentTimeMillis();
                C2168a.m1335a("create init params use ==>" + (C2326k.f3292b - C2326k.f3291a));
            }
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        return map;
    }
}
