package com.beizi.fusion;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.beizi.fusion.C6162e7;

/* JADX INFO: renamed from: com.beizi.fusion.xg */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6763xg {

    /* JADX INFO: renamed from: a */
    private Context f27580a;

    /* JADX INFO: renamed from: b */
    InterfaceC6117ch f27581b;

    /* JADX INFO: renamed from: c */
    ServiceConnection f27582c = new a();

    /* JADX INFO: renamed from: com.beizi.fusion.xg$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C6763xg.this.f27581b = new C6004ah(iBinder);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public C6763xg(Context context) {
        this.f27580a = context;
    }

    /* JADX INFO: renamed from: a */
    public void m25724a(C6162e7.a aVar) {
        InterfaceC6117ch interfaceC6117ch;
        this.f27580a.getPackageName();
        Intent intent = new Intent();
        intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
        if (!this.f27580a.bindService(intent, this.f27582c, 1) || (interfaceC6117ch = this.f27581b) == null) {
            return;
        }
        String strMo19521a = interfaceC6117ch.mo19521a();
        if (aVar != null) {
            aVar.mo21002a(strMo19521a);
        }
    }
}
