package com.beizi.fusion;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.beizi.fusion.ServiceConnectionC6204fk;
import com.beizi.fusion.p247sm.repeackage.com.bun.lib.MsaIdInterface;

/* JADX INFO: renamed from: com.beizi.fusion.gi */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6230gi implements InterfaceC6816zd {

    /* JADX INFO: renamed from: a */
    private final Context f24192a;

    /* JADX INFO: renamed from: com.beizi.fusion.gi$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnectionC6204fk.a {
        public a() {
        }

        @Override // com.beizi.fusion.ServiceConnectionC6204fk.a
        /* JADX INFO: renamed from: a */
        public String mo19444a(IBinder iBinder) {
            MsaIdInterface msaIdInterfaceAsInterface = MsaIdInterface.Stub.asInterface(iBinder);
            if (msaIdInterfaceAsInterface == null) {
                throw new C6665vj("MsaIdInterface is null");
            }
            if (msaIdInterfaceAsInterface.isSupported()) {
                return msaIdInterfaceAsInterface.getOAID();
            }
            throw new C6665vj("MsaIdInterface#isSupported return false");
        }
    }

    public C6230gi(Context context) {
        this.f24192a = context;
    }

    /* JADX INFO: renamed from: b */
    private void m21492b() {
        try {
            Intent intent = new Intent("com.bun.msa.action.start.service");
            intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaKlService");
            intent.putExtra("com.bun.msa.param.pkgname", this.f24192a.getPackageName());
            this.f24192a.startForegroundService(intent);
        } catch (Exception e) {
            AbstractC6007ak.m19535a(e);
        }
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public boolean mo19443a() {
        Context context = this.f24192a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.mdid.msa", 0) != null;
        } catch (Exception e) {
            AbstractC6007ak.m19535a(e);
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public void mo19442a(InterfaceC6363lc interfaceC6363lc) {
        if (this.f24192a == null || interfaceC6363lc == null) {
            return;
        }
        m21492b();
        Intent intent = new Intent("com.bun.msa.action.bindto.service");
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent.putExtra("com.bun.msa.param.pkgname", this.f24192a.getPackageName());
        ServiceConnectionC6204fk.m21218a(this.f24192a, intent, interfaceC6363lc, new a());
    }
}
