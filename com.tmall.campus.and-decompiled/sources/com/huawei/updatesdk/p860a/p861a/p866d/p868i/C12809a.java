package com.huawei.updatesdk.p860a.p861a.p866d.p868i;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.a.d.i.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12809a {

    /* JADX INFO: renamed from: a */
    private static ConnectivityManager f53996a;

    /* JADX INFO: renamed from: a */
    public static int m57711a(NetworkInfo networkInfo) {
        if (networkInfo == null || !networkInfo.isConnected()) {
            return 0;
        }
        int type = networkInfo.getType();
        if (1 == type || 13 == type) {
            return 1;
        }
        if (type != 0) {
            return 0;
        }
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return 2;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return 3;
            case 13:
                return 4;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static NetworkInfo m57712a(Context context) {
        ConnectivityManager connectivityManagerM57713b = m57713b(context);
        if (connectivityManagerM57713b != null) {
            return connectivityManagerM57713b.getActiveNetworkInfo();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static ConnectivityManager m57713b(Context context) {
        if (f53996a == null) {
            f53996a = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        }
        return f53996a;
    }

    /* JADX INFO: renamed from: c */
    public static int m57714c(Context context) {
        return m57711a(m57712a(context));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m57715d(Context context) {
        ConnectivityManager connectivityManagerM57713b;
        NetworkInfo activeNetworkInfo;
        return (context == null || (connectivityManagerM57713b = m57713b(context)) == null || (activeNetworkInfo = connectivityManagerM57713b.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }
}
