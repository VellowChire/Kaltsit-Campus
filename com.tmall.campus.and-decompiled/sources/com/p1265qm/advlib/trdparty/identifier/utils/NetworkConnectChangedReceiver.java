package com.p1265qm.advlib.trdparty.identifier.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;

/* JADX INFO: loaded from: classes6.dex */
public class NetworkConnectChangedReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private static NetworkConnectChangedReceiver f64476a;

    /* JADX INFO: renamed from: b */
    private static Context f64477b;

    /* JADX INFO: renamed from: a */
    public static void m75940a(Context context) {
        try {
            m75939a();
            f64477b = context;
            f64476a = new NetworkConnectChangedReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
            intentFilter.addAction("android.net.wifi.STATE_CHANGE");
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            context.registerReceiver(f64476a, intentFilter);
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        NetworkInfo networkInfo;
        try {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) && (networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo")) != null && NetworkInfo.State.CONNECTED == networkInfo.getState() && networkInfo.isAvailable()) {
                if (networkInfo.getType() != 1 && networkInfo.getType() != 0) {
                    return;
                }
                C17355a.m75941a();
            }
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m75939a() {
        NetworkConnectChangedReceiver networkConnectChangedReceiver;
        try {
            Context context = f64477b;
            if (context == null || (networkConnectChangedReceiver = f64476a) == null) {
                return;
            }
            context.unregisterReceiver(networkConnectChangedReceiver);
            f64476a = null;
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }
}
