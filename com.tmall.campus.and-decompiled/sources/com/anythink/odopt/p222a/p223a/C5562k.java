package com.anythink.odopt.p222a.p223a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import com.anythink.core.common.p202v.C5175af;
import com.anythink.odopt.p222a.InterfaceC5547a;
import com.anythink.odopt.p222a.p223a.InterfaceC5560i;
import com.anythink.odopt.p222a.p223a.InterfaceC5561j;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.k */
/* JADX INFO: loaded from: classes2.dex */
public class C5562k {

    /* JADX INFO: renamed from: a */
    private static final String f20237a = "k";

    /* JADX INFO: renamed from: b */
    private Context f20238b;

    /* JADX INFO: renamed from: c */
    private ServiceConnection f20239c;

    /* JADX INFO: renamed from: d */
    private InterfaceC5561j f20240d;

    /* JADX INFO: renamed from: e */
    private InterfaceC5547a f20241e;

    public C5562k(Context context) {
        this.f20238b = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m17101a(InterfaceC5547a interfaceC5547a) {
        InterfaceC5547a interfaceC5547a2;
        byte b2 = 0;
        try {
            if (this.f20238b != null) {
                String str = (String) Class.forName(C5175af.m14327b("frp1klkrqru1dgv1lghqwlilhu1DgyhuwlvlqjLgFolhqw'Lqir")).getDeclaredField("id").get(Class.forName(C5175af.m14327b("frp1klkrqru1dgv1lghqwlilhu1DgyhuwlvlqjLgFolhqw")).getMethod(C5175af.m14327b("jhwDgyhuwlvlqjLgLqir"), Context.class).invoke(null, this.f20238b.getApplicationContext()));
                if (!TextUtils.isEmpty(str)) {
                    interfaceC5547a.mo17049a(str, false);
                    return;
                }
            }
        } catch (Throwable unused) {
        }
        this.f20241e = interfaceC5547a;
        if (this.f20238b == null) {
            return;
        }
        this.f20239c = new b(this, b2);
        try {
            Intent intent = new Intent("com.hihonor.id.HnOaIdService");
            intent.setPackage("com.hihonor.id");
            if (this.f20238b.bindService(intent, this.f20239c, 1) || (interfaceC5547a2 = this.f20241e) == null) {
                return;
            }
            interfaceC5547a2.mo17048a("Service binding failed.");
        } catch (Throwable th) {
            InterfaceC5547a interfaceC5547a3 = this.f20241e;
            if (interfaceC5547a3 != null) {
                interfaceC5547a3.mo17048a(th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m17097a() {
        InterfaceC5547a interfaceC5547a;
        if (this.f20238b == null) {
            return;
        }
        this.f20239c = new b(this, (byte) 0);
        try {
            Intent intent = new Intent("com.hihonor.id.HnOaIdService");
            intent.setPackage("com.hihonor.id");
            if (this.f20238b.bindService(intent, this.f20239c, 1) || (interfaceC5547a = this.f20241e) == null) {
                return;
            }
            interfaceC5547a.mo17048a("Service binding failed.");
        } catch (Throwable th) {
            InterfaceC5547a interfaceC5547a2 = this.f20241e;
            if (interfaceC5547a2 != null) {
                interfaceC5547a2.mo17048a(th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m17099b() {
        ServiceConnection serviceConnection;
        Context context = this.f20238b;
        if (context == null || (serviceConnection = this.f20239c) == null) {
            return;
        }
        try {
            context.unbindService(serviceConnection);
        } catch (Throwable unused) {
        }
        this.f20240d = null;
        this.f20238b = null;
        this.f20241e = null;
    }

    /* JADX INFO: renamed from: com.anythink.odopt.a.a.k$b */
    public final class b implements ServiceConnection {
        private b() {
        }

        public /* synthetic */ b(C5562k c5562k, byte b) {
            this();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C5562k.this.f20240d = InterfaceC5561j.a.m17094a(iBinder);
                if (C5562k.this.f20240d != null) {
                    C5562k.this.f20240d.mo17092a(new a(C5562k.this, (byte) 0));
                }
            } finally {
                try {
                } finally {
                }
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            C5562k.this.f20240d = null;
        }
    }

    /* JADX INFO: renamed from: com.anythink.odopt.a.a.k$a */
    public final class a extends InterfaceC5560i.a {
        @Override // com.anythink.odopt.p222a.p223a.InterfaceC5560i
        /* JADX INFO: renamed from: a */
        public final void mo17088a(int i, long j, boolean z, float f, double d, String str) {
        }

        public /* synthetic */ a(C5562k c5562k, byte b) {
            this();
        }

        private a() {
        }

        @Override // com.anythink.odopt.p222a.p223a.InterfaceC5560i
        /* JADX INFO: renamed from: a */
        public final void mo17089a(int i, Bundle bundle) {
            if (i != 0 || bundle == null) {
                return;
            }
            String string = bundle.getString("oa_id_flag");
            if (C5562k.this.f20241e != null) {
                if (!TextUtils.isEmpty(string)) {
                    C5562k.this.f20241e.mo17049a(string, false);
                } else {
                    C5562k.this.f20241e.mo17048a("oaid is empty.");
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m17100c(C5562k c5562k) {
        ServiceConnection serviceConnection;
        Context context = c5562k.f20238b;
        if (context == null || (serviceConnection = c5562k.f20239c) == null) {
            return;
        }
        try {
            context.unbindService(serviceConnection);
        } catch (Throwable unused) {
        }
        c5562k.f20240d = null;
        c5562k.f20238b = null;
        c5562k.f20241e = null;
    }
}
