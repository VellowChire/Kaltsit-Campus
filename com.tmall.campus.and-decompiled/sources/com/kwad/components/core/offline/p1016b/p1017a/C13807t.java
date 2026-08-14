package com.kwad.components.core.offline.p1016b.p1017a;

import com.kwad.components.offline.api.core.downloader.DownloadListener;
import com.kwad.components.offline.api.core.downloader.ResourceDownloader;
import com.kwad.framework.filedownloader.AbstractC14297i;
import com.kwad.framework.filedownloader.C14317r;
import com.kwad.framework.filedownloader.InterfaceC14253a;
import com.kwad.sdk.core.p1107d.C14994c;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.a.t */
/* JADX INFO: loaded from: classes5.dex */
public final class C13807t implements ResourceDownloader {
    @Override // com.kwad.components.offline.api.core.downloader.ResourceDownloader
    public final void startImmediately(int i) {
    }

    public C13807t() {
        C14994c.m68247d("UnionDownloader", "new UnionDownloader() instance: " + hashCode());
    }

    @Override // com.kwad.components.offline.api.core.downloader.ResourceDownloader
    public final int download(List<String> list, String str, String str2, final DownloadListener downloadListener, boolean z, boolean z2) {
        String str3 = str + "/" + str2;
        String str4 = list.get(0);
        C14994c.m68247d("UnionDownloader", "[" + hashCode() + " download: " + str3 + ", targetUrl: " + str4);
        C14317r.m66014BG();
        InterfaceC14253a interfaceC14253aM66019bV = C14317r.m66019bV(str4);
        interfaceC14253aM66019bV.mo65582bT(str3);
        interfaceC14253aM66019bV.mo65585bt(z2);
        interfaceC14253aM66019bV.mo65581a(new AbstractC14297i() { // from class: com.kwad.components.core.offline.b.a.t.1
            @Override // com.kwad.framework.filedownloader.AbstractC14297i
            /* JADX INFO: renamed from: c */
            public final void mo64037c(InterfaceC14253a interfaceC14253a, int i, int i2) {
            }

            @Override // com.kwad.framework.filedownloader.AbstractC14297i
            /* JADX INFO: renamed from: a */
            public final void mo64031a(InterfaceC14253a interfaceC14253a) {
                super.mo64031a(interfaceC14253a);
                C14994c.m68247d("UnionDownloader", "download started:" + interfaceC14253a.getId());
                DownloadListener downloadListener2 = downloadListener;
                if (downloadListener2 != null) {
                    downloadListener2.onStart(interfaceC14253a.getId());
                }
            }

            @Override // com.kwad.framework.filedownloader.AbstractC14297i
            /* JADX INFO: renamed from: a */
            public final void mo64032a(InterfaceC14253a interfaceC14253a, int i, int i2) {
                C14994c.m68247d("UnionDownloader", "download pending:" + interfaceC14253a.getId());
            }

            @Override // com.kwad.framework.filedownloader.AbstractC14297i
            /* JADX INFO: renamed from: b */
            public final void mo64035b(InterfaceC14253a interfaceC14253a, int i, int i2) {
                C14994c.m68247d("UnionDownloader", "download progress:" + interfaceC14253a.getId() + ", soFarBytes: " + interfaceC14253a.mo65565AD() + ", totalBytes: " + interfaceC14253a.mo65567AF());
                DownloadListener downloadListener2 = downloadListener;
                if (downloadListener2 != null) {
                    downloadListener2.onProgress(interfaceC14253a.getId(), interfaceC14253a.mo65565AD(), interfaceC14253a.mo65567AF());
                }
            }

            @Override // com.kwad.framework.filedownloader.AbstractC14297i
            /* JADX INFO: renamed from: b */
            public final void mo64034b(InterfaceC14253a interfaceC14253a) {
                C14994c.m68247d("UnionDownloader", "download completed:");
                DownloadListener downloadListener2 = downloadListener;
                if (downloadListener2 != null) {
                    downloadListener2.onCompleted(interfaceC14253a.getId(), interfaceC14253a.getPath(), interfaceC14253a.getFilename(), interfaceC14253a.getTargetFilePath());
                }
            }

            @Override // com.kwad.framework.filedownloader.AbstractC14297i
            /* JADX INFO: renamed from: a */
            public final void mo64033a(InterfaceC14253a interfaceC14253a, Throwable th) {
                C14994c.m68247d("UnionDownloader", "download error:" + interfaceC14253a.getId() + th.getMessage());
                C14994c.printStackTraceOnly(th);
                DownloadListener downloadListener2 = downloadListener;
                if (downloadListener2 != null) {
                    downloadListener2.onError(interfaceC14253a.getId(), th);
                }
            }

            @Override // com.kwad.framework.filedownloader.AbstractC14297i
            /* JADX INFO: renamed from: c */
            public final void mo64036c(InterfaceC14253a interfaceC14253a) {
                C14994c.m68247d("UnionDownloader", "download warn:" + interfaceC14253a.getId());
            }
        });
        interfaceC14253aM66019bV.start();
        return interfaceC14253aM66019bV.getId();
    }
}
