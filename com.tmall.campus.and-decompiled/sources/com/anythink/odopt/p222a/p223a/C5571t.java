package com.anythink.odopt.p222a.p223a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.anythink.odopt.p222a.InterfaceC5547a;
import com.anythink.odopt.p222a.p223a.InterfaceC5570s;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C5571t {

    /* JADX INFO: renamed from: a */
    public final LinkedBlockingQueue<IBinder> f20276a = new LinkedBlockingQueue<>(1);

    /* JADX INFO: renamed from: b */
    ServiceConnection f20277b = new ServiceConnection() { // from class: com.anythink.odopt.a.a.t.1
        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C5571t.this.f20276a.put(iBinder);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    /* JADX INFO: renamed from: c */
    private Context f20278c;

    public C5571t(Context context) {
        this.f20278c = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m17128a(InterfaceC5547a interfaceC5547a) {
        try {
            Intent intent = new Intent();
            intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
            if (this.f20278c.bindService(intent, this.f20277b, 1)) {
                try {
                    interfaceC5547a.mo17049a(new InterfaceC5570s.a(this.f20276a.take()).m17127a(), false);
                    return;
                } catch (Throwable th) {
                    th.printStackTrace();
                    interfaceC5547a.mo17048a(th.getMessage());
                    return;
                }
            }
            interfaceC5547a.mo17048a("Service unbind.");
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
