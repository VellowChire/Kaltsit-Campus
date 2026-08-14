package com.hihonor.push.sdk;

/* JADX INFO: renamed from: com.hihonor.push.sdk.w0 */
/* JADX INFO: loaded from: classes4.dex */
public class RunnableC12427w0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12375a1 f52745a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12429x0 f52746b;

    public RunnableC12427w0(C12429x0 c12429x0, C12375a1 c12375a1) {
        this.f52746b = c12429x0;
        this.f52745a = c12375a1;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f52746b.f52750c) {
            try {
                Object obj = this.f52746b.f52749b;
                if (obj != null) {
                    this.f52745a.m56023c();
                    ((C12431y0) obj).f52753a.countDown();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
