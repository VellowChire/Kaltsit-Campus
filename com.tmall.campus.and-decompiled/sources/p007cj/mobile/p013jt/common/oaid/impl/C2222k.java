package p007cj.mobile.p013jt.common.oaid.impl;

import android.os.IBinder;
import android.os.IInterface;
import com.alipay.sdk.p048m.p053c.C3658b;
import p007cj.mobile.p013jt.common.oaid.C2188c;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.uodis.opendevice.aidl.AbstractBinderC2271b;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.uodis.opendevice.aidl.C2270a;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.uodis.opendevice.aidl.InterfaceC2272c;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2222k implements InterfaceC2231t {
    @Override // p007cj.mobile.p013jt.common.oaid.impl.InterfaceC2231t
    /* JADX INFO: renamed from: a */
    public final String mo1396a(IBinder iBinder) {
        InterfaceC2272c c2270a;
        int i = AbstractBinderC2271b.f3178a;
        if (iBinder == null) {
            c2270a = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(C3658b.f4934a);
            c2270a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2272c)) ? new C2270a(iBinder) : (InterfaceC2272c) iInterfaceQueryLocalInterface;
        }
        C2270a c2270a2 = (C2270a) c2270a;
        if (c2270a2.mo1433g()) {
            throw new C2188c("User has disabled advertising identifier");
        }
        return c2270a2.mo1434l();
    }
}
