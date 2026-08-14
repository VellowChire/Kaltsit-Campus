package com.beizi.fusion;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.beizi.fusion.C6135d7;

/* JADX INFO: renamed from: com.beizi.fusion.yg */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6791yg {

    /* JADX INFO: renamed from: a */
    private Context f27816a;

    /* JADX INFO: renamed from: b */
    InterfaceC6089bh f27817b;

    /* JADX INFO: renamed from: c */
    ServiceConnection f27818c = new a();

    /* JADX INFO: renamed from: com.beizi.fusion.yg$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C6791yg.this.f27817b = new C6819zg(iBinder);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public C6791yg(Context context) {
        this.f27816a = context;
    }

    /* JADX INFO: renamed from: a */
    public void m26161a(C6135d7.b bVar) {
        InterfaceC6089bh interfaceC6089bh;
        this.f27816a.getPackageName();
        Intent intent = new Intent();
        intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
        if (!this.f27816a.bindService(intent, this.f27818c, 1) || (interfaceC6089bh = this.f27817b) == null) {
            return;
        }
        String strMo20143a = interfaceC6089bh.mo20143a();
        if (bVar != null) {
            bVar.mo20677a(strMo20143a);
        }
    }
}
