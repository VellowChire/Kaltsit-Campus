package com.octopus.p1218ad.p1232d.p1233a.p1255b;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.octopus.p1218ad.p1232d.p1233a.C17168e;
import com.octopus.p1218ad.p1232d.p1233a.C17169f;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17166c;

/* JADX INFO: renamed from: com.octopus.ad.d.a.b.l */
/* JADX INFO: compiled from: OAIDService.java */
/* JADX INFO: loaded from: classes6.dex */
public class ServiceConnectionC17161l implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    private final Context f63051a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC17166c f63052b;

    /* JADX INFO: renamed from: c */
    private final a f63053c;

    /* JADX INFO: renamed from: com.octopus.ad.d.a.b.l$a */
    /* JADX INFO: compiled from: OAIDService.java */
    @FunctionalInterface
    public interface a {
        /* JADX INFO: renamed from: a */
        String mo74394a(IBinder iBinder) throws RemoteException, C17168e;
    }

    /* JADX INFO: renamed from: a */
    public static void m74400a(Context context, Intent intent, InterfaceC17166c interfaceC17166c, a aVar) {
        new ServiceConnectionC17161l(context, interfaceC17166c, aVar).m74401a(intent);
    }

    private ServiceConnectionC17161l(Context context, InterfaceC17166c interfaceC17166c, a aVar) {
        if (context instanceof Application) {
            this.f63051a = context;
        } else {
            this.f63051a = context.getApplicationContext();
        }
        this.f63052b = interfaceC17166c;
        this.f63053c = aVar;
    }

    /* JADX INFO: renamed from: a */
    private void m74401a(Intent intent) {
        try {
            if (!this.f63051a.bindService(intent, this, 1)) {
                throw new C17168e("Service binding failed");
            }
            C17169f.m74406a("Service has been bound: " + intent);
        } catch (Exception e) {
            this.f63052b.mo74331a(e);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        String strMo74394a;
        C17169f.m74406a("Service has been connected: " + componentName.getClassName());
        try {
            try {
                try {
                    strMo74394a = this.f63053c.mo74394a(iBinder);
                } catch (Throwable th) {
                    try {
                        this.f63051a.unbindService(this);
                        C17169f.m74406a("Service has been unbound: " + componentName.getClassName());
                    } catch (Exception e) {
                        C17169f.m74406a(e);
                    }
                    throw th;
                }
            } catch (Exception e2) {
                C17169f.m74406a(e2);
                this.f63052b.mo74331a(e2);
                this.f63051a.unbindService(this);
                C17169f.m74406a("Service has been unbound: " + componentName.getClassName());
            }
            if (strMo74394a == null || strMo74394a.length() == 0) {
                throw new C17168e("OAID/GAID acquire failed");
            }
            C17169f.m74406a("OAID/GAID acquire success: " + strMo74394a);
            this.f63052b.mo74332a(strMo74394a);
            this.f63051a.unbindService(this);
            C17169f.m74406a("Service has been unbound: " + componentName.getClassName());
        } catch (Exception e3) {
            C17169f.m74406a(e3);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        C17169f.m74406a("Service has been disconnected: " + componentName.getClassName());
    }
}
