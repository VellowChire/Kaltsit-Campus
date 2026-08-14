package com.smartdigimkt.p1369n;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.smartdigimkt.p1363m.InterfaceC18194a;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.smartdigimkt.n.d0 */
/* JADX INFO: loaded from: classes6.dex */
public final class ServiceConnectionC18267d0 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18269e0 f67826a;

    public ServiceConnectionC18267d0(C18269e0 c18269e0) {
        this.f67826a = c18269e0;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC18275h0 c18271f0;
        C18269e0 c18269e0 = this.f67826a;
        int i = AbstractBinderC18273g0.f67835a;
        if (iBinder == null) {
            c18271f0 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.oplus.stdid.IStdID");
            c18271f0 = iInterfaceQueryLocalInterface instanceof InterfaceC18275h0 ? (InterfaceC18275h0) iInterfaceQueryLocalInterface : new C18271f0(iBinder);
        }
        c18269e0.f67829b = c18271f0;
        C18269e0 c18269e02 = this.f67826a;
        c18269e02.getClass();
        try {
            Context context = c18269e02.f67828a;
            if (context == null) {
                InterfaceC18194a interfaceC18194a = c18269e02.f67830c;
                if (interfaceC18194a != null) {
                    interfaceC18194a.mo77269a("context is null.");
                }
            } else if (c18269e02.f67829b == null) {
                InterfaceC18194a interfaceC18194a2 = c18269e02.f67830c;
                if (interfaceC18194a2 != null) {
                    interfaceC18194a2.mo77269a("realmeOaidInterface is null.");
                }
            } else {
                String packageName = context.getPackageName();
                if (c18269e02.f67831d == null) {
                    byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(c18269e02.f67828a.getPackageManager().getPackageInfo(packageName, 64).signatures[0].toByteArray());
                    StringBuilder sb = new StringBuilder();
                    for (byte b : bArrDigest) {
                        sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                    }
                    c18269e02.f67831d = sb.toString();
                }
                String strM77318a = ((C18271f0) c18269e02.f67829b).m77318a(packageName, c18269e02.f67831d);
                InterfaceC18194a interfaceC18194a3 = c18269e02.f67830c;
                if (interfaceC18194a3 != null) {
                    interfaceC18194a3.mo77270a(strM77318a, false);
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f67826a.f67829b = null;
    }
}
