package p007cj.mobile.p013jt.common.oaid.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import p007cj.mobile.p013jt.common.oaid.C2188c;
import p007cj.mobile.p013jt.common.oaid.InterfaceC2187b;
import p007cj.mobile.p013jt.common.utils.C2355w0;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2212a0 implements InterfaceC2187b {

    /* JADX INFO: renamed from: a */
    public final Context f3129a;

    /* JADX INFO: renamed from: b */
    public final Class f3130b;

    /* JADX INFO: renamed from: c */
    public final Object f3131c;

    @SuppressLint({"PrivateApi"})
    public C2212a0(Context context) {
        this.f3129a = context;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            this.f3130b = cls;
            this.f3131c = cls.newInstance();
        } catch (Exception unused) {
        }
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final boolean mo1369a() {
        return this.f3131c != null;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final void mo1368a(C2355w0 c2355w0) {
        if (this.f3129a != null) {
            Class cls = this.f3130b;
            if (cls == null || this.f3131c == null) {
                c2355w0.mo1366a(new C2188c("Xiaomi IdProvider not exists"));
                return;
            }
            try {
                String str = (String) cls.getMethod("getOAID", Context.class).invoke(this.f3131c, this.f3129a);
                if (str == null || str.length() == 0) {
                    throw new C2188c("OAID query failed");
                }
                c2355w0.mo1367a(str);
            } catch (Exception e) {
                c2355w0.mo1366a(e);
            }
        }
    }
}
