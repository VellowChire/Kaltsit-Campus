package com.beizi.fusion;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.beizi.fusion.C6135d7;

/* JADX INFO: renamed from: com.beizi.fusion.um */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6640um {

    /* JADX INFO: renamed from: a */
    private Context f26633a;

    /* JADX INFO: renamed from: com.beizi.fusion.um$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        private C6135d7.b f26634a;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            String strM25049b = new C6668vm(iBinder).m25049b();
            C6135d7.b bVar = this.f26634a;
            if (bVar != null) {
                bVar.mo20677a(strM25049b);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        private b(C6135d7.b bVar) {
            this.f26634a = bVar;
        }
    }

    public C6640um(Context context) {
        this.f26633a = context;
    }

    /* JADX INFO: renamed from: a */
    public void m24780a(C6135d7.b bVar) {
        try {
            this.f26633a.getPackageManager().getPackageInfo("com.samsung.android.deviceidservice", 0);
            Intent intent = new Intent();
            intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
            this.f26633a.bindService(intent, new b(bVar), 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
