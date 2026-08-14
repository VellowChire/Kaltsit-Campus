package com.kwad.components.core.p1003l;

import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.components.core.l.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13767a {
    private CopyOnWriteArrayList<b> abc = new CopyOnWriteArrayList<>();
    private volatile boolean abd;

    /* JADX INFO: renamed from: com.kwad.components.core.l.a$c */
    public interface c {
        /* JADX INFO: renamed from: bL */
        void mo59447bL();
    }

    /* JADX INFO: renamed from: com.kwad.components.core.l.a$a */
    public static final class a {
        private static final C13767a abe = new C13767a();
    }

    /* JADX INFO: renamed from: tm */
    public static C13767a m63956tm() {
        return a.abe;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.l.a$b */
    public static class b {
        private final c abf;
        public boolean abg;

        public b(c cVar) {
            this.abf = cVar;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m63957a(b bVar) {
        if (this.abc.contains(bVar)) {
            return;
        }
        if (!this.abd) {
            this.abd = true;
            bVar.abg = true;
        }
        this.abc.add(bVar);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m63955b(b bVar) {
        if (bVar == null) {
            return true;
        }
        return bVar.abg;
    }

    /* JADX INFO: renamed from: c */
    public final void m63958c(b bVar) {
        if (bVar == null) {
            return;
        }
        if (bVar.abg) {
            bVar.abg = false;
            this.abd = false;
        }
        this.abc.remove(bVar);
        if (this.abc.size() == 0 || this.abd) {
            return;
        }
        this.abc.get(0).abg = true;
        this.abd = true;
        this.abc.get(0).abf.mo59447bL();
    }
}
