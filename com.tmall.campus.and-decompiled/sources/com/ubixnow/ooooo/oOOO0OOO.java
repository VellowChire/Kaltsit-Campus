package com.ubixnow.ooooo;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;

/* JADX INFO: compiled from: OAIDService.java */
/* JADX INFO: loaded from: classes8.dex */
public class oOOO0OOO implements ServiceConnection {
    private final Context OooO00o;
    private final oOO0O000 OooO0O0;
    private final OooO00o OooO0OO;

    /* JADX INFO: compiled from: OAIDService.java */
    @FunctionalInterface
    public interface OooO00o {
        String OooO00o(IBinder iBinder) throws oOO0O0, RemoteException;
    }

    private oOOO0OOO(Context context, oOO0O000 ooo0o000, OooO00o oooO00o) {
        if (context instanceof Application) {
            this.OooO00o = context;
        } else {
            this.OooO00o = context.getApplicationContext();
        }
        this.OooO0O0 = ooo0o000;
        this.OooO0OO = oooO00o;
    }

    public static void OooO00o(Context context, Intent intent, oOO0O000 ooo0o000, OooO00o oooO00o) {
        new oOOO0OOO(context, ooo0o000, oooO00o).OooO00o(intent);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        oOO0O0O0.OooO00o("Service has been connected: " + componentName.getClassName());
        try {
            try {
                String strOooO00o = this.OooO0OO.OooO00o(iBinder);
                if (strOooO00o == null || strOooO00o.length() == 0) {
                    throw new oOO0O0("OAID/AAID acquire failed");
                }
                oOO0O0O0.OooO00o("OAID/AAID acquire success: " + strOooO00o);
                this.OooO0O0.OooO00o(strOooO00o);
                try {
                    this.OooO00o.unbindService(this);
                    oOO0O0O0.OooO00o("Service has been unbound: " + componentName.getClassName());
                } catch (Exception e) {
                    oOO0O0O0.OooO00o(e);
                }
            } catch (Throwable th) {
                try {
                    this.OooO00o.unbindService(this);
                    oOO0O0O0.OooO00o("Service has been unbound: " + componentName.getClassName());
                } catch (Exception e2) {
                    oOO0O0O0.OooO00o(e2);
                }
                throw th;
            }
        } catch (Exception e3) {
            oOO0O0O0.OooO00o(e3);
            this.OooO0O0.OooO00o(e3);
            try {
                this.OooO00o.unbindService(this);
                oOO0O0O0.OooO00o("Service has been unbound: " + componentName.getClassName());
            } catch (Exception e4) {
                oOO0O0O0.OooO00o(e4);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        oOO0O0O0.OooO00o("Service has been disconnected: " + componentName.getClassName());
    }

    private void OooO00o(Intent intent) {
        try {
            if (!this.OooO00o.bindService(intent, this, 1)) {
                throw new oOO0O0("Service binding failed");
            }
            oOO0O0O0.OooO00o("Service has been bound: " + intent);
        } catch (Exception e) {
            this.OooO0O0.OooO00o(e);
        }
    }
}
