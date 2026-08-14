package com.ubixnow.ooooo;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import com.anythink.odopt.p222a.p223a.InterfaceC5561j;
import com.ubixnow.ooooo.O0000000;
import com.ubixnow.ooooo.oOo0o00;
import com.ubixnow.ooooo.oo00;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: HonorSC.java */
/* JADX INFO: loaded from: classes8.dex */
public class oo000000 implements ServiceConnection {
    public Context OooO0O0;
    public oOo0o00.OooO00o OooO00o = new oOo0o00.OooO00o();
    public OooO0O0 OooO0OO = new OooO0O0();
    public OooO0OO OooO0Oo = new OooO0OO();
    public CountDownLatch OooO0o0 = new CountDownLatch(2);

    /* JADX INFO: compiled from: HonorSC.java */
    public class OooO00o implements Runnable {
        public final /* synthetic */ IBinder OooO00o;

        public OooO00o(IBinder iBinder) {
            this.OooO00o = iBinder;
        }

        @Override // java.lang.Runnable
        public void run() {
            O0000000 c26317OooO00o;
            try {
                Binder.getCallingPid();
                IBinder iBinder = this.OooO00o;
                if (iBinder == null) {
                    c26317OooO00o = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC5561j.f20235a);
                    c26317OooO00o = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof O0000000)) ? new O0000000.OooO00o.C26317OooO00o(this.OooO00o) : (O0000000) iInterfaceQueryLocalInterface;
                }
                c26317OooO00o.OooO00o(oo000000.this.OooO0OO);
                c26317OooO00o.OooO0O0(oo000000.this.OooO0Oo);
            } catch (Exception e) {
                Log.e("AdvertisingIdPlatform", "onServiceConnected error:" + e.getMessage());
                oo000000.this.OooO0o0.countDown();
                oo000000.this.OooO0o0.countDown();
                oo000000.this.OooO00o();
            }
        }
    }

    /* JADX INFO: compiled from: HonorSC.java */
    public class OooO0O0 extends oo00.OooO00o {
        public OooO0O0() {
        }

        @Override // com.ubixnow.ooooo.oo00
        public void OooO00o(int i, long j, boolean z, float f, double d, String str) {
        }

        @Override // com.ubixnow.ooooo.oo00
        public void OooO00o(int i, Bundle bundle) {
            Log.e("AdvertisingIdPlatform", "OAIDCallBack handleResult retCode=" + i + " retInfo=" + bundle);
            if (i != 0 || bundle == null) {
                Log.e("AdvertisingIdPlatform", "OAIDCallBack handleResult error retCode=$ " + i);
            } else if (oo000000.this.OooO00o != null) {
                String string = bundle.getString("oa_id_flag");
                oo000000.this.OooO00o.OooO00o = string;
                try {
                    oO00OOOo.OooO00o("oaid", string);
                } catch (Throwable unused) {
                }
            }
            oo000000.this.OooO0o0.countDown();
        }
    }

    /* JADX INFO: compiled from: HonorSC.java */
    public class OooO0OO extends oo00.OooO00o {
        public OooO0OO() {
        }

        @Override // com.ubixnow.ooooo.oo00
        public void OooO00o(int i, long j, boolean z, float f, double d, String str) {
        }

        @Override // com.ubixnow.ooooo.oo00
        public void OooO00o(int i, Bundle bundle) {
            Log.e("AdvertisingIdPlatform", "OAIDCallBack handleResult retCode=" + i + " retInfo= " + bundle);
            if (i != 0 || bundle == null) {
                Log.e("AdvertisingIdPlatform", "OAIDLimitCallback handleResult error retCode= " + i);
            } else if (oo000000.this.OooO00o != null) {
                oo000000.this.OooO00o.OooO0O0 = bundle.getBoolean("oa_id_limit_state");
            }
            oo000000.this.OooO0o0.countDown();
        }
    }

    public boolean OooO00o(Context context) {
        try {
            context.getPackageManager().getPackageInfo("com.hihonor.id", 0);
            new Intent("com.hihonor.id.HnOaIdService").setPackage("com.hihonor.id");
            return !r5.queryIntentServices(r2, 0).isEmpty();
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        new Thread(new OooO00o(iBinder)).start();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.OooO0o0.countDown();
        this.OooO0o0.countDown();
    }

    public final void OooO00o() {
        try {
            this.OooO0O0.unbindService(this);
        } catch (Exception e) {
            Log.e("AdvertisingIdPlatform", "OAIDClientImpl#disconnect#Disconnect error::" + e.getMessage());
        }
    }
}
