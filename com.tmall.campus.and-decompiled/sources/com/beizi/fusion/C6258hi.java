package com.beizi.fusion;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.beizi.fusion.InterfaceC6202fi;
import com.beizi.fusion.ServiceConnectionC6175ek;

/* JADX INFO: renamed from: com.beizi.fusion.hi */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6258hi implements InterfaceC6001ae {

    /* JADX INFO: renamed from: a */
    private final Context f24438a;

    /* JADX INFO: renamed from: com.beizi.fusion.hi$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnectionC6175ek.a {
        public a() {
        }

        @Override // com.beizi.fusion.ServiceConnectionC6175ek.a
        /* JADX INFO: renamed from: a */
        public String mo20068a(IBinder iBinder) {
            InterfaceC6202fi interfaceC6202fiM21206a = InterfaceC6202fi.a.m21206a(iBinder);
            if (interfaceC6202fiM21206a == null) {
                throw new C6738wj("MsaIdInterface is null");
            }
            if (interfaceC6202fiM21206a.isSupported()) {
                return interfaceC6202fiM21206a.getOAID();
            }
            throw new C6738wj("MsaIdInterface#isSupported return false");
        }
    }

    public C6258hi(Context context) {
        this.f24438a = context;
    }

    /* JADX INFO: renamed from: b */
    private void m21843b() {
        try {
            Intent intent = new Intent("com.bun.msa.action.start.service");
            intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaKlService");
            intent.putExtra("com.bun.msa.param.pkgname", this.f24438a.getPackageName());
            this.f24438a.startForegroundService(intent);
        } catch (Exception e) {
            AbstractC6092bk.m20226a(e);
        }
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public boolean mo19516a() {
        Context context = this.f24438a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.mdid.msa", 0) != null;
        } catch (Exception e) {
            AbstractC6092bk.m20226a(e);
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public void mo19515a(InterfaceC6391mc interfaceC6391mc) {
        if (this.f24438a == null || interfaceC6391mc == null) {
            return;
        }
        m21843b();
        Intent intent = new Intent("com.bun.msa.action.bindto.service");
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent.putExtra("com.bun.msa.param.pkgname", this.f24438a.getPackageName());
        ServiceConnectionC6175ek.m21082a(this.f24438a, intent, interfaceC6391mc, new a());
    }
}
