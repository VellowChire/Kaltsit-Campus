package com.xiaomi.push;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;

/* JADX INFO: renamed from: com.xiaomi.push.t */
/* JADX INFO: loaded from: classes8.dex */
public class C24526t {

    /* JADX INFO: renamed from: a */
    public static Context f78166a;

    /* JADX INFO: renamed from: a */
    public static String f78167a;

    /* JADX INFO: renamed from: a */
    public static int m86350a() {
        try {
            Class<?> clsM86352a = m86352a(null, "miui.os.Build");
            if (clsM86352a.getField("IS_STABLE_VERSION").getBoolean(null)) {
                return 3;
            }
            return clsM86352a.getField("IS_DEVELOPMENT_VERSION").getBoolean(null) ? 2 : 1;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Context m86351a() {
        return f78166a;
    }

    /* JADX INFO: renamed from: a */
    public static Class<?> m86352a(Context context, String str) throws ClassNotFoundException {
        if (str == null || str.trim().length() == 0) {
            throw new ClassNotFoundException("class is empty");
        }
        boolean z = context != null;
        if (z && Build.VERSION.SDK_INT >= 29) {
            try {
                return context.getClassLoader().loadClass(str);
            } catch (ClassNotFoundException unused) {
            }
        }
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            AbstractC24090b.m83710a(String.format("loadClass fail hasContext= %s, errMsg = %s", Boolean.valueOf(z), e.getLocalizedMessage()));
            throw new ClassNotFoundException("loadClass fail ", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized String m86353a() {
        try {
            String str = f78167a;
            if (str != null) {
                return str;
            }
            String strValueOf = Build.VERSION.INCREMENTAL;
            if (m86350a() <= 0) {
                String strM86358b = m86358b();
                if (TextUtils.isEmpty(strM86358b)) {
                    strM86358b = m86360c();
                    if (TextUtils.isEmpty(strM86358b)) {
                        strM86358b = m86361d();
                        if (TextUtils.isEmpty(strM86358b)) {
                            strValueOf = String.valueOf(C24422s.m85874a("ro.product.brand", MUSConfig.ANDROID) + "_" + strValueOf);
                        }
                    }
                    strValueOf = strM86358b;
                } else {
                    strValueOf = strM86358b;
                }
            }
            f78167a = strValueOf;
            return strValueOf;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m86354a(Context context) {
        if (C24414l.m85856b()) {
            return "";
        }
        String str = (String) C24199bi.m84167a("com.xiaomi.xmsf.helper.MIIDAccountHelper", "getMIID", context);
        return TextUtils.isEmpty(str) ? "0" : str;
    }

    /* JADX INFO: renamed from: a */
    public static void m86355a(Context context) {
        f78166a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86356a() {
        return TextUtils.equals((String) C24199bi.m84167a("android.os.SystemProperties", "get", "sys.boot_completed"), "1");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86357a(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m86358b() {
        String strM85874a = C24422s.m85874a(C3657a.f4932a, "");
        f78167a = strM85874a;
        return strM85874a;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m86359b() {
        try {
            return m86352a(null, "miui.os.Build").getField("IS_GLOBAL_BUILD").getBoolean(Boolean.FALSE);
        } catch (ClassNotFoundException unused) {
            AbstractC24090b.m83718d("miui.os.Build ClassNotFound");
            return false;
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m86360c() {
        String strM85874a = C24422s.m85874a("ro.build.version.opporom", "");
        if (!TextUtils.isEmpty(strM85874a) && !strM85874a.startsWith("ColorOS_")) {
            f78167a = "ColorOS_" + strM85874a;
        }
        return f78167a;
    }

    /* JADX INFO: renamed from: d */
    public static String m86361d() {
        String strM85874a = C24422s.m85874a("ro.vivo.os.version", "");
        if (!TextUtils.isEmpty(strM85874a) && !strM85874a.startsWith("FuntouchOS_")) {
            f78167a = "FuntouchOS_" + strM85874a;
        }
        return f78167a;
    }
}
