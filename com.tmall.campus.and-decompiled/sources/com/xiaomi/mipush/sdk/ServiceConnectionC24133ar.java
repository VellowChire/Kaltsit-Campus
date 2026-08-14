package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.util.Iterator;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.ar */
/* JADX INFO: loaded from: classes8.dex */
public class ServiceConnectionC24133ar implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24129an f75969a;

    public ServiceConnectionC24133ar(C24129an c24129an) {
        this.f75969a = c24129an;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f75969a) {
            this.f75969a.f75957a = new Messenger(iBinder);
            this.f75969a.f75962c = false;
            Iterator it = this.f75969a.f75960a.iterator();
            while (it.hasNext()) {
                try {
                    this.f75969a.f75957a.send((Message) it.next());
                } catch (RemoteException e) {
                    AbstractC24090b.m83713a(e);
                }
            }
            this.f75969a.f75960a.clear();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f75969a.f75957a = null;
        this.f75969a.f75962c = false;
    }
}
