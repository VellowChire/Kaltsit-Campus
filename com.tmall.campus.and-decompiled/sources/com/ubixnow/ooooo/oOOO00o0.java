package com.ubixnow.ooooo;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.ubixnow.ooooo.InterfaceC23648k;
import com.ubixnow.ooooo.oOOO0OOO;

/* JADX INFO: compiled from: MsaImpl.java */
/* JADX INFO: loaded from: classes8.dex */
public class oOOO00o0 implements oOO0O00O {
    private final Context OooO00o;

    /* JADX INFO: compiled from: MsaImpl.java */
    public class OooO00o implements oOOO0OOO.OooO00o {
        public OooO00o() {
        }

        @Override // com.ubixnow.ooooo.oOOO0OOO.OooO00o
        public String OooO00o(IBinder iBinder) throws oOO0O0, RemoteException {
            InterfaceC23648k interfaceC23648kOooO00o = InterfaceC23648k.OooO0O0.OooO00o(iBinder);
            if (interfaceC23648kOooO00o == null) {
                throw new oOO0O0("MsaIdInterface is null");
            }
            if (interfaceC23648kOooO00o.OooO0Oo()) {
                return interfaceC23648kOooO00o.OooO00o();
            }
            throw new oOO0O0("MsaIdInterface#isSupported return false");
        }
    }

    public oOOO00o0(Context context) {
        this.OooO00o = context;
    }

    private void OooO0O0() {
        try {
            Intent intent = new Intent("com.bun.msa.action.start.service");
            intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaKlService");
            intent.putExtra("com.bun.msa.param.pkgname", this.OooO00o.getPackageName());
            this.OooO00o.startForegroundService(intent);
        } catch (Exception e) {
            oOO0O0O0.OooO00o(e);
        }
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    public boolean OooO00o() {
        Context context = this.OooO00o;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.mdid.msa", 0) != null;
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
        OooO0O0();
        Intent intent = new Intent("com.bun.msa.action.bindto.service");
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent.putExtra("com.bun.msa.param.pkgname", this.OooO00o.getPackageName());
        oOOO0OOO.OooO00o(this.OooO00o, intent, ooo0o000, new OooO00o());
    }
}
