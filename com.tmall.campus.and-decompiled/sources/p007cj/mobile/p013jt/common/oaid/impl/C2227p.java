package p007cj.mobile.p013jt.common.oaid.impl;

import android.os.IBinder;
import android.os.IInterface;
import p007cj.mobile.p013jt.common.oaid.C2188c;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.bun.lib.AbstractBinderC2256b;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.bun.lib.C2255a;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.bun.lib.InterfaceC2257c;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.p */
/* JADX INFO: loaded from: classes.dex */
public final class C2227p implements InterfaceC2231t {
    @Override // p007cj.mobile.p013jt.common.oaid.impl.InterfaceC2231t
    /* JADX INFO: renamed from: a */
    public final String mo1396a(IBinder iBinder) {
        InterfaceC2257c c2255a;
        int i = AbstractBinderC2256b.f3168a;
        if (iBinder == null) {
            c2255a = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bun.lib.MsaIdInterface");
            c2255a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2257c)) ? new C2255a(iBinder) : (InterfaceC2257c) iInterfaceQueryLocalInterface;
        }
        if (c2255a == null) {
            throw new C2188c("MsaIdInterface is null");
        }
        C2255a c2255a2 = (C2255a) c2255a;
        if (c2255a2.mo1415e()) {
            return c2255a2.mo1414c();
        }
        throw new C2188c("MsaIdInterface#isSupported return false");
    }
}
