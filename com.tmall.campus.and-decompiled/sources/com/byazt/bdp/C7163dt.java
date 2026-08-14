package com.byazt.bdp;

import com.byazt.p430ib.C8252n;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.bdp.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1030, 71})
public final class C7163dt {

    /* JADX INFO: renamed from: vf */
    public final Set<C8252n> f29867vf = new LinkedHashSet();

    /* JADX INFO: renamed from: vf */
    public synchronized void m29304vf(C8252n c8252n) {
        this.f29867vf.add(c8252n);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m29302a(C8252n c8252n) {
        this.f29867vf.remove(c8252n);
    }

    /* JADX INFO: renamed from: t */
    public synchronized boolean m29303t(C8252n c8252n) {
        return this.f29867vf.contains(c8252n);
    }
}
