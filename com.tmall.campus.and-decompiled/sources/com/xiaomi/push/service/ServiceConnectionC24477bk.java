package com.xiaomi.push.service;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.util.Iterator;

/* JADX INFO: renamed from: com.xiaomi.push.service.bk */
/* JADX INFO: loaded from: classes8.dex */
public class ServiceConnectionC24477bk implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ServiceClient f78040a;

    public ServiceConnectionC24477bk(ServiceClient serviceClient) {
        this.f78040a = serviceClient;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f78040a) {
            this.f78040a.f77815b = new Messenger(iBinder);
            this.f78040a.f77816b = false;
            Iterator it = this.f78040a.f77813a.iterator();
            while (it.hasNext()) {
                try {
                    this.f78040a.f77815b.send((Message) it.next());
                } catch (RemoteException e) {
                    AbstractC24090b.m83713a(e);
                }
            }
            this.f78040a.f77813a.clear();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f78040a.f77815b = null;
        this.f78040a.f77816b = false;
    }
}
