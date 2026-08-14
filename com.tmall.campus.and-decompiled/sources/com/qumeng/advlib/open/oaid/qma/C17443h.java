package com.qumeng.advlib.open.oaid.qma;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.qumeng.advlib.open.oaid.InterfaceC17429a;
import com.qumeng.advlib.open.oaid.InterfaceC17430b;
import com.qumeng.advlib.open.oaid.OAIDException;
import com.qumeng.advlib.open.oaid.p1277qm.qmb.p1281qm.p1282qm.InterfaceC17434a;
import com.qumeng.advlib.open.oaid.qma.ServiceConnectionC17441f;

/* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qma.h */
/* JADX INFO: loaded from: classes6.dex */
class C17443h implements InterfaceC17430b {

    /* JADX INFO: renamed from: a */
    private final Context f64968a;

    /* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qma.h$a */
    public class a implements ServiceConnectionC17441f.a {
        public a() {
        }

        @Override // com.qumeng.advlib.open.oaid.qma.ServiceConnectionC17441f.a
        /* JADX INFO: renamed from: a */
        public String mo76451a(IBinder iBinder) throws RemoteException, OAIDException {
            InterfaceC17434a interfaceC17434aM76442a = InterfaceC17434a.b.m76442a(iBinder);
            if (interfaceC17434aM76442a != null) {
                return interfaceC17434aM76442a.mo76439a();
            }
            throw new OAIDException("IDeviceIdService is null");
        }
    }

    public C17443h(Context context) {
        this.f64968a = context;
    }

    @Override // com.qumeng.advlib.open.oaid.InterfaceC17430b
    /* JADX INFO: renamed from: a */
    public boolean mo76412a() {
        Context context = this.f64968a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.samsung.android.deviceidservice", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.qumeng.advlib.open.oaid.InterfaceC17430b
    /* JADX INFO: renamed from: a */
    public void mo76411a(InterfaceC17429a interfaceC17429a) {
        if (this.f64968a == null || interfaceC17429a == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        ServiceConnectionC17441f.m76456a(this.f64968a, intent, interfaceC17429a, new a());
    }
}
