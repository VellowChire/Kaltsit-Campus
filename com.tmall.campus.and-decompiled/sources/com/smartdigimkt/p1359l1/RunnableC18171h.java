package com.smartdigimkt.p1359l1;

/* JADX INFO: renamed from: com.smartdigimkt.l1.h */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18171h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18183t f67556a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18180q f67557b;

    public RunnableC18171h(C18180q c18180q, C18183t c18183t) {
        this.f67557b = c18180q;
        this.f67556a = c18183t;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC18164a interfaceC18164a = this.f67557b.f67576g;
        if (interfaceC18164a != null) {
            interfaceC18164a.onAdShow(this.f67556a);
        }
    }
}
