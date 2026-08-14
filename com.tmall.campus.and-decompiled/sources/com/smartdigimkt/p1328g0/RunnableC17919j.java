package com.smartdigimkt.p1328g0;

import com.smartdigimkt.p1334h0.C18002c;

/* JADX INFO: renamed from: com.smartdigimkt.g0.j */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17919j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18002c f66359a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17921l f66360b;

    public RunnableC17919j(C17921l c17921l, C18002c c18002c) {
        this.f66360b = c17921l;
        this.f66359a = c18002c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f66359a) {
        }
        this.f66360b.f66364b.mo76684c(this.f66359a);
    }
}
