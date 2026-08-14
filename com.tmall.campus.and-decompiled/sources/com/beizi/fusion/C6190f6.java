package com.beizi.fusion;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.beizi.fusion.InterfaceC6786yb;
import com.beizi.fusion.ServiceConnectionC6175ek;

/* JADX INFO: renamed from: com.beizi.fusion.f6 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6190f6 implements InterfaceC6001ae {

    /* JADX INFO: renamed from: a */
    private final Context f23973a;

    /* JADX INFO: renamed from: com.beizi.fusion.f6$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnectionC6175ek.a {
        public a() {
        }

        @Override // com.beizi.fusion.ServiceConnectionC6175ek.a
        /* JADX INFO: renamed from: a */
        public String mo20068a(IBinder iBinder) {
            InterfaceC6786yb interfaceC6786ybM26140a = InterfaceC6786yb.a.m26140a(iBinder);
            if (interfaceC6786ybM26140a != null) {
                return interfaceC6786ybM26140a.getOAID(C6190f6.this.f23973a.getPackageName());
            }
            throw new C6738wj("IDeviceIdManager is null");
        }
    }

    public C6190f6(Context context) {
        if (context instanceof Application) {
            this.f23973a = context;
        } else {
            this.f23973a = context.getApplicationContext();
        }
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public boolean mo19516a() {
        Context context = this.f23973a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.coolpad.deviceidsupport", 0) != null;
        } catch (Exception e) {
            AbstractC6092bk.m20226a(e);
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public void mo19515a(InterfaceC6391mc interfaceC6391mc) {
        if (this.f23973a == null || interfaceC6391mc == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.coolpad.deviceidsupport", "com.coolpad.deviceidsupport.DeviceIdService"));
        ServiceConnectionC6175ek.m21082a(this.f23973a, intent, interfaceC6391mc, new a());
    }
}
