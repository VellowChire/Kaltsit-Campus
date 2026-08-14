package com.ubixnow.ooooo;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: compiled from: OAIDRom.java */
/* JADX INFO: loaded from: classes8.dex */
public final class oOO0O0O {
    private oOO0O0O() {
    }

    public static boolean OooO() {
        return Build.MANUFACTURER.equalsIgnoreCase("MEIZU") || Build.BRAND.equalsIgnoreCase("MEIZU") || Build.DISPLAY.toUpperCase().contains("FLYME");
    }

    public static String OooO00o(String str, String str2) {
        String str3;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str3 = (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            oOO0O0O0.OooO00o("System property invoke error: " + e);
            str3 = null;
        }
        return str3 == null ? "" : str3;
    }

    public static boolean OooO0O0() {
        return Build.MANUFACTURER.equalsIgnoreCase("BLACKSHARK") || Build.BRAND.equalsIgnoreCase("BLACKSHARK");
    }

    public static boolean OooO0OO() {
        return OooO00o("ro.odm.manufacturer", "").equalsIgnoreCase("PRIZE");
    }

    public static boolean OooO0Oo() {
        return !TextUtils.isEmpty(OooO00o(C3657a.f4932a, ""));
    }

    public static boolean OooO0o() {
        return Build.BRAND.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR);
    }

    public static boolean OooO0o0() {
        return !TextUtils.isEmpty(OooO00o("ro.build.freeme.label", ""));
    }

    public static boolean OooO0oO() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("HUAWEI")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("HUAWEI") && !str.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR)) {
                return false;
            }
        }
        return true;
    }

    public static boolean OooO0oo() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("LENOVO")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("LENOVO") && !str.equalsIgnoreCase("ZUK")) {
                return false;
            }
        }
        return true;
    }

    public static boolean OooOO0() {
        return !TextUtils.isEmpty(OooO00o("ro.miui.ui.version.name", ""));
    }

    public static boolean OooOO0O() {
        return Build.MANUFACTURER.equalsIgnoreCase("MOTOLORA") || Build.BRAND.equalsIgnoreCase("MOTOLORA");
    }

    public static boolean OooOO0o() {
        return Build.MANUFACTURER.equalsIgnoreCase("NUBIA") || Build.BRAND.equalsIgnoreCase("NUBIA");
    }

    public static boolean OooOOO() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("OPPO")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("OPPO") && !str.equalsIgnoreCase("REALME") && TextUtils.isEmpty(OooO00o("ro.build.version.opporom", ""))) {
                return false;
            }
        }
        return true;
    }

    public static boolean OooOOO0() {
        return Build.MANUFACTURER.equalsIgnoreCase("ONEPLUS") || Build.BRAND.equalsIgnoreCase("ONEPLUS");
    }

    public static boolean OooOOOO() {
        return !TextUtils.isEmpty(OooO00o("ro.ssui.product", ""));
    }

    public static boolean OooOOOo() {
        return Build.MANUFACTURER.equalsIgnoreCase("SAMSUNG") || Build.BRAND.equalsIgnoreCase("SAMSUNG");
    }

    public static boolean OooOOo() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("XIAOMI")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("XIAOMI") && !str.equalsIgnoreCase("REDMI")) {
                return false;
            }
        }
        return true;
    }

    public static boolean OooOOo0() {
        return Build.MANUFACTURER.equalsIgnoreCase("VIVO") || Build.BRAND.equalsIgnoreCase("VIVO") || !TextUtils.isEmpty(OooO00o("ro.vivo.os.version", ""));
    }

    public static boolean OooOOoo() {
        return Build.MANUFACTURER.equalsIgnoreCase("ZTE") || Build.BRAND.equalsIgnoreCase("ZTE");
    }

    public static boolean OooO00o() {
        return Build.MANUFACTURER.equalsIgnoreCase("ASUS") || Build.BRAND.equalsIgnoreCase("ASUS");
    }

    public static boolean OooO00o(Context context) {
        try {
            context.getPackageManager().getPackageInfo("com.coolpad.deviceidsupport", 0);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
