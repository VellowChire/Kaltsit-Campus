package com.smartdigimkt.p1339i;

import com.smartdigimkt.p1327g.C17892r;

/* JADX INFO: renamed from: com.smartdigimkt.i.e */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18026e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17892r f66637a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18030i f66638b;

    public RunnableC18026e(C18030i c18030i, C17892r c17892r) {
        this.f66638b = c18030i;
        this.f66637a = c17892r;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f66638b.m77033a(this.f66637a);
        this.f66638b.m77034a(this.f66637a, 0L, 100L, true);
    }
}
