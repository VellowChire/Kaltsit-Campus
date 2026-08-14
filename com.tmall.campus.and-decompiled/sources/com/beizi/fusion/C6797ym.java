package com.beizi.fusion;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.beizi.fusion.InterfaceC6814zb;
import com.beizi.fusion.ServiceConnectionC6175ek;

/* JADX INFO: renamed from: com.beizi.fusion.ym */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6797ym implements InterfaceC6001ae {

    /* JADX INFO: renamed from: a */
    private final Context f27829a;

    /* JADX INFO: renamed from: com.beizi.fusion.ym$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnectionC6175ek.a {
        public a() {
        }

        @Override // com.beizi.fusion.ServiceConnectionC6175ek.a
        /* JADX INFO: renamed from: a */
        public String mo20068a(IBinder iBinder) {
            InterfaceC6814zb interfaceC6814zbM26303a = InterfaceC6814zb.a.m26303a(iBinder);
            if (interfaceC6814zbM26303a != null) {
                return interfaceC6814zbM26303a.getOAID();
            }
            throw new C6738wj("IDeviceIdService is null");
        }
    }

    public C6797ym(Context context) {
        this.f27829a = context;
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public boolean mo19516a() {
        Context context = this.f27829a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.samsung.android.deviceidservice", 0) != null;
        } catch (Exception e) {
            AbstractC6092bk.m20226a(e);
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public void mo19515a(InterfaceC6391mc interfaceC6391mc) {
        if (this.f27829a == null || interfaceC6391mc == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        ServiceConnectionC6175ek.m21082a(this.f27829a, intent, interfaceC6391mc, new a());
    }
}
