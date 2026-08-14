package com.octopus.p1218ad.p1232d.p1233a.p1255b;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import com.octopus.p1218ad.p1232d.p1233a.C17168e;
import com.octopus.p1218ad.p1232d.p1233a.C17169f;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17166c;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d;
import com.octopus.p1218ad.p1232d.p1233a.p1234a.p1235a.p1245e.p1246a.InterfaceC17145a;
import com.octopus.p1218ad.p1232d.p1233a.p1255b.ServiceConnectionC17161l;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.octopus.ad.d.a.b.m */
/* JADX INFO: compiled from: OppoImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17162m implements InterfaceC17167d {

    /* JADX INFO: renamed from: a */
    private final Context f63054a;

    /* JADX INFO: renamed from: b */
    private String f63055b;

    public C17162m(Context context) {
        if (context instanceof Application) {
            this.f63054a = context;
        } else {
            this.f63054a = context.getApplicationContext();
        }
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public boolean mo74393a() {
        Context context = this.f63054a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.heytap.openid", 0) != null;
        } catch (Exception e) {
            C17169f.m74406a(e);
            return false;
        }
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public void mo74392a(InterfaceC17166c interfaceC17166c) {
        if (this.f63054a == null || interfaceC17166c == null) {
            return;
        }
        Intent intent = new Intent("action.com.heytap.openid.OPEN_ID_SERVICE");
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        ServiceConnectionC17161l.m74400a(this.f63054a, intent, interfaceC17166c, new ServiceConnectionC17161l.a() { // from class: com.octopus.ad.d.a.b.m.1
            @Override // com.octopus.p1218ad.p1232d.p1233a.p1255b.ServiceConnectionC17161l.a
            /* JADX INFO: renamed from: a */
            public String mo74394a(IBinder iBinder) throws RemoteException, C17168e {
                try {
                    return C17162m.this.m74402a(iBinder);
                } catch (RemoteException e) {
                    throw e;
                } catch (C17168e e2) {
                    throw e2;
                } catch (Exception e3) {
                    throw new C17168e(e3);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"PackageManagerGetSignatures"})
    /* JADX INFO: renamed from: a */
    public String m74402a(IBinder iBinder) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException, RemoteException, C17168e {
        String packageName = this.f63054a.getPackageName();
        String str = this.f63055b;
        if (str == null) {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(this.f63054a.getPackageManager().getPackageInfo(packageName, 64).signatures[0].toByteArray());
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
            }
            String string = sb.toString();
            this.f63055b = string;
            return m74403a(iBinder, packageName, string);
        }
        return m74403a(iBinder, packageName, str);
    }

    /* JADX INFO: renamed from: a */
    private String m74403a(IBinder iBinder, String str, String str2) throws RemoteException, C17168e {
        InterfaceC17145a interfaceC17145aM74366a = InterfaceC17145a.a.m74366a(iBinder);
        if (interfaceC17145aM74366a == null) {
            throw new C17168e("IOpenID is null");
        }
        return interfaceC17145aM74366a.mo74364a(str, str2, "OUID");
    }
}
