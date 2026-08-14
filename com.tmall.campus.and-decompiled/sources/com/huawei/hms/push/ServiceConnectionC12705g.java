package com.huawei.hms.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: renamed from: com.huawei.hms.push.g */
/* JADX INFO: compiled from: RemoteService.java */
/* JADX INFO: loaded from: classes5.dex */
public class ServiceConnectionC12705g implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bundle f53548a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f53549b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C12706h f53550c;

    public ServiceConnectionC12705g(C12706h c12706h, Bundle bundle, Context context) {
        this.f53550c = c12706h;
        this.f53548a = bundle;
        this.f53549b = context;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HMSLog.m57339i("RemoteService", "remote service onConnected");
        this.f53550c.f53552b = new Messenger(iBinder);
        Message messageObtain = Message.obtain();
        messageObtain.setData(this.f53548a);
        try {
            this.f53550c.f53552b.send(messageObtain);
        } catch (RemoteException unused) {
            HMSLog.m57339i("RemoteService", "remote service message send failed");
        }
        HMSLog.m57339i("RemoteService", "remote service unbindservice");
        this.f53549b.unbindService(this.f53550c.f53551a);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        HMSLog.m57339i("RemoteService", "remote service onDisconnected");
        this.f53550c.f53552b = null;
    }
}
