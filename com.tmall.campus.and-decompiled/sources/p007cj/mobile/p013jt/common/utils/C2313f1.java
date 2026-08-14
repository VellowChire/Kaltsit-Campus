package p007cj.mobile.p013jt.common.utils;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import p007cj.mobile.p013jt.common.cryptor.C2148d;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.f1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2313f1 {

    /* JADX INFO: renamed from: a */
    public static String f3249a = null;

    /* JADX INFO: renamed from: b */
    public static String f3250b = "";

    /* JADX INFO: renamed from: c */
    public static String f3251c = null;

    /* JADX INFO: renamed from: d */
    public static int f3252d = 0;

    /* JADX INFO: renamed from: e */
    public static int f3253e = 0;

    /* JADX INFO: renamed from: f */
    public static String f3254f = "";

    /* JADX INFO: renamed from: g */
    public static int f3255g = 0;

    /* JADX INFO: renamed from: h */
    public static String f3256h = "";

    /* JADX INFO: renamed from: i */
    public static String f3257i = "";

    /* JADX INFO: renamed from: j */
    public static String f3258j = "";

    /* JADX INFO: renamed from: k */
    public static float f3259k = 0.0f;

    /* JADX INFO: renamed from: l */
    public static String f3260l = "";

    /* JADX INFO: renamed from: m */
    public static String f3261m = "";

    /* JADX INFO: renamed from: a */
    public static int m1481a() {
        if (f3255g == 0) {
            f3255g = Build.VERSION.SDK_INT;
        }
        return f3255g;
    }

    /* JADX INFO: renamed from: b */
    public static int m1483b(Context context) {
        try {
            String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
            if (!"46000".equals(simOperator) && !"46002".equals(simOperator)) {
                if ("46001".equals(simOperator)) {
                    return 2;
                }
                return "46003".equals(simOperator) ? 3 : 4;
            }
            return 1;
        } catch (Exception unused) {
            return 4;
        }
    }

    /* JADX INFO: renamed from: c */
    public static float m1485c(Context context) {
        try {
            if (f3259k == 0.0f) {
                f3259k = context.getResources().getDisplayMetrics().densityDpi;
            }
            return f3259k;
        } catch (Exception unused) {
            return 1.5f;
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m1487d(Context context) {
        if (f3253e == 0) {
            f3253e = context.getResources().getDisplayMetrics().heightPixels;
        }
        return f3253e;
    }

    /* JADX INFO: renamed from: e */
    public static int m1488e(Context context) {
        if (f3252d == 0) {
            f3252d = context.getResources().getDisplayMetrics().widthPixels;
        }
        return f3252d;
    }

    /* JADX INFO: renamed from: f */
    public static String m1489f(Context context) {
        C2322i1 c2322i1M1505a = C2322i1.m1505a();
        if (TextUtils.isEmpty(c2322i1M1505a.f3282a)) {
            c2322i1M1505a.f3282a = C2148d.m1315a(context.getSharedPreferences("jutui_sp", 0).getString("userAgent_encode", ""));
        }
        return c2322i1M1505a.f3282a;
    }

    /* JADX INFO: renamed from: a */
    public static String m1482a(Context context) {
        if (f3249a == null && context != null) {
            try {
                f3249a = Settings.Secure.getString(context.getContentResolver(), "android_id");
            } catch (Throwable unused) {
                f3249a = "";
            }
        }
        return f3249a;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m1486c() {
        String str;
        if (Build.MANUFACTURER.equalsIgnoreCase("VIVO") || Build.BRAND.equalsIgnoreCase("VIVO")) {
            return true;
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, "ro.vivo.os.version");
        } catch (ClassNotFoundException unused) {
            C2168a.m1343e("getversion ClassNotFoundException");
        } catch (NoSuchMethodException unused2) {
            C2168a.m1343e("getversion NoSuchMethodException");
        } catch (Exception e) {
            C2168a.m1343e("getversion otherException e = " + e.toString());
        } catch (Throwable th) {
            C2168a.m1343e("getversion  error  = " + th.toString());
        }
        if (!C2310e1.m1476a(str)) {
            C2168a.m1343e("HmOS version = " + str);
            return TextUtils.isEmpty(str);
        }
        str = "";
        if (TextUtils.isEmpty(str)) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m1484b() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("HUAWEI")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("HUAWEI") && !str.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR)) {
                return false;
            }
        }
        return true;
    }
}
