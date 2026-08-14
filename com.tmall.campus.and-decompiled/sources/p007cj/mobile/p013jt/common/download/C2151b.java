package p007cj.mobile.p013jt.common.download;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.atomic.AtomicInteger;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.track.C2283b;
import p007cj.mobile.p013jt.common.track.event.C2293g;
import p007cj.mobile.p013jt.common.utils.C2314g;
import p007cj.mobile.p013jt.core.download.AbstractC2423f;
import p007cj.mobile.p013jt.core.download.C2424g;

/* JADX INFO: renamed from: cj.mobile.jt.common.download.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2151b extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            C2168a.m1343e("InstallReceiver." + action);
            if (!"android.intent.action.PACKAGE_ADDED".equals(action) || intent.getData() == null) {
                return;
            }
            intent.getData().getSchemeSpecificPart();
            AtomicInteger atomicInteger = C2424g.f3557h;
            C2283b.m1456a(AbstractC2423f.f3556a.m1635c().f3548h, new C2293g(C2314g.f3266e));
            context.unregisterReceiver(this);
        }
    }
}
