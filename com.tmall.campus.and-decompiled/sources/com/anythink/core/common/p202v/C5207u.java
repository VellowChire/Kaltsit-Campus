package com.anythink.core.common.p202v;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.BatteryManager;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.anythink.core.common.v.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C5207u {

    /* JADX INFO: renamed from: a */
    private static final String[] f17827a = {"/su", "/su/bin/su", "/sbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/data/local/su", "/system/xbin/su", "/system/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/system/bin/cufsdosck", "/system/xbin/cufsdosck", "/system/bin/cufsmgr", "/system/xbin/cufsmgr", "/system/bin/cufaevdd", "/system/xbin/cufaevdd", "/system/bin/conbb", "/system/xbin/conbb"};

    /* JADX INFO: renamed from: a */
    public static String m14726a() {
        try {
            String[] strArr = f17827a;
            int length = strArr.length;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (new File(strArr[i]).exists()) {
                    z = true;
                    break;
                }
                i++;
            }
            String str = Build.TAGS;
            if (str != null) {
                if (str.contains("test-keys")) {
                    return "1";
                }
            }
            return z ? "1" : "2";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m14727a(Context context) {
        try {
            String property = System.getProperty("http.proxyHost");
            String property2 = System.getProperty("http.proxyPort");
            if (property2 == null) {
                property2 = BiddingConst.ADN_ID.OTHER;
            }
            return (TextUtils.isEmpty(property) || Integer.parseInt(property2) == -1) ? "2" : "1";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m14729b() {
        String str;
        try {
            str = Build.CPU_ABI;
            if (TextUtils.isEmpty(str)) {
                str = Build.CPU_ABI2;
            }
        } catch (Throwable unused) {
        }
        return str != null ? str : "";
    }

    /* JADX INFO: renamed from: b */
    public static String m14730b(Context context) {
        int i = 2;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
            boolean z = intExtra == 2 || intExtra == 5;
            int intExtra2 = intentRegisterReceiver.getIntExtra("plugged", -1);
            boolean z2 = intExtra2 == 2;
            boolean z3 = intExtra2 == 1;
            if (z && (z2 || z3)) {
                i = 1;
            }
        } catch (Throwable unused) {
        }
        return String.valueOf(i);
    }

    /* JADX INFO: renamed from: c */
    public static String m14731c(Context context) {
        return m14735g(context) ? "1" : "2";
    }

    /* JADX INFO: renamed from: g */
    private static boolean m14735g(Context context) {
        NetworkInfo networkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null && (networkInfo = connectivityManager.getNetworkInfo(17)) != null) {
                return networkInfo.isConnected();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    private static boolean m14736h(Context context) {
        return "1".equals(m14728a(context, "ro.kernel.qemu"));
    }

    /* JADX INFO: renamed from: i */
    private static boolean m14737i(Context context) {
        String strM14728a = m14728a(context, "ro.product.cpu.abi");
        return (strM14728a == null || TextUtils.isEmpty(strM14728a) || !strM14728a.contains("x86")) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    private static String m14728a(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
            return (String) clsLoadClass.getMethod("get", String.class).invoke(clsLoadClass, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m14734f(Context context) {
        try {
            return String.valueOf(((BatteryManager) context.getSystemService("batterymanager")).getIntProperty(4));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m14732d(Context context) {
        String strM14728a = m14728a(context, "ro.product.cpu.abi");
        return (strM14728a == null || TextUtils.isEmpty(strM14728a) || !strM14728a.contains("x86")) ? "2" : "1";
    }

    /* JADX INFO: renamed from: e */
    public static String m14733e(Context context) {
        if (!"1".equals(m14728a(context, "ro.kernel.qemu"))) {
            return "2";
        }
        return "1";
    }
}
