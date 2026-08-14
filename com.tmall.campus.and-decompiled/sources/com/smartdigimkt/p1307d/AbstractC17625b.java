package com.smartdigimkt.p1307d;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.kuaishou.weapon.p887p0.C12995g;
import com.taobao.accs.utl.UtilityImpl;

/* JADX INFO: renamed from: com.smartdigimkt.d.b */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17625b {
    /* JADX INFO: renamed from: a */
    public static String[] m76602a(PackageInfo packageInfo) {
        try {
            return new String[]{"", "" + packageInfo.lastUpdateTime};
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m76603b(Context context) {
        String strM76601a;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                boolean zIsProviderEnabled = ((LocationManager) context.getApplicationContext().getSystemService("location")).isProviderEnabled(GeocodeSearch.GPS);
                PackageManager packageManager = context.getApplicationContext().getPackageManager();
                boolean z = packageManager.checkPermission(C12995g.f54646g, context.getPackageName()) == 0 || packageManager.checkPermission(C12995g.f54647h, context.getPackageName()) == 0;
                if (!zIsProviderEnabled || !z) {
                    return "";
                }
                strM76601a = m76601a(context);
            } else {
                strM76601a = m76601a(context);
            }
            return strM76601a;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m76601a(Context context) {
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
