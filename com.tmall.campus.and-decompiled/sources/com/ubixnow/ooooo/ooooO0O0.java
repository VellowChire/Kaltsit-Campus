package com.ubixnow.ooooo;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.anythink.core.common.p202v.C5201o;
import com.ubixnow.ooooo.InterfaceC23647j;
import com.ubixnow.ooooo.oOOO0OOO;

/* JADX INFO: compiled from: GmsImpl.java */
/* JADX INFO: loaded from: classes8.dex */
public class ooooO0O0 implements oOO0O00O {
    private final Context OooO00o;

    /* JADX INFO: compiled from: GmsImpl.java */
    public class OooO00o implements oOOO0OOO.OooO00o {
        public OooO00o() {
        }

        @Override // com.ubixnow.ooooo.oOOO0OOO.OooO00o
        public String OooO00o(IBinder iBinder) throws oOO0O0, RemoteException {
            InterfaceC23647j interfaceC23647jOooO00o = InterfaceC23647j.OooO0O0.OooO00o(iBinder);
            if (interfaceC23647jOooO00o.OooO00o(true)) {
                oOO0O0O0.OooO00o("User has disabled advertising identifier");
            }
            return interfaceC23647jOooO00o.OooO0oo();
        }
    }

    public ooooO0O0(Context context) {
        this.OooO00o = context;
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    public boolean OooO00o() {
        Context context = this.OooO00o;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo(C5201o.a.f17775a, 0) != null;
        } catch (Exception e) {
            oOO0O0O0.OooO00o(e);
            return false;
        }
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    public void OooO00o(oOO0O000 ooo0o000) {
        if (this.OooO00o == null || ooo0o000 == null) {
            return;
        }
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        oOOO0OOO.OooO00o(this.OooO00o, intent, ooo0o000, new OooO00o());
    }
}
