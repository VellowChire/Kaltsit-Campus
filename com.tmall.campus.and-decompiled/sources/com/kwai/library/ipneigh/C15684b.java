package com.kwai.library.ipneigh;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.kwai.library.ipneigh.b */
/* JADX INFO: loaded from: classes5.dex */
final class C15684b {
    private static final Pattern bvm = Pattern.compile("^([0-9A-Fa-f]{2}[:-]){5}([0-9A-Fa-f]{2})$");

    /* JADX INFO: renamed from: iP */
    private static boolean m71649iP(String str) {
        if (str == null) {
            return false;
        }
        return bvm.matcher(str).matches();
    }

    /* JADX INFO: renamed from: iQ */
    public static String m71650iQ(String str) {
        if (str == null) {
            return "";
        }
        String[] strArrSplit = str.split("\\s+");
        if (strArrSplit.length < 5 || !m71649iP(strArrSplit[4])) {
            return "";
        }
        return strArrSplit[4];
    }

    @SuppressLint({"DefaultLocale"})
    /* JADX INFO: renamed from: gs */
    public static String m71648gs(int i) {
        return String.format("%d.%d.%d.%d", Integer.valueOf(i & 255), Integer.valueOf((i >> 8) & 255), Integer.valueOf((i >> 16) & 255), Integer.valueOf((i >> 24) & 255));
    }

    public static boolean isWifiConnected(Context context) {
        try {
            NetworkInfo networkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getNetworkInfo(1);
            if (networkInfo != null) {
                if (networkInfo.isConnected()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
