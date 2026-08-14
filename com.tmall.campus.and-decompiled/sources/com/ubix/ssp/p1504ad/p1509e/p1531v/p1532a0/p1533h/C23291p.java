package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23273e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23274f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.ServiceConnectionC23289n;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1543d.InterfaceC23302a;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.p */
/* JADX INFO: loaded from: classes7.dex */
class C23291p implements InterfaceC23272d {

    /* JADX INFO: renamed from: a */
    private final Context f72724a;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.p$a */
    public class a implements ServiceConnectionC23289n.a {
        public a() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.ServiceConnectionC23289n.a
        /* JADX INFO: renamed from: a */
        public String mo79870a(IBinder iBinder) {
            InterfaceC23302a interfaceC23302aM79916a = InterfaceC23302a.a.m79916a(iBinder);
            if (interfaceC23302aM79916a != null) {
                return interfaceC23302aM79916a.mo79913a();
            }
            throw new C23273e("IDeviceIdService is null");
        }
    }

    public C23291p(Context context) {
        this.f72724a = context;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public void mo79848a(InterfaceC23271c interfaceC23271c) {
        if (this.f72724a == null || interfaceC23271c == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        ServiceConnectionC23289n.m79880a(this.f72724a, intent, interfaceC23271c, new a());
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public boolean mo79849a() {
        Context context = this.f72724a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.samsung.android.deviceidservice", 0) != null;
        } catch (Exception e) {
            C23274f.m79850a(e);
            return false;
        }
    }
}
