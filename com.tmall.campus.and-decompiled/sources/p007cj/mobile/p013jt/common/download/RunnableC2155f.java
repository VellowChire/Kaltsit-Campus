package p007cj.mobile.p013jt.common.download;

import android.content.IntentFilter;
import java.io.File;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.track.C2283b;
import p007cj.mobile.p013jt.common.track.event.C2289c;
import p007cj.mobile.p013jt.common.utils.C2299b;
import p007cj.mobile.p013jt.common.utils.C2317h;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;

/* JADX INFO: renamed from: cj.mobile.jt.common.download.f */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2155f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ File f3026a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RunnableC2159j f3027b;

    public RunnableC2155f(RunnableC2159j runnableC2159j, C2153d c2153d, File file) {
        this.f3027b = runnableC2159j;
        this.f3026a = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (C2299b c2299b : this.f3027b.f3033c.values()) {
            c2299b.getClass();
            File file = this.f3026a;
            C2168a.m1335a("down success file " + file.getPath());
            C2283b.m1456a(c2299b.f3223a.m1689c(), new C2289c(c2299b.f3223a.f3684a));
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter.addDataScheme("package");
            JuTuiAdSdk.getAppContext().registerReceiver(new C2151b(), intentFilter);
            C2317h.m1498c(JuTuiAdSdk.getAppContext(), file.getPath());
        }
    }
}
