package com.smartdigimkt.p1396r1;

import com.smartdigimkt.sdk.basead.p1406ui.SpreadAnimLayout;

/* JADX INFO: renamed from: com.smartdigimkt.r1.j6 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18651j6 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SpreadAnimLayout f68617a;

    public RunnableC18651j6(SpreadAnimLayout spreadAnimLayout) {
        this.f68617a = spreadAnimLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f68617a.startSpreadAnimation();
    }
}
