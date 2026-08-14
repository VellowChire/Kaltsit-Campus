package com.smartdigimkt.p1359l1;

/* JADX INFO: renamed from: com.smartdigimkt.l1.i */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18172i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18183t f67558a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18180q f67559b;

    public RunnableC18172i(C18180q c18180q, C18183t c18183t) {
        this.f67559b = c18180q;
        this.f67558a = c18183t;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC18164a interfaceC18164a = this.f67559b.f67576g;
        if (interfaceC18164a != null) {
            interfaceC18164a.onAdClick(this.f67558a);
        }
    }
}
