package com.beizi.fusion;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.beizi.fusion.C6135d7;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.beizi.fusion.w0 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6674w0 {

    /* JADX INFO: renamed from: a */
    private Context f26906a;

    /* JADX INFO: renamed from: b */
    public final LinkedBlockingQueue f26907b = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: c */
    ServiceConnection f26908c = new a();

    /* JADX INFO: renamed from: com.beizi.fusion.w0$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C6674w0.this.f26907b.put(iBinder);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public C6674w0(Context context) {
        this.f26906a = context;
    }

    /* JADX INFO: renamed from: a */
    public void m25127a(C6135d7.b bVar) {
        try {
            this.f26906a.getPackageManager().getPackageInfo("com.asus.msa.SupplementaryDID", 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Intent intent = new Intent();
        intent.setAction("com.asus.msa.action.ACCESS_DID");
        intent.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
        if (this.f26906a.bindService(intent, this.f26908c, 1)) {
            try {
                String strM25608b = new C6747x0((IBinder) this.f26907b.take()).m25608b();
                if (bVar != null) {
                    bVar.mo20677a(strM25608b);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
