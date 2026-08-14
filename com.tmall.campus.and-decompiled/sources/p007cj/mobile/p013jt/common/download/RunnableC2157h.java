package p007cj.mobile.p013jt.common.download;

import p007cj.mobile.p013jt.common.track.C2283b;
import p007cj.mobile.p013jt.common.track.event.C2295i;
import p007cj.mobile.p013jt.common.utils.C2299b;

/* JADX INFO: renamed from: cj.mobile.jt.common.download.h */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2157h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC2159j f3029a;

    public RunnableC2157h(RunnableC2159j runnableC2159j, C2153d c2153d) {
        this.f3029a = runnableC2159j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (C2299b c2299b : this.f3029a.f3033c.values()) {
            C2283b.m1456a(c2299b.f3223a.m1692f(), new C2295i(c2299b.f3223a.f3684a));
        }
    }
}
