package com.beizi.fusion;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.beizi.fusion.C6162e7;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.beizi.fusion.sq */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6588sq {

    /* JADX INFO: renamed from: a */
    Context f26411a;

    /* JADX INFO: renamed from: b */
    String f26412b = "com.mdid.msa";

    /* JADX INFO: renamed from: c */
    public final LinkedBlockingQueue f26413c = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: d */
    ServiceConnection f26414d = new a();

    /* JADX INFO: renamed from: com.beizi.fusion.sq$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C6588sq.this.f26413c.put(iBinder);
            } catch (Exception e) {
                AbstractC6556rm.m24193a(e);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public C6588sq(Context context) {
        this.f26411a = context;
    }

    /* JADX INFO: renamed from: a */
    private int m24540a() {
        try {
            this.f26411a.getPackageManager().getPackageInfo(this.f26412b, 0);
            return 1;
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24541a(String str) {
        m24540a();
        Intent intent = new Intent();
        intent.setClassName(this.f26412b, "com.mdid.msa.service.MsaKlService");
        intent.setAction("com.bun.msa.action.start.service");
        intent.putExtra("com.bun.msa.param.pkgname", str);
        try {
            intent.putExtra("com.bun.msa.param.runinset", true);
            this.f26411a.startService(intent);
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24542a(C6162e7.a aVar) {
        try {
            this.f26411a.getPackageManager().getPackageInfo(this.f26412b, 0);
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
        }
        String packageName = this.f26411a.getPackageName();
        m24541a(packageName);
        Intent intent = new Intent();
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent.setAction("com.bun.msa.action.bindto.service");
        intent.putExtra("com.bun.msa.param.pkgname", packageName);
        if (this.f26411a.bindService(intent, this.f26414d, 1)) {
            try {
                String oaid = new C6672vq((IBinder) this.f26413c.take()).getOAID();
                if (aVar != null) {
                    aVar.mo21002a(oaid);
                }
                this.f26411a.unbindService(this.f26414d);
            } catch (Exception e2) {
                AbstractC6556rm.m24193a(e2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
