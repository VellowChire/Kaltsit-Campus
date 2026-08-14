package com.taobao.orange.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.taobao.orange.ConfigCenter;
import com.taobao.orange.OThreadFactory;
import com.taobao.orange.util.AndroidUtil;
import com.taobao.orange.util.OLog;

/* JADX INFO: loaded from: classes6.dex */
public class OrangeReceiver extends BroadcastReceiver {
    public static volatile boolean networkValid = false;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null && "android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            if (AndroidUtil.isNetworkConnected(context)) {
                if (networkValid) {
                    return;
                }
                networkValid = true;
                OLog.m78563i("OrangeReceiver", "onReceive network valid", new Object[0]);
                OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.receiver.OrangeReceiver.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ConfigCenter.getInstance().retryFailRequests();
                    }
                });
                return;
            }
            networkValid = false;
        }
    }
}
