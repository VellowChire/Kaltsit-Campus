package com.smartdigimkt.p1339i;

import com.smartdigimkt.p1327g.C17892r;

/* JADX INFO: renamed from: com.smartdigimkt.i.d */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18025d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17892r f66635a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18030i f66636b;

    public RunnableC18025d(C18030i c18030i, C17892r c17892r) {
        this.f66636b = c18030i;
        this.f66635a = c17892r;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f66636b.m77033a(this.f66635a);
        this.f66636b.m77034a(this.f66635a, 0L, 100L, true);
    }
}
