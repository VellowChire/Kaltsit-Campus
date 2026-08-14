package com.beizi.fusion;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.anythink.core.common.p202v.C5201o;
import com.beizi.fusion.ServiceConnectionC6204fk;
import com.beizi.fusion.p247sm.repeackage.com.google.android.gms.ads.identifier.internal.IAdvertisingIdService;

/* JADX INFO: renamed from: com.beizi.fusion.q8 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6515q8 implements InterfaceC6816zd {

    /* JADX INFO: renamed from: a */
    private final Context f25928a;

    /* JADX INFO: renamed from: com.beizi.fusion.q8$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnectionC6204fk.a {
        public a() {
        }

        @Override // com.beizi.fusion.ServiceConnectionC6204fk.a
        /* JADX INFO: renamed from: a */
        public String mo19444a(IBinder iBinder) {
            IAdvertisingIdService iAdvertisingIdServiceAsInterface = IAdvertisingIdService.Stub.asInterface(iBinder);
            if (iAdvertisingIdServiceAsInterface.isLimitAdTrackingEnabled(true)) {
                AbstractC6007ak.m19535a("User has disabled advertising identifier");
            }
            return iAdvertisingIdServiceAsInterface.getId();
        }
    }

    public C6515q8(Context context) {
        this.f25928a = context;
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public boolean mo19443a() {
        Context context = this.f25928a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo(C5201o.a.f17775a, 0) != null;
        } catch (Exception e) {
            AbstractC6007ak.m19535a(e);
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public void mo19442a(InterfaceC6363lc interfaceC6363lc) {
        if (this.f25928a == null || interfaceC6363lc == null) {
            return;
        }
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        ServiceConnectionC6204fk.m21218a(this.f25928a, intent, interfaceC6363lc, new a());
    }
}
