package com.smartdigimkt.p1321f;

import com.smartdigimkt.p1327g.C17892r;
import com.smartdigimkt.p1327g.InterfaceC17888n;

/* JADX INFO: renamed from: com.smartdigimkt.f.p */
/* JADX INFO: loaded from: classes6.dex */
public final class C17834p implements InterfaceC17888n {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f65972a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17892r f65973b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17839u f65974c;

    public C17834p(C17839u c17839u, long j, C17892r c17892r) {
        this.f65974c = c17839u;
        this.f65972a = j;
        this.f65973b = c17892r;
    }

    @Override // com.smartdigimkt.p1327g.InterfaceC17888n
    public final void onCallback(C17892r c17892r) {
        if (c17892r.f66145h <= this.f65972a) {
            this.f65974c.m76811b(c17892r);
        } else {
            this.f65974c.m76818g(this.f65973b);
        }
    }
}
