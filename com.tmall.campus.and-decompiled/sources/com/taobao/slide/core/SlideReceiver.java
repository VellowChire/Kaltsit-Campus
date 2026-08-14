package com.taobao.slide.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.taobao.slide.util.SLog;

/* JADX INFO: loaded from: classes6.dex */
public class SlideReceiver extends BroadcastReceiver {
    public static boolean networkValid = true;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null && "android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            boolean z = false;
            if (connectivityManager != null) {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                    z = true;
                }
                networkValid = z;
            } else {
                networkValid = false;
            }
            SLog.m78582d("Receiver", "onReceive", "networkValid", Boolean.valueOf(networkValid));
        }
    }

    public static boolean isNetworkValid() {
        return networkValid;
    }
}
