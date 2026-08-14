package com.smartdigimkt.p1369n;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.alipay.sdk.p048m.p053c.C3658b;
import com.smartdigimkt.p1363m.InterfaceC18194a;

/* JADX INFO: renamed from: com.smartdigimkt.n.l */
/* JADX INFO: loaded from: classes6.dex */
public final class ServiceConnectionC18282l implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18284m f67845a;

    public ServiceConnectionC18282l(C18284m c18284m) {
        this.f67845a = c18284m;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC18280k c18276i;
        C18284m c18284m = this.f67845a;
        int i = AbstractBinderC18278j.f67840a;
        if (iBinder == null) {
            c18276i = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(C3658b.f4934a);
            c18276i = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC18280k)) ? new C18276i(iBinder) : (InterfaceC18280k) iInterfaceQueryLocalInterface;
        }
        c18284m.f67849c = c18276i;
        C18284m c18284m2 = this.f67845a;
        InterfaceC18280k interfaceC18280k = c18284m2.f67849c;
        try {
            if (interfaceC18280k != null) {
                try {
                    InterfaceC18194a interfaceC18194a = c18284m2.f67850d;
                    if (interfaceC18194a != null) {
                        interfaceC18194a.mo77270a(((C18276i) interfaceC18280k).m77320a(), ((C18276i) this.f67845a.f67849c).m77321b());
                    }
                } catch (RemoteException e) {
                    InterfaceC18194a interfaceC18194a2 = this.f67845a.f67850d;
                    if (interfaceC18194a2 != null) {
                        interfaceC18194a2.mo77269a(e.getMessage());
                    }
                } catch (Exception e2) {
                    InterfaceC18194a interfaceC18194a3 = this.f67845a.f67850d;
                    if (interfaceC18194a3 != null) {
                        interfaceC18194a3.mo77269a(e2.getMessage());
                    }
                }
            }
        } finally {
            C18284m.m77324a(this.f67845a);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f67845a.f67849c = null;
    }
}
