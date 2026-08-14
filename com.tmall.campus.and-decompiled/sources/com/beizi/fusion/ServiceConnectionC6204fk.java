package com.beizi.fusion;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: com.beizi.fusion.fk */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class ServiceConnectionC6204fk implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    private final Context f23999a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6363lc f24000b;

    /* JADX INFO: renamed from: c */
    private final a f24001c;

    /* JADX INFO: renamed from: com.beizi.fusion.fk$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface a {
        /* JADX INFO: renamed from: a */
        String mo19444a(IBinder iBinder);
    }

    private ServiceConnectionC6204fk(Context context, InterfaceC6363lc interfaceC6363lc, a aVar) {
        if (context instanceof Application) {
            this.f23999a = context;
        } else {
            this.f23999a = context.getApplicationContext();
        }
        this.f24000b = interfaceC6363lc;
        this.f24001c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static void m21218a(Context context, Intent intent, InterfaceC6363lc interfaceC6363lc, a aVar) {
        new ServiceConnectionC6204fk(context, interfaceC6363lc, aVar).m21219a(intent);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        AbstractC6007ak.m19535a("Service has been connected: " + componentName.getClassName());
        try {
            try {
                String strMo19444a = this.f24001c.mo19444a(iBinder);
                if (strMo19444a == null || strMo19444a.length() == 0) {
                    throw new C6665vj("OAID acquire failed");
                }
                AbstractC6007ak.m19535a("OAID acquire success: " + strMo19444a);
                this.f24000b.mo22726a(strMo19444a);
            } finally {
                try {
                    this.f23999a.unbindService(this);
                    AbstractC6007ak.m19535a("Service has been unbound: " + componentName.getClassName());
                } catch (Exception e) {
                    AbstractC6007ak.m19535a(e);
                }
            }
        } catch (Exception e2) {
            AbstractC6007ak.m19535a(e2);
            this.f24000b.mo22725a(e2);
            try {
                this.f23999a.unbindService(this);
                AbstractC6007ak.m19535a("Service has been unbound: " + componentName.getClassName());
            } catch (Exception e3) {
                AbstractC6007ak.m19535a(e3);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        AbstractC6007ak.m19535a("Service has been disconnected: " + componentName.getClassName());
    }

    /* JADX INFO: renamed from: a */
    private void m21219a(Intent intent) {
        try {
            if (!this.f23999a.bindService(intent, this, 1)) {
                throw new C6665vj("Service binding failed");
            }
            AbstractC6007ak.m19535a("Service has been bound: " + intent);
        } catch (Exception e) {
            this.f24000b.mo22725a(e);
        }
    }
}
