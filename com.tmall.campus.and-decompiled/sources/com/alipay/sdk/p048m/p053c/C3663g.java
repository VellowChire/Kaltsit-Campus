package com.alipay.sdk.p048m.p053c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.alipay.sdk.p048m.p051b.InterfaceC3649b;
import com.alipay.sdk.p048m.p070k0.InterfaceC3720a;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.alipay.sdk.m.c.g */
/* JADX INFO: loaded from: classes2.dex */
public class C3663g implements InterfaceC3649b {

    /* JADX INFO: renamed from: com.alipay.sdk.m.c.g$b */
    public static final class b implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        public boolean f4946a;

        /* JADX INFO: renamed from: b */
        public final LinkedBlockingQueue<IBinder> f4947b;

        public b() {
            this.f4946a = false;
            this.f4947b = new LinkedBlockingQueue<>();
        }

        /* JADX INFO: renamed from: a */
        public IBinder m2479a() throws InterruptedException {
            if (this.f4946a) {
                throw new IllegalStateException();
            }
            this.f4946a = true;
            return this.f4947b.poll(5L, TimeUnit.SECONDS);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f4947b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    @Override // com.alipay.sdk.p048m.p051b.InterfaceC3649b
    /* JADX INFO: renamed from: a */
    public String mo2461a(Context context) {
        b bVar = new b();
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        if (context.bindService(intent, bVar, 1)) {
            try {
                return InterfaceC3720a.a.m2645a(bVar.m2479a()).mo2642a();
            } catch (Exception unused) {
            } finally {
                context.unbindService(bVar);
            }
        }
        return null;
    }
}
