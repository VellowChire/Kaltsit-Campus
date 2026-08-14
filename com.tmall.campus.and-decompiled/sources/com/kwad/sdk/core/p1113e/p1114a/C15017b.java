package com.kwad.sdk.core.p1113e.p1114a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.provider.Settings;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1113e.p1114a.C15018c;
import com.kwad.sdk.core.p1113e.p1115b.InterfaceC15031b;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.kwad.sdk.core.e.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15017b {
    private Context mContext;
    private final LinkedBlockingQueue<IBinder> mLinkedBlockingQueue = new LinkedBlockingQueue<>(1);
    private ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.kwad.sdk.core.e.a.b.1
        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C14994c.m68247d("HONORDeviceIDHelper", "onServiceConnected ： " + iBinder);
                C15017b.this.mLinkedBlockingQueue.put(iBinder);
            } catch (Exception e) {
                C14994c.m68248d("HONORDeviceIDHelper", e);
            }
        }
    };

    public C15017b(Context context) {
        this.mContext = context;
    }

    /* JADX INFO: renamed from: MP */
    private C15018c.c m68463MP() {
        Context context;
        ServiceConnection serviceConnection;
        C15018c c15018c = new C15018c();
        c15018c.mContext = this.mContext;
        try {
            Intent intent = new Intent();
            intent.setAction("com.hihonor.id.HnOaIdService");
            intent.setPackage("com.hihonor.id");
            if (C15018c.isAdvertisingIdAvailable(this.mContext) && this.mContext.bindService(intent, this.serviceConnection, 1)) {
                try {
                    try {
                        c15018c.aUF = new C15018c.c();
                        InterfaceC15031b.a aVar = new InterfaceC15031b.a(this.mLinkedBlockingQueue.take());
                        aVar.m68472a(c15018c.aUG);
                        aVar.m68473b(c15018c.aUH);
                        c15018c.mCountDownLatch.await(C3774b.f5560a, TimeUnit.MICROSECONDS);
                        context = this.mContext;
                        serviceConnection = this.serviceConnection;
                    } catch (Exception e) {
                        C14994c.m68248d("HONORDeviceIDHelper", e);
                        context = this.mContext;
                        serviceConnection = this.serviceConnection;
                    }
                    context.unbindService(serviceConnection);
                } catch (Throwable th) {
                    this.mContext.unbindService(this.serviceConnection);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            C14994c.m68247d("HONORDeviceIDHelper", "getOAID honor service not found" + th2);
        }
        return c15018c.aUF;
    }

    public final String getOAID() {
        String string;
        try {
            string = Settings.Global.getString(this.mContext.getContentResolver(), "oaid");
        } catch (Throwable th) {
            th = th;
            string = "";
        }
        try {
            if (TextUtils.isEmpty(string)) {
                string = Settings.Secure.getString(this.mContext.getContentResolver(), "oaid");
            }
            C14994c.m68254i("HONORDeviceIDHelper", "getOAID secure: " + string);
        } catch (Throwable th2) {
            th = th2;
            C14994c.printStackTrace(th);
        }
        if (string != null && !string.isEmpty()) {
            return string;
        }
        C15018c.c cVarM68463MP = m68463MP();
        return cVarM68463MP != null ? cVarM68463MP.f59622id : "";
    }
}
