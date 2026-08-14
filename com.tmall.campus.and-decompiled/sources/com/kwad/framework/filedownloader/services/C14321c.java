package com.kwad.framework.filedownloader.services;

import com.kwad.framework.filedownloader.p1063a.C14254a;
import com.kwad.framework.filedownloader.p1063a.C14256c;
import com.kwad.framework.filedownloader.p1064b.C14263c;
import com.kwad.framework.filedownloader.p1064b.InterfaceC14261a;
import com.kwad.framework.filedownloader.p1067e.C14284b;
import com.kwad.framework.filedownloader.p1068f.C14291c;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import com.kwad.framework.filedownloader.p1068f.C14293e;
import com.kwad.framework.filedownloader.p1068f.C14294f;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.services.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14321c {
    private final b aCV;

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.services.c$a */
    public interface a {
        /* JADX INFO: renamed from: Cg */
        C14291c.b mo66040Cg();
    }

    public C14321c() {
        this.aCV = null;
    }

    public C14321c(b bVar) {
        this.aCV = bVar;
    }

    /* JADX INFO: renamed from: Cd */
    public final int m66034Cd() {
        b bVar = this.aCV;
        if (bVar == null) {
            return m66030Dj();
        }
        Integer num = bVar.aCX;
        if (num != null) {
            if (C14292d.aDr) {
                C14292d.m65880c(this, "initial FileDownloader manager with the customize maxNetworkThreadCount: %d", num);
            }
            return C14293e.m65885dd(num.intValue());
        }
        return m66030Dj();
    }

    /* JADX INFO: renamed from: Dd */
    public final InterfaceC14261a m66035Dd() {
        C14291c.c cVar;
        b bVar = this.aCV;
        if (bVar == null || (cVar = bVar.aCW) == null) {
            return new C14263c();
        }
        InterfaceC14261a interfaceC14261aM65872Dy = cVar.m65872Dy();
        return interfaceC14261aM65872Dy != null ? interfaceC14261aM65872Dy : new C14263c();
    }

    /* JADX INFO: renamed from: De */
    public final C14291c.e m66036De() {
        b bVar = this.aCV;
        if (bVar == null) {
            return m66031Dk();
        }
        C14291c.e eVar = bVar.aCY;
        if (eVar != null) {
            if (C14292d.aDr) {
                C14292d.m65880c(this, "initial FileDownloader manager with the customize output stream: %s", eVar);
            }
            return eVar;
        }
        return m66031Dk();
    }

    /* JADX INFO: renamed from: Df */
    public final C14291c.b m66037Df() {
        C14291c.b bVarMo66040Cg;
        b bVar = this.aCV;
        if (bVar == null) {
            return m66032Dl();
        }
        a aVar = bVar.aDa;
        return (aVar == null || (bVarMo66040Cg = aVar.mo66040Cg()) == null) ? m66032Dl() : bVarMo66040Cg;
    }

    /* JADX INFO: renamed from: Dg */
    public final C14291c.a m66038Dg() {
        b bVar = this.aCV;
        if (bVar == null) {
            return m66033Dm();
        }
        C14291c.a aVar = bVar.aDb;
        if (aVar != null) {
            if (C14292d.aDr) {
                C14292d.m65880c(this, "initial FileDownloader manager with the customize connection count adapter: %s", aVar);
            }
            return aVar;
        }
        return m66033Dm();
    }

    /* JADX INFO: renamed from: Dh */
    public final C14291c.d m66039Dh() {
        b bVar = this.aCV;
        if (bVar == null) {
            return m66029Di();
        }
        C14291c.d dVar = bVar.aDc;
        if (dVar != null) {
            if (C14292d.aDr) {
                C14292d.m65880c(this, "initial FileDownloader manager with the customize id generator: %s", dVar);
            }
            return dVar;
        }
        return m66029Di();
    }

    /* JADX INFO: renamed from: Di */
    private static C14291c.d m66029Di() {
        return new C14320b();
    }

    /* JADX INFO: renamed from: Dj */
    private static int m66030Dj() {
        return C14293e.m65884Dz().aDw;
    }

    /* JADX INFO: renamed from: Dk */
    private static C14291c.e m66031Dk() {
        return new C14284b.a();
    }

    /* JADX INFO: renamed from: Dl */
    private static C14291c.b m66032Dl() {
        return new C14256c.b();
    }

    /* JADX INFO: renamed from: Dm */
    private static C14291c.a m66033Dm() {
        return new C14254a();
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.services.c$b */
    public static class b {
        C14291c.c aCW;
        Integer aCX;
        C14291c.e aCY;
        C14291c.b aCZ;
        a aDa;
        C14291c.a aDb;
        C14291c.d aDc;

        /* JADX INFO: renamed from: cZ */
        public final b m66043cZ(int i) {
            this.aCX = Integer.MAX_VALUE;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final b m66041a(C14291c.b bVar) {
            this.aCZ = bVar;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final b m66042a(a aVar) {
            this.aDa = aVar;
            return this;
        }

        public final String toString() {
            return C14294f.m65906c("component: database[%s], maxNetworkCount[%s], outputStream[%s], connection[%s], connectionCountAdapter[%s]", this.aCW, this.aCX, this.aCY, this.aCZ, this.aDb);
        }
    }
}
