package com.kwad.sdk.core.webview.p1134b.p1136b;

import androidx.annotation.NonNull;
import com.kwad.framework.filedownloader.C14301m;
import com.kwad.framework.filedownloader.C14317r;
import com.kwad.framework.filedownloader.InterfaceC14253a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.webview.p1134b.p1137c.C15237b;
import com.kwad.sdk.p1152h.p1153a.C15351b;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.b.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15234a {

    /* JADX INFO: renamed from: com.kwad.sdk.core.webview.b.b.a$a */
    public interface a {
        /* JADX INFO: renamed from: c */
        void mo69532c(C15351b c15351b);

        /* JADX INFO: renamed from: d */
        void mo69533d(C15351b c15351b);

        /* JADX INFO: renamed from: e */
        void mo69534e(C15351b c15351b);
    }

    /* JADX INFO: renamed from: a */
    public static void m69545a(final C15351b c15351b, @NonNull final a aVar) {
        C14994c.m68247d("HybridDownloader", "reportHybrid: download+++url " + c15351b.packageUrl);
        aVar.mo69532c(c15351b);
        c15351b.m69946aV(System.currentTimeMillis());
        C15237b.m69558a(c15351b, 1);
        C14317r.m66018aX(C15668m.m71585Yb());
        C14317r.m66014BG();
        C14317r.m66019bV(c15351b.packageUrl).mo65589i(c15351b).mo65582bT(c15351b.bgI).mo65585bt(true).mo65581a(new C14301m() { // from class: com.kwad.sdk.core.webview.b.b.a.1
            @Override // com.kwad.framework.filedownloader.C14301m, com.kwad.framework.filedownloader.AbstractC14297i
            /* JADX INFO: renamed from: b */
            public final void mo64034b(InterfaceC14253a interfaceC14253a) {
                super.mo64034b(interfaceC14253a);
                if (interfaceC14253a.mo65569AH() == -3) {
                    aVar.mo69533d(c15351b);
                    return;
                }
                aVar.mo69534e(c15351b);
                C15237b.m69559a(c15351b, 0, 1, "task.getStatus()=" + ((int) interfaceC14253a.mo65569AH()));
            }

            @Override // com.kwad.framework.filedownloader.C14301m, com.kwad.framework.filedownloader.AbstractC14297i
            /* JADX INFO: renamed from: a */
            public final void mo64033a(InterfaceC14253a interfaceC14253a, Throwable th) {
                super.mo64033a(interfaceC14253a, th);
                C15237b.m69559a(c15351b, 0, 1, th.getMessage());
                aVar.mo69534e((C15351b) interfaceC14253a.getTag());
            }
        }).start();
    }
}
