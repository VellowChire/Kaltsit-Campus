package com.smartdigimkt.p1342i2;

import com.smartdigimkt.p1330g2.C17963m;
import com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.BaseIncentiveTaskView;

/* JADX INFO: renamed from: com.smartdigimkt.i2.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18057a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseIncentiveTaskView f66716a;

    public RunnableC18057a(BaseIncentiveTaskView baseIncentiveTaskView) {
        this.f66716a = baseIncentiveTaskView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC18059c interfaceC18059c = this.f66716a.f69809b;
        if (interfaceC18059c != null) {
            ((C17963m) interfaceC18059c).m76941a();
        }
    }
}
