package com.anythink.odopt.p222a.p223a.p224a;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.anythink.odopt.p222a.InterfaceC5547a;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.a.d */
/* JADX INFO: loaded from: classes2.dex */
class ServiceConnectionC5552d implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    private final Context f20199a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC5547a f20200b;

    /* JADX INFO: renamed from: c */
    private final a f20201c;

    /* JADX INFO: renamed from: d */
    private String f20202d = ServiceConnectionC5552d.class.getSimpleName();

    /* JADX INFO: renamed from: com.anythink.odopt.a.a.a.d$a */
    @FunctionalInterface
    public interface a {
        /* JADX INFO: renamed from: a */
        String mo17064a(IBinder iBinder);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }

    /* JADX INFO: renamed from: a */
    public static void m17065a(Context context, Intent intent, InterfaceC5547a interfaceC5547a, a aVar) {
        ServiceConnectionC5552d serviceConnectionC5552d = new ServiceConnectionC5552d(context, interfaceC5547a, aVar);
        try {
            if (serviceConnectionC5552d.f20199a.bindService(intent, serviceConnectionC5552d, 1)) {
            } else {
                throw new RuntimeException("Service binding failed");
            }
        } catch (Exception e) {
            serviceConnectionC5552d.f20200b.mo17048a(e.getMessage());
        }
    }

    private ServiceConnectionC5552d(Context context, InterfaceC5547a interfaceC5547a, a aVar) {
        if (context instanceof Application) {
            this.f20199a = context;
        } else {
            this.f20199a = context.getApplicationContext();
        }
        this.f20200b = interfaceC5547a;
        this.f20201c = aVar;
    }

    /* JADX INFO: renamed from: a */
    private void m17066a(Intent intent) {
        try {
            if (this.f20199a.bindService(intent, this, 1)) {
            } else {
                throw new RuntimeException("Service binding failed");
            }
        } catch (Exception e) {
            this.f20200b.mo17048a(e.getMessage());
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            try {
                String strMo17064a = this.f20201c.mo17064a(iBinder);
                if (strMo17064a == null || strMo17064a.isEmpty()) {
                    throw new RuntimeException("OAID acquire failed");
                }
                if ("oaid".equalsIgnoreCase(strMo17064a)) {
                    throw new RuntimeException("Invalid OAID");
                }
                this.f20200b.mo17049a(strMo17064a, false);
            } catch (Exception e) {
                this.f20200b.mo17048a(e.getMessage());
                try {
                    this.f20199a.unbindService(this);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        } finally {
            try {
                this.f20199a.unbindService(this);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }
}
