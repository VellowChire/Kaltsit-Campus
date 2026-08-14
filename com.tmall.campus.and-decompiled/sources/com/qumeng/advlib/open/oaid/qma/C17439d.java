package com.qumeng.advlib.open.oaid.qma;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.qumeng.advlib.open.oaid.InterfaceC17429a;
import com.qumeng.advlib.open.oaid.InterfaceC17430b;
import com.qumeng.advlib.open.oaid.OAIDException;
import com.qumeng.advlib.open.oaid.p1277qm.p1278qm.p1279qm.InterfaceC17432a;
import com.qumeng.advlib.open.oaid.qma.ServiceConnectionC17441f;

/* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qma.d */
/* JADX INFO: loaded from: classes6.dex */
public class C17439d implements InterfaceC17430b {

    /* JADX INFO: renamed from: a */
    private final Context f64959a;

    /* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qma.d$a */
    public class a implements ServiceConnectionC17441f.a {
        public a() {
        }

        @Override // com.qumeng.advlib.open.oaid.qma.ServiceConnectionC17441f.a
        /* JADX INFO: renamed from: a */
        public String mo76451a(IBinder iBinder) throws RemoteException, OAIDException {
            InterfaceC17432a interfaceC17432aM76430a = InterfaceC17432a.b.m76430a(iBinder);
            if (interfaceC17432aM76430a == null) {
                throw new OAIDException("MsaIdInterface is null");
            }
            if (interfaceC17432aM76430a.mo76427e()) {
                return interfaceC17432aM76430a.mo76424a();
            }
            throw new OAIDException("MsaIdInterface#isSupported return false");
        }
    }

    public C17439d(Context context) {
        this.f64959a = context;
    }

    /* JADX INFO: renamed from: b */
    private void m76452b() {
        try {
            Intent intent = new Intent("com.bun.msa.action.start.service");
            intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaKlService");
            intent.putExtra("com.bun.msa.param.pkgname", this.f64959a.getPackageName());
            this.f64959a.startForegroundService(intent);
        } catch (Exception unused) {
        }
    }

    @Override // com.qumeng.advlib.open.oaid.InterfaceC17430b
    /* JADX INFO: renamed from: a */
    public boolean mo76412a() {
        Context context = this.f64959a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.mdid.msa", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.qumeng.advlib.open.oaid.InterfaceC17430b
    /* JADX INFO: renamed from: a */
    public void mo76411a(InterfaceC17429a interfaceC17429a) {
        if (this.f64959a == null || interfaceC17429a == null) {
            return;
        }
        m76452b();
        Intent intent = new Intent("com.bun.msa.action.bindto.service");
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent.putExtra("com.bun.msa.param.pkgname", this.f64959a.getPackageName());
        ServiceConnectionC17441f.m76456a(this.f64959a, intent, interfaceC17429a, new a());
    }
}
