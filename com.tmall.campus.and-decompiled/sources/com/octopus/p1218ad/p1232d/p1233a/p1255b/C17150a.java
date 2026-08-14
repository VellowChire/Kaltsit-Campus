package com.octopus.p1218ad.p1232d.p1233a.p1255b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.octopus.p1218ad.p1232d.p1233a.C17168e;
import com.octopus.p1218ad.p1232d.p1233a.C17169f;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17166c;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d;
import com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1238b.p1239a.p1240a.InterfaceC17142a;
import com.octopus.p1218ad.p1232d.p1233a.p1255b.ServiceConnectionC17161l;

/* JADX INFO: renamed from: com.octopus.ad.d.a.b.a */
/* JADX INFO: compiled from: AsusImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17150a implements InterfaceC17167d {

    /* JADX INFO: renamed from: a */
    private final Context f63033a;

    public C17150a(Context context) {
        this.f63033a = context;
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public boolean mo74393a() {
        Context context = this.f63033a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.asus.msa.SupplementaryDID", 0) != null;
        } catch (Exception e) {
            C17169f.m74406a(e);
            return false;
        }
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public void mo74392a(InterfaceC17166c interfaceC17166c) {
        if (this.f63033a == null || interfaceC17166c == null) {
            return;
        }
        Intent intent = new Intent("com.asus.msa.action.ACCESS_DID");
        intent.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
        ServiceConnectionC17161l.m74400a(this.f63033a, intent, interfaceC17166c, new ServiceConnectionC17161l.a() { // from class: com.octopus.ad.d.a.b.a.1
            @Override // com.octopus.p1218ad.p1232d.p1233a.p1255b.ServiceConnectionC17161l.a
            /* JADX INFO: renamed from: a */
            public String mo74394a(IBinder iBinder) throws RemoteException, C17168e {
                InterfaceC17142a interfaceC17142aM74345a = InterfaceC17142a.a.m74345a(iBinder);
                if (interfaceC17142aM74345a == null) {
                    throw new C17168e("IDidAidlInterface is null");
                }
                if (!interfaceC17142aM74345a.mo74340a()) {
                    throw new C17168e("IDidAidlInterface#isSupport return false");
                }
                return interfaceC17142aM74345a.mo74342c();
            }
        });
    }
}
