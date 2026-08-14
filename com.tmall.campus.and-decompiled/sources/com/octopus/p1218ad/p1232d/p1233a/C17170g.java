package com.octopus.p1218ad.p1232d.p1233a;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: com.octopus.ad.d.a.g */
/* JADX INFO: compiled from: OAIDRom.java */
/* JADX INFO: loaded from: classes6.dex */
public final class C17170g {
    /* JADX INFO: renamed from: a */
    public static String m74408a(String str, String str2) {
        String str3;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str3 = (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            C17169f.m74406a("System property invoke error: " + e);
            str3 = null;
        }
        return str3 == null ? "" : str3;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m74409a() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("HUAWEI")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("HUAWEI") && !str.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m74411b() {
        return !TextUtils.isEmpty(m74408a(C3657a.f4932a, ""));
    }

    /* JADX INFO: renamed from: c */
    public static boolean m74412c() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("OPPO")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("OPPO") && !str.equalsIgnoreCase("REALME") && TextUtils.isEmpty(m74408a("ro.build.version.opporom", ""))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m74413d() {
        return Build.MANUFACTURER.equalsIgnoreCase("VIVO") || Build.BRAND.equalsIgnoreCase("VIVO") || !TextUtils.isEmpty(m74408a("ro.vivo.os.version", ""));
    }

    /* JADX INFO: renamed from: e */
    public static boolean m74414e() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("XIAOMI")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("XIAOMI") && !str.equalsIgnoreCase("REDMI")) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m74415f() {
        return !TextUtils.isEmpty(m74408a("ro.miui.ui.version.name", ""));
    }

    /* JADX INFO: renamed from: g */
    public static boolean m74416g() {
        return Build.MANUFACTURER.equalsIgnoreCase("BLACKSHARK") || Build.BRAND.equalsIgnoreCase("BLACKSHARK");
    }

    /* JADX INFO: renamed from: h */
    public static boolean m74417h() {
        return Build.MANUFACTURER.equalsIgnoreCase("ONEPLUS") || Build.BRAND.equalsIgnoreCase("ONEPLUS");
    }

    /* JADX INFO: renamed from: i */
    public static boolean m74418i() {
        return Build.MANUFACTURER.equalsIgnoreCase("SAMSUNG") || Build.BRAND.equalsIgnoreCase("SAMSUNG");
    }

    /* JADX INFO: renamed from: j */
    public static boolean m74419j() {
        return Build.MANUFACTURER.equalsIgnoreCase("MEIZU") || Build.BRAND.equalsIgnoreCase("MEIZU") || Build.DISPLAY.toUpperCase().contains("FLYME");
    }

    /* JADX INFO: renamed from: k */
    public static boolean m74420k() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("LENOVO")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("LENOVO") && !str.equalsIgnoreCase("ZUK")) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m74421l() {
        return Build.MANUFACTURER.equalsIgnoreCase("NUBIA") || Build.BRAND.equalsIgnoreCase("NUBIA");
    }

    /* JADX INFO: renamed from: m */
    public static boolean m74422m() {
        return Build.MANUFACTURER.equalsIgnoreCase("ASUS") || Build.BRAND.equalsIgnoreCase("ASUS");
    }

    /* JADX INFO: renamed from: n */
    public static boolean m74423n() {
        return Build.MANUFACTURER.equalsIgnoreCase("MOTOLORA") || Build.BRAND.equalsIgnoreCase("MOTOLORA");
    }

    /* JADX INFO: renamed from: o */
    public static boolean m74424o() {
        return !TextUtils.isEmpty(m74408a("ro.build.freeme.label", ""));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m74410a(Context context) {
        try {
            context.getPackageManager().getPackageInfo("com.coolpad.deviceidsupport", 0);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: p */
    public static boolean m74425p() {
        return m74408a("ro.odm.manufacturer", "").equalsIgnoreCase("PRIZE");
    }
}
