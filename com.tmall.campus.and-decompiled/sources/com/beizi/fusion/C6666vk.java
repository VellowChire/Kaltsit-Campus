package com.beizi.fusion;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.beizi.fusion.ServiceConnectionC6204fk;
import com.beizi.fusion.p247sm.repeackage.com.heytap.openid.IOpenID;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.beizi.fusion.vk */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6666vk implements InterfaceC6816zd {

    /* JADX INFO: renamed from: a */
    private final Context f26817a;

    /* JADX INFO: renamed from: b */
    private String f26818b;

    /* JADX INFO: renamed from: com.beizi.fusion.vk$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnectionC6204fk.a {
        public a() {
        }

        @Override // com.beizi.fusion.ServiceConnectionC6204fk.a
        /* JADX INFO: renamed from: a */
        public String mo19444a(IBinder iBinder) throws RemoteException {
            try {
                return C6666vk.this.m25031a(iBinder);
            } catch (RemoteException e) {
                throw e;
            } catch (C6665vj e2) {
                throw e2;
            } catch (Exception e3) {
                throw new C6665vj(e3);
            }
        }
    }

    public C6666vk(Context context) {
        if (context instanceof Application) {
            this.f26817a = context;
        } else {
            this.f26817a = context.getApplicationContext();
        }
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public boolean mo19443a() {
        Context context = this.f26817a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.heytap.openid", 0) != null;
        } catch (Exception e) {
            AbstractC6007ak.m19535a(e);
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public void mo19442a(InterfaceC6363lc interfaceC6363lc) {
        if (this.f26817a == null || interfaceC6363lc == null) {
            return;
        }
        Intent intent = new Intent("action.com.heytap.openid.OPEN_ID_SERVICE");
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        ServiceConnectionC6204fk.m21218a(this.f26817a, intent, interfaceC6363lc, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m25031a(IBinder iBinder) {
        String packageName = this.f26817a.getPackageName();
        String str = this.f26818b;
        if (str == null) {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(this.f26817a.getPackageManager().getPackageInfo(packageName, 64).signatures[0].toByteArray());
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
            }
            String string = sb.toString();
            this.f26818b = string;
            return m25032a(iBinder, packageName, string);
        }
        return m25032a(iBinder, packageName, str);
    }

    /* JADX INFO: renamed from: a */
    private String m25032a(IBinder iBinder, String str, String str2) {
        IOpenID iOpenIDAsInterface = IOpenID.Stub.asInterface(iBinder);
        if (iOpenIDAsInterface != null) {
            return iOpenIDAsInterface.getSerID(str, str2, "OUID");
        }
        throw new C6665vj("IOpenID is null");
    }
}
