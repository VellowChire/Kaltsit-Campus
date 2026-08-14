package com.smartdigimkt.p1395r0;

import com.smartdigimkt.p1286a.AbstractC17458a;
import com.smartdigimkt.p1322f0.C17845c;
import java.util.Iterator;

/* JADX INFO: renamed from: com.smartdigimkt.r0.s */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18564s implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17845c f68511a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18569x f68512b;

    public RunnableC18564s(C18569x c18569x, C17845c c17845c, C18570y c18570y, C18571z c18571z) {
        this.f68512b = c18569x;
        this.f68511a = c17845c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17845c c17845c = this.f68511a;
        C18569x c18569x = this.f68512b;
        c17845c.m76820a(c18569x.f68521a, c18569x.f68522b);
        Iterator it = c17845c.f66014a.iterator();
        if (it.hasNext()) {
            AbstractC17458a.m76463a(it.next());
            throw null;
        }
    }
}
