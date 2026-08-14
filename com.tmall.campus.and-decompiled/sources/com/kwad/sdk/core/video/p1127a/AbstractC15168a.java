package com.kwad.sdk.core.video.p1127a;

import android.media.TimedText;
import com.kwad.sdk.core.video.p1127a.InterfaceC15171c;
import com.kwad.sdk.core.video.p1127a.p1128a.C15169a;

/* JADX INFO: renamed from: com.kwad.sdk.core.video.a.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15168a implements InterfaceC15171c {
    private InterfaceC15171c.f aZg;
    private InterfaceC15171c.g aZh;
    private InterfaceC15171c.h aZi;
    private InterfaceC15171c.e amN;
    private InterfaceC15171c.i amO;
    private InterfaceC15171c.b amP;
    private InterfaceC15171c.c amQ;
    private InterfaceC15171c.d amR;
    private InterfaceC15171c.a amS;

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    /* JADX INFO: renamed from: a */
    public final void mo69265a(InterfaceC15171c.f fVar) {
        this.aZg = fVar;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    /* JADX INFO: renamed from: b */
    public final void mo69270b(InterfaceC15171c.e eVar) {
        this.amN = eVar;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    /* JADX INFO: renamed from: a */
    public final void mo69263a(InterfaceC15171c.b bVar) {
        this.amP = bVar;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    /* JADX INFO: renamed from: a */
    public final void mo69262a(InterfaceC15171c.a aVar) {
        this.amS = aVar;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    /* JADX INFO: renamed from: a */
    public final void mo69266a(InterfaceC15171c.g gVar) {
        this.aZh = gVar;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    /* JADX INFO: renamed from: a */
    public final void mo69268a(InterfaceC15171c.i iVar) {
        this.amO = iVar;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    /* JADX INFO: renamed from: a */
    public final void mo69264a(InterfaceC15171c.c cVar) {
        this.amQ = cVar;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    /* JADX INFO: renamed from: c */
    public final void mo69271c(InterfaceC15171c.d dVar) {
        this.amR = dVar;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    /* JADX INFO: renamed from: a */
    public final void mo69267a(InterfaceC15171c.h hVar) {
        this.aZi = hVar;
    }

    public final void resetListeners() {
        this.aZg = null;
        this.amN = null;
        this.amS = null;
        this.amP = null;
        this.aZh = null;
        this.amO = null;
        this.amQ = null;
        this.amR = null;
        this.aZi = null;
    }

    /* JADX INFO: renamed from: OF */
    public final void m69261OF() {
        InterfaceC15171c.f fVar = this.aZg;
        if (fVar != null) {
            fVar.mo64869xt();
        }
    }

    public final void notifyOnPrepared() {
        InterfaceC15171c.e eVar = this.amN;
        if (eVar != null) {
            eVar.mo59298a(this);
        }
    }

    public final void notifyOnCompletion() {
        InterfaceC15171c.b bVar = this.amP;
        if (bVar != null) {
            bVar.mo64067tK();
        }
    }

    public final void notifyOnBufferingUpdate(int i) {
        InterfaceC15171c.a aVar = this.amS;
        if (aVar != null) {
            aVar.mo64068br(i);
        }
    }

    public final void notifyOnSeekComplete() {
        InterfaceC15171c.g gVar = this.aZh;
        if (gVar != null) {
            gVar.mo64069tL();
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m69260D(int i, int i2) {
        InterfaceC15171c.i iVar = this.amO;
        if (iVar != null) {
            iVar.mo64070n(i, i2);
        }
    }

    public final boolean notifyOnError(int i, int i2) {
        C15169a.m69272fs("videoPlayError");
        InterfaceC15171c.c cVar = this.amQ;
        return cVar != null && cVar.mo64071o(i, i2);
    }

    public final boolean notifyOnInfo(int i, int i2) {
        InterfaceC15171c.d dVar = this.amR;
        return dVar != null && dVar.mo64048m(i, i2);
    }

    /* JADX INFO: renamed from: b */
    public final void m69269b(TimedText timedText) {
        InterfaceC15171c.h hVar = this.aZi;
        if (hVar != null) {
            hVar.mo64066a(timedText);
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m69259o(float f) {
        if (f == 0.0f) {
            C15169a.m69272fs("autoMute");
        } else {
            C15169a.m69272fs("autoVoice");
        }
    }
}
