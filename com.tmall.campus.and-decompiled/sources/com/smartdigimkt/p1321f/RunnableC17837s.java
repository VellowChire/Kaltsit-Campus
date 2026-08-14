package com.smartdigimkt.p1321f;

import com.smartdigimkt.p1327g.C17889o;
import com.smartdigimkt.p1327g.C17892r;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;

/* JADX INFO: renamed from: com.smartdigimkt.f.s */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17837s implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17892r f65979a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17839u f65980b;

    public RunnableC17837s(C17839u c17839u, C17892r c17892r) {
        this.f65980b = c17839u;
        this.f65979a = c17892r;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC18075d abstractC18075d;
        C17892r c17892r = this.f65979a;
        C17889o c17889o = this.f65980b.f65998o;
        if (c17889o != null) {
            c17889o.m76851a(c17892r, "at_offer_action_3");
        }
        AbstractC18074c abstractC18074c = this.f65979a.f66147j;
        if (abstractC18074c != null && (abstractC18075d = abstractC18074c.f66791w) != null && abstractC18075d.f66918p1 == 1) {
            C17839u.m76804a(this.f65980b);
        }
        this.f65980b.m76815d(this.f65979a);
        this.f65980b.m76817f(this.f65979a);
    }
}
