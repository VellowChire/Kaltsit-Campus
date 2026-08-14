package com.ubixnow.ooooo;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.ubixnow.ooooo.InterfaceC23646i;
import com.ubixnow.ooooo.oOOO0OOO;

/* JADX INFO: compiled from: CoolpadImpl.java */
/* JADX INFO: loaded from: classes8.dex */
public class oOO0OO implements oOO0O00O {
    private final Context OooO00o;

    /* JADX INFO: compiled from: CoolpadImpl.java */
    public class OooO00o implements oOOO0OOO.OooO00o {
        public OooO00o() {
        }

        @Override // com.ubixnow.ooooo.oOOO0OOO.OooO00o
        public String OooO00o(IBinder iBinder) throws oOO0O0, RemoteException {
            InterfaceC23646i interfaceC23646iOooO00o = InterfaceC23646i.OooO0O0.OooO00o(iBinder);
            if (interfaceC23646iOooO00o != null) {
                return interfaceC23646iOooO00o.OooO0o(oOO0OO.this.OooO00o.getPackageName());
            }
            throw new oOO0O0("IDeviceIdManager is null");
        }
    }

    public oOO0OO(Context context) {
        if (context instanceof Application) {
            this.OooO00o = context;
        } else {
            this.OooO00o = context.getApplicationContext();
        }
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    public boolean OooO00o() {
        Context context = this.OooO00o;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.coolpad.deviceidsupport", 0) != null;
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
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.coolpad.deviceidsupport", "com.coolpad.deviceidsupport.DeviceIdService"));
        oOOO0OOO.OooO00o(this.OooO00o, intent, ooo0o000, new OooO00o());
    }
}
