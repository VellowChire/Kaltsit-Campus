package com.kwad.sdk.utils;

import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15527e;

/* JADX INFO: renamed from: com.kwad.sdk.utils.bi */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractRunnableC15583bi implements Runnable {
    private boolean needReport;

    public abstract void doTask();

    public AbstractRunnableC15583bi() {
        this.needReport = true;
    }

    public AbstractRunnableC15583bi(boolean z) {
        this.needReport = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC15527e interfaceC15527e;
        try {
            doTask();
        } catch (Throwable th) {
            if (!this.needReport || (interfaceC15527e = (InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class)) == null) {
                return;
            }
            interfaceC15527e.gatherException(th);
        }
    }
}
