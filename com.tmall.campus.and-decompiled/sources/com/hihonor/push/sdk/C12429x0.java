package com.hihonor.push.sdk;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.hihonor.push.sdk.x0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C12429x0<TResult> implements InterfaceC12401j0<TResult> {

    /* JADX INFO: renamed from: a */
    public Executor f52748a;

    /* JADX INFO: renamed from: b */
    public InterfaceC12407m0<TResult> f52749b;

    /* JADX INFO: renamed from: c */
    public final Object f52750c = new Object();

    public C12429x0(Executor executor, InterfaceC12407m0<TResult> interfaceC12407m0) {
        this.f52749b = interfaceC12407m0;
        this.f52748a = executor;
    }

    @Override // com.hihonor.push.sdk.InterfaceC12401j0
    /* JADX INFO: renamed from: a */
    public final void mo56060a(C12375a1 c12375a1) {
        if (c12375a1.m56025e()) {
            c12375a1.m56024d();
            this.f52748a.execute(new RunnableC12427w0(this, c12375a1));
        }
    }
}
