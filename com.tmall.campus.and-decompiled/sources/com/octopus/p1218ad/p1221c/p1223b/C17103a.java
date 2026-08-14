package com.octopus.p1218ad.p1221c.p1223b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import com.octopus.p1218ad.p1221c.InterfaceC17106c;
import com.octopus.p1218ad.p1221c.p1223b.InterfaceC17104b;
import com.octopus.p1218ad.p1221c.p1223b.InterfaceC17105c;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.octopus.ad.c.b.a */
/* JADX INFO: compiled from: HonorDeviceIdSupplier.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17103a implements InterfaceC17106c {

    /* JADX INFO: renamed from: a */
    private static String f62848a = "";

    @Override // com.octopus.p1218ad.p1221c.InterfaceC17106c
    /* JADX INFO: renamed from: a */
    public String mo74128a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            if (!Boolean.parseBoolean(Settings.Secure.getString(context.getContentResolver(), "oaid_limit_state"))) {
                String string = Settings.Global.getString(context.getContentResolver(), "oaid");
                if (m74143a(string)) {
                    f62848a = string;
                    return string;
                }
            }
        } catch (Throwable unused) {
        }
        b bVar = new b();
        Intent intent = new Intent();
        intent.setAction("com.hihonor.id.HnOaIdService");
        intent.setPackage("com.hihonor.id");
        if (context.bindService(intent, bVar, 1)) {
            try {
                InterfaceC17105c.a.m74154a(bVar.m74147a()).mo74151a(new a());
                return f62848a;
            } catch (Exception unused2) {
            } finally {
                context.unbindService(bVar);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: com.octopus.ad.c.b.a$a */
    /* JADX INFO: compiled from: HonorDeviceIdSupplier.java */
    public static final class a extends InterfaceC17104b.a {
        @Override // com.octopus.p1218ad.p1221c.p1223b.InterfaceC17104b
        /* JADX INFO: renamed from: a */
        public void mo74145a(int i, long j, boolean z, float f, double d, String str) throws RemoteException {
        }

        private a() {
        }

        @Override // com.octopus.p1218ad.p1221c.p1223b.InterfaceC17104b
        /* JADX INFO: renamed from: a */
        public void mo74146a(int i, Bundle bundle) throws RemoteException {
            if (i != 0 || bundle == null) {
                return;
            }
            String string = bundle.getString("oa_id_flag");
            if (C17103a.m74143a(string)) {
                String unused = C17103a.f62848a = string;
            }
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.c.b.a$b */
    /* JADX INFO: compiled from: HonorDeviceIdSupplier.java */
    public static final class b implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        boolean f62849a;

        /* JADX INFO: renamed from: b */
        private final LinkedBlockingQueue<IBinder> f62850b;

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f62850b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        private b() {
            this.f62849a = false;
            this.f62850b = new LinkedBlockingQueue<>();
        }

        /* JADX INFO: renamed from: a */
        public IBinder m74147a() throws InterruptedException {
            if (this.f62849a) {
                throw new IllegalStateException();
            }
            this.f62849a = true;
            return this.f62850b.poll(5L, TimeUnit.SECONDS);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m74143a(String str) {
        return (TextUtils.isEmpty(str) || str.equalsIgnoreCase("00000000-0000-0000-0000-000000000000")) ? false : true;
    }
}
