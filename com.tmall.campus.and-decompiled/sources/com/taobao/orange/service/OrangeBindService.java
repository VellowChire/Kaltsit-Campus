package com.taobao.orange.service;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Messenger;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.util.OLog;

/* JADX INFO: loaded from: classes6.dex */
public class OrangeBindService extends Service {
    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        OLog.m78562e("OrangeBindService", "onCreate", new Object[0]);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        OLog.m78562e("OrangeBindService", "onBind", new Object[0]);
        OrangeConfig.getInstance().reInitRemoteService();
        return new Messenger(new Handler()).getBinder();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        OLog.m78562e("OrangeBindService", MessageID.onDestroy, new Object[0]);
    }
}
