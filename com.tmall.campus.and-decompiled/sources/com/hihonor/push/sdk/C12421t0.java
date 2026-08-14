package com.hihonor.push.sdk;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.hihonor.push.sdk.t0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C12421t0<TResult> implements InterfaceC12401j0<TResult> {

    /* JADX INFO: renamed from: a */
    public Executor f52730a;

    /* JADX INFO: renamed from: b */
    public InterfaceC12403k0<TResult> f52731b;

    /* JADX INFO: renamed from: c */
    public final Object f52732c = new Object();

    public C12421t0(Executor executor, InterfaceC12403k0<TResult> interfaceC12403k0) {
        this.f52731b = interfaceC12403k0;
        this.f52730a = executor;
    }

    @Override // com.hihonor.push.sdk.InterfaceC12401j0
    /* JADX INFO: renamed from: a */
    public final void mo56060a(C12375a1 c12375a1) {
        this.f52730a.execute(new RunnableC12419s0(this, c12375a1));
    }
}
