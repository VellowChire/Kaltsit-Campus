package p007cj.mobile.p013jt.common.oaid.impl;

import android.os.IBinder;
import android.os.IInterface;
import com.alipay.sdk.p048m.p082q0.InterfaceC3765a;
import p007cj.mobile.p013jt.common.oaid.C2188c;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.zui.deviceidservice.AbstractBinderC2274b;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.zui.deviceidservice.C2273a;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.zui.deviceidservice.InterfaceC2275c;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2224m implements InterfaceC2231t {
    @Override // p007cj.mobile.p013jt.common.oaid.impl.InterfaceC2231t
    /* JADX INFO: renamed from: a */
    public final String mo1396a(IBinder iBinder) {
        InterfaceC2275c c2273a;
        int i = AbstractBinderC2274b.f3180a;
        if (iBinder == null) {
            c2273a = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC3765a.a.f5476a);
            c2273a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2275c)) ? new C2273a(iBinder) : (InterfaceC2275c) iInterfaceQueryLocalInterface;
        }
        if (c2273a == null) {
            throw new C2188c("IDeviceidInterface is null");
        }
        C2273a c2273a2 = (C2273a) c2273a;
        if (c2273a2.mo1436f()) {
            return c2273a2.mo1435c();
        }
        throw new C2188c("IDeviceidInterface#isSupport return false");
    }
}
