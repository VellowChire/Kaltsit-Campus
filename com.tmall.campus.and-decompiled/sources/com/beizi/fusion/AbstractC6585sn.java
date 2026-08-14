package com.beizi.fusion;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.provider.Settings;
import java.lang.reflect.Method;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: com.beizi.fusion.sn */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6585sn {
    /* JADX INFO: renamed from: a */
    private static int m24518a(Context context) {
        if (Settings.Global.getInt(context.getContentResolver(), "adb_enabled", -1) == 1) {
            return 0;
        }
        Method declaredMethod = Class.forName("com.huawei.android.os.SystemPropertiesEx").getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
        declaredMethod.setAccessible(true);
        return ((Boolean) declaredMethod.invoke(null, "hw_sc.appswitch_interceptor", Boolean.FALSE)).booleanValue() ? 1 : 0;
    }

    /* JADX INFO: renamed from: b */
    private static int m24519b(Context context) {
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        Class cls = Integer.TYPE;
        Method declaredMethod = AppOpsManager.class.getDeclaredMethod("checkOpNoThrow", cls, cls, String.class);
        ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
        if (applicationInfo != null) {
            return Integer.valueOf(declaredMethod.invoke(appOpsManager, 10049, Integer.valueOf(applicationInfo.uid), context.getPackageName()).toString()).intValue();
        }
        return -1;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: c */
    public static int m24520c(Context context) {
        String upperCase;
        try {
            upperCase = Build.BRAND.toUpperCase();
        } catch (Throwable unused) {
        }
        switch (upperCase.hashCode()) {
            case -1706170181:
                if (upperCase.equals("XIAOMI")) {
                    return m24519b(context);
                }
                return -1;
            case 2432928:
                if (upperCase.equals("OPPO")) {
                    return m24522e(context);
                }
                return -1;
            case 2634924:
                if (upperCase.equals("VIVO")) {
                    return m24523f(context);
                }
                return -1;
            case 68924490:
                if (upperCase.equals(RomHelper.MANUFACTURER_HONOR)) {
                    return m24521d(context);
                }
                return -1;
            case 2141820391:
                if (upperCase.equals("HUAWEI")) {
                    return m24518a(context);
                }
                return -1;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: d */
    private static int m24521d(Context context) {
        return Settings.System.getInt(context.getContentResolver(), "application_auto_jump_switch", -1);
    }

    /* JADX INFO: renamed from: e */
    private static int m24522e(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "app_start_confirm_rus_enable", -1);
    }

    /* JADX INFO: renamed from: f */
    private static int m24523f(Context context) {
        Intent intent = new Intent("com.vivo.appfilter.ACTION_APP_JUMP_PROMPT");
        intent.setPackage("com.vivo.appfilter");
        return !context.getPackageManager().queryIntentActivities(intent, 0).isEmpty() ? 1 : 0;
    }
}
