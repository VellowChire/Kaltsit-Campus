package p007cj.mobile.p013jt.common.download;

import java.util.Iterator;
import p007cj.mobile.p013jt.common.utils.C2299b;

/* JADX INFO: renamed from: cj.mobile.jt.common.download.g */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2156g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC2159j f3028a;

    public RunnableC2156g(RunnableC2159j runnableC2159j, C2153d c2153d, String str) {
        this.f3028a = runnableC2159j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.f3028a.f3033c.values().iterator();
        while (it.hasNext()) {
            ((C2299b) it.next()).getClass();
        }
    }
}
