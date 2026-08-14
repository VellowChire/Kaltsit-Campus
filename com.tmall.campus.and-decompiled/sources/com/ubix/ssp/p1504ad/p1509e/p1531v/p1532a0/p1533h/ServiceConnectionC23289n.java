package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23273e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23274f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.n */
/* JADX INFO: loaded from: classes7.dex */
class ServiceConnectionC23289n implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    private final Context f72718a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC23271c f72719b;

    /* JADX INFO: renamed from: c */
    private final a f72720c;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.n$a */
    @FunctionalInterface
    public interface a {
        /* JADX INFO: renamed from: a */
        String mo79870a(IBinder iBinder);
    }

    private ServiceConnectionC23289n(Context context, InterfaceC23271c interfaceC23271c, a aVar) {
        this.f72718a = context instanceof Application ? context : context.getApplicationContext();
        this.f72719b = interfaceC23271c;
        this.f72720c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static void m79880a(Context context, Intent intent, InterfaceC23271c interfaceC23271c, a aVar) {
        new ServiceConnectionC23289n(context, interfaceC23271c, aVar).m79881a(intent);
    }

    /* JADX INFO: renamed from: a */
    private void m79881a(Intent intent) {
        try {
            if (!this.f72718a.bindService(intent, this, 1)) {
                throw new C23273e("Service binding failed");
            }
            C23274f.m79850a("Service has been bound: " + intent);
        } catch (Exception e) {
            this.f72719b.mo79839a(e);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        String strMo79870a;
        C23274f.m79850a("Service has been connected: " + componentName.getClassName());
        try {
            try {
                try {
                    strMo79870a = this.f72720c.mo79870a(iBinder);
                } catch (Throwable th) {
                    try {
                        this.f72718a.unbindService(this);
                        C23274f.m79850a("Service has been unbound: " + componentName.getClassName());
                    } catch (Exception e) {
                        C23274f.m79850a(e);
                    }
                    throw th;
                }
            } catch (Exception e2) {
                C23274f.m79850a(e2);
                this.f72719b.mo79839a(e2);
                this.f72718a.unbindService(this);
                C23274f.m79850a("Service has been unbound: " + componentName.getClassName());
            }
            if (strMo79870a == null || strMo79870a.length() == 0) {
                throw new C23273e("OAID/AAID acquire failed");
            }
            C23274f.m79850a("OAID/AAID acquire success: " + strMo79870a);
            this.f72719b.mo79840a(strMo79870a);
            this.f72718a.unbindService(this);
            C23274f.m79850a("Service has been unbound: " + componentName.getClassName());
        } catch (Exception e3) {
            C23274f.m79850a(e3);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        C23274f.m79850a("Service has been disconnected: " + componentName.getClassName());
    }
}
