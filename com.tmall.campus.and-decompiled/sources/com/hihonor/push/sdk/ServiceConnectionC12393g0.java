package com.hihonor.push.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;

/* JADX INFO: renamed from: com.hihonor.push.sdk.g0 */
/* JADX INFO: loaded from: classes4.dex */
public class ServiceConnectionC12393g0 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public Messenger f52680a;

    /* JADX INFO: renamed from: b */
    public Bundle f52681b;

    /* JADX INFO: renamed from: c */
    public Context f52682c;

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Log.i("MessengerSrvConnection", "onServiceConnected");
        this.f52680a = new Messenger(iBinder);
        Message messageObtain = Message.obtain();
        messageObtain.setData(this.f52681b);
        try {
            this.f52680a.send(messageObtain);
        } catch (Exception e) {
            e.getMessage();
        }
        Log.i("MessengerSrvConnection", "start unbind service.");
        try {
            this.f52682c.unbindService(this);
            Log.i("MessengerSrvConnection", "unbind service end.");
        } catch (Exception unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Log.i("MessengerSrvConnection", "onServiceDisconnected");
        this.f52680a = null;
        this.f52681b = null;
        this.f52682c = null;
    }
}
