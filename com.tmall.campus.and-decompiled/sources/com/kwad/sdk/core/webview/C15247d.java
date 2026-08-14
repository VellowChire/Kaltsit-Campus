package com.kwad.sdk.core.webview;

import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14553a;
import com.kwad.sdk.core.track.AdTrackLog;
import com.kwad.sdk.core.webview.p1133a.C15228c;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15247d {
    private long bch;
    private long bci;
    private boolean bcj;
    private boolean bck;

    /* JADX INFO: renamed from: a */
    public final void m69574a(C15228c.a aVar) {
        if (aVar != null) {
            C14553a c14553aM69498qa = aVar.m69498qa();
            C14543a.a aVar2 = new C14543a.a();
            aVar2.m67057a(aVar.getAdTemplate(), null, null, null);
            AdTrackLog adTrackLog = aVar2.aLF;
            if (adTrackLog != null) {
                adTrackLog.setKsUaPattern(aVar.m69477PF());
                aVar2.aLF.setUnionMark(aVar.m69478PG());
            }
            c14553aM69498qa.m67206a(aVar2);
            C14552c.m67128a(aVar.getAdTemplate(), c14553aM69498qa);
        }
        if (aVar != null) {
            this.bch = System.currentTimeMillis();
            this.bci = System.currentTimeMillis();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m69575b(C15228c.a aVar) {
        if (aVar != null) {
            C14552c.m67184l(aVar.getAdTemplate(), System.currentTimeMillis() - this.bch);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m69576c(C15228c.a aVar) {
        if (aVar == null || this.bcj) {
            return;
        }
        this.bcj = true;
        long jCurrentTimeMillis = 0;
        if (this.bch > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.bch;
            this.bch = -1L;
        }
        C14552c.m67129a(aVar.getAdTemplate(), aVar.m69498qa(), jCurrentTimeMillis);
    }

    /* JADX INFO: renamed from: d */
    public static void m69573d(C15228c.a aVar) {
        if (aVar != null) {
            C14552c.m67140b(aVar.getAdTemplate(), aVar.m69498qa());
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m69577e(C15228c.a aVar) {
        if (aVar == null || this.bck) {
            return;
        }
        this.bck = true;
        long jCurrentTimeMillis = 0;
        if (this.bci > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.bci;
            this.bci = -1L;
        }
        C14552c.m67141b(aVar.getAdTemplate(), aVar.m69498qa(), jCurrentTimeMillis);
    }
}
