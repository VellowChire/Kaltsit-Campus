package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23273e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23274f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.ServiceConnectionC23289n;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1539i.p1547h.InterfaceC23307a;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.o */
/* JADX INFO: loaded from: classes7.dex */
class C23290o implements InterfaceC23272d {

    /* JADX INFO: renamed from: a */
    private final Context f72721a;

    /* JADX INFO: renamed from: b */
    private String f72722b;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.o$a */
    public class a implements ServiceConnectionC23289n.a {
        public a() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.ServiceConnectionC23289n.a
        /* JADX INFO: renamed from: a */
        public String mo79870a(IBinder iBinder) throws RemoteException {
            try {
                return C23290o.this.m79882a(iBinder);
            } catch (RemoteException e) {
                throw e;
            } catch (C23273e e2) {
                throw e2;
            } catch (Exception e3) {
                throw new C23273e(e3);
            }
        }
    }

    public C23290o(Context context) {
        this.f72721a = context instanceof Application ? context : context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"PackageManagerGetSignatures"})
    /* JADX INFO: renamed from: a */
    public String m79882a(IBinder iBinder) {
        String packageName = this.f72721a.getPackageName();
        String str = this.f72722b;
        if (str != null) {
            return m79883a(iBinder, packageName, str);
        }
        byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(this.f72721a.getPackageManager().getPackageInfo(packageName, 64).signatures[0].toByteArray());
        StringBuilder sb = new StringBuilder();
        for (byte b : bArrDigest) {
            sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
        }
        String string = sb.toString();
        this.f72722b = string;
        return m79883a(iBinder, packageName, string);
    }

    /* JADX INFO: renamed from: a */
    private String m79883a(IBinder iBinder, String str, String str2) {
        InterfaceC23307a interfaceC23307aM79947a = InterfaceC23307a.a.m79947a(iBinder);
        if (interfaceC23307aM79947a != null) {
            return interfaceC23307aM79947a.mo79946a(str, str2, "OUID");
        }
        throw new C23273e("IOpenID is null");
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public void mo79848a(InterfaceC23271c interfaceC23271c) {
        if (this.f72721a == null || interfaceC23271c == null) {
            return;
        }
        Intent intent = new Intent("action.com.heytap.openid.OPEN_ID_SERVICE");
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        ServiceConnectionC23289n.m79880a(this.f72721a, intent, interfaceC23271c, new a());
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public boolean mo79849a() {
        Context context = this.f72721a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.heytap.openid", 0) != null;
        } catch (Exception e) {
            C23274f.m79850a(e);
            return false;
        }
    }
}
