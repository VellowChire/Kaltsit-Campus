package com.kwad.sdk.p1154i;

/* JADX INFO: renamed from: com.kwad.sdk.i.n */
/* JADX INFO: loaded from: classes5.dex */
abstract class AbstractRunnableC15366n implements Runnable {
    public abstract void doTask();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            doTask();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
