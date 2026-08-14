package com.smartdigimkt.p1339i;

import com.smartdigimkt.p1327g.C17892r;

/* JADX INFO: renamed from: com.smartdigimkt.i.c */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18024c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17892r f66633a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18030i f66634b;

    public RunnableC18024c(C18030i c18030i, C17892r c17892r) {
        this.f66634b = c18030i;
        this.f66633a = c17892r;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f66634b.m77033a(this.f66633a);
        this.f66634b.m77034a(this.f66633a, 100L, 100L, true);
    }
}
