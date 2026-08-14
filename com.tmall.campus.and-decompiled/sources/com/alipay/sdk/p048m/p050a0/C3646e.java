package com.alipay.sdk.p048m.p050a0;

import android.os.Build;
import com.kuaishou.weapon.p887p0.C12930bg;
import java.io.File;

/* JADX INFO: renamed from: com.alipay.sdk.m.a0.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C3646e {

    /* JADX INFO: renamed from: a */
    public static C3646e f4923a = new C3646e();

    /* JADX INFO: renamed from: a */
    public static C3646e m2444a() {
        return f4923a;
    }

    /* JADX INFO: renamed from: a */
    public static String m2445a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m2446b() {
        return "android";
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2447c() {
        String[] strArr = {"/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/"};
        for (int i = 0; i < 5; i++) {
            try {
                if (new File(strArr[i] + C12930bg.f54285y).exists()) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m2448d() {
        try {
            if (!Build.HARDWARE.contains("goldfish") && !Build.PRODUCT.contains("sdk")) {
                if (!Build.FINGERPRINT.contains("generic")) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m2449e() {
        return Build.BOARD;
    }

    /* JADX INFO: renamed from: f */
    public static String m2450f() {
        return Build.BRAND;
    }

    /* JADX INFO: renamed from: g */
    public static String m2451g() {
        return Build.DEVICE;
    }

    /* JADX INFO: renamed from: h */
    public static String m2452h() {
        return Build.DISPLAY;
    }

    /* JADX INFO: renamed from: i */
    public static String m2453i() {
        return Build.VERSION.INCREMENTAL;
    }

    /* JADX INFO: renamed from: j */
    public static String m2454j() {
        return Build.MANUFACTURER;
    }

    /* JADX INFO: renamed from: k */
    public static String m2455k() {
        return Build.MODEL;
    }

    /* JADX INFO: renamed from: l */
    public static String m2456l() {
        return Build.PRODUCT;
    }

    /* JADX INFO: renamed from: m */
    public static String m2457m() {
        return Build.VERSION.RELEASE;
    }

    /* JADX INFO: renamed from: n */
    public static String m2458n() {
        return Build.VERSION.SDK;
    }

    /* JADX INFO: renamed from: o */
    public static String m2459o() {
        return Build.TAGS;
    }

    /* JADX INFO: renamed from: p */
    public static String m2460p() {
        return m2445a("ro.kernel.qemu", "0");
    }
}
