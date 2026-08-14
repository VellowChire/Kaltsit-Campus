package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23273e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23274f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.ServiceConnectionC23289n;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1543d.InterfaceC23303b;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.i */
/* JADX INFO: loaded from: classes7.dex */
class C23284i implements InterfaceC23272d {

    /* JADX INFO: renamed from: a */
    private final Context f72711a;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.i$a */
    public class a implements ServiceConnectionC23289n.a {
        public a() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.ServiceConnectionC23289n.a
        /* JADX INFO: renamed from: a */
        public String mo79870a(IBinder iBinder) {
            InterfaceC23303b interfaceC23303bM79924a = InterfaceC23303b.a.m79924a(iBinder);
            if (interfaceC23303bM79924a == null) {
                throw new C23273e("IDeviceidInterface is null");
            }
            if (interfaceC23303bM79924a.mo79923f()) {
                return interfaceC23303bM79924a.mo79918a();
            }
            throw new C23273e("IDeviceidInterface#isSupport return false");
        }
    }

    public C23284i(Context context) {
        this.f72711a = context;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public void mo79848a(InterfaceC23271c interfaceC23271c) {
        if (this.f72711a == null || interfaceC23271c == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
        ServiceConnectionC23289n.m79880a(this.f72711a, intent, interfaceC23271c, new a());
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public boolean mo79849a() {
        Context context = this.f72711a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.zui.deviceidservice", 0) != null;
        } catch (Exception e) {
            C23274f.m79850a(e);
            return false;
        }
    }
}
