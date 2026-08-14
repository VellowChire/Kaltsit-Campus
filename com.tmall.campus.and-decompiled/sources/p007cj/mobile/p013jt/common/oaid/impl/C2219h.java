package p007cj.mobile.p013jt.common.oaid.impl;

import android.content.Context;
import android.content.Intent;
import p007cj.mobile.p013jt.common.oaid.InterfaceC2187b;
import p007cj.mobile.p013jt.common.utils.C2355w0;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2219h implements InterfaceC2187b {

    /* JADX INFO: renamed from: a */
    public final Context f3137a;

    public C2219h(Context context) {
        this.f3137a = context;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final boolean mo1369a() {
        Context context = this.f3137a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.android.creator", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final void mo1368a(C2355w0 c2355w0) {
        if (this.f3137a != null) {
            Intent intent = new Intent("android.service.action.msa");
            intent.setPackage("com.android.creator");
            ServiceConnectionC2232u.m1398a(this.f3137a, intent, c2355w0, new C2218g());
        }
    }
}
