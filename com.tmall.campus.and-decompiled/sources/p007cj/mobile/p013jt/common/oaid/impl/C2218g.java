package p007cj.mobile.p013jt.common.oaid.impl;

import android.os.IBinder;
import android.os.IInterface;
import p007cj.mobile.p013jt.common.oaid.C2188c;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.android.creator.AbstractBinderC2250b;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.android.creator.C2249a;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.android.creator.InterfaceC2251c;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2218g implements InterfaceC2231t {
    @Override // p007cj.mobile.p013jt.common.oaid.impl.InterfaceC2231t
    /* JADX INFO: renamed from: a */
    public final String mo1396a(IBinder iBinder) {
        InterfaceC2251c c2249a;
        int i = AbstractBinderC2250b.f3164a;
        if (iBinder == null) {
            c2249a = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.creator.IdsSupplier");
            c2249a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2251c)) ? new C2249a(iBinder) : (InterfaceC2251c) iInterfaceQueryLocalInterface;
        }
        if (c2249a != null) {
            return ((C2249a) c2249a).mo1404c();
        }
        throw new C2188c("IdsSupplier is null");
    }
}
