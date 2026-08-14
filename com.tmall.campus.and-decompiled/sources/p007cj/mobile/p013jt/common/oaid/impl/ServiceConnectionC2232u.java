package p007cj.mobile.p013jt.common.oaid.impl;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Objects;
import p007cj.mobile.p013jt.common.oaid.C2188c;
import p007cj.mobile.p013jt.common.oaid.InterfaceC2186a;
import p007cj.mobile.p013jt.common.utils.C2355w0;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.u */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC2232u implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final Context f3146a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2186a f3147b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2231t f3148c;

    public ServiceConnectionC2232u(Context context, C2355w0 c2355w0, InterfaceC2231t interfaceC2231t) {
        if (context instanceof Application) {
            this.f3146a = context;
        } else {
            this.f3146a = context.getApplicationContext();
        }
        this.f3147b = c2355w0;
        this.f3148c = interfaceC2231t;
    }

    /* JADX INFO: renamed from: a */
    public static void m1398a(Context context, Intent intent, C2355w0 c2355w0, InterfaceC2231t interfaceC2231t) {
        ServiceConnectionC2232u serviceConnectionC2232u = new ServiceConnectionC2232u(context, c2355w0, interfaceC2231t);
        try {
            if (!serviceConnectionC2232u.f3146a.bindService(intent, serviceConnectionC2232u, 1)) {
                throw new C2188c("Service binding failed");
            }
            Objects.toString(intent);
        } catch (Exception e) {
            serviceConnectionC2232u.f3147b.mo1366a(e);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        componentName.getClassName();
        try {
            try {
                String strMo1396a = this.f3148c.mo1396a(iBinder);
                if (strMo1396a == null || strMo1396a.length() == 0) {
                    throw new C2188c("OAID/AAID acquire failed");
                }
                this.f3147b.mo1367a(strMo1396a);
                this.f3146a.unbindService(this);
                componentName.getClassName();
            } catch (Throwable th) {
                try {
                    this.f3146a.unbindService(this);
                    componentName.getClassName();
                } catch (Exception unused) {
                }
                try {
                    throw th;
                } catch (Exception e) {
                    this.f3147b.mo1366a(e);
                    this.f3146a.unbindService(this);
                    componentName.getClassName();
                }
            }
        } catch (Exception unused2) {
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        componentName.getClassName();
    }
}
