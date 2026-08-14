package com.smartdigimkt.p1395r0;

import com.smartdigimkt.p1286a.AbstractC17458a;
import com.smartdigimkt.p1322f0.C17845c;
import java.util.Iterator;

/* JADX INFO: renamed from: com.smartdigimkt.r0.v */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18567v implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17845c f68517a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18569x f68518b;

    public RunnableC18567v(C18569x c18569x, C17845c c17845c, C18571z c18571z) {
        this.f68518b = c18569x;
        this.f68517a = c17845c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17845c c17845c = this.f68517a;
        C18569x c18569x = this.f68518b;
        c17845c.m76820a(c18569x.f68521a, c18569x.f68522b);
        Iterator it = c17845c.f66014a.iterator();
        if (it.hasNext()) {
            AbstractC17458a.m76463a(it.next());
            throw null;
        }
    }
}
