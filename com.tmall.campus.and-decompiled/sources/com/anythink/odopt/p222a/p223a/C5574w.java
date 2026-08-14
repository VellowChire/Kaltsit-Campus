package com.anythink.odopt.p222a.p223a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.anythink.odopt.p222a.InterfaceC5547a;
import com.anythink.odopt.p222a.p223a.InterfaceC5573v;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C5574w {

    /* JADX INFO: renamed from: a */
    InterfaceC5573v f20284a;

    /* JADX INFO: renamed from: b */
    ServiceConnection f20285b = new ServiceConnection() { // from class: com.anythink.odopt.a.a.w.1
        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C5574w.this.f20284a = new InterfaceC5573v.a(iBinder);
        }
    };

    /* JADX INFO: renamed from: c */
    private Context f20286c;

    public C5574w(Context context) {
        this.f20286c = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m17132a(InterfaceC5547a interfaceC5547a) {
        InterfaceC5573v interfaceC5573v;
        try {
            Intent intent = new Intent();
            intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
            if (this.f20286c.bindService(intent, this.f20285b, 1) && (interfaceC5573v = this.f20284a) != null) {
                interfaceC5547a.mo17049a(interfaceC5573v.mo17130a(), false);
            } else {
                interfaceC5547a.mo17048a("Service unbind");
            }
        } catch (Throwable th) {
            interfaceC5547a.mo17048a(th.getMessage());
        }
    }
}
