package com.octopus.p1218ad.p1221c.p1230i;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.octopus.p1218ad.p1221c.InterfaceC17106c;
import com.octopus.p1218ad.p1221c.p1230i.InterfaceC17131a;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.octopus.ad.c.i.b */
/* JADX INFO: compiled from: SamsungDeviceIdSupplier.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17132b implements InterfaceC17106c {
    @Override // com.octopus.p1218ad.p1221c.InterfaceC17106c
    /* JADX INFO: renamed from: a */
    public String mo74128a(Context context) {
        a aVar = new a();
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        if (context.bindService(intent, aVar, 1)) {
            try {
                return InterfaceC17131a.a.m74215a(aVar.m74217a()).mo74212a();
            } catch (Exception unused) {
            } finally {
                context.unbindService(aVar);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: com.octopus.ad.c.i.b$a */
    /* JADX INFO: compiled from: SamsungDeviceIdSupplier.java */
    public static final class a implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        boolean f62914a;

        /* JADX INFO: renamed from: b */
        private final LinkedBlockingQueue<IBinder> f62915b;

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f62915b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        /* JADX INFO: renamed from: a */
        public IBinder m74217a() throws InterruptedException {
            if (this.f62914a) {
                throw new IllegalStateException();
            }
            this.f62914a = true;
            return this.f62915b.poll(5L, TimeUnit.SECONDS);
        }

        private a() {
            this.f62914a = false;
            this.f62915b = new LinkedBlockingQueue<>();
        }
    }
}
