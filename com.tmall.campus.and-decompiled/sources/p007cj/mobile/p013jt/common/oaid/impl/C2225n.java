package p007cj.mobile.p013jt.common.oaid.impl;

import android.content.Context;
import android.content.Intent;
import p007cj.mobile.p013jt.common.oaid.InterfaceC2187b;
import p007cj.mobile.p013jt.common.utils.C2355w0;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.n */
/* JADX INFO: loaded from: classes.dex */
public final class C2225n implements InterfaceC2187b {

    /* JADX INFO: renamed from: a */
    public final Context f3141a;

    public C2225n(Context context) {
        this.f3141a = context;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final boolean mo1369a() {
        Context context = this.f3141a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.zui.deviceidservice", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final void mo1368a(C2355w0 c2355w0) {
        if (this.f3141a != null) {
            Intent intent = new Intent();
            intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
            ServiceConnectionC2232u.m1398a(this.f3141a, intent, c2355w0, new C2224m());
        }
    }
}
