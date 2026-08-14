package com.anythink.odopt.p222a.p223a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.anythink.odopt.p222a.InterfaceC5547a;
import com.anythink.odopt.p222a.p223a.InterfaceC5556e;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.f */
/* JADX INFO: loaded from: classes2.dex */
public final class ServiceConnectionC5557f implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    private Context f20219a;

    /* JADX INFO: renamed from: b */
    private InterfaceC5547a f20220b;

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }

    public ServiceConnectionC5557f(Context context) {
        this.f20219a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m17076a(InterfaceC5547a interfaceC5547a) {
        if (this.f20219a == null) {
            return;
        }
        this.f20220b = interfaceC5547a;
        try {
            Intent intent = new Intent("android.service.action.msa");
            intent.setPackage("com.android.creator");
            if (this.f20219a.bindService(intent, this, 1)) {
                return;
            }
            interfaceC5547a.mo17048a("Service binding failed.");
        } catch (Throwable th) {
            interfaceC5547a.mo17048a(th.getMessage());
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            InterfaceC5556e interfaceC5556eM17072a = InterfaceC5556e.b.m17072a(iBinder);
            if (interfaceC5556eM17072a != null) {
                this.f20220b.mo17049a(interfaceC5556eM17072a.mo17071b(), false);
            } else {
                this.f20220b.mo17048a("FreemeIdsSupplier == null");
            }
        } catch (Throwable th) {
            try {
                InterfaceC5547a interfaceC5547a = this.f20220b;
                if (interfaceC5547a != null) {
                    interfaceC5547a.mo17048a(th.getMessage());
                }
                try {
                    this.f20219a.unbindService(this);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            } finally {
                try {
                    this.f20219a.unbindService(this);
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
            }
        }
    }
}
