package com.smartdigimkt.p1442y4;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.smartdigimkt.y4.b */
/* JADX INFO: loaded from: classes6.dex */
public final class ServiceConnectionC19236b implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public boolean f70915a = false;

    /* JADX INFO: renamed from: b */
    public final LinkedBlockingQueue f70916b = new LinkedBlockingQueue(1);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.f70916b.put(iBinder);
        } catch (InterruptedException unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
