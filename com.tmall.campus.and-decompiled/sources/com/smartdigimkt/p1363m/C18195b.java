package com.smartdigimkt.p1363m;

import com.smartdigimkt.odopt.api.ATOaidBindHandler;
import com.smartdigimkt.p1381p.AbstractC18425f;

/* JADX INFO: renamed from: com.smartdigimkt.m.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18195b implements InterfaceC18194a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC18196c f67613a;

    public C18195b(RunnableC18196c runnableC18196c) {
        this.f67613a = runnableC18196c;
    }

    @Override // com.smartdigimkt.p1363m.InterfaceC18194a
    /* JADX INFO: renamed from: a */
    public final void mo77270a(String str, boolean z) {
        InterfaceC18194a interfaceC18194a = this.f67613a.f67614a;
        if (interfaceC18194a != null) {
            interfaceC18194a.mo77270a(str, z);
        }
    }

    @Override // com.smartdigimkt.p1363m.InterfaceC18194a
    /* JADX INFO: renamed from: a */
    public final void mo77269a(String str) {
        AbstractC18425f.m77407a(5, str);
        RunnableC18196c runnableC18196c = this.f67613a;
        ATOaidBindHandler.handleInitOaidBind(runnableC18196c.f67615b, runnableC18196c.f67614a);
    }
}
