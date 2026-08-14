package com.smartdigimkt.p1395r0;

import com.smartdigimkt.p1286a.AbstractC17458a;
import com.smartdigimkt.p1322f0.C17845c;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: renamed from: com.smartdigimkt.r0.t */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18565t implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17845c f68513a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18569x f68514b;

    public RunnableC18565t(C18569x c18569x, C17845c c17845c, C18570y c18570y, C18571z c18571z, IOException iOException, boolean z) {
        this.f68514b = c18569x;
        this.f68513a = c17845c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17845c c17845c = this.f68513a;
        C18569x c18569x = this.f68514b;
        c17845c.m76820a(c18569x.f68521a, c18569x.f68522b);
        Iterator it = c17845c.f66014a.iterator();
        if (it.hasNext()) {
            AbstractC17458a.m76463a(it.next());
            throw null;
        }
    }
}
