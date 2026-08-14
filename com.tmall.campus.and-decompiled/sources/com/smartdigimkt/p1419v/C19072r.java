package com.smartdigimkt.p1419v;

import com.smartdigimkt.p1379o3.InterfaceC18411a;
import com.smartdigimkt.p1425w.C19131e;
import com.smartdigimkt.p1435x3.C19202e;

/* JADX INFO: renamed from: com.smartdigimkt.v.r */
/* JADX INFO: loaded from: classes6.dex */
public final class C19072r implements InterfaceC18411a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC19073s f70304a;

    public C19072r(RunnableC19073s runnableC19073s) {
        this.f70304a = runnableC19073s;
    }

    @Override // com.smartdigimkt.p1379o3.InterfaceC18411a
    /* JADX INFO: renamed from: a */
    public final void mo77394a(boolean z) {
        if (z) {
            C19202e.m78157a().m78165c(new RunnableC19071q(this));
            return;
        }
        C19131e c19131e = this.f70304a.f70306b.f70315f;
        if (c19131e != null) {
            c19131e.mo77039c();
        }
    }
}
