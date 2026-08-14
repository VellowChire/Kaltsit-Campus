package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23273e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23274f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.ServiceConnectionC23289n;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1546g.InterfaceC23306a;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.k */
/* JADX INFO: loaded from: classes7.dex */
class C23286k implements InterfaceC23272d {

    /* JADX INFO: renamed from: a */
    private final Context f72714a;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.k$a */
    public class a implements ServiceConnectionC23289n.a {
        public a() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.ServiceConnectionC23289n.a
        /* JADX INFO: renamed from: a */
        public String mo79870a(IBinder iBinder) {
            InterfaceC23306a interfaceC23306aM79944a = InterfaceC23306a.a.m79944a(iBinder);
            if (interfaceC23306aM79944a == null) {
                throw new C23273e("MsaIdInterface is null");
            }
            if (interfaceC23306aM79944a.mo79941d()) {
                return interfaceC23306aM79944a.mo79938a();
            }
            throw new C23273e("MsaIdInterface#isSupported return false");
        }
    }

    public C23286k(Context context) {
        this.f72714a = context;
    }

    /* JADX INFO: renamed from: b */
    private void m79876b() {
        try {
            Intent intent = new Intent("com.bun.msa.action.start.service");
            intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaKlService");
            intent.putExtra("com.bun.msa.param.pkgname", this.f72714a.getPackageName());
            this.f72714a.startForegroundService(intent);
        } catch (Exception e) {
            C23274f.m79850a(e);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public void mo79848a(InterfaceC23271c interfaceC23271c) {
        if (this.f72714a == null || interfaceC23271c == null) {
            return;
        }
        m79876b();
        Intent intent = new Intent("com.bun.msa.action.bindto.service");
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent.putExtra("com.bun.msa.param.pkgname", this.f72714a.getPackageName());
        ServiceConnectionC23289n.m79880a(this.f72714a, intent, interfaceC23271c, new a());
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public boolean mo79849a() {
        Context context = this.f72714a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.mdid.msa", 0) != null;
        } catch (Exception e) {
            C23274f.m79850a(e);
            return false;
        }
    }
}
