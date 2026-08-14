package p007cj.mobile.p013jt.common.oaid.helper;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.helper.f */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC2195f implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2196g f3093a;

    public ServiceConnectionC2195f(C2196g c2196g) {
        this.f3093a = c2196g;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.f3093a.f3095b.put(iBinder);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
