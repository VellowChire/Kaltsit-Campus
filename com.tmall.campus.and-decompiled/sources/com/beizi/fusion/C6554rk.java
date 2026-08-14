package com.beizi.fusion;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.Signature;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.beizi.fusion.C6162e7;
import com.beizi.fusion.InterfaceC6610tk;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.beizi.fusion.rk */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6554rk {

    /* JADX INFO: renamed from: a */
    private Context f26114a;

    /* JADX INFO: renamed from: c */
    private String f26116c;

    /* JADX INFO: renamed from: d */
    InterfaceC6610tk f26117d;

    /* JADX INFO: renamed from: b */
    public String f26115b = "OUID";

    /* JADX INFO: renamed from: e */
    ServiceConnection f26118e = new a();

    /* JADX INFO: renamed from: com.beizi.fusion.rk$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C6554rk.this.f26117d = InterfaceC6610tk.a.m24667a(iBinder);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C6554rk.this.f26117d = null;
        }
    }

    public C6554rk(Context context) {
        this.f26114a = context;
    }

    /* JADX INFO: renamed from: a */
    public String m24185a(C6162e7.a aVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot run on MainThread");
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        if (this.f26114a.bindService(intent, this.f26118e, 1)) {
            try {
                SystemClock.sleep(C3774b.f5560a);
            } catch (Exception e) {
                AbstractC6556rm.m24193a(e);
            }
            if (this.f26117d != null) {
                String strM24184a = m24184a("OUID");
                if (aVar == null) {
                    return strM24184a;
                }
                aVar.mo21002a(strM24184a);
                return strM24184a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private String m24184a(String str) {
        Signature[] signatureArr;
        String packageName = this.f26114a.getPackageName();
        if (this.f26116c == null) {
            String string = null;
            try {
                signatureArr = this.f26114a.getPackageManager().getPackageInfo(packageName, 64).signatures;
            } catch (Exception e) {
                AbstractC6556rm.m24193a(e);
                signatureArr = null;
            }
            if (signatureArr != null && signatureArr.length > 0) {
                byte[] byteArray = signatureArr[0].toByteArray();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                    if (messageDigest != null) {
                        byte[] bArrDigest = messageDigest.digest(byteArray);
                        StringBuilder sb = new StringBuilder();
                        for (byte b : bArrDigest) {
                            sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                        }
                        string = sb.toString();
                    }
                } catch (Exception e2) {
                    AbstractC6556rm.m24193a(e2);
                }
            }
            this.f26116c = string;
        }
        return ((InterfaceC6610tk.a.C25941a) this.f26117d).getSerID(packageName, this.f26116c, str);
    }
}
