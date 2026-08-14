package com.ubixnow.ooooo;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.ubixnow.ooooo.InterfaceC23643f;
import com.ubixnow.ooooo.oOOO0OOO;

/* JADX INFO: compiled from: FreemeImpl.java */
/* JADX INFO: loaded from: classes8.dex */
public class oOO0OoO0 implements oOO0O00O {
    private final Context OooO00o;

    /* JADX INFO: compiled from: FreemeImpl.java */
    public class OooO00o implements oOOO0OOO.OooO00o {
        public OooO00o() {
        }

        @Override // com.ubixnow.ooooo.oOOO0OOO.OooO00o
        public String OooO00o(IBinder iBinder) throws oOO0O0, RemoteException {
            InterfaceC23643f interfaceC23643fOooO00o = InterfaceC23643f.OooO0O0.OooO00o(iBinder);
            if (interfaceC23643fOooO00o != null) {
                return interfaceC23643fOooO00o.OooO00o();
            }
            throw new oOO0O0("IdsSupplier is null");
        }
    }

    public oOO0OoO0(Context context) {
        this.OooO00o = context;
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    public boolean OooO00o() {
        Context context = this.OooO00o;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.android.creator", 0) != null;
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
        Intent intent = new Intent("android.service.action.msa");
        intent.setPackage("com.android.creator");
        oOOO0OOO.OooO00o(this.OooO00o, intent, ooo0o000, new OooO00o());
    }
}
