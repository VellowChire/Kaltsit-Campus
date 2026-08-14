package com.beizi.fusion;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.beizi.fusion.C6135d7;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.beizi.fusion.tq */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6616tq {

    /* JADX INFO: renamed from: a */
    Context f26528a;

    /* JADX INFO: renamed from: b */
    String f26529b = "com.mdid.msa";

    /* JADX INFO: renamed from: c */
    public final LinkedBlockingQueue f26530c = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: d */
    ServiceConnection f26531d = new a();

    /* JADX INFO: renamed from: com.beizi.fusion.tq$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C6616tq.this.f26530c.put(iBinder);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public C6616tq(Context context) {
        this.f26528a = context;
    }

    /* JADX INFO: renamed from: a */
    private int m24680a() {
        try {
            this.f26528a.getPackageManager().getPackageInfo(this.f26529b, 0);
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24681a(String str) {
        m24680a();
        Intent intent = new Intent();
        intent.setClassName(this.f26529b, "com.mdid.msa.service.MsaKlService");
        intent.setAction("com.bun.msa.action.start.service");
        intent.putExtra("com.bun.msa.param.pkgname", str);
        try {
            intent.putExtra("com.bun.msa.param.runinset", true);
            this.f26528a.startService(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24682a(C6135d7.b bVar) {
        try {
            this.f26528a.getPackageManager().getPackageInfo(this.f26529b, 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
        String packageName = this.f26528a.getPackageName();
        m24681a(packageName);
        Intent intent = new Intent();
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent.setAction("com.bun.msa.action.bindto.service");
        intent.putExtra("com.bun.msa.param.pkgname", packageName);
        if (this.f26528a.bindService(intent, this.f26531d, 1)) {
            try {
                String oaid = new C6644uq((IBinder) this.f26530c.take()).getOAID();
                if (bVar != null) {
                    bVar.mo20677a(oaid);
                }
                this.f26528a.unbindService(this.f26531d);
            } catch (Exception e2) {
                e2.printStackTrace();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
