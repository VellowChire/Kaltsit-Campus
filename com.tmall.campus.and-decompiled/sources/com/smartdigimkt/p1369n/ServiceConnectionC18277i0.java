package com.smartdigimkt.p1369n;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: com.smartdigimkt.n.i0 */
/* JADX INFO: loaded from: classes6.dex */
public final class ServiceConnectionC18277i0 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18279j0 f67839a;

    public ServiceConnectionC18277i0(C18279j0 c18279j0) {
        this.f67839a = c18279j0;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.f67839a.f67842b.put(iBinder);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
