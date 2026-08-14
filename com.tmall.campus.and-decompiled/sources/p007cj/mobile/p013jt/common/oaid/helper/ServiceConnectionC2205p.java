package p007cj.mobile.p013jt.common.oaid.helper;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.helper.p */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC2205p implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2206q f3113a;

    public ServiceConnectionC2205p(C2206q c2206q) {
        this.f3113a = c2206q;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.f3113a.f3115b.put(iBinder);
        } catch (Throwable th) {
            th.printStackTrace();
            this.f3113a.m1392a();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f3113a.f3116c = false;
    }
}
