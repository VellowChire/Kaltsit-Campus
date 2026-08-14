package p007cj.mobile.p013jt.common.oaid.helper;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import p007cj.mobile.p013jt.common.oaid.interfaces.C2248k;
import p007cj.mobile.p013jt.common.utils.C2353v0;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.helper.u */
/* JADX INFO: loaded from: classes.dex */
public final class C2210u {

    /* JADX INFO: renamed from: a */
    public final Context f3124a;

    /* JADX INFO: renamed from: b */
    public final String f3125b = "com.mdid.msa";

    /* JADX INFO: renamed from: c */
    public volatile boolean f3126c = false;

    /* JADX INFO: renamed from: d */
    public final LinkedBlockingQueue f3127d = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: e */
    public final ServiceConnectionC2209t f3128e = new ServiceConnectionC2209t(this);

    public C2210u(Context context) {
        this.f3124a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m1395a(InterfaceC2193d interfaceC2193d) {
        try {
            this.f3124a.getPackageManager().getPackageInfo(this.f3125b, 0);
            String packageName = this.f3124a.getPackageName();
            Intent intent = new Intent();
            intent.setClassName(this.f3125b, "com.mdid.msa.service.MsaKlService");
            intent.setAction("com.bun.msa.action.start.service");
            intent.putExtra("com.bun.msa.param.pkgname", packageName);
            try {
                intent.putExtra("com.bun.msa.param.runinset", true);
                this.f3124a.startService(intent);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            Intent intent2 = new Intent();
            intent2.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
            intent2.setAction("com.bun.msa.action.bindto.service");
            intent2.putExtra("com.bun.msa.param.pkgname", packageName);
            try {
                boolean zBindService = this.f3124a.bindService(intent2, this.f3128e, 1);
                this.f3126c = zBindService;
                try {
                    if (!zBindService) {
                        if (interfaceC2193d != null) {
                            ((C2353v0) interfaceC2193d).m1549a(null);
                            return;
                        }
                        return;
                    }
                    try {
                        try {
                            IBinder iBinder = (IBinder) this.f3127d.poll(2000L, TimeUnit.MILLISECONDS);
                            if (iBinder != null) {
                                C2248k c2248k = new C2248k(iBinder);
                                String strM1402c = c2248k.m1402c();
                                c2248k.m1403e();
                                if (interfaceC2193d != null) {
                                    ((C2353v0) interfaceC2193d).m1549a(strM1402c);
                                }
                            } else if (interfaceC2193d != null) {
                                ((C2353v0) interfaceC2193d).m1549a(null);
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            if (interfaceC2193d != null) {
                                ((C2353v0) interfaceC2193d).m1549a(null);
                            }
                        }
                    } finally {
                    }
                    m1394a();
                } catch (Throwable th2) {
                    m1394a();
                }
            } catch (Throwable th3) {
                th3.printStackTrace();
                if (interfaceC2193d != null) {
                    ((C2353v0) interfaceC2193d).m1549a(null);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (interfaceC2193d != null) {
                ((C2353v0) interfaceC2193d).m1549a(null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1394a() {
        Context context;
        if (!this.f3126c || (context = this.f3124a) == null) {
            return;
        }
        try {
            context.unbindService(this.f3128e);
            this.f3126c = false;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
