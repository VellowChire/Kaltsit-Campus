package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23273e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23274f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.ServiceConnectionC23289n;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1542c.InterfaceC23301a;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.e */
/* JADX INFO: loaded from: classes7.dex */
public class C23280e implements InterfaceC23272d {

    /* JADX INFO: renamed from: a */
    private final Context f72694a;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.e$a */
    public class a implements ServiceConnectionC23289n.a {
        public a() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.ServiceConnectionC23289n.a
        /* JADX INFO: renamed from: a */
        public String mo79870a(IBinder iBinder) {
            InterfaceC23301a interfaceC23301aM79911a = InterfaceC23301a.a.m79911a(iBinder);
            if (interfaceC23301aM79911a != null) {
                return interfaceC23301aM79911a.mo79906a();
            }
            throw new C23273e("IdsSupplier is null");
        }
    }

    public C23280e(Context context) {
        this.f72694a = context;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public void mo79848a(InterfaceC23271c interfaceC23271c) {
        if (this.f72694a == null || interfaceC23271c == null) {
            return;
        }
        Intent intent = new Intent("android.service.action.msa");
        intent.setPackage("com.android.creator");
        ServiceConnectionC23289n.m79880a(this.f72694a, intent, interfaceC23271c, new a());
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public boolean mo79849a() {
        Context context = this.f72694a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.android.creator", 0) != null;
        } catch (Exception e) {
            C23274f.m79850a(e);
            return false;
        }
    }
}
