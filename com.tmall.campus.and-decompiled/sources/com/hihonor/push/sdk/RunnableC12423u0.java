package com.hihonor.push.sdk;

/* JADX INFO: renamed from: com.hihonor.push.sdk.u0 */
/* JADX INFO: loaded from: classes4.dex */
public class RunnableC12423u0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12375a1 f52736a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12425v0 f52737b;

    public RunnableC12423u0(C12425v0 c12425v0, C12375a1 c12375a1) {
        this.f52737b = c12425v0;
        this.f52736a = c12375a1;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f52737b.f52742c) {
            try {
                InterfaceC12405l0 interfaceC12405l0 = this.f52737b.f52741b;
                if (interfaceC12405l0 != null) {
                    this.f52736a.m56022b();
                    ((C12431y0) interfaceC12405l0).f52753a.countDown();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
