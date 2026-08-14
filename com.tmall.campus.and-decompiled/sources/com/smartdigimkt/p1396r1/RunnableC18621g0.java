package com.smartdigimkt.p1396r1;

import com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.g0 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18621g0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseScreenATView f68581a;

    public RunnableC18621g0(BaseScreenATView baseScreenATView) {
        this.f68581a = baseScreenATView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18648j3 c18648j3 = this.f68581a.f69112h0;
        if (c18648j3 == null || c18648j3.f68613b == null) {
            return;
        }
        c18648j3.f68612a.post(new RunnableC18640i3(c18648j3));
    }
}
