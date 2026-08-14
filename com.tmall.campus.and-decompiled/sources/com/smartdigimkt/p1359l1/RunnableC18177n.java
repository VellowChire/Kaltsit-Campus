package com.smartdigimkt.p1359l1;

/* JADX INFO: renamed from: com.smartdigimkt.l1.n */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18177n implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f67564a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18180q f67565b;

    public RunnableC18177n(C18180q c18180q, boolean z) {
        this.f67565b = c18180q;
        this.f67564a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC18164a interfaceC18164a = this.f67565b.f67576g;
        if (interfaceC18164a != null) {
            interfaceC18164a.onDeeplinkCallback(this.f67564a);
        }
    }
}
