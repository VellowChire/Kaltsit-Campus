package p007cj.mobile.p013jt.common.oaid.impl;

import android.content.Context;
import android.content.Intent;
import p007cj.mobile.p013jt.common.oaid.InterfaceC2187b;
import p007cj.mobile.p013jt.common.utils.C2355w0;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.y */
/* JADX INFO: loaded from: classes.dex */
public final class C2236y implements InterfaceC2187b {

    /* JADX INFO: renamed from: a */
    public final Context f3152a;

    public C2236y(Context context) {
        this.f3152a = context;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final boolean mo1369a() {
        Context context = this.f3152a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.samsung.android.deviceidservice", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final void mo1368a(C2355w0 c2355w0) {
        if (this.f3152a != null) {
            Intent intent = new Intent();
            intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
            ServiceConnectionC2232u.m1398a(this.f3152a, intent, c2355w0, new C2235x());
        }
    }
}
