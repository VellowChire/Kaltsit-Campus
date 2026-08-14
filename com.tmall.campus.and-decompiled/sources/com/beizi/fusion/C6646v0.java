package com.beizi.fusion;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.beizi.fusion.C6162e7;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.beizi.fusion.v0 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6646v0 {

    /* JADX INFO: renamed from: b */
    private Context f26704b;

    /* JADX INFO: renamed from: a */
    private final String f26703a = "ASUSDeviceIDHelper";

    /* JADX INFO: renamed from: c */
    public final LinkedBlockingQueue f26705c = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: d */
    ServiceConnection f26706d = new a();

    /* JADX INFO: renamed from: com.beizi.fusion.v0$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C6646v0.this.f26705c.put(iBinder);
            } catch (Exception e) {
                AbstractC6556rm.m24193a(e);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public C6646v0(Context context) {
        this.f26704b = context;
    }

    /* JADX INFO: renamed from: a */
    public void m24860a(C6162e7.a aVar) {
        try {
            this.f26704b.getPackageManager().getPackageInfo("com.asus.msa.SupplementaryDID", 0);
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
        }
        Intent intent = new Intent();
        intent.setAction("com.asus.msa.action.ACCESS_DID");
        intent.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
        if (this.f26704b.bindService(intent, this.f26706d, 1)) {
            try {
                String strM25770b = new C6775y0((IBinder) this.f26705c.take()).m25770b();
                if (aVar != null) {
                    aVar.mo21002a(strM25770b);
                }
            } catch (Exception e2) {
                AbstractC6556rm.m24193a(e2);
            }
        }
    }
}
