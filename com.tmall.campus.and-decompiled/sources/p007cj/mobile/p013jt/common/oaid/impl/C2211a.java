package p007cj.mobile.p013jt.common.oaid.impl;

import android.os.IBinder;
import android.os.IInterface;
import p007cj.mobile.p013jt.common.oaid.C2188c;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.asus.msa.SupplementaryDID.AbstractBinderC2253b;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.asus.msa.SupplementaryDID.C2252a;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.asus.msa.SupplementaryDID.InterfaceC2254c;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2211a implements InterfaceC2231t {
    @Override // p007cj.mobile.p013jt.common.oaid.impl.InterfaceC2231t
    /* JADX INFO: renamed from: a */
    public final String mo1396a(IBinder iBinder) {
        InterfaceC2254c c2252a;
        int i = AbstractBinderC2253b.f3166a;
        if (iBinder == null) {
            c2252a = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
            c2252a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2254c)) ? new C2252a(iBinder) : (InterfaceC2254c) iInterfaceQueryLocalInterface;
        }
        if (c2252a == null) {
            throw new C2188c("IDidAidlInterface is null");
        }
        C2252a c2252a2 = (C2252a) c2252a;
        if (c2252a2.mo1410f()) {
            return c2252a2.mo1409c();
        }
        throw new C2188c("IDidAidlInterface#isSupport return false");
    }
}
