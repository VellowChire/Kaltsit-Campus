package com.smartdigimkt.p1339i;

/* JADX INFO: renamed from: com.smartdigimkt.i.g */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18028g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f66641a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18030i f66642b;

    public RunnableC18028g(C18030i c18030i, int i) {
        this.f66642b = c18030i;
        this.f66641a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f66642b.f66645a.cancel(this.f66641a);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
