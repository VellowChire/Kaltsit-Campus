package com.kwad.sdk.core.p1113e.p1114a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1113e.p1115b.InterfaceC15034e;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.kwad.sdk.core.e.a.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C15020e {
    private Context mContext;
    private final LinkedBlockingQueue<IBinder> mLinkedBlockingQueue = new LinkedBlockingQueue<>(1);
    private ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.kwad.sdk.core.e.a.e.1
        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C14994c.m68254i("LenovoDeviceIDHelper", "onServiceConnected");
                C15020e.this.mLinkedBlockingQueue.put(iBinder);
            } catch (Exception e) {
                C14994c.printStackTrace(e);
            }
        }
    };

    public C15020e(Context context) {
        this.mContext = context;
    }

    public final String getOAID() {
        Context context;
        ServiceConnection serviceConnection;
        String oaid = "";
        try {
            Intent intent = new Intent();
            intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
            if (this.mContext.bindService(intent, this.serviceConnection, 1)) {
                try {
                    try {
                        oaid = new InterfaceC15034e.a(this.mLinkedBlockingQueue.take()).getOaid();
                        C14994c.m68254i("LenovoDeviceIDHelper", "getOAID oaid:" + oaid);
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
            C14994c.m68254i("LenovoDeviceIDHelper", "getOAID Lenovo service not found");
            C14994c.printStackTrace(e2);
        }
        return oaid;
    }
}
