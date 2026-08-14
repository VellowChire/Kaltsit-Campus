package com.beizi.fusion;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.beizi.fusion.InterfaceC6112cc;
import com.beizi.fusion.ServiceConnectionC6175ek;

/* JADX INFO: renamed from: com.beizi.fusion.b3 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6075b3 implements InterfaceC6001ae {

    /* JADX INFO: renamed from: a */
    private final Context f23158a;

    /* JADX INFO: renamed from: com.beizi.fusion.b3$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnectionC6175ek.a {
        public a() {
        }

        @Override // com.beizi.fusion.ServiceConnectionC6175ek.a
        /* JADX INFO: renamed from: a */
        public String mo20068a(IBinder iBinder) {
            InterfaceC6112cc interfaceC6112ccM20439a = InterfaceC6112cc.a.m20439a(iBinder);
            if (interfaceC6112ccM20439a == null) {
                throw new C6738wj("IDidAidlInterface is null");
            }
            if (interfaceC6112ccM20439a.isSupport()) {
                return interfaceC6112ccM20439a.getOAID();
            }
            throw new C6738wj("IDidAidlInterface#isSupport return false");
        }
    }

    public C6075b3(Context context) {
        this.f23158a = context;
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public boolean mo19516a() {
        Context context = this.f23158a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.asus.msa.SupplementaryDID", 0) != null;
        } catch (Exception e) {
            AbstractC6092bk.m20226a(e);
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public void mo19515a(InterfaceC6391mc interfaceC6391mc) {
        if (this.f23158a == null || interfaceC6391mc == null) {
            return;
        }
        Intent intent = new Intent("com.asus.msa.action.ACCESS_DID");
        intent.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
        ServiceConnectionC6175ek.m21082a(this.f23158a, intent, interfaceC6391mc, new a());
    }
}
