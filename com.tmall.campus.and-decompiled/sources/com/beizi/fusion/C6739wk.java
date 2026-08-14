package com.beizi.fusion;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.beizi.fusion.InterfaceC6114ce;
import com.beizi.fusion.ServiceConnectionC6175ek;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.beizi.fusion.wk */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6739wk implements InterfaceC6001ae {

    /* JADX INFO: renamed from: a */
    private final Context f27388a;

    /* JADX INFO: renamed from: b */
    private String f27389b;

    /* JADX INFO: renamed from: com.beizi.fusion.wk$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnectionC6175ek.a {
        public a() {
        }

        @Override // com.beizi.fusion.ServiceConnectionC6175ek.a
        /* JADX INFO: renamed from: a */
        public String mo20068a(IBinder iBinder) throws RemoteException {
            try {
                return C6739wk.this.m25479a(iBinder);
            } catch (RemoteException e) {
                throw e;
            } catch (C6738wj e2) {
                throw e2;
            } catch (Exception e3) {
                throw new C6738wj(e3);
            }
        }
    }

    public C6739wk(Context context) {
        if (context instanceof Application) {
            this.f27388a = context;
        } else {
            this.f27388a = context.getApplicationContext();
        }
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public boolean mo19516a() {
        Context context = this.f27388a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.heytap.openid", 0) != null;
        } catch (Exception e) {
            AbstractC6092bk.m20226a(e);
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public void mo19515a(InterfaceC6391mc interfaceC6391mc) {
        if (this.f27388a == null || interfaceC6391mc == null) {
            return;
        }
        Intent intent = new Intent("action.com.heytap.openid.OPEN_ID_SERVICE");
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        ServiceConnectionC6175ek.m21082a(this.f27388a, intent, interfaceC6391mc, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m25479a(IBinder iBinder) {
        String packageName = this.f27388a.getPackageName();
        String str = this.f27389b;
        if (str == null) {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(this.f27388a.getPackageManager().getPackageInfo(packageName, 64).signatures[0].toByteArray());
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
            }
            String string = sb.toString();
            this.f27389b = string;
            return m25480a(iBinder, packageName, string);
        }
        return m25480a(iBinder, packageName, str);
    }

    /* JADX INFO: renamed from: a */
    private String m25480a(IBinder iBinder, String str, String str2) {
        InterfaceC6114ce interfaceC6114ceM20441a = InterfaceC6114ce.a.m20441a(iBinder);
        if (interfaceC6114ceM20441a != null) {
            return interfaceC6114ceM20441a.getSerID(str, str2, "OUID");
        }
        throw new C6738wj("IOpenID is null");
    }
}
