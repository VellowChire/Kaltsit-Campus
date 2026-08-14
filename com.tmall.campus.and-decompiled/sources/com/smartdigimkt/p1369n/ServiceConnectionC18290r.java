package com.smartdigimkt.p1369n;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.anythink.odopt.p222a.p223a.InterfaceC5561j;

/* JADX INFO: renamed from: com.smartdigimkt.n.r */
/* JADX INFO: loaded from: classes6.dex */
public final class ServiceConnectionC18290r implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18291s f67857a;

    public ServiceConnectionC18290r(C18291s c18291s) {
        this.f67857a = c18291s;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC18288p c18286n;
        try {
            C18291s c18291s = this.f67857a;
            int i = AbstractBinderC18287o.f67855a;
            if (iBinder == null) {
                c18286n = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC5561j.f20235a);
                c18286n = iInterfaceQueryLocalInterface instanceof InterfaceC18288p ? (InterfaceC18288p) iInterfaceQueryLocalInterface : new C18286n(iBinder);
            }
            c18291s.f67861c = c18286n;
            InterfaceC18288p interfaceC18288p = this.f67857a.f67861c;
            if (interfaceC18288p != null) {
                ((C18286n) interfaceC18288p).m77327a(new BinderC18289q(this.f67857a));
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f67857a.f67861c = null;
    }
}
