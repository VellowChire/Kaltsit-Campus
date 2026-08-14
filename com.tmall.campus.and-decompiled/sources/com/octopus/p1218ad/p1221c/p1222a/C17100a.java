package com.octopus.p1218ad.p1221c.p1222a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.octopus.p1218ad.p1221c.InterfaceC17106c;
import com.octopus.p1218ad.p1221c.p1222a.InterfaceC17101b;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.octopus.ad.c.a.a */
/* JADX INFO: compiled from: CoolpadDeviceIdSupplier.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17100a implements InterfaceC17106c {

    /* JADX INFO: renamed from: a */
    private static InterfaceC17101b f62840a;

    /* JADX INFO: renamed from: b */
    private CountDownLatch f62841b;

    /* JADX INFO: renamed from: c */
    private Context f62842c;

    /* JADX INFO: renamed from: d */
    private String f62843d = "";

    /* JADX INFO: renamed from: e */
    private final ServiceConnection f62844e = new ServiceConnection() { // from class: com.octopus.ad.c.a.a.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                try {
                    InterfaceC17101b interfaceC17101bM74136a = InterfaceC17101b.a.m74136a(iBinder);
                    InterfaceC17101b unused = C17100a.f62840a = interfaceC17101bM74136a;
                    C17100a.this.f62843d = interfaceC17101bM74136a.mo74132b(C17100a.this.f62842c.getPackageName());
                    C17177f.m74449a("Coolpad", "onServiceConnected: oaid = " + C17100a.f62840a.mo74132b(C17100a.this.f62842c.getPackageName()));
                } finally {
                    C17100a.this.f62841b.countDown();
                }
            } catch (RemoteException | NullPointerException e) {
                C17177f.m74453d("Coolpad", "onServiceConnected failed e=" + e.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            InterfaceC17101b unused = C17100a.f62840a = null;
        }
    };

    @Override // com.octopus.p1218ad.p1221c.InterfaceC17106c
    /* JADX INFO: renamed from: a */
    public String mo74128a(Context context) {
        if (context == null) {
            return null;
        }
        this.f62842c = context.getApplicationContext();
        this.f62841b = new CountDownLatch(1);
        try {
            try {
                m74126b(context);
                if (!this.f62841b.await(500L, TimeUnit.MILLISECONDS)) {
                    C17177f.m74453d("Coolpad", "getOAID time-out");
                }
                String str = this.f62843d;
                m74127c(context);
                return str;
            } catch (InterruptedException e) {
                C17177f.m74453d("Coolpad", "getOAID interrupted. e=" + e.getMessage());
                m74127c(context);
                return null;
            }
        } catch (Throwable th) {
            m74127c(context);
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m74126b(Context context) {
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.coolpad.deviceidsupport", "com.coolpad.deviceidsupport.DeviceIdService"));
            if (context.bindService(intent, this.f62844e, 1)) {
                return;
            }
            C17177f.m74453d("Coolpad", "bindService return false");
        } catch (Throwable th) {
            C17177f.m74453d("Coolpad", "bindService failed. e=" + th.getMessage());
            this.f62841b.countDown();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m74127c(Context context) {
        try {
            C17177f.m74449a("Coolpad", "call unbindService.");
            context.unbindService(this.f62844e);
        } catch (Throwable th) {
            C17177f.m74453d("Coolpad", "unbindService failed. e=" + th.getMessage());
        }
    }
}
