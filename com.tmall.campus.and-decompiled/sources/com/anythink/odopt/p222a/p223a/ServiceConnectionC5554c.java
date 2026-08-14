package com.anythink.odopt.p222a.p223a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.anythink.odopt.p222a.InterfaceC5547a;
import com.anythink.odopt.p222a.p223a.InterfaceC5563l;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.c */
/* JADX INFO: loaded from: classes2.dex */
public final class ServiceConnectionC5554c implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    private Context f20207a;

    /* JADX INFO: renamed from: b */
    private InterfaceC5547a f20208b;

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }

    public ServiceConnectionC5554c(Context context) {
        this.f20207a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m17068a(InterfaceC5547a interfaceC5547a) {
        if (this.f20207a == null) {
            return;
        }
        try {
            this.f20208b = interfaceC5547a;
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.coolpad.deviceidsupport", "com.coolpad.deviceidsupport.DeviceIdService"));
            if (this.f20207a.bindService(intent, this, 1)) {
                return;
            }
            interfaceC5547a.mo17048a("Service binding failed.");
        } catch (Throwable th) {
            InterfaceC5547a interfaceC5547a2 = this.f20208b;
            if (interfaceC5547a2 != null) {
                interfaceC5547a2.mo17048a(th.getMessage());
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            InterfaceC5563l interfaceC5563lM17105a = InterfaceC5563l.b.m17105a(iBinder);
            if (interfaceC5563lM17105a != null) {
                this.f20208b.mo17049a(interfaceC5563lM17105a.mo17102a(this.f20207a.getPackageName()), false);
            } else {
                this.f20208b.mo17048a("CoolpadIdsSupplier == null");
            }
        } catch (Throwable th) {
            try {
                InterfaceC5547a interfaceC5547a = this.f20208b;
                if (interfaceC5547a != null) {
                    interfaceC5547a.mo17048a(th.getMessage());
                }
                try {
                    this.f20207a.unbindService(this);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            } finally {
                try {
                    this.f20207a.unbindService(this);
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
            }
        }
    }
}
