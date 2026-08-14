package com.smartdigimkt.p1359l1;

/* JADX INFO: renamed from: com.smartdigimkt.l1.l */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18175l implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18180q f67562a;

    public RunnableC18175l(C18180q c18180q) {
        this.f67562a = c18180q;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC18164a interfaceC18164a = this.f67562a.f67576g;
        if (interfaceC18164a == null || !(interfaceC18164a instanceof InterfaceC18170g)) {
            return;
        }
        ((InterfaceC18170g) interfaceC18164a).onRewarded();
    }
}
