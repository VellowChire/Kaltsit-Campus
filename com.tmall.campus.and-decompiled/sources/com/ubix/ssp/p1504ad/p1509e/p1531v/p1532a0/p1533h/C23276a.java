package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23273e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23274f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.ServiceConnectionC23289n;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1540a.InterfaceC23299a;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.a */
/* JADX INFO: loaded from: classes7.dex */
class C23276a implements InterfaceC23272d {

    /* JADX INFO: renamed from: a */
    private final Context f72688a;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.a$a */
    public class a implements ServiceConnectionC23289n.a {
        public a() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.ServiceConnectionC23289n.a
        /* JADX INFO: renamed from: a */
        public String mo79870a(IBinder iBinder) {
            InterfaceC23299a interfaceC23299aM79900a = InterfaceC23299a.a.m79900a(iBinder);
            if (interfaceC23299aM79900a == null) {
                throw new C23273e("IDidAidlInterface is null");
            }
            if (interfaceC23299aM79900a.mo79899f()) {
                return interfaceC23299aM79900a.mo79895a();
            }
            throw new C23273e("IDidAidlInterface#isSupport return false");
        }
    }

    public C23276a(Context context) {
        this.f72688a = context;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public void mo79848a(InterfaceC23271c interfaceC23271c) {
        if (this.f72688a == null || interfaceC23271c == null) {
            return;
        }
        Intent intent = new Intent("com.asus.msa.action.ACCESS_DID");
        intent.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
        ServiceConnectionC23289n.m79880a(this.f72688a, intent, interfaceC23271c, new a());
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public boolean mo79849a() {
        Context context = this.f72688a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.asus.msa.SupplementaryDID", 0) != null;
        } catch (Exception e) {
            C23274f.m79850a(e);
            return false;
        }
    }
}
