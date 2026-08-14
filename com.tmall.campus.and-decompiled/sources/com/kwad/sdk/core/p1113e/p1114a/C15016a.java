package com.kwad.sdk.core.p1113e.p1114a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1113e.p1115b.InterfaceC15030a;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.kwad.sdk.core.e.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15016a {
    private Context mContext;
    private final LinkedBlockingQueue<IBinder> linkedBlockingQueue = new LinkedBlockingQueue<>(1);
    private ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.kwad.sdk.core.e.a.a.1
        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C15016a.this.linkedBlockingQueue.put(iBinder);
            } catch (Exception e) {
                C14994c.printStackTrace(e);
            }
        }
    };

    public C15016a(Context context) {
        this.mContext = context;
    }

    public final String getOAID() {
        Context context;
        ServiceConnection serviceConnection;
        String id = "";
        try {
            Intent intent = new Intent();
            intent.setAction("com.asus.msa.action.ACCESS_DID");
            intent.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
            try {
                if (this.mContext.bindService(intent, this.serviceConnection, 1)) {
                    try {
                        id = new InterfaceC15030a.a(this.linkedBlockingQueue.take()).getID();
                        C14994c.m68254i("ASUSDeviceIDHelper", "getOAID oaid:" + id);
                        context = this.mContext;
                        serviceConnection = this.serviceConnection;
                    } catch (Exception e) {
                        C14994c.printStackTrace(e);
                        context = this.mContext;
                        serviceConnection = this.serviceConnection;
                    }
                    context.unbindService(serviceConnection);
                }
            } finally {
            }
        } catch (Exception e2) {
            C14994c.m68254i("ASUSDeviceIDHelper", "getOAID asus service not found;");
            C14994c.printStackTrace(e2);
        }
        return id;
    }
}
