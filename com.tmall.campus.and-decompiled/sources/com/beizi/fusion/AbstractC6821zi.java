package com.beizi.fusion;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import com.kuaishou.weapon.p887p0.C12995g;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;

/* JADX INFO: renamed from: com.beizi.fusion.zi */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6821zi {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m26327a(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context == null) {
            return EnumC6753x6.CONNECT_TYPE_UNKNOWN.m25698b();
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        if (connectivityManager != null) {
            activeNetworkInfo = AbstractC6121cl.m20477b(context, C12995g.f54641b) ? connectivityManager.getActiveNetworkInfo() : null;
        }
        if (activeNetworkInfo == null) {
            return EnumC6753x6.CONNECT_TYPE_UNKNOWN.m25698b();
        }
        int type = activeNetworkInfo.getType();
        if (type == 1) {
            return EnumC6753x6.CONNECT_TYPE_WIFI.m25698b();
        }
        if (type != 0) {
            return EnumC6753x6.CONNECT_TYPE_UNKNOWN.m25698b();
        }
        int subtype = activeNetworkInfo.getSubtype();
        String subtypeName = activeNetworkInfo.getSubtypeName();
        switch (subtype) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                break;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                break;
            case 13:
            case 18:
                break;
            case 19:
            default:
                if (!"TD-SCDMA".equalsIgnoreCase(subtypeName) && !"WCDMA".equalsIgnoreCase(subtypeName) && !"CDMA2000".equalsIgnoreCase(subtypeName)) {
                }
                break;
            case 20:
                break;
        }
        return EnumC6753x6.CONNECT_TYPE_UNKNOWN.m25698b();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m26329b(Context context) {
        if (AbstractC6121cl.m20477b(context, C12995g.f54641b)) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m26328a() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                ArrayList list = Collections.list(networkInterfaces);
                int size = list.size();
                int i = 0;
                while (i < size) {
                    Object obj = list.get(i);
                    i++;
                    String name = ((NetworkInterface) obj).getName();
                    if ("tun0".equals(name) || "ppp0".equals(name)) {
                        return true;
                    }
                }
            }
        } catch (SocketException e) {
            AbstractC6556rm.m24193a(e);
        }
        return false;
    }
}
