package p007cj.mobile.p013jt.common.oaid.helper;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.helper.t */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC2209t implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2210u f3123a;

    public ServiceConnectionC2209t(C2210u c2210u) {
        this.f3123a = c2210u;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.f3123a.f3127d.put(iBinder);
        } catch (Throwable th) {
            th.printStackTrace();
            this.f3123a.m1394a();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f3123a.f3126c = false;
    }
}
