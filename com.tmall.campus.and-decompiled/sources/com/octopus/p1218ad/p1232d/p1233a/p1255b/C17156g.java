package com.octopus.p1218ad.p1232d.p1233a.p1255b;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.octopus.p1218ad.p1232d.p1233a.C17168e;
import com.octopus.p1218ad.p1232d.p1233a.C17169f;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17166c;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d;
import com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1253h.p1254a.InterfaceC17148a;
import com.octopus.p1218ad.p1232d.p1233a.p1255b.ServiceConnectionC17161l;

/* JADX INFO: renamed from: com.octopus.ad.d.a.b.g */
/* JADX INFO: compiled from: LenovoImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17156g implements InterfaceC17167d {

    /* JADX INFO: renamed from: a */
    private final Context f63044a;

    public C17156g(Context context) {
        this.f63044a = context;
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public boolean mo74393a() {
        Context context = this.f63044a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.zui.deviceidservice", 0) != null;
        } catch (Exception e) {
            C17169f.m74406a(e);
            return false;
        }
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public void mo74392a(InterfaceC17166c interfaceC17166c) {
        if (this.f63044a == null || interfaceC17166c == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
        ServiceConnectionC17161l.m74400a(this.f63044a, intent, interfaceC17166c, new ServiceConnectionC17161l.a() { // from class: com.octopus.ad.d.a.b.g.1
            @Override // com.octopus.p1218ad.p1232d.p1233a.p1255b.ServiceConnectionC17161l.a
            /* JADX INFO: renamed from: a */
            public String mo74394a(IBinder iBinder) throws RemoteException, C17168e {
                InterfaceC17148a interfaceC17148aM74382a = InterfaceC17148a.a.m74382a(iBinder);
                if (interfaceC17148aM74382a == null) {
                    throw new C17168e("IDeviceidInterface is null");
                }
                if (!interfaceC17148aM74382a.mo74381c()) {
                    throw new C17168e("IDeviceidInterface#isSupport return false");
                }
                return interfaceC17148aM74382a.mo74376a();
            }
        });
    }
}
