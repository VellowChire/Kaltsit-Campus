package com.beizi.fusion;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.beizi.fusion.ServiceConnectionC6204fk;
import com.beizi.fusion.p247sm.repeackage.com.asus.msa.SupplementaryDID.IDidAidlInterface;

/* JADX INFO: renamed from: com.beizi.fusion.a3 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C5990a3 implements InterfaceC6816zd {

    /* JADX INFO: renamed from: a */
    private final Context f22742a;

    /* JADX INFO: renamed from: com.beizi.fusion.a3$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnectionC6204fk.a {
        public a() {
        }

        @Override // com.beizi.fusion.ServiceConnectionC6204fk.a
        /* JADX INFO: renamed from: a */
        public String mo19444a(IBinder iBinder) {
            IDidAidlInterface iDidAidlInterfaceAsInterface = IDidAidlInterface.Stub.asInterface(iBinder);
            if (iDidAidlInterfaceAsInterface == null) {
                throw new C6665vj("IDidAidlInterface is null");
            }
            if (iDidAidlInterfaceAsInterface.isSupport()) {
                return iDidAidlInterfaceAsInterface.getOAID();
            }
            throw new C6665vj("IDidAidlInterface#isSupport return false");
        }
    }

    public C5990a3(Context context) {
        this.f22742a = context;
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public boolean mo19443a() {
        Context context = this.f22742a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.asus.msa.SupplementaryDID", 0) != null;
        } catch (Exception e) {
            AbstractC6007ak.m19535a(e);
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public void mo19442a(InterfaceC6363lc interfaceC6363lc) {
        if (this.f22742a == null || interfaceC6363lc == null) {
            return;
        }
        Intent intent = new Intent("com.asus.msa.action.ACCESS_DID");
        intent.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
        ServiceConnectionC6204fk.m21218a(this.f22742a, intent, interfaceC6363lc, new a());
    }
}
