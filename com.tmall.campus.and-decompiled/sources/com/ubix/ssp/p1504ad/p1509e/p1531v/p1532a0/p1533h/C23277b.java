package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23273e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23274f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.ServiceConnectionC23289n;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1544e.InterfaceC23304a;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23277b implements InterfaceC23272d {

    /* JADX INFO: renamed from: a */
    private final Context f72690a;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.b$a */
    public class a implements ServiceConnectionC23289n.a {
        public a() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.ServiceConnectionC23289n.a
        /* JADX INFO: renamed from: a */
        public String mo79870a(IBinder iBinder) {
            InterfaceC23304a interfaceC23304aM79932a = InterfaceC23304a.a.m79932a(iBinder);
            if (interfaceC23304aM79932a != null) {
                return interfaceC23304aM79932a.mo79929e(C23277b.this.f72690a.getPackageName());
            }
            throw new C23273e("IDeviceIdManager is null");
        }
    }

    public C23277b(Context context) {
        this.f72690a = context instanceof Application ? context : context.getApplicationContext();
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public void mo79848a(InterfaceC23271c interfaceC23271c) {
        if (this.f72690a == null || interfaceC23271c == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.coolpad.deviceidsupport", "com.coolpad.deviceidsupport.DeviceIdService"));
        ServiceConnectionC23289n.m79880a(this.f72690a, intent, interfaceC23271c, new a());
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public boolean mo79849a() {
        Context context = this.f72690a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.coolpad.deviceidsupport", 0) != null;
        } catch (Exception e) {
            C23274f.m79850a(e);
            return false;
        }
    }
}
