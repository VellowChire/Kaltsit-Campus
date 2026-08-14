package p007cj.mobile.p013jt.common.oaid.impl;

import android.os.IBinder;
import android.os.IInterface;
import com.alipay.sdk.p048m.p070k0.InterfaceC3720a;
import p007cj.mobile.p013jt.common.oaid.C2188c;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.samsung.android.deviceidservice.AbstractBinderC2268b;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.samsung.android.deviceidservice.C2267a;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.samsung.android.deviceidservice.InterfaceC2269c;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.x */
/* JADX INFO: loaded from: classes.dex */
public final class C2235x implements InterfaceC2231t {
    @Override // p007cj.mobile.p013jt.common.oaid.impl.InterfaceC2231t
    /* JADX INFO: renamed from: a */
    public final String mo1396a(IBinder iBinder) {
        InterfaceC2269c c2267a;
        int i = AbstractBinderC2268b.f3176a;
        if (iBinder == null) {
            c2267a = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC3720a.a.f5171a);
            c2267a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2269c)) ? new C2267a(iBinder) : (InterfaceC2269c) iInterfaceQueryLocalInterface;
        }
        if (c2267a != null) {
            return ((C2267a) c2267a).mo1430c();
        }
        throw new C2188c("IDeviceIdService is null");
    }
}
