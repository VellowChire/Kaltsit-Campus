package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.anythink.core.common.p202v.C5201o;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23274f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.ServiceConnectionC23289n;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1545f.InterfaceC23305a;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.f */
/* JADX INFO: loaded from: classes7.dex */
class C23281f implements InterfaceC23272d {

    /* JADX INFO: renamed from: a */
    private final Context f72696a;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.f$a */
    public class a implements ServiceConnectionC23289n.a {
        public a() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.ServiceConnectionC23289n.a
        /* JADX INFO: renamed from: a */
        public String mo79870a(IBinder iBinder) {
            InterfaceC23305a interfaceC23305aM79936a = InterfaceC23305a.a.m79936a(iBinder);
            if (interfaceC23305aM79936a.mo79934a(true)) {
                C23274f.m79850a("User has disabled advertising identifier");
            }
            return interfaceC23305aM79936a.mo79935h();
        }
    }

    public C23281f(Context context) {
        this.f72696a = context;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public void mo79848a(InterfaceC23271c interfaceC23271c) {
        if (this.f72696a == null || interfaceC23271c == null) {
            return;
        }
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        ServiceConnectionC23289n.m79880a(this.f72696a, intent, interfaceC23271c, new a());
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public boolean mo79849a() {
        Context context = this.f72696a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo(C5201o.a.f17775a, 0) != null;
        } catch (Exception e) {
            C23274f.m79850a(e);
            return false;
        }
    }
}
