package com.smartdigimkt.p1369n;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: com.smartdigimkt.n.l0 */
/* JADX INFO: loaded from: classes6.dex */
public final class ServiceConnectionC18283l0 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18285m0 f67846a;

    public ServiceConnectionC18283l0(C18285m0 c18285m0) {
        this.f67846a = c18285m0;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f67846a.f67852b = new C18281k0(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
