package com.smartdigimkt.p1414u0;

import com.smartdigimkt.p1395r0.C18543e0;
import com.smartdigimkt.p1395r0.C18546g;
import com.smartdigimkt.p1395r0.C18550i;

/* JADX INFO: renamed from: com.smartdigimkt.u0.y */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18999y implements Runnable {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18998x f70145a;

    public RunnableC18999y(InterfaceC18998x interfaceC18998x) {
        this.f70145a = interfaceC18998x;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18550i c18550i = (C18550i) this.f70145a;
        for (C18543e0 c18543e0 : c18550i.f68468q) {
            c18543e0.m77532d();
        }
        C18546g c18546g = c18550i.f68461j;
        if (c18546g.f68433c != null) {
            c18546g.f68433c = null;
        }
    }
}
