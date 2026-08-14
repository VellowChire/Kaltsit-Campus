package com.ubix.ssp.p1504ad.p1509e.p1520r.p1524t;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import com.ubix.ssp.p1504ad.p1509e.p1520r.C23217h;
import com.ubix.ssp.p1504ad.p1509e.p1520r.C23223n;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.t.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23232b {

    /* JADX INFO: renamed from: a */
    private static String f72525a;

    /* JADX INFO: renamed from: b */
    private static b f72526b;

    /* JADX INFO: renamed from: c */
    private static c f72527c;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.t.b$b */
    public static class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                C23232b.m79610a();
                C23223n.m79571l().m79575f();
                C23217h.m79527b("---.NetworkUtils", "UbixBroadcastReceiver is receiving ConnectivityManager.CONNECTIVITY_ACTION broadcast");
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.t.b$c */
    @TargetApi(21)
    public static class c extends ConnectivityManager.NetworkCallback {
        private c() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            C23232b.m79610a();
            C23223n.m79571l().m79575f();
            C23217h.m79527b("---.NetworkUtils", "onAvailable is calling");
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            super.onCapabilitiesChanged(network, networkCapabilities);
            C23232b.m79610a();
            C23217h.m79527b("---.NetworkUtils", "onCapabilitiesChanged is calling");
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            C23232b.m79610a();
            C23217h.m79527b("---.NetworkUtils", "onLost is calling");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m79610a() {
        f72525a = null;
    }

    /* JADX INFO: renamed from: a */
    public static void m79611a(Context context) {
        try {
            if (f72527c == null) {
                f72527c = new c();
            }
            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().build();
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                connectivityManager.registerNetworkCallback(networkRequestBuild, f72527c);
            }
        } catch (Exception e) {
            C23217h.m79522a(e);
        }
    }
}
