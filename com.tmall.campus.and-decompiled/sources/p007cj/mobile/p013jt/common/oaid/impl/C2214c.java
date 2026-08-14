package p007cj.mobile.p013jt.common.oaid.impl;

import android.os.IBinder;
import android.os.IInterface;
import p007cj.mobile.p013jt.common.oaid.C2188c;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.coolpad.deviceidsupport.AbstractBinderC2259b;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.coolpad.deviceidsupport.C2258a;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.coolpad.deviceidsupport.InterfaceC2260c;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2214c implements InterfaceC2231t {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2215d f3133a;

    public C2214c(C2215d c2215d) {
        this.f3133a = c2215d;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.impl.InterfaceC2231t
    /* JADX INFO: renamed from: a */
    public final String mo1396a(IBinder iBinder) {
        InterfaceC2260c c2258a;
        int i = AbstractBinderC2259b.f3170a;
        if (iBinder == null) {
            c2258a = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
            c2258a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2260c)) ? new C2258a(iBinder) : (InterfaceC2260c) iInterfaceQueryLocalInterface;
        }
        if (c2258a != null) {
            return ((C2258a) c2258a).mo1420a(this.f3133a.f3134a.getPackageName());
        }
        throw new C2188c("IDeviceIdManager is null");
    }
}
