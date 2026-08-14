package com.anythink.odopt.p222a.p223a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.anythink.odopt.p222a.InterfaceC5547a;
import com.anythink.odopt.p222a.p223a.InterfaceC5569r;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C5568q {

    /* JADX INFO: renamed from: a */
    private static final String f20263a = "action.com.oplus.stdid.ID_SERVICE";

    /* JADX INFO: renamed from: b */
    private static final String f20264b = "com.coloros.mcs";

    /* JADX INFO: renamed from: c */
    private static final String f20265c = "com.oplus.stdid.IdentifyService";

    /* JADX INFO: renamed from: d */
    private Context f20266d;

    /* JADX INFO: renamed from: e */
    private InterfaceC5569r f20267e;

    /* JADX INFO: renamed from: f */
    private InterfaceC5547a f20268f;

    /* JADX INFO: renamed from: g */
    private String f20269g;

    /* JADX INFO: renamed from: h */
    private ServiceConnection f20270h;

    public C5568q(Context context) {
        this.f20266d = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m17124a(InterfaceC5547a interfaceC5547a) {
        this.f20268f = interfaceC5547a;
        this.f20270h = new a(this, (byte) 0);
        try {
            Intent intent = new Intent(f20263a);
            intent.setComponent(new ComponentName(f20264b, f20265c));
            if (this.f20266d.bindService(intent, this.f20270h, 1)) {
                return;
            }
            interfaceC5547a.mo17048a("Service binding failed.");
        } catch (Throwable th) {
            interfaceC5547a.mo17048a("Bind Service failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m17121a() {
        try {
            Context context = this.f20266d;
            if (context == null) {
                InterfaceC5547a interfaceC5547a = this.f20268f;
                if (interfaceC5547a != null) {
                    interfaceC5547a.mo17048a("context is null.");
                }
                return;
            }
            if (this.f20267e == null) {
                InterfaceC5547a interfaceC5547a2 = this.f20268f;
                if (interfaceC5547a2 != null) {
                    interfaceC5547a2.mo17048a("realmeOaidInterface is null.");
                }
                return;
            }
            String packageName = context.getPackageName();
            if (this.f20269g == null) {
                byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(this.f20266d.getPackageManager().getPackageInfo(packageName, 64).signatures[0].toByteArray());
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                }
                this.f20269g = sb.toString();
            }
            String strMo17125a = this.f20267e.mo17125a(packageName, this.f20269g, "OUID");
            InterfaceC5547a interfaceC5547a3 = this.f20268f;
            if (interfaceC5547a3 != null) {
                interfaceC5547a3.mo17049a(strMo17125a, false);
            }
        } catch (Throwable th) {
            try {
                InterfaceC5547a interfaceC5547a4 = this.f20268f;
                if (interfaceC5547a4 != null) {
                    interfaceC5547a4.mo17048a("realme get oaid failed: " + th.getMessage());
                }
            } finally {
                m17123b();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m17123b() {
        Context context = this.f20266d;
        if (context == null) {
            return;
        }
        try {
            context.unbindService(this.f20270h);
        } catch (Throwable unused) {
        }
        this.f20267e = null;
    }

    /* JADX INFO: renamed from: com.anythink.odopt.a.a.q$a */
    public class a implements ServiceConnection {
        private a() {
        }

        public /* synthetic */ a(C5568q c5568q, byte b) {
            this();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C5568q.this.f20267e = InterfaceC5569r.a.m17126a(iBinder);
            C5568q.m17122a(C5568q.this);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            C5568q.this.f20267e = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m17122a(C5568q c5568q) {
        try {
            Context context = c5568q.f20266d;
            if (context == null) {
                InterfaceC5547a interfaceC5547a = c5568q.f20268f;
                if (interfaceC5547a != null) {
                    interfaceC5547a.mo17048a("context is null.");
                }
                return;
            }
            if (c5568q.f20267e == null) {
                InterfaceC5547a interfaceC5547a2 = c5568q.f20268f;
                if (interfaceC5547a2 != null) {
                    interfaceC5547a2.mo17048a("realmeOaidInterface is null.");
                }
                return;
            }
            String packageName = context.getPackageName();
            if (c5568q.f20269g == null) {
                byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(c5568q.f20266d.getPackageManager().getPackageInfo(packageName, 64).signatures[0].toByteArray());
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                }
                c5568q.f20269g = sb.toString();
            }
            String strMo17125a = c5568q.f20267e.mo17125a(packageName, c5568q.f20269g, "OUID");
            InterfaceC5547a interfaceC5547a3 = c5568q.f20268f;
            if (interfaceC5547a3 != null) {
                interfaceC5547a3.mo17049a(strMo17125a, false);
            }
        } catch (Throwable th) {
            try {
                InterfaceC5547a interfaceC5547a4 = c5568q.f20268f;
                if (interfaceC5547a4 != null) {
                    interfaceC5547a4.mo17048a("realme get oaid failed: " + th.getMessage());
                }
            } finally {
                c5568q.m17123b();
            }
        }
    }
}
