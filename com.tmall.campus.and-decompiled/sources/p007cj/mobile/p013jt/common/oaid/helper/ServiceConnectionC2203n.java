package p007cj.mobile.p013jt.common.oaid.helper;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import p007cj.mobile.p013jt.common.oaid.interfaces.AbstractBinderC2245h;
import p007cj.mobile.p013jt.common.oaid.interfaces.C2244g;
import p007cj.mobile.p013jt.common.oaid.interfaces.InterfaceC2246i;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.helper.n */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC2203n implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2204o f3108a;

    public ServiceConnectionC2203n(C2204o c2204o) {
        this.f3108a = c2204o;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC2246i c2244g;
        C2204o c2204o = this.f3108a;
        int i = AbstractBinderC2245h.f3160a;
        if (iBinder == null) {
            c2244g = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            c2244g = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2246i)) ? new C2244g(iBinder) : (InterfaceC2246i) iInterfaceQueryLocalInterface;
        }
        c2204o.f3111c = c2244g;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f3108a.f3111c = null;
    }
}
