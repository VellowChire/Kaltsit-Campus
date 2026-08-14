package com.beizi.fusion;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: com.beizi.fusion.ek */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class ServiceConnectionC6175ek implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    private final Context f23851a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6391mc f23852b;

    /* JADX INFO: renamed from: c */
    private final a f23853c;

    /* JADX INFO: renamed from: com.beizi.fusion.ek$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface a {
        /* JADX INFO: renamed from: a */
        String mo20068a(IBinder iBinder);
    }

    private ServiceConnectionC6175ek(Context context, InterfaceC6391mc interfaceC6391mc, a aVar) {
        if (context instanceof Application) {
            this.f23851a = context;
        } else {
            this.f23851a = context.getApplicationContext();
        }
        this.f23852b = interfaceC6391mc;
        this.f23853c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static void m21082a(Context context, Intent intent, InterfaceC6391mc interfaceC6391mc, a aVar) {
        new ServiceConnectionC6175ek(context, interfaceC6391mc, aVar).m21083a(intent);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        AbstractC6092bk.m20226a("Service has been connected: " + componentName.getClassName());
        try {
            try {
                String strMo20068a = this.f23853c.mo20068a(iBinder);
                if (strMo20068a == null || strMo20068a.length() == 0) {
                    throw new C6738wj("OAID acquire failed");
                }
                AbstractC6092bk.m20226a("OAID acquire success: " + strMo20068a);
                this.f23852b.mo23005a(strMo20068a);
            } finally {
                try {
                    this.f23851a.unbindService(this);
                    AbstractC6092bk.m20226a("Service has been unbound: " + componentName.getClassName());
                } catch (Exception e) {
                    AbstractC6092bk.m20226a(e);
                }
            }
        } catch (Exception e2) {
            AbstractC6092bk.m20226a(e2);
            this.f23852b.mo23004a(e2);
            try {
                this.f23851a.unbindService(this);
                AbstractC6092bk.m20226a("Service has been unbound: " + componentName.getClassName());
            } catch (Exception e3) {
                AbstractC6092bk.m20226a(e3);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        AbstractC6092bk.m20226a("Service has been disconnected: " + componentName.getClassName());
    }

    /* JADX INFO: renamed from: a */
    private void m21083a(Intent intent) {
        try {
            if (!this.f23851a.bindService(intent, this, 1)) {
                throw new C6738wj("Service binding failed");
            }
            AbstractC6092bk.m20226a("Service has been bound: " + intent);
        } catch (Exception e) {
            this.f23852b.mo23004a(e);
        }
    }
}
