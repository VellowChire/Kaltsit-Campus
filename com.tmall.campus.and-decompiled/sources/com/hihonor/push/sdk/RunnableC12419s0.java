package com.hihonor.push.sdk;

/* JADX INFO: renamed from: com.hihonor.push.sdk.s0 */
/* JADX INFO: loaded from: classes4.dex */
public class RunnableC12419s0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12375a1 f52726a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12421t0 f52727b;

    public RunnableC12419s0(C12421t0 c12421t0, C12375a1 c12375a1) {
        this.f52727b = c12421t0;
        this.f52726a = c12375a1;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f52727b.f52732c) {
            try {
                InterfaceC12403k0<TResult> interfaceC12403k0 = this.f52727b.f52731b;
                if (interfaceC12403k0 != 0) {
                    interfaceC12403k0.mo56018a(this.f52726a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
