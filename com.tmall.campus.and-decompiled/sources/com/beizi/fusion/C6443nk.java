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
import com.beizi.fusion.C6135d7;
import com.beizi.fusion.InterfaceC6499pk;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.beizi.fusion.nk */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6443nk {

    /* JADX INFO: renamed from: a */
    private Context f25458a;

    /* JADX INFO: renamed from: c */
    private String f25460c;

    /* JADX INFO: renamed from: d */
    InterfaceC6499pk f25461d;

    /* JADX INFO: renamed from: b */
    public String f25459b = "OUID";

    /* JADX INFO: renamed from: e */
    ServiceConnection f25462e = new a();

    /* JADX INFO: renamed from: com.beizi.fusion.nk$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C6443nk.this.f25461d = InterfaceC6499pk.a.m23797a(iBinder);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C6443nk.this.f25461d = null;
        }
    }

    public C6443nk(Context context) {
        this.f25458a = context;
    }

    /* JADX INFO: renamed from: a */
    public String m23371a(C6135d7.b bVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot run on MainThread");
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        if (this.f25458a.bindService(intent, this.f25462e, 1)) {
            try {
                SystemClock.sleep(C3774b.f5560a);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (this.f25461d != null) {
                String strM23370a = m23370a("OUID");
                if (bVar == null) {
                    return strM23370a;
                }
                bVar.mo20677a(strM23370a);
                return strM23370a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private String m23370a(String str) {
        Signature[] signatureArr;
        String packageName = this.f25458a.getPackageName();
        if (this.f25460c == null) {
            String string = null;
            try {
                signatureArr = this.f25458a.getPackageManager().getPackageInfo(packageName, 64).signatures;
            } catch (Exception e) {
                e.printStackTrace();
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
                    e2.printStackTrace();
                }
            }
            this.f25460c = string;
        }
        return ((InterfaceC6499pk.a.C25938a) this.f25461d).getSerID(packageName, this.f25460c, str);
    }
}
