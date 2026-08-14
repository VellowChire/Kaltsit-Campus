package com.anythink.odopt.p222a.p223a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.anythink.odopt.p222a.InterfaceC5547a;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5553b {

    /* JADX INFO: renamed from: a */
    public final LinkedBlockingQueue<IBinder> f20203a = new LinkedBlockingQueue<>(1);

    /* JADX INFO: renamed from: b */
    ServiceConnection f20204b = new ServiceConnection() { // from class: com.anythink.odopt.a.a.b.1
        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C5553b.this.f20203a.put(iBinder);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    };

    /* JADX INFO: renamed from: c */
    private Context f20205c;

    public C5553b(Context context) {
        this.f20205c = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m17067a(InterfaceC5547a interfaceC5547a) {
        try {
            Intent intent = new Intent();
            intent.setAction("com.asus.msa.action.ACCESS_DID");
            intent.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
            if (this.f20205c.bindService(intent, this.f20204b, 1)) {
                try {
                    try {
                        interfaceC5547a.mo17049a(new C5548a(this.f20203a.take()).m17050a(), false);
                        return;
                    } catch (Exception e) {
                        interfaceC5547a.mo17048a(e.getMessage());
                        return;
                    }
                } catch (Throwable th) {
                    interfaceC5547a.mo17048a(th.getMessage());
                    return;
                }
            }
            interfaceC5547a.mo17048a("Empty");
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
