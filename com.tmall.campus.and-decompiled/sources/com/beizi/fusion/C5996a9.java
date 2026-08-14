package com.beizi.fusion;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.beizi.fusion.C6135d7;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.beizi.fusion.a9 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C5996a9 {

    /* JADX INFO: renamed from: a */
    private Context f22778a;

    /* JADX INFO: renamed from: b */
    public final LinkedBlockingQueue f22779b = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: c */
    ServiceConnection f22780c = new a();

    /* JADX INFO: renamed from: com.beizi.fusion.a9$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C5996a9.this.f22779b.put(iBinder);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public C5996a9(Context context) {
        this.f22778a = context;
    }

    /* JADX INFO: renamed from: a */
    public void m19476a(C6135d7.b bVar) {
        try {
            this.f22778a.getPackageManager().getPackageInfo("com.huawei.hwid", 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        try {
            if (this.f22778a.bindService(intent, this.f22780c, 1)) {
                try {
                    C6081b9 c6081b9 = new C6081b9((IBinder) this.f22779b.take());
                    String strM20126c = c6081b9.m20126c();
                    c6081b9.m20125b();
                    if (bVar != null) {
                        bVar.mo20677a(strM20126c);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        } finally {
            this.f22778a.unbindService(this.f22780c);
        }
    }
}
