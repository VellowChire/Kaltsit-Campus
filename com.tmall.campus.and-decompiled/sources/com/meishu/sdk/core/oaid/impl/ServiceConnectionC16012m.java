package com.meishu.sdk.core.oaid.impl;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.meishu.sdk.core.oaid.InterfaceC15995a;
import com.meishu.sdk.core.oaid.OAIDException;
import com.meishu.sdk.core.utils.C16096l;
import java.util.Objects;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.m */
/* JADX INFO: compiled from: OAIDService.java */
/* JADX INFO: loaded from: classes5.dex */
public class ServiceConnectionC16012m implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final Context f59998a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC15995a f59999b;

    /* JADX INFO: renamed from: c */
    public final a f60000c;

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.m$a */
    /* JADX INFO: compiled from: OAIDService.java */
    @FunctionalInterface
    public interface a {
        /* JADX INFO: renamed from: a */
        String mo71763a(IBinder iBinder) throws OAIDException, RemoteException;
    }

    public ServiceConnectionC16012m(Context context, InterfaceC15995a interfaceC15995a, a aVar) {
        if (context instanceof Application) {
            this.f59998a = context;
        } else {
            this.f59998a = context.getApplicationContext();
        }
        this.f59999b = interfaceC15995a;
        this.f60000c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static void m71764a(Context context, Intent intent, InterfaceC15995a interfaceC15995a, a aVar) {
        ServiceConnectionC16012m serviceConnectionC16012m = new ServiceConnectionC16012m(context, interfaceC15995a, aVar);
        try {
            if (!serviceConnectionC16012m.f59998a.bindService(intent, serviceConnectionC16012m, 1)) {
                throw new OAIDException("Service binding failed");
            }
            Objects.toString(intent);
        } catch (Exception e) {
            ((C16096l) serviceConnectionC16012m.f59999b).m71925a(e);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        String strMo71763a;
        try {
            try {
                try {
                    strMo71763a = this.f60000c.mo71763a(iBinder);
                } catch (Exception e) {
                    ((C16096l) this.f59999b).m71925a(e);
                    this.f59998a.unbindService(this);
                }
                if (strMo71763a == null || strMo71763a.length() == 0) {
                    throw new OAIDException("OAID acquire failed");
                }
                ((C16096l) this.f59999b).m71926a(strMo71763a);
                this.f59998a.unbindService(this);
                componentName.getClassName();
            } catch (Throwable th) {
                try {
                    this.f59998a.unbindService(this);
                    componentName.getClassName();
                } catch (Exception unused) {
                }
                throw th;
            }
        } catch (Exception unused2) {
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        componentName.getClassName();
    }
}
