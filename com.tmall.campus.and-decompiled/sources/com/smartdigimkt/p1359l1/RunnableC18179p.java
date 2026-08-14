package com.smartdigimkt.p1359l1;

/* JADX INFO: renamed from: com.smartdigimkt.l1.p */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18179p implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f67568a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18180q f67569b;

    public RunnableC18179p(C18180q c18180q, int i) {
        this.f67569b = c18180q;
        this.f67568a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC18164a interfaceC18164a = this.f67569b.f67576g;
        if (interfaceC18164a == null || !(interfaceC18164a instanceof InterfaceC18181r)) {
            return;
        }
        ((InterfaceC18181r) interfaceC18164a).mo76492a(this.f67568a);
    }
}
