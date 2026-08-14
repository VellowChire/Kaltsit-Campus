package com.kwad.components.core.pfmonitor;

import com.kwad.components.core.pfmonitor.C13898b;
import com.kwad.components.core.pfmonitor.model.C13903c;
import com.kwad.components.core.pfmonitor.model.C13905e;
import com.kwad.sdk.core.p1107d.C14994c;
import java.io.File;

/* JADX INFO: renamed from: com.kwad.components.core.pfmonitor.a */
/* JADX INFO: loaded from: classes5.dex */
final class RunnableC13897a implements C13898b.b, Runnable {
    private C13905e aig;
    private C13903c aih;
    private int aii = 0;
    private final int aij;

    public RunnableC13897a(C13905e c13905e, int i) {
        this.aij = i;
        this.aig = c13905e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.aii = 1;
        try {
            C13903c c13903cM64469a = C13898b.m64469a(new File(this.aig.m64490vv()), null, this.aij, this);
            this.aih = c13903cM64469a;
            c13903cM64469a.m64482a(this.aig);
            this.aii = 2;
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            this.aii = 3;
        }
        if (this.aih == null) {
            this.aii = 3;
        }
    }

    public final int getStatus() {
        return this.aii;
    }

    /* JADX INFO: renamed from: vr */
    public final C13903c m64468vr() {
        if (this.aii == 2) {
            return this.aih;
        }
        return null;
    }
}
