package com.huawei.hms.opendevice;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: renamed from: com.huawei.hms.opendevice.g */
/* JADX INFO: compiled from: RemoteService.java */
/* JADX INFO: loaded from: classes5.dex */
public class ServiceConnectionC12683g implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bundle f53460a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f53461b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C12684h f53462c;

    public ServiceConnectionC12683g(C12684h c12684h, Bundle bundle, Context context) {
        this.f53462c = c12684h;
        this.f53460a = bundle;
        this.f53461b = context;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HMSLog.m57339i("RemoteService", "remote service onConnected");
        this.f53462c.f53464b = new Messenger(iBinder);
        Message messageObtain = Message.obtain();
        messageObtain.setData(this.f53460a);
        try {
            this.f53462c.f53464b.send(messageObtain);
        } catch (RemoteException unused) {
            HMSLog.m57339i("RemoteService", "remote service message send failed");
        }
        HMSLog.m57339i("RemoteService", "remote service unbindservice");
        this.f53461b.unbindService(this.f53462c.f53463a);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        HMSLog.m57339i("RemoteService", "remote service onDisconnected");
        this.f53462c.f53464b = null;
    }
}
