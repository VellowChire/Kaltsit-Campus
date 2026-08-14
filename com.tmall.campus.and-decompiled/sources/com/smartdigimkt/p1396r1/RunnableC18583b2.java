package com.smartdigimkt.p1396r1;

import com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.b2 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18583b2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseSplashATView f68540a;

    public RunnableC18583b2(BaseSplashATView baseSplashATView) {
        this.f68540a = baseSplashATView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18648j3 c18648j3 = this.f68540a.f69157J;
        if (c18648j3.f68613b != null) {
            c18648j3.f68612a.post(new RunnableC18640i3(c18648j3));
        }
    }
}
