package p007cj.mobile.p013jt.common.oaid.helper;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import p007cj.mobile.p013jt.common.oaid.interfaces.C2240c;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.helper.h */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC2197h implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2198i f3097a;

    public ServiceConnectionC2197h(C2198i c2198i) {
        this.f3097a = c2198i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f3097a.f3099b = new C2240c(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
