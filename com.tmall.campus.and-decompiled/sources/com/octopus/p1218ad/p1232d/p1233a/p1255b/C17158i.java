package com.octopus.p1218ad.p1232d.p1233a.p1255b;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.octopus.p1218ad.p1232d.p1233a.C17168e;
import com.octopus.p1218ad.p1232d.p1233a.C17169f;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17166c;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d;
import com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1241c.p1242a.InterfaceC17143a;
import com.octopus.p1218ad.p1232d.p1233a.p1255b.ServiceConnectionC17161l;

/* JADX INFO: renamed from: com.octopus.ad.d.a.b.i */
/* JADX INFO: compiled from: MsaImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17158i implements InterfaceC17167d {

    /* JADX INFO: renamed from: a */
    private final Context f63047a;

    public C17158i(Context context) {
        this.f63047a = context;
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public boolean mo74393a() {
        Context context = this.f63047a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.mdid.msa", 0) != null;
        } catch (Exception e) {
            C17169f.m74406a(e);
            return false;
        }
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public void mo74392a(InterfaceC17166c interfaceC17166c) {
        if (this.f63047a == null || interfaceC17166c == null) {
            return;
        }
        m74396b();
        Intent intent = new Intent("com.bun.msa.action.bindto.service");
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent.putExtra("com.bun.msa.param.pkgname", this.f63047a.getPackageName());
        ServiceConnectionC17161l.m74400a(this.f63047a, intent, interfaceC17166c, new ServiceConnectionC17161l.a() { // from class: com.octopus.ad.d.a.b.i.1
            @Override // com.octopus.p1218ad.p1232d.p1233a.p1255b.ServiceConnectionC17161l.a
            /* JADX INFO: renamed from: a */
            public String mo74394a(IBinder iBinder) throws RemoteException, C17168e {
                InterfaceC17143a interfaceC17143aM74353a = InterfaceC17143a.a.m74353a(iBinder);
                if (interfaceC17143aM74353a == null) {
                    throw new C17168e("MsaIdInterface is null");
                }
                if (!interfaceC17143aM74353a.mo74347a()) {
                    throw new C17168e("MsaIdInterface#isSupported return false");
                }
                return interfaceC17143aM74353a.mo74349c();
            }
        });
    }

    /* JADX INFO: renamed from: b */
    private void m74396b() {
        try {
            Intent intent = new Intent("com.bun.msa.action.start.service");
            intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaKlService");
            intent.putExtra("com.bun.msa.param.pkgname", this.f63047a.getPackageName());
            this.f63047a.startForegroundService(intent);
        } catch (Exception e) {
            C17169f.m74406a(e);
        }
    }
}
