package com.smartdigimkt.p1405s4;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.smartdigimkt.s4.n */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18886n implements Runnable {

    /* JADX INFO: renamed from: a */
    public final String f68935a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18887o f68936b;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f68937c = new AtomicBoolean();

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C18888p f68938d;

    public RunnableC18886n(C18888p c18888p, String str, InterfaceC18887o interfaceC18887o) {
        this.f68938d = c18888p;
        this.f68935a = str;
        this.f68936b = interfaceC18887o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f68936b.mo77658a(this.f68937c);
        } finally {
            this.f68938d.f68939a.remove(this.f68935a);
        }
    }
}
