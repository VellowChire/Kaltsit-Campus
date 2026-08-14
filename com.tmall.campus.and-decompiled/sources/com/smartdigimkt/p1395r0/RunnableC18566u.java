package com.smartdigimkt.p1395r0;

import com.smartdigimkt.p1286a.AbstractC17458a;
import com.smartdigimkt.p1322f0.C17843a;
import com.smartdigimkt.p1322f0.C17844b;
import com.smartdigimkt.p1322f0.C17845c;
import java.util.Iterator;

/* JADX INFO: renamed from: com.smartdigimkt.r0.u */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18566u implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17845c f68515a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18569x f68516b;

    public RunnableC18566u(C18569x c18569x, C17845c c17845c) {
        this.f68516b = c18569x;
        this.f68515a = c17845c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17845c c17845c = this.f68515a;
        C18569x c18569x = this.f68516b;
        int i = c18569x.f68521a;
        C18558m c18558m = c18569x.f68522b;
        C17843a c17843a = c17845c.f66017d;
        c17843a.getClass();
        c17843a.f66009d = new C17844b(i, c18558m);
        c17845c.m76820a(i, c18558m);
        Iterator it = c17845c.f66014a.iterator();
        if (it.hasNext()) {
            AbstractC17458a.m76463a(it.next());
            throw null;
        }
    }
}
