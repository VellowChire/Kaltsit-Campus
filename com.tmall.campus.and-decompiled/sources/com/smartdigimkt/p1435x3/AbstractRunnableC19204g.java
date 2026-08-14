package com.smartdigimkt.p1435x3;

/* JADX INFO: renamed from: com.smartdigimkt.x3.g */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractRunnableC19204g implements Runnable {

    /* JADX INFO: renamed from: a */
    public String f70789a = "sdm_default_thread";

    /* JADX INFO: renamed from: b */
    public abstract void mo77300b();

    @Override // java.lang.Runnable
    public final void run() {
        Thread.currentThread().setName(this.f70789a);
        mo77300b();
    }
}
