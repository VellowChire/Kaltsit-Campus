package com.beizi.fusion;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.beizi.fusion.C6162e7;

/* JADX INFO: renamed from: com.beizi.fusion.tm */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6612tm {

    /* JADX INFO: renamed from: a */
    private Context f26517a;

    /* JADX INFO: renamed from: com.beizi.fusion.tm$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        private C6162e7.a f26518a;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            String strM25490b = new C6741wm(iBinder).m25490b();
            C6162e7.a aVar = this.f26518a;
            if (aVar != null) {
                aVar.mo21002a(strM25490b);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        private b(C6162e7.a aVar) {
            this.f26518a = aVar;
        }
    }

    public C6612tm(Context context) {
        this.f26517a = context;
    }

    /* JADX INFO: renamed from: a */
    public void m24668a(C6162e7.a aVar) {
        try {
            this.f26517a.getPackageManager().getPackageInfo("com.samsung.android.deviceidservice", 0);
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
        }
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        this.f26517a.bindService(intent, new b(aVar), 1);
    }
}
