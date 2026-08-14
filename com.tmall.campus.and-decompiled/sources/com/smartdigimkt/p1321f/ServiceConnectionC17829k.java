package com.smartdigimkt.p1321f;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.smartdigimkt.p1351k.BinderC18119b;

/* JADX INFO: renamed from: com.smartdigimkt.f.k */
/* JADX INFO: loaded from: classes6.dex */
public final class ServiceConnectionC17829k implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17839u f65958a;

    public ServiceConnectionC17829k(C17839u c17839u) {
        this.f65958a = c17839u;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.f65958a.f65996m = (BinderC18119b) iBinder;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f65958a.f65996m = null;
    }
}
