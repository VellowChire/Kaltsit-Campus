package p007cj.mobile.p013jt.common.oaid.helper;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import p007cj.mobile.p013jt.common.oaid.interfaces.AbstractBinderC2242e;
import p007cj.mobile.p013jt.common.oaid.interfaces.C2241d;
import p007cj.mobile.p013jt.common.oaid.interfaces.InterfaceC2243f;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.helper.l */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC2201l implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2202m f3103a;

    public ServiceConnectionC2201l(C2202m c2202m) {
        this.f3103a = c2202m;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC2243f c2241d;
        C2202m c2202m = this.f3103a;
        int i = AbstractBinderC2242e.f3158a;
        if (iBinder == null) {
            c2241d = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            c2241d = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2243f)) ? new C2241d(iBinder) : (InterfaceC2243f) iInterfaceQueryLocalInterface;
        }
        c2202m.f3106c = c2241d;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f3103a.f3106c = null;
    }
}
