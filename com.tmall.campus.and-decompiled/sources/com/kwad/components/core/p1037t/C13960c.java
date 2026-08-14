package com.kwad.components.core.p1037t;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.components.core.t.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13960c {
    private Set<b> alq;

    /* JADX INFO: renamed from: com.kwad.components.core.t.c$b */
    public interface b {
        void onPageClose();
    }

    public /* synthetic */ C13960c(byte b2) {
        this();
    }

    private C13960c() {
        this.alq = new HashSet();
    }

    /* JADX INFO: renamed from: com.kwad.components.core.t.c$a */
    public static class a {
        private static C13960c alr = new C13960c(0);
    }

    /* JADX INFO: renamed from: wG */
    public static C13960c m64684wG() {
        return a.alr;
    }

    /* JADX INFO: renamed from: a */
    public final void m64685a(b bVar) {
        this.alq.add(bVar);
    }

    /* JADX INFO: renamed from: b */
    public final void m64686b(b bVar) {
        this.alq.remove(bVar);
    }

    /* JADX INFO: renamed from: wH */
    public final void m64687wH() {
        if (this.alq.size() == 0) {
            return;
        }
        Iterator<b> it = this.alq.iterator();
        while (it.hasNext()) {
            it.next().onPageClose();
        }
    }
}
