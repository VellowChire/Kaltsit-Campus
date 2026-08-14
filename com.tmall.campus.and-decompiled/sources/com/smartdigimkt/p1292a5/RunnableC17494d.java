package com.smartdigimkt.p1292a5;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.smartdigimkt.a5.d */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17494d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17495e f65032a;

    public RunnableC17494d(C17495e c17495e) {
        this.f65032a = c17495e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17495e c17495e = this.f65032a;
        c17495e.f65037e = false;
        WeakReference weakReference = c17495e.f65034b;
        InterfaceC17497g interfaceC17497g = weakReference != null ? (InterfaceC17497g) weakReference.get() : null;
        if (interfaceC17497g != null) {
            interfaceC17497g.timeUpRefreshView();
        } else {
            c17495e.m76490a();
        }
    }
}
