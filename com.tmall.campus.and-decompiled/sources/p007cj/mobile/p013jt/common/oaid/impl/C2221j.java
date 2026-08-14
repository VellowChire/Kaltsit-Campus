package p007cj.mobile.p013jt.common.oaid.impl;

import android.content.Context;
import android.content.Intent;
import com.anythink.core.common.p202v.C5201o;
import p007cj.mobile.p013jt.common.oaid.InterfaceC2187b;
import p007cj.mobile.p013jt.common.utils.C2355w0;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2221j implements InterfaceC2187b {

    /* JADX INFO: renamed from: a */
    public final Context f3138a;

    public C2221j(Context context) {
        this.f3138a = context;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final boolean mo1369a() {
        Context context = this.f3138a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo(C5201o.a.f17775a, 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final void mo1368a(C2355w0 c2355w0) {
        if (this.f3138a != null) {
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            ServiceConnectionC2232u.m1398a(this.f3138a, intent, c2355w0, new C2220i());
        }
    }
}
