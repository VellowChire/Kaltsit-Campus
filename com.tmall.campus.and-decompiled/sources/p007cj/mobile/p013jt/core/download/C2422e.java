package p007cj.mobile.p013jt.core.download;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.atomic.AtomicInteger;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.track.C2283b;
import p007cj.mobile.p013jt.common.track.event.C2293g;
import p007cj.mobile.p013jt.common.utils.C2314g;

/* JADX INFO: renamed from: cj.mobile.jt.core.download.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2422e extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            C2168a.m1342d("InstallSuccessReceiver." + action);
            if ("android.intent.action.PACKAGE_ADDED".equals(action)) {
                intent.getData().getSchemeSpecificPart();
                AtomicInteger atomicInteger = C2424g.f3557h;
                C2283b.m1456a(AbstractC2423f.f3556a.m1635c().f3548h, new C2293g(C2314g.f3266e));
            }
        }
    }
}
