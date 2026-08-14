package com.ubixnow.ooooo;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import com.ubixnow.ooooo.InterfaceC23649l;
import com.ubixnow.ooooo.oOOO0OOO;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: OppoImpl.java */
/* JADX INFO: loaded from: classes8.dex */
public class oOOOoo00 implements oOO0O00O {
    private final Context OooO00o;
    private String OooO0O0;

    /* JADX INFO: compiled from: OppoImpl.java */
    public class OooO00o implements oOOO0OOO.OooO00o {
        public OooO00o() {
        }

        @Override // com.ubixnow.ooooo.oOOO0OOO.OooO00o
        public String OooO00o(IBinder iBinder) throws oOO0O0, RemoteException {
            try {
                return oOOOoo00.this.OooO00o(iBinder);
            } catch (RemoteException e) {
                throw e;
            } catch (oOO0O0 e2) {
                throw e2;
            } catch (Exception e3) {
                throw new oOO0O0(e3);
            }
        }
    }

    public oOOOoo00(Context context) {
        if (context instanceof Application) {
            this.OooO00o = context;
        } else {
            this.OooO00o = context.getApplicationContext();
        }
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    public boolean OooO00o() {
        Context context = this.OooO00o;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.heytap.openid", 0) != null;
        } catch (Exception e) {
            oOO0O0O0.OooO00o(e);
            return false;
        }
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    public void OooO00o(oOO0O000 ooo0o000) {
        if (this.OooO00o == null || ooo0o000 == null) {
            return;
        }
        Intent intent = new Intent("action.com.heytap.openid.OPEN_ID_SERVICE");
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        oOOO0OOO.OooO00o(this.OooO00o, intent, ooo0o000, new OooO00o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"PackageManagerGetSignatures"})
    public String OooO00o(IBinder iBinder) throws oOO0O0, PackageManager.NameNotFoundException, NoSuchAlgorithmException, RemoteException {
        String packageName = this.OooO00o.getPackageName();
        String str = this.OooO0O0;
        if (str == null) {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(this.OooO00o.getPackageManager().getPackageInfo(packageName, 64).signatures[0].toByteArray());
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
            }
            String string = sb.toString();
            this.OooO0O0 = string;
            return OooO00o(iBinder, packageName, string);
        }
        return OooO00o(iBinder, packageName, str);
    }

    private String OooO00o(IBinder iBinder, String str, String str2) throws oOO0O0, RemoteException {
        InterfaceC23649l interfaceC23649lOooO00o = InterfaceC23649l.OooO0O0.OooO00o(iBinder);
        if (interfaceC23649lOooO00o != null) {
            return interfaceC23649lOooO00o.OooO00o(str, str2, "OUID");
        }
        throw new oOO0O0("IOpenID is null");
    }
}
