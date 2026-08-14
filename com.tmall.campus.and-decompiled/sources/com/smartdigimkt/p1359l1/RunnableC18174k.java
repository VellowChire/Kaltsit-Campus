package com.smartdigimkt.p1359l1;

/* JADX INFO: renamed from: com.smartdigimkt.l1.k */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18174k implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18180q f67561a;

    public RunnableC18174k(C18180q c18180q) {
        this.f67561a = c18180q;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC18164a interfaceC18164a = this.f67561a.f67576g;
        if (interfaceC18164a == null || !(interfaceC18164a instanceof InterfaceC18170g)) {
            return;
        }
        ((InterfaceC18170g) interfaceC18164a).onVideoAdPlayEnd();
    }
}
