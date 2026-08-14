package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.g */
/* JADX INFO: loaded from: classes7.dex */
public final class C23275g {
    private C23275g() {
    }

    /* JADX INFO: renamed from: a */
    public static String m79851a(String str, String str2) {
        String str3;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str3 = (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            C23274f.m79850a("System property invoke error: " + e);
            str3 = null;
        }
        return str3 == null ? "" : str3;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m79852a() {
        return Build.MANUFACTURER.equalsIgnoreCase("ASUS") || Build.BRAND.equalsIgnoreCase("ASUS");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m79853a(Context context) {
        try {
            context.getPackageManager().getPackageInfo("com.coolpad.deviceidsupport", 0);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m79854b() {
        return Build.MANUFACTURER.equalsIgnoreCase("BLACKSHARK") || Build.BRAND.equalsIgnoreCase("BLACKSHARK");
    }

    /* JADX INFO: renamed from: c */
    public static boolean m79855c() {
        return m79851a("ro.odm.manufacturer", "").equalsIgnoreCase("PRIZE");
    }

    /* JADX INFO: renamed from: d */
    public static boolean m79856d() {
        return !TextUtils.isEmpty(m79851a(C3657a.f4932a, ""));
    }

    /* JADX INFO: renamed from: e */
    public static boolean m79857e() {
        return !TextUtils.isEmpty(m79851a("ro.build.freeme.label", ""));
    }

    /* JADX INFO: renamed from: f */
    public static boolean m79858f() {
        return Build.BRAND.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m79859g() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("HUAWEI")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("HUAWEI") && !str.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m79860h() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("LENOVO")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("LENOVO") && !str.equalsIgnoreCase("ZUK")) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m79861i() {
        return Build.MANUFACTURER.equalsIgnoreCase("MEIZU") || Build.BRAND.equalsIgnoreCase("MEIZU") || Build.DISPLAY.toUpperCase().contains("FLYME");
    }

    /* JADX INFO: renamed from: j */
    public static boolean m79862j() {
        return !TextUtils.isEmpty(m79851a("ro.miui.ui.version.name", ""));
    }

    /* JADX INFO: renamed from: k */
    public static boolean m79863k() {
        return Build.MANUFACTURER.equalsIgnoreCase("MOTOLORA") || Build.BRAND.equalsIgnoreCase("MOTOLORA");
    }

    /* JADX INFO: renamed from: l */
    public static boolean m79864l() {
        return Build.MANUFACTURER.equalsIgnoreCase("NUBIA") || Build.BRAND.equalsIgnoreCase("NUBIA");
    }

    /* JADX INFO: renamed from: m */
    public static boolean m79865m() {
        return Build.MANUFACTURER.equalsIgnoreCase("ONEPLUS") || Build.BRAND.equalsIgnoreCase("ONEPLUS");
    }

    /* JADX INFO: renamed from: n */
    public static boolean m79866n() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("OPPO")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("OPPO") && !str.equalsIgnoreCase("REALME") && TextUtils.isEmpty(m79851a("ro.build.version.opporom", ""))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m79867o() {
        return Build.MANUFACTURER.equalsIgnoreCase("SAMSUNG") || Build.BRAND.equalsIgnoreCase("SAMSUNG");
    }

    /* JADX INFO: renamed from: p */
    public static boolean m79868p() {
        return Build.MANUFACTURER.equalsIgnoreCase("VIVO") || Build.BRAND.equalsIgnoreCase("VIVO") || !TextUtils.isEmpty(m79851a("ro.vivo.os.version", ""));
    }

    /* JADX INFO: renamed from: q */
    public static boolean m79869q() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("XIAOMI")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("XIAOMI") && !str.equalsIgnoreCase("REDMI")) {
                return false;
            }
        }
        return true;
    }
}
