package com.kwad.sdk.core.p1113e.p1114a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1113e.p1115b.InterfaceC15036g;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.kwad.sdk.core.e.a.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C15026k {
    private Context mContext;
    private final LinkedBlockingQueue<IBinder> linkedBlockingQueue = new LinkedBlockingQueue<>(1);
    private ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.kwad.sdk.core.e.a.k.1
        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C15026k.this.linkedBlockingQueue.put(iBinder);
            } catch (Exception e) {
                C14994c.printStackTrace(e);
            }
        }
    };

    public C15026k(Context context) {
        this.mContext = context;
    }

    public final String getOAID() {
        Context context;
        ServiceConnection serviceConnection;
        String id = "";
        try {
            Intent intent = new Intent();
            intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
            if (this.mContext.bindService(intent, this.serviceConnection, 1)) {
                try {
                    try {
                        id = new InterfaceC15036g.a(this.linkedBlockingQueue.take()).getID();
                        C14994c.m68254i("SamsungDeviceIDHelper", "getOAID oaid:" + id);
                        context = this.mContext;
                        serviceConnection = this.serviceConnection;
                    } catch (Exception e) {
                        C14994c.printStackTrace(e);
                        context = this.mContext;
                        serviceConnection = this.serviceConnection;
                    }
                    context.unbindService(serviceConnection);
                } catch (Throwable th) {
                    this.mContext.unbindService(this.serviceConnection);
                    throw th;
                }
            }
        } catch (Exception e2) {
            C14994c.m68254i("SamsungDeviceIDHelper", "getOAID service not found");
            C14994c.printStackTrace(e2);
        }
        return id;
    }
}
