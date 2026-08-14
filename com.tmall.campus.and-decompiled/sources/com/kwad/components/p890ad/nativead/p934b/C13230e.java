package com.kwad.components.p890ad.nativead.p934b;

import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.p890ad.nativead.p933a.C13223a;
import com.kwad.sdk.api.KsNativeAd;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.b.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13230e extends C13223a {

    /* JADX INFO: renamed from: eU */
    private boolean f56264eU = false;

    /* JADX INFO: renamed from: pv */
    private KsNativeAd.VideoPlayListener f56265pv;

    @Override // com.kwad.components.p890ad.nativead.p933a.C13223a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f56265pv = this.f56229pW.f56233pv;
        C14012m c14012m = new C14012m() { // from class: com.kwad.components.ad.nativead.b.e.1
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayStart() {
                if (C13230e.this.f56265pv != null) {
                    C13230e.this.f56265pv.onVideoPlayStart();
                }
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayError(int i, int i2) {
                if (C13230e.this.f56265pv != null) {
                    C13230e.this.f56265pv.onVideoPlayError(i, i2);
                }
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayCompleted() {
                if (C13230e.this.f56265pv != null) {
                    C13230e.this.f56265pv.onVideoPlayComplete();
                }
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPrepared() {
                super.onMediaPrepared();
                if (C13230e.this.f56265pv != null) {
                    try {
                        C13230e.this.f56265pv.onVideoPlayReady();
                    } catch (Throwable th) {
                        C14994c.printStackTraceOnly(th);
                    }
                }
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlaying() {
                super.onMediaPlaying();
                if (C13230e.this.f56264eU) {
                    C13230e.this.f56264eU = false;
                    if (C13230e.this.f56265pv != null) {
                        try {
                            C13230e.this.f56265pv.onVideoPlayResume();
                        } catch (Throwable th) {
                            C14994c.printStackTraceOnly(th);
                        }
                    }
                }
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayPaused() {
                super.onMediaPlayPaused();
                if (C13230e.this.f56265pv != null) {
                    try {
                        C13230e.this.f56265pv.onVideoPlayPause();
                    } catch (Throwable th) {
                        C14994c.printStackTraceOnly(th);
                    }
                }
                C13230e.this.f56264eU = true;
            }
        };
        this.mVideoPlayStateListener = c14012m;
        this.f56229pW.f56232pX.mo60550b((InterfaceC14011l) c14012m);
    }

    @Override // com.kwad.components.p890ad.nativead.p933a.C13223a, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
    }
}
