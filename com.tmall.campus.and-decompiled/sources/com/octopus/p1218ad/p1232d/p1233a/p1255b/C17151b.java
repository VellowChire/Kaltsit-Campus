package com.octopus.p1218ad.p1232d.p1233a.p1255b;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.octopus.p1218ad.p1232d.p1233a.C17168e;
import com.octopus.p1218ad.p1232d.p1233a.C17169f;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17166c;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d;
import com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1243d.p1244a.InterfaceC17144a;
import com.octopus.p1218ad.p1232d.p1233a.p1255b.ServiceConnectionC17161l;

/* JADX INFO: renamed from: com.octopus.ad.d.a.b.b */
/* JADX INFO: compiled from: CoolpadImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17151b implements InterfaceC17167d {

    /* JADX INFO: renamed from: a */
    private final Context f63035a;

    public C17151b(Context context) {
        if (context instanceof Application) {
            this.f63035a = context;
        } else {
            this.f63035a = context.getApplicationContext();
        }
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public boolean mo74393a() {
        Context context = this.f63035a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.coolpad.deviceidsupport", 0) != null;
        } catch (Exception e) {
            C17169f.m74406a(e);
            return false;
        }
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public void mo74392a(InterfaceC17166c interfaceC17166c) {
        if (this.f63035a == null || interfaceC17166c == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.coolpad.deviceidsupport", "com.coolpad.deviceidsupport.DeviceIdService"));
        ServiceConnectionC17161l.m74400a(this.f63035a, intent, interfaceC17166c, new ServiceConnectionC17161l.a() { // from class: com.octopus.ad.d.a.b.b.1
            @Override // com.octopus.p1218ad.p1232d.p1233a.p1255b.ServiceConnectionC17161l.a
            /* JADX INFO: renamed from: a */
            public String mo74394a(IBinder iBinder) throws RemoteException, C17168e {
                InterfaceC17144a interfaceC17144aM74362a = InterfaceC17144a.a.m74362a(iBinder);
                if (interfaceC17144aM74362a != null) {
                    return interfaceC17144aM74362a.mo74358b(C17151b.this.f63035a.getPackageName());
                }
                throw new C17168e("IDeviceIdManager is null");
            }
        });
    }
}
