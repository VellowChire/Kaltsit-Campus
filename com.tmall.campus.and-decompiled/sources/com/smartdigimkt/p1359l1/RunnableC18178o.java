package com.smartdigimkt.p1359l1;

import com.smartdigimkt.p1308d0.C17633f;

/* JADX INFO: renamed from: com.smartdigimkt.l1.o */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18178o implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17633f f67566a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18180q f67567b;

    public RunnableC18178o(C18180q c18180q, C17633f c17633f) {
        this.f67567b = c18180q;
        this.f67566a = c17633f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC18164a interfaceC18164a = this.f67567b.f67576g;
        if (interfaceC18164a != null) {
            interfaceC18164a.onShowFailed(this.f67566a);
        }
    }
}
