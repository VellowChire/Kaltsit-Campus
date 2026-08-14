package com.kwad.components.core.video.p1038a;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.video.C14009j;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15621i;

/* JADX INFO: renamed from: com.kwad.components.core.video.a.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13999d extends AbstractC13996a {

    /* JADX INFO: renamed from: CC */
    private String f59406CC;
    private long anW;
    private long anX;
    private long anY;
    private String anZ;
    private boolean aoa;
    private boolean aob;
    private boolean aoc;
    private long aod;
    private long aoe;
    private long aof;
    private long aog;
    private int aoh;
    private boolean aoi;
    private AdTemplate mAdTemplate;
    private int mMediaPlayerType;

    /* JADX INFO: renamed from: yn */
    private C14009j f59407yn;

    /* JADX INFO: renamed from: com.kwad.components.core.video.a.d$a */
    @KsJson
    public static class a extends AbstractC14472a {
        public String aon;
        public int aoo;
        public long authorId;
        public int code;
        public long creativeId;
        public long llsid;
        public String msg;
        public String videoUrl;
    }

    private C13999d(@NonNull AdTemplate adTemplate, int i, boolean z) {
        this.aoa = false;
        this.aob = false;
        this.aoc = false;
        this.mMediaPlayerType = 0;
        this.aoi = false;
        try {
            AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
            this.mAdTemplate = adTemplate;
            this.f59406CC = C15132a.m68775M(adInfoM69168eO);
            this.anW = C15136e.m69165eL(adTemplate);
            this.anX = C15136e.m69178eY(adTemplate);
            this.anY = C15132a.m68949cw(adInfoM69168eO);
            this.anZ = C15132a.m68945cs(adInfoM69168eO);
            this.aoh = C15136e.m69162eI(adTemplate);
            this.mMediaPlayerType = i;
            this.aoi = z;
            this.f59407yn = new C14009j();
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }

    private C13999d(String str, int i) {
        this.aoa = false;
        this.aob = false;
        this.aoc = false;
        this.aoi = false;
        this.f59406CC = str;
        this.mMediaPlayerType = i;
        this.f59407yn = new C14009j();
    }

    @Override // com.kwad.components.core.video.p1038a.InterfaceC13998c
    public final void onStart() {
        if (this.aoa) {
            return;
        }
        this.aod = SystemClock.elapsedRealtime();
        this.aoa = true;
    }

    @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
    public final void onMediaPlayStart() {
        super.onMediaPlayStart();
        if (this.aob) {
            return;
        }
        this.aoe = SystemClock.elapsedRealtime();
        this.aob = true;
    }

    @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
    public final void onMediaPlaying() {
        super.onMediaPlaying();
        mo64810qZ();
        this.f59407yn.m64907xR();
    }

    @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
    public final void onMediaPlayPaused() {
        super.onMediaPlayPaused();
        this.f59407yn.m64907xR();
    }

    @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
    public final void onMediaPlayError(int i, int i2) {
        super.onMediaPlayError(i, i2);
        this.f59407yn.m64907xR();
        m64815b(false, i, i2);
    }

    @Override // com.kwad.components.core.video.p1038a.InterfaceC13998c
    public final void onRelease() {
        m64815b(true, 0, 0);
    }

    @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14011l
    public final void onVideoPlayBufferingPlaying() {
        super.onVideoPlayBufferingPlaying();
        this.f59407yn.m64906xQ();
    }

    @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14011l
    public final void onVideoPlayBufferingPaused() {
        super.onVideoPlayBufferingPaused();
        this.f59407yn.m64906xQ();
    }

    @Override // com.kwad.components.core.video.p1038a.AbstractC13996a
    /* JADX INFO: renamed from: qZ */
    public final void mo64810qZ() {
        if (this.aoc) {
            return;
        }
        this.aof = SystemClock.elapsedRealtime();
        this.aoc = true;
    }

    @Override // com.kwad.components.core.video.p1038a.InterfaceC13998c
    public final void onReset() {
        m64815b(false, 0, 0);
    }

    private void reset() {
        this.f59407yn.reset();
        this.aod = 0L;
        this.aoe = 0L;
        this.aog = 0L;
        this.aof = 0L;
        this.aoa = false;
        this.aob = false;
        this.aoc = false;
    }

    /* JADX INFO: renamed from: a */
    private void m64814a(final boolean z, final int i, final int i2) {
        final b bVarClone = m64817xX().clone();
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.video.a.d.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (!z) {
                    C14471c.m66825u(C13999d.this.m64816r(i, i2));
                } else {
                    C14471c.m66824t(bVarClone);
                }
            }
        });
    }

    /* JADX INFO: renamed from: b */
    private void m64815b(boolean z, int i, int i2) {
        if (this.aoc) {
            this.f59407yn.m64907xR();
            this.aog = SystemClock.elapsedRealtime();
            m64814a(z, i, i2);
            reset();
        }
    }

    /* JADX INFO: renamed from: xX */
    private b m64817xX() {
        b bVar = new b();
        long j = this.aoe;
        long j2 = this.aod;
        bVar.aop = j - j2;
        bVar.aoq = this.aof - j2;
        bVar.aor = this.f59407yn.m64909xT().m64912xW();
        bVar.videoDuration = this.aog - this.aod;
        bVar.anU = this.f59407yn.m64909xT().m64911xV();
        bVar.videoUrl = this.f59406CC;
        bVar.llsid = this.anW;
        bVar.creativeId = this.anX;
        bVar.authorId = this.anY;
        bVar.aon = this.anZ;
        bVar.adStyle = this.aoh;
        bVar.aoo = this.mMediaPlayerType;
        bVar.setAdTemplate(this.mAdTemplate);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public a m64816r(int i, int i2) {
        a aVar = new a();
        aVar.code = i;
        aVar.msg = String.valueOf(i2);
        aVar.videoUrl = this.f59406CC;
        aVar.llsid = this.anW;
        aVar.creativeId = this.anX;
        aVar.authorId = this.anY;
        aVar.aon = this.anZ;
        aVar.aoo = this.mMediaPlayerType;
        aVar.setAdTemplate(this.mAdTemplate);
        return aVar;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.video.a.d$b */
    @KsJson
    public static class b extends AbstractC14472a implements Cloneable {
        public int adStyle;
        public int anU;
        public String aon;
        public int aoo;
        public long aop;
        public long aoq;
        public long aor;
        public long authorId;
        public long creativeId;
        public long llsid;
        public long videoDuration;
        public String videoUrl;

        /* JADX INFO: renamed from: xY, reason: merged with bridge method [inline-methods] */
        public final b clone() {
            try {
                return (b) super.clone();
            } catch (CloneNotSupportedException unused) {
                return new b();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC13996a m64811a(@NonNull AdTemplate adTemplate, int i, boolean z) {
        return C14969e.m68210a(C14967c.aPL) ? new C13999d(adTemplate, i, false) : new C13997b();
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC13996a m64812a(AdTemplate adTemplate, AdTemplate adTemplate2, String str, int i, boolean z) {
        if (!C14969e.m68210a(C14967c.aPL)) {
            return new C13997b();
        }
        if (adTemplate != null) {
            return new C13999d(adTemplate, i, z);
        }
        if (adTemplate2 == null) {
            return new C13999d(str, i);
        }
        return new C13999d(adTemplate2, i, z);
    }
}
