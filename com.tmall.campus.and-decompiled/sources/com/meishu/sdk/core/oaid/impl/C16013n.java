package com.meishu.sdk.core.oaid.impl;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.meishu.sdk.core.oaid.InterfaceC15995a;
import com.meishu.sdk.core.oaid.InterfaceC15996b;
import com.meishu.sdk.core.oaid.OAIDException;
import com.meishu.sdk.core.oaid.impl.ServiceConnectionC16012m;
import com.meishu.sdk.core.oaid.repeackage.com.heytap.openid.InterfaceC16022a;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.n */
/* JADX INFO: compiled from: OppoImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16013n implements InterfaceC15996b {

    /* JADX INFO: renamed from: a */
    public final Context f60001a;

    /* JADX INFO: renamed from: b */
    public String f60002b;

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.n$a */
    /* JADX INFO: compiled from: OppoImpl.java */
    public class a implements ServiceConnectionC16012m.a {
        public a() {
        }

        @Override // com.meishu.sdk.core.oaid.impl.ServiceConnectionC16012m.a
        /* JADX INFO: renamed from: a */
        public String mo71763a(IBinder iBinder) throws OAIDException, RemoteException {
            try {
                return C16013n.this.m71765a(iBinder);
            } catch (RemoteException e) {
                throw e;
            } catch (OAIDException e2) {
                throw e2;
            } catch (Exception e3) {
                throw new OAIDException(e3);
            }
        }
    }

    public C16013n(Context context) {
        if (context instanceof Application) {
            this.f60001a = context;
        } else {
            this.f60001a = context.getApplicationContext();
        }
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public boolean mo71759a() {
        Context context = this.f60001a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.heytap.openid", 0) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public void mo71758a(InterfaceC15995a interfaceC15995a) {
        if (this.f60001a == null || interfaceC15995a == null) {
            return;
        }
        Intent intent = new Intent("action.com.heytap.openid.OPEN_ID_SERVICE");
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        ServiceConnectionC16012m.m71764a(this.f60001a, intent, interfaceC15995a, new a());
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    /* JADX INFO: renamed from: a */
    public final String m71765a(IBinder iBinder) throws OAIDException, PackageManager.NameNotFoundException, NoSuchAlgorithmException, RemoteException {
        String packageName = this.f60001a.getPackageName();
        String str = this.f60002b;
        if (str == null) {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(this.f60001a.getPackageManager().getPackageInfo(packageName, 64).signatures[0].toByteArray());
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
            }
            String string = sb.toString();
            this.f60002b = string;
            return m71766a(iBinder, packageName, string);
        }
        return m71766a(iBinder, packageName, str);
    }

    /* JADX INFO: renamed from: a */
    public final String m71766a(IBinder iBinder, String str, String str2) throws OAIDException, RemoteException {
        InterfaceC16022a c26182a;
        int i = InterfaceC16022a.a.f60019a;
        if (iBinder == null) {
            c26182a = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC16022a)) {
                c26182a = (InterfaceC16022a) iInterfaceQueryLocalInterface;
            } else {
                c26182a = new InterfaceC16022a.a.C26182a(iBinder);
            }
        }
        if (c26182a != null) {
            return c26182a.mo71775a(str, str2, "OUID");
        }
        throw new OAIDException("IOpenID is null");
    }
}
