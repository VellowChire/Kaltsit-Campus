package com.smartdigimkt.p1369n;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;

/* JADX INFO: renamed from: com.smartdigimkt.n.y */
/* JADX INFO: loaded from: classes6.dex */
public final class ServiceConnectionC18297y implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18298z f67867a;

    public ServiceConnectionC18297y(C18298z c18298z) {
        this.f67867a = c18298z;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC18265c0 c18261a0;
        Context context;
        ServiceConnectionC18297y serviceConnectionC18297y;
        Context context2;
        C18298z c18298z = this.f67867a;
        int i = AbstractBinderC18263b0.f67821a;
        if (iBinder == null) {
            c18261a0 = null;
        } else {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
                c18261a0 = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC18265c0)) ? new C18261a0(iBinder) : (InterfaceC18265c0) iInterfaceQueryLocalInterface;
            } catch (Throwable unused) {
                c18261a0 = null;
            }
        }
        c18298z.f67870c = c18261a0;
        C18298z c18298z2 = this.f67867a;
        c18298z2.getClass();
        try {
            try {
            } catch (Throwable th) {
                try {
                    c18298z2.m77333a("", "get oaid failed: " + th.getMessage());
                    if (context == null) {
                        return;
                    } else {
                        serviceConnectionC18297y = c18298z2.f67871d;
                    }
                } finally {
                    context = c18298z2.f67868a;
                    if (context != null) {
                        try {
                            context.unbindService(c18298z2.f67871d);
                        } catch (Throwable unused2) {
                        }
                    }
                }
            }
            if (c18298z2.f67870c != null) {
                String strM77332a = c18298z2.m77332a();
                if (TextUtils.isEmpty(strM77332a)) {
                    try {
                        SystemClock.sleep(C3774b.f5560a);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    c18298z2.m77333a(c18298z2.m77332a(), "");
                } else {
                    c18298z2.m77333a(strM77332a, "");
                    context2 = c18298z2.f67868a;
                    if (context2 == null) {
                        return;
                    } else {
                        serviceConnectionC18297y = c18298z2.f67871d;
                    }
                }
                context2.unbindService(serviceConnectionC18297y);
            }
            c18298z2.m77333a("", "get oaid failed: oppoOaidInterface is null.");
            context2 = c18298z2.f67868a;
            if (context2 != null) {
                serviceConnectionC18297y = c18298z2.f67871d;
                context2.unbindService(serviceConnectionC18297y);
            }
        } catch (Throwable unused3) {
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f67867a.f67870c = null;
    }
}
