package com.smartdigimkt.p1321f;

import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;

/* JADX INFO: renamed from: com.smartdigimkt.f.j */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17828j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18074c f65956a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17839u f65957b;

    public RunnableC17828j(C17839u c17839u, AbstractC18074c abstractC18074c) {
        this.f65957b = c17839u;
        this.f65956a = abstractC18074c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC18075d abstractC18075d;
        AbstractC18074c abstractC18074c = this.f65956a;
        if (abstractC18074c == null || (abstractC18075d = abstractC18074c.f66791w) == null || abstractC18075d.f66918p1 != 1) {
            return;
        }
        this.f65957b.f65993j.put(abstractC18074c.f66781m, abstractC18074c);
        C17839u.m76804a(this.f65957b);
    }
}
