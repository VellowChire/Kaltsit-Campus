package p007cj.mobile.p013jt.common.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2345r0 {
    /* JADX INFO: renamed from: a */
    public static ConnectivityManager m1544a() {
        try {
            Context appContext = JuTuiAdSdk.getAppContext();
            if (appContext != null) {
                return (ConnectivityManager) appContext.getSystemService("connectivity");
            }
            C2168a.m1339b("NetStateUtil", "getConnectivityManager: context is null");
            return null;
        } catch (Exception e) {
            C2168a.m1339b("NetStateUtil", "getConnectivityManager error: " + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m1545b() {
        Context appContext;
        try {
            appContext = JuTuiAdSdk.getAppContext();
        } catch (Exception e) {
            C2168a.m1339b("NetStateUtil", "getNetworkType error: " + e.getMessage());
        }
        if (appContext == null) {
            C2168a.m1339b("NetStateUtil", "getNetworkType: context is null");
            return BiddingConst.ADN_ID.OTHER;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) appContext.getSystemService("connectivity");
        if (connectivityManager == null) {
            C2168a.m1339b("NetStateUtil", "getNetworkType: ConnectivityManager is null");
            return BiddingConst.ADN_ID.OTHER;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            if (activeNetworkInfo.getType() == 1) {
                return "6";
            }
            if (activeNetworkInfo.getType() == 0) {
                switch (activeNetworkInfo.getSubtype()) {
                }
                return BiddingConst.ADN_ID.OTHER;
            }
            return BiddingConst.ADN_ID.OTHER;
        }
        return BiddingConst.ADN_ID.OTHER;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m1546c() {
        try {
            ConnectivityManager connectivityManagerM1544a = m1544a();
            if (connectivityManagerM1544a == null) {
                return false;
            }
            return connectivityManagerM1544a.getActiveNetworkInfo() != null;
        } catch (Exception e) {
            C2168a.m1339b("NetStateUtil", "isNetActive error: " + e.getMessage());
            return false;
        }
    }
}
