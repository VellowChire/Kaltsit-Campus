package p007cj.mobile.p013jt.common.oaid.helper;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.helper.a */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC2190a implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2191b f3085a;

    public ServiceConnectionC2190a(C2191b c2191b) {
        this.f3085a = c2191b;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.f3085a.f3087b.put(iBinder);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
