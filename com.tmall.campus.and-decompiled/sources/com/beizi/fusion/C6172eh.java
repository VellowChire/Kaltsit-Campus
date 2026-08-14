package com.beizi.fusion;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.beizi.fusion.InterfaceC6084bc;
import com.beizi.fusion.ServiceConnectionC6175ek;

/* JADX INFO: renamed from: com.beizi.fusion.eh */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6172eh implements InterfaceC6001ae {

    /* JADX INFO: renamed from: a */
    private final Context f23838a;

    /* JADX INFO: renamed from: com.beizi.fusion.eh$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnectionC6175ek.a {
        public a() {
        }

        @Override // com.beizi.fusion.ServiceConnectionC6175ek.a
        /* JADX INFO: renamed from: a */
        public String mo20068a(IBinder iBinder) {
            InterfaceC6084bc interfaceC6084bcM20130a = InterfaceC6084bc.a.m20130a(iBinder);
            if (interfaceC6084bcM20130a == null) {
                throw new C6738wj("IDeviceidInterface is null");
            }
            if (interfaceC6084bcM20130a.isSupport()) {
                return interfaceC6084bcM20130a.getOAID();
            }
            throw new C6738wj("IDeviceidInterface#isSupport return false");
        }
    }

    public C6172eh(Context context) {
        this.f23838a = context;
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public boolean mo19516a() {
        Context context = this.f23838a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.zui.deviceidservice", 0) != null;
        } catch (Exception e) {
            AbstractC6092bk.m20226a(e);
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public void mo19515a(InterfaceC6391mc interfaceC6391mc) {
        if (this.f23838a == null || interfaceC6391mc == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
        ServiceConnectionC6175ek.m21082a(this.f23838a, intent, interfaceC6391mc, new a());
    }
}
