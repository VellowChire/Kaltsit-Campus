package com.beizi.fusion;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.mobile.auth.gatewayauth.Constant;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.beizi.fusion.b7 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6079b7 {

    /* JADX INFO: renamed from: com.beizi.fusion.b7$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final C6568s6 f23197a;

        /* JADX INFO: renamed from: com.beizi.fusion.b7$b$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public static class a {

            /* JADX INFO: renamed from: a */
            private static final b f23198a = new b();
        }

        /* JADX INFO: renamed from: a */
        public static b m20122a() {
            return a.f23198a;
        }

        /* JADX INFO: renamed from: b */
        public String m20123b() {
            return this.f23197a.m24432a();
        }

        private b() {
            this.f23197a = new C6568s6();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m20104a() {
        return Build.VERSION.RELEASE;
    }

    /* JADX INFO: renamed from: b */
    public static int m20106b(Context context) {
        String strM20109c = m20109c(context);
        if (!TextUtils.isEmpty(strM20109c)) {
            strM20109c = strM20109c.toUpperCase();
        }
        EnumC6781y6 enumC6781y6 = EnumC6781y6.COUNTRY_CHINA_TYPE;
        return enumC6781y6.m26122c().equals(strM20109c) ? enumC6781y6.m26121b() : EnumC6781y6.COUNTRY_OTHER_TYPE.m26121b();
    }

    /* JADX INFO: renamed from: c */
    public static String m20109c(Context context) {
        Configuration configuration;
        Locale locale;
        if (context == null) {
            return "";
        }
        try {
            if (context.getResources() == null || (configuration = context.getResources().getConfiguration()) == null) {
                return "";
            }
            LocaleList locales = configuration.getLocales();
            return (locales.isEmpty() || (locale = locales.get(0)) == null) ? "" : locale.getCountry();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m20111d(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getContentResolver() != null ? Settings.Global.getString(context.getContentResolver(), "device_name") : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m20112e(Context context) {
        return m20119h(context) ? 101 : 100;
    }

    /* JADX INFO: renamed from: f */
    public static String m20115f() {
        return Locale.getDefault().getLanguage();
    }

    /* JADX INFO: renamed from: g */
    public static String m20116g() {
        return Build.MANUFACTURER;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m20119h(Context context) {
        Configuration configuration;
        if (context != null) {
            try {
                if (context.getResources() != null && (configuration = context.getResources().getConfiguration()) != null) {
                    if ((configuration.screenLayout & 15) >= 3) {
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static int m20120i() {
        return 2;
    }

    /* JADX INFO: renamed from: j */
    public static String m20121j() {
        TimeZone timeZone = TimeZone.getDefault();
        return timeZone != null ? timeZone.getDisplayName(true, 0) : "";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public static String m20105a(Context context) {
        String simOperator;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null && 5 == telephonyManager.getSimState() && (simOperator = telephonyManager.getSimOperator()) != null) {
                int iHashCode = simOperator.hashCode();
                if (iHashCode != 49679477) {
                    switch (iHashCode) {
                        case 49679470:
                            if (simOperator.equals("46000")) {
                                return Constant.CMCC;
                            }
                            break;
                        case 49679471:
                            if (simOperator.equals("46001")) {
                                return Constant.CUCC;
                            }
                            break;
                        case 49679472:
                            if (simOperator.equals("46002")) {
                                return Constant.CMCC;
                            }
                            break;
                        case 49679473:
                            if (simOperator.equals("46003")) {
                                return Constant.CTCC;
                            }
                            break;
                    }
                } else if (simOperator.equals("46007")) {
                    return Constant.CMCC;
                }
            }
        } catch (Throwable unused) {
        }
        return "UNKNOW";
    }

    /* JADX INFO: renamed from: e */
    public static String m20113e() {
        try {
            if (!Environment.getExternalStorageState().equals("mounted")) {
                return "0";
            }
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return String.valueOf(statFs.getBlockSizeLong() * statFs.getBlockCountLong());
        } catch (Throwable unused) {
            return "0";
        }
    }

    /* JADX INFO: renamed from: f */
    private static ActivityManager.MemoryInfo m20114f(Context context) {
        ActivityManager activityManager;
        if (context == null || (activityManager = (ActivityManager) context.getSystemService("activity")) == null) {
            return null;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo;
    }

    /* JADX INFO: renamed from: g */
    public static String m20117g(Context context) {
        ActivityManager.MemoryInfo memoryInfoM20114f = m20114f(context);
        return memoryInfoM20114f != null ? String.valueOf(memoryInfoM20114f.totalMem) : "";
    }

    /* JADX INFO: renamed from: h */
    public static String m20118h() {
        return Build.MODEL;
    }

    /* JADX INFO: renamed from: b */
    public static String m20107b() {
        return Build.BRAND;
    }

    /* JADX INFO: renamed from: d */
    public static long m20110d() {
        try {
            return Long.max(C6642uo.m24803a("ro.build.date.utc", -1L), Long.max(Environment.getRootDirectory().lastModified(), Build.TIME));
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m20108c() {
        return b.m20122a().m20123b();
    }
}
