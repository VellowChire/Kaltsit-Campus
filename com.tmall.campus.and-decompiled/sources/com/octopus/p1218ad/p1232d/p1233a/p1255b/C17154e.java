package com.octopus.p1218ad.p1232d.p1233a.p1255b;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.octopus.p1218ad.p1232d.p1233a.C17168e;
import com.octopus.p1218ad.p1232d.p1233a.C17169f;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17166c;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d;
import com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1236a.p1237a.InterfaceC17141a;
import com.octopus.p1218ad.p1232d.p1233a.p1255b.ServiceConnectionC17161l;

/* JADX INFO: renamed from: com.octopus.ad.d.a.b.e */
/* JADX INFO: compiled from: FreemeImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17154e implements InterfaceC17167d {

    /* JADX INFO: renamed from: a */
    private final Context f63039a;

    public C17154e(Context context) {
        this.f63039a = context;
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public boolean mo74393a() {
        Context context = this.f63039a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.android.creator", 0) != null;
        } catch (Exception e) {
            C17169f.m74406a(e);
            return false;
        }
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public void mo74392a(InterfaceC17166c interfaceC17166c) {
        if (this.f63039a == null || interfaceC17166c == null) {
            return;
        }
        Intent intent = new Intent("android.service.action.msa");
        intent.setPackage("com.android.creator");
        ServiceConnectionC17161l.m74400a(this.f63039a, intent, interfaceC17166c, new ServiceConnectionC17161l.a() { // from class: com.octopus.ad.d.a.b.e.1
            @Override // com.octopus.p1218ad.p1232d.p1233a.p1255b.ServiceConnectionC17161l.a
            /* JADX INFO: renamed from: a */
            public String mo74394a(IBinder iBinder) throws RemoteException, C17168e {
                InterfaceC17141a interfaceC17141aM74338a = InterfaceC17141a.a.m74338a(iBinder);
                if (interfaceC17141aM74338a == null) {
                    throw new C17168e("IdsSupplier is null");
                }
                return interfaceC17141aM74338a.mo74335b();
            }
        });
    }
}
