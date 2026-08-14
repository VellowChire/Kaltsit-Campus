package com.kwad.framework.filedownloader;

import com.kwad.framework.filedownloader.event.AbstractC14286b;
import com.kwad.framework.filedownloader.event.AbstractC14287c;
import com.kwad.framework.filedownloader.event.DownloadServiceConnectChangedEvent;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.e */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC14282e extends AbstractC14287c {
    private DownloadServiceConnectChangedEvent.ConnectStatus azG;

    /* JADX INFO: renamed from: Bi */
    public abstract void mo65844Bi();

    /* JADX INFO: renamed from: Bj */
    public abstract void mo65845Bj();

    @Override // com.kwad.framework.filedownloader.event.AbstractC14287c
    /* JADX INFO: renamed from: a */
    public final boolean mo65847a(AbstractC14286b abstractC14286b) {
        if (!(abstractC14286b instanceof DownloadServiceConnectChangedEvent)) {
            return false;
        }
        DownloadServiceConnectChangedEvent.ConnectStatus connectStatusM65850CF = ((DownloadServiceConnectChangedEvent) abstractC14286b).m65850CF();
        this.azG = connectStatusM65850CF;
        if (connectStatusM65850CF == DownloadServiceConnectChangedEvent.ConnectStatus.connected) {
            mo65844Bi();
            return false;
        }
        mo65845Bj();
        return false;
    }

    /* JADX INFO: renamed from: Bk */
    public final DownloadServiceConnectChangedEvent.ConnectStatus m65846Bk() {
        return this.azG;
    }
}
