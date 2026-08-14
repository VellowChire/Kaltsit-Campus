package com.beizi.fusion;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.beizi.fusion.tool.PackageUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.net.NetworkInterface;
import java.util.Calendar;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.beizi.fusion.vo */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6670vo {
    /* JADX INFO: renamed from: a */
    public static boolean m25101a(Context context, String str) {
        PackageInfo packageInfo;
        if (context == null || str == null || str.isEmpty()) {
            return false;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 0);
        } catch (Throwable unused) {
            packageInfo = null;
        }
        return packageInfo != null;
    }

    /* JADX INFO: renamed from: b */
    public static long m25104b(Context context) {
        try {
            PackageInfo packageInfo = PackageUtil.getInstance().getPackageInfo(context);
            if (packageInfo != null) {
                return packageInfo.firstInstallTime;
            }
            return 0L;
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: c */
    public static long m25107c(Context context) {
        try {
            PackageInfo packageInfo = PackageUtil.getInstance().getPackageInfo(context);
            if (packageInfo != null) {
                return packageInfo.lastUpdateTime;
            }
            return 0L;
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m25108c(String str) {
    }

    /* JADX INFO: renamed from: d */
    public static String m25110d(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getPackageName();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static float m25111e(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    /* JADX INFO: renamed from: f */
    public static float m25112f(Context context) {
        return m25103b(context, context.getResources().getDisplayMetrics().heightPixels);
    }

    /* JADX INFO: renamed from: g */
    public static int m25113g(Context context) {
        return context.getApplicationContext().getResources().getDisplayMetrics().heightPixels;
    }

    /* JADX INFO: renamed from: h */
    public static float m25114h(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* JADX INFO: renamed from: i */
    public static float m25115i(Context context) {
        float f = context.getResources().getDisplayMetrics().density;
        float f2 = context.getResources().getDisplayMetrics().widthPixels;
        if (f <= 0.0f) {
            f = 1.0f;
        }
        return (f2 / f) + 0.5f;
    }

    /* JADX INFO: renamed from: j */
    public static int m25116j(Context context) {
        return context.getApplicationContext().getResources().getDisplayMetrics().widthPixels;
    }

    /* JADX INFO: renamed from: k */
    public static int m25117k(Context context) {
        try {
            PackageInfo packageInfo = PackageUtil.getInstance().getPackageInfo(context);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: m */
    public static boolean m25119m(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m25120n(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008d  */
    /* JADX INFO: renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m25121o(Context context) {
        boolean z;
        Object obj;
        Object obj2;
        try {
            Object objInvoke = ActivityManager.class.getMethod(AbstractC6297j2.m22199a(AbstractC6606tg.m24640b(), "alE/Wd6TQF6QDt5MOuPgTJhj5qydYaJMv1s3ioRo108="), null).invoke((ActivityManager) context.getSystemService("activity"), null);
            if (objInvoke instanceof List) {
                String str = context.getApplicationInfo().packageName;
                Iterator it = ((List) objInvoke).iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    Class<?> cls = next.getClass();
                    try {
                        Field declaredField = cls.getDeclaredField(AbstractC6297j2.m22199a(AbstractC6606tg.m24640b(), "HmbXL1RJ0QhOMpVM8sDB4g=="));
                        declaredField.setAccessible(true);
                        obj2 = declaredField.get(next);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    boolean zEquals = obj2 != null ? obj2.equals(str) : true;
                    try {
                        Field declaredField2 = cls.getDeclaredField(AbstractC6297j2.m22199a(AbstractC6606tg.m24640b(), "Qw020bKiuI4Tpk03J/klVA=="));
                        declaredField2.setAccessible(true);
                        obj = declaredField2.get(next);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    if (obj instanceof Integer) {
                        int iIntValue = ((Integer) obj).intValue();
                        z = iIntValue == 100 || iIntValue == 200;
                    }
                    return zEquals && z;
                }
            }
            return true;
        } catch (Throwable th3) {
            th3.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: renamed from: l */
    public static String m25118l(Context context) {
        try {
            PackageInfo packageInfo = PackageUtil.getInstance().getPackageInfo(context);
            return packageInfo != null ? packageInfo.versionName : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m25109c() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if ("tun0".equals(networkInterfaceNextElement.getName()) || "ppp0".equals(networkInterfaceNextElement.getName())) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: p */
    public static boolean m25122p(Context context) {
        try {
            String property = System.getProperty("http.proxyHost");
            String property2 = System.getProperty("http.proxyPort");
            if (property2 == null) {
                property2 = BiddingConst.ADN_ID.OTHER;
            }
            return (TextUtils.isEmpty(property) || Integer.parseInt(property2) == -1) ? false : true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m25105b() {
        return (new File("/system/bin/su").exists() && m25106b("/system/bin/su")) ? BQCCameraParam.VALUE_YES : (new File("/system/xbin/su").exists() && m25106b("/system/xbin/su")) ? BQCCameraParam.VALUE_YES : BQCCameraParam.VALUE_NO;
    }

    /* JADX INFO: renamed from: a */
    public static long m25098a() {
        Long lValueOf = 0L;
        switch (Calendar.getInstance().get(7)) {
            case 1:
            case 2:
            case 4:
            case 6:
                lValueOf = Long.valueOf(System.currentTimeMillis() / 1000);
                break;
            case 3:
            case 5:
            case 7:
                lValueOf = Long.valueOf(System.currentTimeMillis());
                break;
        }
        return lValueOf.longValue();
    }

    /* JADX INFO: renamed from: b */
    private static boolean m25106b(String str) {
        Process processExec = null;
        try {
            processExec = Runtime.getRuntime().exec("ls -l " + str);
            String line = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine();
            if (line != null && line.length() >= 4) {
                char cCharAt = line.charAt(3);
                if (cCharAt == 's' || cCharAt == 'x') {
                    processExec.destroy();
                    return true;
                }
            }
        } catch (IOException unused) {
            if (processExec == null) {
                return false;
            }
        } catch (Throwable th) {
            if (processExec != null) {
                processExec.destroy();
            }
            throw th;
        }
        processExec.destroy();
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static int m25103b(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: a */
    public static int m25097a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m25102a(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m25100a(View view) {
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Long m25099a(Context context) {
        if (context == null) {
            return 0L;
        }
        try {
            PackageInfo packageInfo = PackageUtil.getInstance().getPackageInfo(context);
            if (packageInfo != null) {
                return Long.valueOf(packageInfo.lastUpdateTime);
            }
        } catch (Exception unused) {
        }
        return 0L;
    }
}
