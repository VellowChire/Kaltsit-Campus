package com.qumeng.advlib.open.oaid.qma;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import com.qumeng.advlib.open.oaid.InterfaceC17429a;
import com.qumeng.advlib.open.oaid.InterfaceC17430b;
import com.qumeng.advlib.open.oaid.OAIDException;
import com.qumeng.advlib.open.oaid.p1277qm.qma.p1280qm.InterfaceC17433a;
import com.qumeng.advlib.open.oaid.qma.ServiceConnectionC17441f;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qma.g */
/* JADX INFO: loaded from: classes6.dex */
class C17442g implements InterfaceC17430b {

    /* JADX INFO: renamed from: a */
    private final Context f64965a;

    /* JADX INFO: renamed from: b */
    private String f64966b;

    /* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qma.g$a */
    public class a implements ServiceConnectionC17441f.a {
        public a() {
        }

        @Override // com.qumeng.advlib.open.oaid.qma.ServiceConnectionC17441f.a
        /* JADX INFO: renamed from: a */
        public String mo76451a(IBinder iBinder) throws RemoteException, OAIDException {
            try {
                return C17442g.this.m76458a(iBinder);
            } catch (RemoteException e) {
                throw e;
            } catch (OAIDException e2) {
                throw e2;
            } catch (Exception e3) {
                throw new OAIDException(e3);
            }
        }
    }

    public C17442g(Context context) {
        if (context instanceof Application) {
            this.f64965a = context;
        } else {
            this.f64965a = context.getApplicationContext();
        }
    }

    @Override // com.qumeng.advlib.open.oaid.InterfaceC17430b
    /* JADX INFO: renamed from: a */
    public boolean mo76412a() {
        Context context = this.f64965a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.heytap.openid", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.qumeng.advlib.open.oaid.InterfaceC17430b
    /* JADX INFO: renamed from: a */
    public void mo76411a(InterfaceC17429a interfaceC17429a) {
        if (this.f64965a == null || interfaceC17429a == null) {
            return;
        }
        Intent intent = new Intent("action.com.heytap.openid.OPEN_ID_SERVICE");
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        ServiceConnectionC17441f.m76456a(this.f64965a, intent, interfaceC17429a, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"PackageManagerGetSignatures"})
    /* JADX INFO: renamed from: a */
    public String m76458a(IBinder iBinder) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException, RemoteException, OAIDException {
        String packageName = this.f64965a.getPackageName();
        String str = this.f64966b;
        if (str == null) {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(this.f64965a.getPackageManager().getPackageInfo(packageName, 64).signatures[0].toByteArray());
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
            }
            String string = sb.toString();
            this.f64966b = string;
            return m76459a(iBinder, packageName, string);
        }
        return m76459a(iBinder, packageName, str);
    }

    /* JADX INFO: renamed from: a */
    private String m76459a(IBinder iBinder, String str, String str2) throws RemoteException, OAIDException {
        InterfaceC17433a interfaceC17433aM76435a = InterfaceC17433a.b.m76435a(iBinder);
        if (interfaceC17433aM76435a != null) {
            return interfaceC17433aM76435a.mo76434a(str, str2, "OUID");
        }
        throw new OAIDException("IOpenID is null");
    }
}
