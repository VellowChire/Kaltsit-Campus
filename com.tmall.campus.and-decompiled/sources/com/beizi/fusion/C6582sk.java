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
import com.beizi.fusion.InterfaceC6638uk;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.beizi.fusion.sk */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6582sk {

    /* JADX INFO: renamed from: a */
    private Context f26382a;

    /* JADX INFO: renamed from: c */
    private String f26384c;

    /* JADX INFO: renamed from: d */
    InterfaceC6638uk f26385d;

    /* JADX INFO: renamed from: b */
    public String f26383b = "OUID";

    /* JADX INFO: renamed from: e */
    ServiceConnection f26386e = new a();

    /* JADX INFO: renamed from: com.beizi.fusion.sk$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C6582sk.this.f26385d = InterfaceC6638uk.a.m24777a(iBinder);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C6582sk.this.f26385d = null;
        }
    }

    public C6582sk(Context context) {
        this.f26382a = context;
    }

    /* JADX INFO: renamed from: a */
    public String m24500a(C6135d7.b bVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot run on MainThread");
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        if (this.f26382a.bindService(intent, this.f26386e, 1)) {
            try {
                SystemClock.sleep(C3774b.f5560a);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (this.f26385d != null) {
                String strM24499a = m24499a("OUID");
                if (bVar == null) {
                    return strM24499a;
                }
                bVar.mo20677a(strM24499a);
                return strM24499a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private String m24499a(String str) {
        Signature[] signatureArr;
        String packageName = this.f26382a.getPackageName();
        if (this.f26384c == null) {
            String string = null;
            try {
                signatureArr = this.f26382a.getPackageManager().getPackageInfo(packageName, 64).signatures;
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
            this.f26384c = string;
        }
        return ((InterfaceC6638uk.a.C25943a) this.f26385d).getSerID(packageName, this.f26384c, str);
    }
}
