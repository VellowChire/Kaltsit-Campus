package com.kwad.sdk.core.p1113e.p1114a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1113e.p1115b.InterfaceC15037h;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.kwad.sdk.core.e.a.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C15029n {
    public Context mContext;
    private final LinkedBlockingQueue<IBinder> mLinkedBlockingQueue = new LinkedBlockingQueue<>(1);
    private ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.kwad.sdk.core.e.a.n.1
        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C14994c.m68254i("ZTEDeviceIDHelper", "onServiceConnected");
                C15029n.this.mLinkedBlockingQueue.put(iBinder);
            } catch (Exception e) {
                C14994c.printStackTrace(e);
            }
        }
    };

    public C15029n(Context context) {
        this.mContext = context;
    }

    public final String getOAID() {
        Context context;
        ServiceConnection serviceConnection;
        String oaid = "";
        try {
            Intent intent = new Intent();
            intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
            intent.setAction("com.bun.msa.action.bindto.service");
            intent.putExtra("com.bun.msa.param.pkgname", this.mContext.getPackageName());
            boolean zBindService = this.mContext.bindService(intent, this.serviceConnection, 1);
            C14994c.m68254i("ZTEDeviceIDHelper", "getOAID isBind=" + zBindService);
            if (zBindService) {
                try {
                    try {
                        oaid = new InterfaceC15037h.a(this.mLinkedBlockingQueue.take()).getOAID();
                        C14994c.m68254i("ZTEDeviceIDHelper", "getOAID oaid:" + oaid);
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
            C14994c.m68254i("ZTEDeviceIDHelper", "getOAID hw service not found");
            C14994c.printStackTrace(e2);
        }
        return oaid;
    }
}
