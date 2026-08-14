package p007cj.mobile.p013jt.common.download;

import java.util.Iterator;
import p007cj.mobile.p013jt.common.utils.C2299b;

/* JADX INFO: renamed from: cj.mobile.jt.common.download.e */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2154e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC2159j f3025a;

    public RunnableC2154e(RunnableC2159j runnableC2159j, C2153d c2153d) {
        this.f3025a = runnableC2159j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.f3025a.f3033c.values().iterator();
        while (it.hasNext()) {
            ((C2299b) it.next()).getClass();
        }
    }
}
