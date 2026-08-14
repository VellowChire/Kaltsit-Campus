package p007cj.mobile.p013jt.common.net.monitor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.List;

/* JADX INFO: renamed from: cj.mobile.jt.common.net.monitor.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2182a extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2184c f3077a;

    public C2182a(C2184c c2184c) {
        this.f3077a = c2184c;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int iM1363a = this.f3077a.m1363a();
        C2184c c2184c = this.f3077a;
        if (c2184c.f3082d != iM1363a) {
            c2184c.f3082d = iM1363a;
            synchronized (c2184c.f3081c) {
                try {
                    List list = (List) c2184c.f3081c.clone();
                    if (list.size() > 0) {
                        list.get(0).getClass();
                        throw new ClassCastException();
                    }
                } catch (Exception unused) {
                }
            }
        }
    }
}
