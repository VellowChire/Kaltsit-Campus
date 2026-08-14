package com.smartdigimkt.p1359l1;

/* JADX INFO: renamed from: com.smartdigimkt.l1.m */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18176m implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18180q f67563a;

    public RunnableC18176m(C18180q c18180q) {
        this.f67563a = c18180q;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC18164a interfaceC18164a = this.f67563a.f67576g;
        if (interfaceC18164a != null) {
            interfaceC18164a.onAdClosed();
        }
    }
}
