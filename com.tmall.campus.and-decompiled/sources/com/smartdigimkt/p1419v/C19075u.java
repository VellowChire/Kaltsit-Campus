package com.smartdigimkt.p1419v;

import com.smartdigimkt.p1379o3.InterfaceC18411a;
import com.smartdigimkt.p1425w.C19131e;
import com.smartdigimkt.p1435x3.C19202e;

/* JADX INFO: renamed from: com.smartdigimkt.v.u */
/* JADX INFO: loaded from: classes6.dex */
public final class C19075u implements InterfaceC18411a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f70308a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19078x f70309b;

    public C19075u(C19078x c19078x, int i) {
        this.f70309b = c19078x;
        this.f70308a = i;
    }

    @Override // com.smartdigimkt.p1379o3.InterfaceC18411a
    /* JADX INFO: renamed from: a */
    public final void mo77394a(boolean z) {
        if (z) {
            C19202e.m78157a().m78165c(new RunnableC19074t(this));
            return;
        }
        C19131e c19131e = this.f70309b.f70315f;
        if (c19131e != null) {
            c19131e.mo77039c();
        }
    }
}
