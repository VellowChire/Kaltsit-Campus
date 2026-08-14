package com.smartdigimkt.p1300c;

import com.hollywood.nexus.ArcherBridge;
import com.smartdigimkt.p1442y4.AbstractC19244h;

/* JADX INFO: renamed from: com.smartdigimkt.c.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C17568f implements ArcherBridge {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC17569g f65187a;

    public C17568f(RunnableC17569g runnableC17569g) {
        this.f65187a = runnableC17569g;
    }

    public final Object getDateObject() {
        return this.f65187a.f65189b.f65199i;
    }

    public final int getSdkType() {
        return AbstractC19244h.m78255C() ? 0 : 2;
    }

    public final String getUserAgent() {
        return this.f65187a.f65189b.f65200j;
    }

    public final boolean supportURAction() {
        return this.f65187a.f65189b.f65202l;
    }
}
