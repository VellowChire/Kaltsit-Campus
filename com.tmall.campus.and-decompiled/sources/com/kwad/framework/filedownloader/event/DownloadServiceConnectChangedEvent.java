package com.kwad.framework.filedownloader.event;

/* JADX INFO: loaded from: classes5.dex */
public final class DownloadServiceConnectChangedEvent extends AbstractC14286b {
    private final ConnectStatus aCn;
    private final Class<?> aCo;

    public enum ConnectStatus {
        connected,
        disconnected,
        lost
    }

    public DownloadServiceConnectChangedEvent(ConnectStatus connectStatus, Class<?> cls) {
        super("event.service.connect.changed");
        this.aCn = connectStatus;
        this.aCo = cls;
    }

    /* JADX INFO: renamed from: CF */
    public final ConnectStatus m65850CF() {
        return this.aCn;
    }
}
