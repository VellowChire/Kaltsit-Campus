package p007cj.mobile.p013jt.common.oaid.impl;

import android.os.IBinder;
import android.os.IInterface;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.google.android.gms.ads.identifier.internal.AbstractBinderC2262b;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.google.android.gms.ads.identifier.internal.C2261a;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.google.android.gms.ads.identifier.internal.InterfaceC2263c;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2220i implements InterfaceC2231t {
    @Override // p007cj.mobile.p013jt.common.oaid.impl.InterfaceC2231t
    /* JADX INFO: renamed from: a */
    public final String mo1396a(IBinder iBinder) {
        InterfaceC2263c c2261a;
        int i = AbstractBinderC2262b.f3172a;
        if (iBinder == null) {
            c2261a = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            c2261a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2263c)) ? new C2261a(iBinder) : (InterfaceC2263c) iInterfaceQueryLocalInterface;
        }
        C2261a c2261a2 = (C2261a) c2261a;
        c2261a2.mo1427a(true);
        return c2261a2.mo1428i();
    }
}
