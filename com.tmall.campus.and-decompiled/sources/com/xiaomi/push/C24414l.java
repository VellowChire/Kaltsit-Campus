package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATCountryCode;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.l */
/* JADX INFO: loaded from: classes8.dex */
public class C24414l {

    /* JADX INFO: renamed from: a */
    public static volatile int f77785a = 0;

    /* JADX INFO: renamed from: a */
    public static Map<String, EnumC24417o> f77786a = null;

    /* JADX INFO: renamed from: b */
    public static int f77787b = -1;

    /* JADX INFO: renamed from: a */
    public static int m85844a() {
        if (f77785a == 0) {
            try {
                f77785a = (TextUtils.isEmpty(m85848a("ro.miui.ui.version.code")) && TextUtils.isEmpty(m85848a("ro.miui.ui.version.name"))) ? 2 : 1;
            } catch (Throwable th) {
                AbstractC24090b.m83712a("get isMIUI failed", th);
                f77785a = 0;
            }
            AbstractC24090b.m83716b("isMIUI's value is: " + f77785a);
        }
        return f77785a;
    }

    /* JADX INFO: renamed from: a */
    public static int m85845a(Context context) {
        String strM85848a = m85848a("ro.miui.ui.version.code");
        if (TextUtils.isEmpty(strM85848a) || !TextUtils.isDigitsOnly(strM85848a)) {
            return 0;
        }
        return Integer.parseInt(strM85848a);
    }

    /* JADX INFO: renamed from: a */
    public static EnumC24417o m85846a(String str) {
        EnumC24417o enumC24417oM85853b = m85853b(str);
        return enumC24417oM85853b == null ? EnumC24417o.Global : enumC24417oM85853b;
    }

    /* JADX INFO: renamed from: a */
    public static String m85847a() {
        int iM86350a = C24526t.m86350a();
        return (!m85850a() || iM86350a <= 0) ? "" : iM86350a < 2 ? "alpha" : iM86350a < 3 ? "development" : "stable";
    }

