package com.anythink.odopt.p222a.p223a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.anythink.odopt.p222a.InterfaceC5547a;
import com.anythink.odopt.p222a.p223a.InterfaceC5558g;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C5559h {

    /* JADX INFO: renamed from: a */
    private static final String f20225a = "OaidAidlUtil";

    /* JADX INFO: renamed from: b */
    private static final String f20226b = "com.huawei.hwid";

    /* JADX INFO: renamed from: c */
    private static final String f20227c = "com.uodis.opendevice.OPENIDS_SERVICE";

    /* JADX INFO: renamed from: d */
    private Context f20228d;

    /* JADX INFO: renamed from: e */
    private ServiceConnection f20229e;

    /* JADX INFO: renamed from: f */
    private InterfaceC5558g f20230f;

    /* JADX INFO: renamed from: g */
    private InterfaceC5547a f20231g;

    public C5559h(Context context) {
        this.f20228d = context;
    }

    /* JADX INFO: renamed from: a */
    private void m17083a() {
        InterfaceC5547a interfaceC5547a;
        if (this.f20228d == null) {
            InterfaceC5547a interfaceC5547a2 = this.f20231g;
            if (interfaceC5547a2 != null) {
                interfaceC5547a2.mo17048a("mContext is null.");
                return;
            }
            return;
        }
        this.f20229e = new a(this, (byte) 0);
        Intent intent = new Intent(f20227c);
        intent.setPackage("com.huawei.hwid");
        if (this.f20228d.bindService(intent, this.f20229e, 1) || (interfaceC5547a = this.f20231g) == null) {
            return;
        }
        interfaceC5547a.mo17048a("Service binding failed.");
    }

    /* JADX INFO: renamed from: b */
    private void m17085b() {
        ServiceConnection serviceConnection;
        Context context = this.f20228d;
        if (context == null || (serviceConnection = this.f20229e) == null) {
            return;
        }
        try {
            context.unbindService(serviceConnection);
        } catch (Throwable unused) {
        }
        this.f20230f = null;
        this.f20228d = null;
        this.f20231g = null;
    }

    /* JADX INFO: renamed from: a */
    public final void m17087a(InterfaceC5547a interfaceC5547a) {
        InterfaceC5547a interfaceC5547a2;
        this.f20231g = interfaceC5547a;
        if (this.f20228d == null) {
            if (interfaceC5547a != null) {
                interfaceC5547a.mo17048a("mContext is null.");
                return;
            }
            return;
        }
        this.f20229e = new a(this, (byte) 0);
        Intent intent = new Intent(f20227c);
        intent.setPackage("com.huawei.hwid");
        if (this.f20228d.bindService(intent, this.f20229e, 1) || (interfaceC5547a2 = this.f20231g) == null) {
            return;
        }
        interfaceC5547a2.mo17048a("Service binding failed.");
    }

    /* JADX INFO: renamed from: com.anythink.odopt.a.a.h$a */
    public final class a implements ServiceConnection {
        public /* synthetic */ a(C5559h c5559h, byte b) {
            this();
        }

        private a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C5559h.this.f20230f = InterfaceC5558g.a.m17079a(iBinder);
            try {
                if (C5559h.this.f20230f != null) {
                    try {
                        if (C5559h.this.f20231g != null) {
                            C5559h.this.f20231g.mo17049a(C5559h.this.f20230f.mo17077a(), C5559h.this.f20230f.mo17078b());
                        }
                    } catch (RemoteException e) {
                        if (C5559h.this.f20231g != null) {
                            C5559h.this.f20231g.mo17048a(e.getMessage());
                        }
                    } catch (Exception e2) {
                        if (C5559h.this.f20231g != null) {
                            C5559h.this.f20231g.mo17048a(e2.getMessage());
                        }
                    }
                }
            } finally {
                C5559h.m17086c(C5559h.this);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            C5559h.this.f20230f = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m17086c(C5559h c5559h) {
        ServiceConnection serviceConnection;
        Context context = c5559h.f20228d;
        if (context == null || (serviceConnection = c5559h.f20229e) == null) {
            return;
        }
        try {
            context.unbindService(serviceConnection);
        } catch (Throwable unused) {
        }
        c5559h.f20230f = null;
        c5559h.f20228d = null;
        c5559h.f20231g = null;
    }
}
