package p007cj.mobile.p013jt.common.oaid.impl;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import p007cj.mobile.p013jt.common.oaid.InterfaceC2187b;
import p007cj.mobile.p013jt.common.utils.C2355w0;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2215d implements InterfaceC2187b {

    /* JADX INFO: renamed from: a */
    public final Context f3134a;

    public C2215d(Context context) {
        if (context instanceof Application) {
            this.f3134a = context;
        } else {
            this.f3134a = context.getApplicationContext();
        }
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final boolean mo1369a() {
        Context context = this.f3134a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.coolpad.deviceidsupport", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final void mo1368a(C2355w0 c2355w0) {
        if (this.f3134a != null) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.coolpad.deviceidsupport", "com.coolpad.deviceidsupport.DeviceIdService"));
            ServiceConnectionC2232u.m1398a(this.f3134a, intent, c2355w0, new C2214c(this));
        }
    }
}
