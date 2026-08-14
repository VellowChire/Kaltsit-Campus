package com.beizi.fusion;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: com.beizi.fusion.dk */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6148dk {
    /* JADX INFO: renamed from: a */
    public static String m20747a(String str, String str2) {
        String str3;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str3 = (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            AbstractC6092bk.m20226a("System property invoke error: " + e);
            str3 = null;
        }
        return str3 == null ? "" : str3;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m20750b() {
        return Build.MANUFACTURER.equalsIgnoreCase("BLACKSHARK") || Build.BRAND.equalsIgnoreCase("BLACKSHARK");
    }

    /* JADX INFO: renamed from: c */
    public static boolean m20751c() {
        return m20747a("ro.odm.manufacturer", "").equalsIgnoreCase("PRIZE");
    }

    /* JADX INFO: renamed from: d */
    public static boolean m20752d() {
        return !TextUtils.isEmpty(m20747a(C3657a.f4932a, ""));
    }

    /* JADX INFO: renamed from: e */
    public static boolean m20753e() {
        return !TextUtils.isEmpty(m20747a("ro.build.freeme.label", ""));
    }

    /* JADX INFO: renamed from: f */
    public static boolean m20754f() {
        if (Build.MANUFACTURER.equalsIgnoreCase("HUAWEI")) {
            return true;
        }
        String str = Build.BRAND;
        return str.equalsIgnoreCase("HUAWEI") || str.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m20755g() {
        if (Build.MANUFACTURER.equalsIgnoreCase("LENOVO")) {
            return true;
        }
        String str = Build.BRAND;
        return str.equalsIgnoreCase("LENOVO") || str.equalsIgnoreCase("ZUK");
    }

    /* JADX INFO: renamed from: h */
    public static boolean m20756h() {
        return Build.MANUFACTURER.equalsIgnoreCase("MEIZU") || Build.BRAND.equalsIgnoreCase("MEIZU") || Build.DISPLAY.toUpperCase().contains("FLYME");
    }

    /* JADX INFO: renamed from: i */
    public static boolean m20757i() {
        return !TextUtils.isEmpty(m20747a("ro.miui.ui.version.name", ""));
    }

    /* JADX INFO: renamed from: j */
    public static boolean m20758j() {
        return Build.MANUFACTURER.equalsIgnoreCase("MOTOLORA") || Build.BRAND.equalsIgnoreCase("MOTOLORA");
    }

    /* JADX INFO: renamed from: k */
    public static boolean m20759k() {
        return Build.MANUFACTURER.equalsIgnoreCase("NUBIA") || Build.BRAND.equalsIgnoreCase("NUBIA");
    }

    /* JADX INFO: renamed from: l */
    public static boolean m20760l() {
        return Build.MANUFACTURER.equalsIgnoreCase("ONEPLUS") || Build.BRAND.equalsIgnoreCase("ONEPLUS");
    }

    /* JADX INFO: renamed from: m */
    public static boolean m20761m() {
        if (Build.MANUFACTURER.equalsIgnoreCase("OPPO")) {
            return true;
        }
        String str = Build.BRAND;
        return str.equalsIgnoreCase("OPPO") || str.equalsIgnoreCase("REALME") || !TextUtils.isEmpty(m20747a("ro.build.version.opporom", ""));
    }

    /* JADX INFO: renamed from: n */
    public static boolean m20762n() {
        return Build.MANUFACTURER.equalsIgnoreCase("SAMSUNG") || Build.BRAND.equalsIgnoreCase("SAMSUNG");
    }

    /* JADX INFO: renamed from: o */
    public static boolean m20763o() {
        return Build.MANUFACTURER.equalsIgnoreCase("VIVO") || Build.BRAND.equalsIgnoreCase("VIVO") || !TextUtils.isEmpty(m20747a("ro.vivo.os.version", ""));
    }

    /* JADX INFO: renamed from: p */
    public static boolean m20764p() {
        if (Build.MANUFACTURER.equalsIgnoreCase("XIAOMI")) {
            return true;
        }
        String str = Build.BRAND;
        return str.equalsIgnoreCase("XIAOMI") || str.equalsIgnoreCase("REDMI");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m20748a() {
        return Build.MANUFACTURER.equalsIgnoreCase("ASUS") || Build.BRAND.equalsIgnoreCase("ASUS");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m20749a(Context context) {
        try {
            context.getPackageManager().getPackageInfo("com.coolpad.deviceidsupport", 0);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
