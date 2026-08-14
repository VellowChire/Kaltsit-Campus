package com.anythink.china.p101e;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.kuaishou.weapon.p887p0.C12995g;
import com.taobao.accs.utl.UtilityImpl;
import java.io.File;

/* JADX INFO: renamed from: com.anythink.china.e.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4436b {
    /* JADX INFO: renamed from: b */
    private static String m7295b() {
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static String m7292a() {
        try {
            File file = new File("/data/data");
            if (file.exists()) {
                return (file.lastModified() / 1000) + ".000000000";
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String[] m7294a(PackageInfo packageInfo) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(packageInfo.lastUpdateTime);
            return new String[]{"", sb.toString()};
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m7297c(Context context) {
        boolean zIsProviderEnabled = ((LocationManager) context.getApplicationContext().getSystemService("location")).isProviderEnabled(GeocodeSearch.GPS);
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return zIsProviderEnabled && (packageManager.checkPermission(C12995g.f54646g, context.getPackageName()) == 0 || packageManager.checkPermission(C12995g.f54647h, context.getPackageName()) == 0);
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: a */
    public static String m7293a(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                String subscriberId = telephonyManager.getSubscriberId();
                return subscriberId == null ? "" : subscriberId;
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* JADX INFO: renamed from: b */
    public static String m7296b(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                boolean zIsProviderEnabled = ((LocationManager) context.getApplicationContext().getSystemService("location")).isProviderEnabled(GeocodeSearch.GPS);
                PackageManager packageManager = context.getApplicationContext().getPackageManager();
                boolean z = packageManager.checkPermission(C12995g.f54646g, context.getPackageName()) == 0 || packageManager.checkPermission(C12995g.f54647h, context.getPackageName()) == 0;
                if (!zIsProviderEnabled || !z) {
                    return "";
                }
            }
            return m7298d(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: d */
    private static String m7298d(Context context) {
        try {
            WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService(UtilityImpl.NET_TYPE_WIFI)).getConnectionInfo();
            String ssid = connectionInfo == null ? "" : connectionInfo.getSSID();
            if ("<unknown ssid>".equalsIgnoreCase(ssid)) {
                ssid = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo().getExtraInfo();
            }
            return "<unknown ssid>".equalsIgnoreCase(ssid) ? "" : ssid;
        } catch (Throwable unused) {
            return "";
        }
    }
}
