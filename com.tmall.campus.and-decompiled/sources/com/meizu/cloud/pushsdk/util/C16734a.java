package com.meizu.cloud.pushsdk.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.util.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16734a {
    /* JADX INFO: renamed from: a */
    public static NetworkInfo m73320a(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return null;
            }
            return connectivityManager.getActiveNetworkInfo();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m73321b(Context context) {
        NetworkInfo networkInfoM73320a = m73320a(context);
        return networkInfoM73320a != null && networkInfoM73320a.isConnected() && networkInfoM73320a.getType() == 1;
    }
}