    /* JADX INFO: renamed from: a */
    public static String m85848a(String str) {
        try {
            try {
                return (String) C24199bi.m84167a("android.os.SystemProperties", "get", str, "");
            } catch (Exception e) {
                AbstractC24090b.m83718d("fail to get property. " + e);
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m85849a() {
        if (f77786a != null) {
            return;
        }
        HashMap map = new HashMap();
        f77786a = map;
        map.put("CN", EnumC24417o.China);
        Map<String, EnumC24417o> map2 = f77786a;
        EnumC24417o enumC24417o = EnumC24417o.Europe;
        map2.put("FI", enumC24417o);
        f77786a.put("SE", enumC24417o);
        f77786a.put("NO", enumC24417o);
        f77786a.put("FO", enumC24417o);
        f77786a.put("EE", enumC24417o);
        f77786a.put("LV", enumC24417o);
        f77786a.put("LT", enumC24417o);
        f77786a.put("BY", enumC24417o);
        f77786a.put("MD", enumC24417o);
        f77786a.put("UA", enumC24417o);
        f77786a.put("PL", enumC24417o);
        f77786a.put("CZ", enumC24417o);
        f77786a.put("SK", enumC24417o);
        f77786a.put("HU", enumC24417o);
        f77786a.put("DE", enumC24417o);
        f77786a.put("AT", enumC24417o);
        f77786a.put("CH", enumC24417o);
        f77786a.put("LI", enumC24417o);
        f77786a.put("GB", enumC24417o);
        f77786a.put("IE", enumC24417o);
        f77786a.put("NL", enumC24417o);
        f77786a.put("BE", enumC24417o);
        f77786a.put("LU", enumC24417o);
        f77786a.put("FR", enumC24417o);
        f77786a.put("RO", enumC24417o);
        f77786a.put("BG", enumC24417o);
        f77786a.put("RS", enumC24417o);
        f77786a.put("MK", enumC24417o);
        f77786a.put("AL", enumC24417o);
        f77786a.put("GR", enumC24417o);
        f77786a.put("SI", enumC24417o);
        f77786a.put("HR", enumC24417o);
        f77786a.put("IT", enumC24417o);
        f77786a.put("SM", enumC24417o);
        f77786a.put("MT", enumC24417o);
        f77786a.put("ES", enumC24417o);
        f77786a.put("PT", enumC24417o);
        f77786a.put("AD", enumC24417o);
        f77786a.put("CY", enumC24417o);
        f77786a.put("DK", enumC24417o);
        f77786a.put("RU", EnumC24417o.Russia);
        f77786a.put(ATCountryCode.INDIA, EnumC24417o.India);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m85850a() {
        return m85844a() == 1;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m85851a(Context context) {
        return context != null && m85852a(context.getPackageName());
    }

    /* JADX INFO: renamed from: a */
    public static boolean m85852a(String str) {
        return "com.xiaomi.xmsf".equals(str);
    }

    /* JADX INFO: renamed from: b */
    public static EnumC24417o m85853b(String str) {
        m85849a();
        return f77786a.get(str.toUpperCase());
    }

    /* JADX INFO: renamed from: b */
    public static String m85854b() {
        String strM85874a = C24422s.m85874a("ro.miui.region", "");
        if (TextUtils.isEmpty(strM85874a)) {
            strM85874a = C24422s.m85874a("persist.sys.oppo.region", "");
        }
        if (TextUtils.isEmpty(strM85874a)) {
            strM85874a = C24422s.m85874a("ro.oppo.regionmark", "");
        }
        if (TextUtils.isEmpty(strM85874a)) {
            strM85874a = C24422s.m85874a("ro.hw.country", "");
        }
        if (TextUtils.isEmpty(strM85874a)) {
            strM85874a = C24422s.m85874a("ro.csc.countryiso_code", "");
        }
        if (TextUtils.isEmpty(strM85874a)) {
            strM85874a = m85855b(C24422s.m85874a("ro.product.country.region", ""));
        }
        if (TextUtils.isEmpty(strM85874a)) {
            strM85874a = C24422s.m85874a("gsm.vivo.countrycode", "");
        }
        if (TextUtils.isEmpty(strM85874a)) {
            strM85874a = C24422s.m85874a("persist.sys.oem.region", "");
        }
        if (TextUtils.isEmpty(strM85874a)) {
            strM85874a = C24422s.m85874a("ro.product.locale.region", "");
        }
        if (TextUtils.isEmpty(strM85874a)) {
            strM85874a = C24422s.m85874a("persist.sys.country", "");
        }
        if (!TextUtils.isEmpty(strM85874a)) {
            AbstractC24090b.m83710a("get region from system, region = " + strM85874a);
        }
        if (!TextUtils.isEmpty(strM85874a)) {
            return strM85874a;
        }
        String country = Locale.getDefault().getCountry();
        AbstractC24090b.m83710a("locale.default.country = " + country);
        return country;
    }

    /* JADX INFO: renamed from: b */
    public static String m85855b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String[] strArrSplit = str.split("-");
        return strArrSplit.length > 0 ? strArrSplit[0] : str;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m85856b() {
        return m85844a() == 2;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m85857b(Context context) {
        if (context == null || !m85851a(context)) {
            return false;
        }
        String absolutePath = context.getFilesDir().getAbsolutePath();
        if (!TextUtils.isEmpty(absolutePath)) {
            File file = new File(absolutePath + "/debug_for_xmsf");
            if (file.exists() && !file.isDirectory()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static String m85858c() {
        return m85848a("ro.miui.ui.version.name");
    }

    /* JADX INFO: renamed from: c */
    public static boolean m85859c() {
        if (f77787b < 0) {
            Object objM84167a = C24199bi.m84167a("miui.external.SdkHelper", "isMiuiSystem", new Object[0]);
            f77787b = 0;
            if (objM84167a != null && (objM84167a instanceof Boolean) && !((Boolean) Boolean.class.cast(objM84167a)).booleanValue()) {
                f77787b = 1;
            }
        }
        return f77787b > 0;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m85860d() {
        return !EnumC24417o.China.name().equalsIgnoreCase(m85846a(m85854b()).name());
    }
}
