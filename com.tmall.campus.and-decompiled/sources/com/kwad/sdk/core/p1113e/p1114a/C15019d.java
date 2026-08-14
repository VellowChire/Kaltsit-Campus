package com.kwad.sdk.core.p1113e.p1114a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1113e.p1115b.InterfaceC15033d;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.kwad.sdk.core.e.a.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15019d {
    private Context mContext;
    private final LinkedBlockingQueue<IBinder> mLinkedBlockingQueue = new LinkedBlockingQueue<>(1);
    private ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.kwad.sdk.core.e.a.d.1
        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C14994c.m68254i("HWDeviceIDHelper", "onServiceConnected");
                C15019d.this.mLinkedBlockingQueue.put(iBinder);
            } catch (Exception e) {
                C14994c.printStackTrace(e);
            }
        }
    };

    public C15019d(Context context) {
        this.mContext = context;
    }

    public final String getOAID() {
        Context context;
        ServiceConnection serviceConnection;
        String iDs = "";
        try {
            Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
            intent.setPackage("com.huawei.hwid");
            try {
                if (this.mContext.bindService(intent, this.serviceConnection, 1)) {
                    try {
                        InterfaceC15033d.a aVar = new InterfaceC15033d.a(this.mLinkedBlockingQueue.take());
                        iDs = aVar.getIDs();
                        C14994c.m68254i("HWDeviceIDHelper", "getOAID oaid:" + iDs + "--boos:" + aVar.getBoos());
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
            C14994c.m68254i("HWDeviceIDHelper", "getOAID hw service not found");
            C14994c.printStackTraceOnly(e2);
        }
        return iDs;
    }
}
