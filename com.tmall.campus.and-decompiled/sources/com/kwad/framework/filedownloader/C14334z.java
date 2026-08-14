package com.kwad.framework.filedownloader;

import com.kwad.framework.filedownloader.InterfaceC14253a;
import com.kwad.framework.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.kwad.framework.filedownloader.p1068f.C14291c;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.z */
/* JADX INFO: loaded from: classes5.dex */
public final class C14334z extends AbstractC14282e implements InterfaceC14330v {
    private final ArrayList<InterfaceC14253a.a> aAo = new ArrayList<>();

    @Override // com.kwad.framework.filedownloader.AbstractC14282e
    /* JADX INFO: renamed from: Bi */
    public final void mo65844Bi() {
        InterfaceC14331w interfaceC14331wM66022BJ = C14317r.m66014BG().m66022BJ();
        if (C14292d.aDr) {
            C14292d.m65880c(this, "The downloader service is connected.", new Object[0]);
        }
        synchronized (this.aAo) {
            try {
                List<InterfaceC14253a.a> list = (List) this.aAo.clone();
                this.aAo.clear();
                ArrayList arrayList = new ArrayList(interfaceC14331wM66022BJ.mo65619BN());
                for (InterfaceC14253a.a aVar : list) {
                    int iMo65593AR = aVar.mo65593AR();
                    if (interfaceC14331wM66022BJ.mo65620cz(iMo65593AR)) {
                        aVar.mo65591AP().mo65577Aw().mo65600AX();
                        if (!arrayList.contains(Integer.valueOf(iMo65593AR))) {
                            arrayList.add(Integer.valueOf(iMo65593AR));
                        }
                    } else {
                        aVar.mo65597AV();
                    }
                }
                interfaceC14331wM66022BJ.mo65621w(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.kwad.framework.filedownloader.AbstractC14282e
    /* JADX INFO: renamed from: Bj */
    public final void mo65845Bj() {
        if (m65846Bk() == DownloadServiceConnectChangedEvent.ConnectStatus.lost) {
            InterfaceC14331w interfaceC14331wM66022BJ = C14317r.m66014BG().m66022BJ();
            if (C14292d.aDr) {
                C14292d.m65880c(this, "lost the connection to the file download service, and current active task size is %d", Integer.valueOf(C14296h.m65921Bn().size()));
            }
            if (C14296h.m65921Bn().size() > 0) {
                synchronized (this.aAo) {
                    try {
                        C14296h.m65921Bn().m65929v(this.aAo);
                        Iterator<InterfaceC14253a.a> it = this.aAo.iterator();
                        while (it.hasNext()) {
                            it.next().free();
                        }
                        interfaceC14331wM66022BJ.mo65618BM();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C14317r.m66014BG().m66021BH();
                return;
            }
            return;
        }
        if (C14296h.m65921Bn().size() > 0) {
            C14292d.m65881d(this, "file download service has be unbound but the size of active tasks are not empty %d ", Integer.valueOf(C14296h.m65921Bn().size()));
        }
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14330v
    /* JADX INFO: renamed from: d */
    public final boolean mo66069d(InterfaceC14253a.a aVar) {
        return !this.aAo.isEmpty() && this.aAo.contains(aVar);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14330v
    /* JADX INFO: renamed from: e */
    public final void mo66070e(InterfaceC14253a.a aVar) {
        if (this.aAo.isEmpty()) {
            return;
        }
        synchronized (this.aAo) {
            this.aAo.remove(aVar);
        }
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14330v
    /* JADX INFO: renamed from: f */
    public final boolean mo66071f(InterfaceC14253a.a aVar) {
        C14317r.m66014BG();
        if (!C14317r.m66015BI()) {
            synchronized (this.aAo) {
                try {
                    C14317r.m66014BG();
                    if (!C14317r.m66015BI()) {
                        if (C14292d.aDr) {
                            C14292d.m65880c(this, "Waiting for connecting with the downloader service... %d", Integer.valueOf(aVar.mo65591AP().getId()));
                        }
                        C14313n.m65991By().mo65994aW(C14291c.m65867Dx());
                        if (!this.aAo.contains(aVar)) {
                            aVar.free();
                            this.aAo.add(aVar);
                        }
                        return true;
                    }
                } finally {
                }
            }
        }
        mo66070e(aVar);
        return false;
    }
}
