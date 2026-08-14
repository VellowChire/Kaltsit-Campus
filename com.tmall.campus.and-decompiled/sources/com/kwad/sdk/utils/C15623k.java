package com.kwad.sdk.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: com.kwad.sdk.utils.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C15623k {
    private static String boz = Build.BRAND;
    private static String boA = "OPPO";
    private static String boB = "vivo";
    private static String boC = "Xiaomi";
    private static String boD = "Meizu";
    private static String boE = "HUAWEI";
    private static String boF = RomHelper.MANUFACTURER_HONOR;

    /* JADX INFO: renamed from: cV */
    public static void m71391cV(Context context) {
        Intent intentM71392cW;
        if (context == null || (intentM71392cW = m71392cW(context)) == null) {
            return;
        }
        try {
            context.startActivity(intentM71392cW);
        } catch (Exception unused) {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + context.getPackageName()));
            context.startActivity(intent);
        }
    }

    /* JADX INFO: renamed from: cW */
    private static Intent m71392cW(Context context) {
        Intent intent;
        if (m71387Ux()) {
            return m71381R(context, m71384UC());
        }
        if (m71388Uy() || m71389Uz()) {
            intent = new Intent();
            intent.setFlags(268435456);
            intent.putExtra("packageName", context.getPackageName());
            intent.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.permissionmanager.ui.MainActivity"));
        } else if (m71385Uv()) {
            intent = new Intent("com.meizu.safe.security.SHOW_APPSEC");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.putExtra("packageName", context.getPackageName());
        } else if (m71382UA() || m71383UB()) {
            intent = new Intent();
            intent.setFlags(268435456);
            intent.putExtra("packageName", context.getPackageName());
            intent.setComponent(new ComponentName("com.color.safecenter", "com.color.safecenter.permission.PermissionManagerActivity"));
        } else if (m71386Uw()) {
            intent = new Intent("android.intent.action.MAIN");
            intent.setFlags(268435456);
            intent.putExtra("packageName", context.getPackageName());
            intent.setComponent(new ComponentName("com.qihoo360.mobilesafe", "com.qihoo360.mobilesafe.ui.index.AppEnterActivity"));
        } else {
            intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + context.getPackageName()));
        }
        return intent;
    }

    /* JADX INFO: renamed from: R */
    private static Intent m71381R(Context context, String str) {
        if ("V5".equals(str)) {
            return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + context.getPackageName()));
        }
        if ("V6".equals(str) || "V7".equals(str)) {
            Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
            intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
            intent.putExtra("extra_pkgname", context.getPackageName());
            return intent;
        }
        Intent intent2 = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent2.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity");
        intent2.putExtra("extra_pkgname", context.getPackageName());
        return intent2;
    }

    /* JADX INFO: renamed from: Uv */
    private static boolean m71385Uv() {
        String str = "";
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str = (String) cls.getMethod("get", String.class, String.class).invoke(cls, "ro.build.display.id", "");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return str.toLowerCase().contains("flyme");
    }

    /* JADX INFO: renamed from: Uw */
    private static boolean m71386Uw() {
        String str = Build.MANUFACTURER;
        return "QIKU".equals(str.toUpperCase()) || "360".equals(str.toUpperCase());
    }

    /* JADX INFO: renamed from: Ux */
    private static boolean m71387Ux() {
        return boz.equalsIgnoreCase(boC);
    }

    /* JADX INFO: renamed from: Uy */
    public static boolean m71388Uy() {
        return boz.equalsIgnoreCase(boE);
    }

    /* JADX INFO: renamed from: Uz */
    public static boolean m71389Uz() {
        return boz.equalsIgnoreCase(boF);
    }

    /* JADX INFO: renamed from: UA */
    private static boolean m71382UA() {
        return boz.equalsIgnoreCase(boA);
    }

    /* JADX INFO: renamed from: UB */
    private static boolean m71383UB() {
        return boz.equalsIgnoreCase(boB);
    }

    /* JADX INFO: renamed from: UC */
    private static String m71384UC() {
        return m71390as("ro.miui.ui.version.name", "");
    }

    /* JADX INFO: renamed from: as */
    private static String m71390as(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }
}
