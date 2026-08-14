package com.smartdigimkt.p1321f;

import com.smartdigimkt.p1327g.C17890p;
import com.smartdigimkt.p1327g.C17892r;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.smartdigimkt.f.i */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17827i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17839u f65955a;

    public RunnableC17827i(C17839u c17839u) {
        this.f65955a = c17839u;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f65955a.f65991h == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f65955a.f65991h.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add((C17892r) this.f65955a.f65991h.get((String) it.next()));
        }
        C17890p c17890p = this.f65955a.f66000q;
        if (c17890p != null) {
            c17890p.m76855a(arrayList);
        }
    }
}
