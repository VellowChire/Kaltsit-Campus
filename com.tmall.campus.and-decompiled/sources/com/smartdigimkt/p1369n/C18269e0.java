package com.smartdigimkt.p1369n;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.smartdigimkt.p1363m.C18195b;
import com.smartdigimkt.p1363m.InterfaceC18194a;

/* JADX INFO: renamed from: com.smartdigimkt.n.e0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18269e0 {

    /* JADX INFO: renamed from: a */
    public final Context f67828a;

    /* JADX INFO: renamed from: b */
    public InterfaceC18275h0 f67829b;

    /* JADX INFO: renamed from: c */
    public InterfaceC18194a f67830c;

    /* JADX INFO: renamed from: d */
    public String f67831d;

    /* JADX INFO: renamed from: e */
    public ServiceConnectionC18267d0 f67832e;

    public C18269e0(Context context) {
        this.f67828a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m77317a(C18195b c18195b) {
        this.f67830c = c18195b;
        this.f67832e = new ServiceConnectionC18267d0(this);
        try {
            Intent intent = new Intent("action.com.oplus.stdid.ID_SERVICE");
            intent.setComponent(new ComponentName("com.coloros.mcs", "com.oplus.stdid.IdentifyService"));
            if (this.f67828a.bindService(intent, this.f67832e, 1)) {
                return;
            }
            c18195b.mo77269a("Service binding failed.");
        } catch (Throwable th) {
            c18195b.mo77269a("Bind Service failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77316a() {
        Context context = this.f67828a;
        if (context == null) {
            return;
        }
        try {
            context.unbindService(this.f67832e);
        } catch (Throwable unused) {
        }
        this.f67829b = null;
    }
}
