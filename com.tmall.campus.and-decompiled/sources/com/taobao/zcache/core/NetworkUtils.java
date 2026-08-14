package com.taobao.zcache.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.zcache.ZCache;

/* JADX INFO: loaded from: classes7.dex */
public class NetworkUtils {
    public static BroadcastReceiver broadcastReceiver;
    public static NetworkListener networkListener;

    public interface NetworkListener {
        void onNetworkChanged(int i);
    }

    public static int networkStatus() {
        NetworkInfo activeNetworkInfo;
        NetworkInfo.State state;
        Context context = ZCache.getContext();
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int dataNetworkType = 0;
        if (connectivityManager == null) {
            return 0;
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception unused) {
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
            return 0;
        }
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
        if (networkInfo != null && (state = networkInfo.getState()) != null && (state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING)) {
            return 1;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                dataNetworkType = telephonyManager.getDataNetworkType();
            } catch (SecurityException unused2) {
            }
        } else {
            dataNetworkType = telephonyManager.getNetworkType();
        }
        return (dataNetworkType == 1 || dataNetworkType == 2 || dataNetworkType == 4 || dataNetworkType == 7 || dataNetworkType == 11 || dataNetworkType == 16) ? 2 : 3;
    }

    public static void setListener(NetworkListener networkListener2) {
        if (networkListener2 == null) {
            return;
        }
        if (broadcastReceiver == null) {
            try {
                broadcastReceiver = new BroadcastReceiver() { // from class: com.taobao.zcache.core.NetworkUtils.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        if (NetworkUtils.networkListener == null) {
                            return;
                        }
                        Tasks.executeTemp(new Runnable() { // from class: com.taobao.zcache.core.NetworkUtils.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                NetworkUtils.networkListener.onNetworkChanged(NetworkUtils.networkStatus());
                            }
                        });
                    }
                };
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                ZCache.getContext().getApplicationContext().registerReceiver(broadcastReceiver, intentFilter);
            } catch (Throwable th) {
                RVLLog.build(RVLLevel.Error, "ZCache/Setup").event("registerNetworkStatusListener").error(101, th.getLocalizedMessage()).done();
            }
        }
        networkListener = networkListener2;
    }
}
