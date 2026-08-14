package com.beizi.fusion;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: renamed from: com.beizi.fusion.vp */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6671vp {
    /* JADX INFO: renamed from: a */
    public static EnumC6430n7 m25123a(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context == null) {
            return EnumC6430n7.NET_OTHER;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
                int type = activeNetworkInfo.getType();
                if (1 == type) {
                    return EnumC6430n7.NET_WIFI;
                }
                if (type == 0) {
                    int subtype = activeNetworkInfo.getSubtype();
                    String subtypeName = activeNetworkInfo.getSubtypeName();
                    switch (subtype) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                        case 16:
                            return EnumC6430n7.NET_2G;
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
                            return EnumC6430n7.NET_3G;
                        case 13:
                        case 18:
                            return EnumC6430n7.NET_4G;
                        case 19:
                        default:
                            if (!subtypeName.equalsIgnoreCase("TD-SCDMA") && !subtypeName.equalsIgnoreCase("WCDMA") && !subtypeName.equalsIgnoreCase("CDMA2000")) {
                                return EnumC6430n7.NET_OTHER;
                            }
                            return EnumC6430n7.NET_3G;
                        case 20:
                            return EnumC6430n7.NET_5G;
                    }
                }
            }
            return EnumC6430n7.NET_OTHER;
        } catch (Throwable th) {
            th.printStackTrace();
            return EnumC6430n7.NET_OTHER;
        }
    }
}
