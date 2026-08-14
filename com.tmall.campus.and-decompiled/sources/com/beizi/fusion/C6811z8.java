package com.beizi.fusion;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.beizi.fusion.C6162e7;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.beizi.fusion.z8 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6811z8 {

    /* JADX INFO: renamed from: a */
    private Context f27970a;

    /* JADX INFO: renamed from: b */
    public final LinkedBlockingQueue f27971b = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: c */
    ServiceConnection f27972c = new a();

    /* JADX INFO: renamed from: com.beizi.fusion.z8$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C6811z8.this.f27971b.put(iBinder);
            } catch (Exception e) {
                AbstractC6556rm.m24193a(e);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public C6811z8(Context context) {
        this.f27970a = context;
    }

    /* JADX INFO: renamed from: a */
    public void m26301a(C6162e7.a aVar) {
        try {
            this.f27970a.getPackageManager().getPackageInfo("com.huawei.hwid", 0);
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
        }
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        try {
            if (this.f27970a.bindService(intent, this.f27972c, 1)) {
                try {
                    C6109c9 c6109c9 = new C6109c9((IBinder) this.f27971b.take());
                    String strM20435c = c6109c9.m20435c();
                    c6109c9.m20434b();
                    if (aVar != null) {
                        aVar.mo21002a(strM20435c);
                    }
                } catch (Exception e2) {
                    AbstractC6556rm.m24193a(e2);
                }
            }
        } finally {
            this.f27970a.unbindService(this.f27972c);
        }
    }
}
