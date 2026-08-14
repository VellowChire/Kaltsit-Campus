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
import com.beizi.fusion.InterfaceC6471ok;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.beizi.fusion.mk */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6399mk {

    /* JADX INFO: renamed from: a */
    private Context f25227a;

    /* JADX INFO: renamed from: c */
    private String f25229c;

    /* JADX INFO: renamed from: d */
    InterfaceC6471ok f25230d;

    /* JADX INFO: renamed from: b */
    public String f25228b = "OUID";

    /* JADX INFO: renamed from: e */
    ServiceConnection f25231e = new a();

    /* JADX INFO: renamed from: com.beizi.fusion.mk$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C6399mk.this.f25230d = InterfaceC6471ok.a.m23533a(iBinder);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C6399mk.this.f25230d = null;
        }
    }

    public C6399mk(Context context) {
        this.f25227a = context;
    }

    /* JADX INFO: renamed from: a */
    public String m23029a(C6162e7.a aVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot run on MainThread");
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        if (this.f25227a.bindService(intent, this.f25231e, 1)) {
            try {
                SystemClock.sleep(C3774b.f5560a);
            } catch (Exception e) {
                AbstractC6556rm.m24193a(e);
            }
            if (this.f25230d != null) {
                String strM23028a = m23028a("OUID");
                if (aVar == null) {
                    return strM23028a;
                }
                aVar.mo21002a(strM23028a);
                return strM23028a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private String m23028a(String str) {
        Signature[] signatureArr;
        String packageName = this.f25227a.getPackageName();
        if (this.f25229c == null) {
            String string = null;
            try {
                signatureArr = this.f25227a.getPackageManager().getPackageInfo(packageName, 64).signatures;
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
            this.f25229c = string;
        }
        return ((InterfaceC6471ok.a.C25937a) this.f25230d).getSerID(packageName, this.f25229c, str);
    }
}
