package com.qumeng.advlib.open.oaid.qma;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.qumeng.advlib.open.oaid.InterfaceC17429a;
import com.qumeng.advlib.open.oaid.OAIDException;

/* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qma.f */
/* JADX INFO: loaded from: classes6.dex */
class ServiceConnectionC17441f implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    private final Context f64962a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC17429a f64963b;

    /* JADX INFO: renamed from: c */
    private final a f64964c;

    /* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qma.f$a */
    @FunctionalInterface
    public interface a {
        /* JADX INFO: renamed from: a */
        String mo76451a(IBinder iBinder) throws RemoteException, OAIDException;
    }

    private ServiceConnectionC17441f(Context context, InterfaceC17429a interfaceC17429a, a aVar) {
        if (context instanceof Application) {
            this.f64962a = context;
        } else {
            this.f64962a = context.getApplicationContext();
        }
        this.f64963b = interfaceC17429a;
        this.f64964c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static void m76456a(Context context, Intent intent, InterfaceC17429a interfaceC17429a, a aVar) {
        new ServiceConnectionC17441f(context, interfaceC17429a, aVar).m76457a(intent);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Context context;
        String strMo76451a;
        try {
            try {
                try {
                    strMo76451a = this.f64964c.mo76451a(iBinder);
                } catch (Exception unused) {
                    return;
                }
            } catch (Exception e) {
                this.f64963b.mo76407a(e);
                context = this.f64962a;
            }
            if (strMo76451a == null || strMo76451a.length() == 0) {
                throw new OAIDException("OAID/AAID acquire failed");
            }
            this.f64963b.mo76408a(strMo76451a);
            context = this.f64962a;
            context.unbindService(this);
        } catch (Throwable th) {
            try {
                this.f64962a.unbindService(this);
            } catch (Exception unused2) {
            }
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }

    /* JADX INFO: renamed from: a */
    private void m76457a(Intent intent) {
        try {
            if (this.f64962a.bindService(intent, this, 1)) {
            } else {
                throw new OAIDException("Service binding failed");
            }
        } catch (Exception e) {
            this.f64963b.mo76407a(e);
        }
    }
}
