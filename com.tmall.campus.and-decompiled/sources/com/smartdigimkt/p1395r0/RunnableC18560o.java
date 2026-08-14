package com.smartdigimkt.p1395r0;

import com.smartdigimkt.p1315e0.AbstractC17758h0;
import com.smartdigimkt.p1322f0.C17843a;
import com.smartdigimkt.p1322f0.C17844b;
import com.smartdigimkt.p1322f0.C17845c;
import java.util.Iterator;

/* JADX INFO: renamed from: com.smartdigimkt.r0.o */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18560o implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17845c f68503a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18569x f68504b;

    public RunnableC18560o(C18569x c18569x, C17845c c17845c) {
        this.f68504b = c18569x;
        this.f68503a = c17845c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17845c c17845c = this.f68503a;
        C18569x c18569x = this.f68504b;
        int i = c18569x.f68521a;
        C18558m c18558m = c18569x.f68522b;
        C17843a c17843a = c17845c.f66017d;
        c17843a.f66006a.add(new C17844b(i, c18558m));
        if (c17843a.f66006a.size() == 1 && !c17843a.f66010e.m76713c() && !c17843a.f66006a.isEmpty()) {
            c17843a.f66008c = (C17844b) c17843a.f66006a.get(0);
        }
        c17845c.m76820a(i, c18558m);
        Iterator it = c17845c.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }
}
