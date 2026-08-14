package p007cj.mobile.p013jt.common.oaid.helper;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;
import p007cj.mobile.p013jt.common.oaid.interfaces.C2239b;
import p007cj.mobile.p013jt.common.utils.C2353v0;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.helper.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2196g {

    /* JADX INFO: renamed from: a */
    public final Context f3094a;

    /* JADX INFO: renamed from: b */
    public final LinkedBlockingQueue f3095b = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: c */
    public final ServiceConnectionC2195f f3096c = new ServiceConnectionC2195f(this);

    public C2196g(Context context) {
        this.f3094a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m1386a(InterfaceC2193d interfaceC2193d) {
        Context context;
        ServiceConnectionC2195f serviceConnectionC2195f;
        try {
            this.f3094a.getPackageManager().getPackageInfo("com.huawei.hwid", 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        try {
            try {
                if (this.f3094a.bindService(intent, this.f3096c, 1)) {
                    try {
                        String strM1400p = new C2239b((IBinder) this.f3095b.take(), this.f3094a).m1400p();
                        m1387a();
                        if (interfaceC2193d != null) {
                            ((C2353v0) interfaceC2193d).m1549a(strM1400p);
                        }
                        context = this.f3094a;
                        serviceConnectionC2195f = this.f3096c;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        context = this.f3094a;
                        serviceConnectionC2195f = this.f3096c;
                    }
                    context.unbindService(serviceConnectionC2195f);
                }
            } catch (Throwable th) {
                try {
                    this.f3094a.unbindService(this.f3096c);
                } catch (Exception unused) {
                }
                throw th;
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1387a() {
        try {
            this.f3094a.getPackageManager().getPackageInfo("com.huawei.hwid", 0);
            new Intent("com.uodis.opendevice.OPENIDS_SERVICE").setPackage("com.huawei.hwid");
            return !r2.queryIntentServices(r3, 0).isEmpty();
        } catch (Exception unused) {
            return false;
        }
    }
}
