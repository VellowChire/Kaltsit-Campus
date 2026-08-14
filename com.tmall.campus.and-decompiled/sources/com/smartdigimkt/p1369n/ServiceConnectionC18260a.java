package com.smartdigimkt.p1369n;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: com.smartdigimkt.n.a */
/* JADX INFO: loaded from: classes6.dex */
public final class ServiceConnectionC18260a implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18262b f67816a;

    public ServiceConnectionC18260a(C18262b c18262b) {
        this.f67816a = c18262b;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.f67816a.f67819b.put(iBinder);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
