package com.smartdigimkt.p1426w0;

import com.smartdigimkt.p1334h0.C18002c;

/* JADX INFO: renamed from: com.smartdigimkt.w0.r */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19164r implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18002c f70595a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19165s f70596b;

    public RunnableC19164r(C19165s c19165s, C18002c c18002c) {
        this.f70596b = c19165s;
        this.f70595a = c18002c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f70595a) {
        }
        this.f70596b.f70598b.mo76682b(this.f70595a);
    }
}
