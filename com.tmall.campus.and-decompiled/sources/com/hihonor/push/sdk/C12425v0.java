package com.hihonor.push.sdk;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.hihonor.push.sdk.v0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C12425v0<TResult> implements InterfaceC12401j0<TResult> {

    /* JADX INFO: renamed from: a */
    public Executor f52740a;

    /* JADX INFO: renamed from: b */
    public InterfaceC12405l0 f52741b;

    /* JADX INFO: renamed from: c */
    public final Object f52742c = new Object();

    public C12425v0(Executor executor, InterfaceC12405l0 interfaceC12405l0) {
        this.f52741b = interfaceC12405l0;
        this.f52740a = executor;
    }

    @Override // com.hihonor.push.sdk.InterfaceC12401j0
    /* JADX INFO: renamed from: a */
    public final void mo56060a(C12375a1 c12375a1) {
        if (c12375a1.m56025e()) {
            return;
        }
        c12375a1.m56024d();
        this.f52740a.execute(new RunnableC12423u0(this, c12375a1));
    }
}
