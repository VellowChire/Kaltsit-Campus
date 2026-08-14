package com.smartdigimkt.p1375o;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.smartdigimkt.p1363m.InterfaceC18194a;

/* JADX INFO: renamed from: com.smartdigimkt.o.h */
/* JADX INFO: loaded from: classes6.dex */
public final class ServiceConnectionC18368h implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final Context f68041a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18194a f68042b;

    /* JADX INFO: renamed from: c */
    public final C18366f f68043c;

    public ServiceConnectionC18368h(Context context, C18361a c18361a, C18366f c18366f) {
        if (context instanceof Application) {
            this.f68041a = context;
        } else {
            this.f68041a = context.getApplicationContext();
        }
        this.f68042b = c18361a;
        this.f68043c = c18366f;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        componentName.getClassName();
        try {
            try {
                this.f68043c.getClass();
                String strM77366a = C18366f.m77366a(iBinder);
                if (strM77366a == null || strM77366a.isEmpty()) {
                    throw new RuntimeException("OAID acquire failed");
                }
                if ("oaid".equalsIgnoreCase(strM77366a)) {
                    throw new RuntimeException("Invalid OAID");
                }
                this.f68042b.mo77270a(strM77366a, false);
                try {
                    this.f68041a.unbindService(this);
                    componentName.getClassName();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Throwable th) {
                try {
                    this.f68041a.unbindService(this);
                    componentName.getClassName();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                throw th;
            }
        } catch (Exception e3) {
            this.f68042b.mo77269a(e3.getMessage());
            try {
                this.f68041a.unbindService(this);
                componentName.getClassName();
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        componentName.getClassName();
    }
}
