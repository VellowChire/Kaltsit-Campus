package com.smartdigimkt.p1411t3;

/* JADX INFO: renamed from: com.smartdigimkt.t3.e */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18967e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceRunnableC18964b f70056a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18968f f70057b;

    public RunnableC18967e(C18968f c18968f, InterfaceRunnableC18964b interfaceRunnableC18964b) {
        this.f70057b = c18968f;
        this.f70056a = interfaceRunnableC18964b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f70056a.run();
        } finally {
            this.f70057b.f70060c.remove(this.f70056a);
        }
    }
}
