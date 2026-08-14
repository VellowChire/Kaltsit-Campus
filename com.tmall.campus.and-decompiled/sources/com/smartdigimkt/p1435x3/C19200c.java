package com.smartdigimkt.p1435x3;

/* JADX INFO: renamed from: com.smartdigimkt.x3.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C19200c extends AbstractRunnableC19204g {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f70783b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Runnable f70784c;

    public C19200c(long j, Runnable runnable) {
        this.f70783b = j;
        this.f70784c = runnable;
    }

    @Override // com.smartdigimkt.p1435x3.AbstractRunnableC19204g
    /* JADX INFO: renamed from: b */
    public final void mo77300b() {
        long j = this.f70783b;
        if (j > 0) {
            try {
                Thread.sleep(j);
            } catch (InterruptedException unused) {
            }
        }
        this.f70784c.run();
    }
}
