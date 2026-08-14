package com.kwad.components.p890ad.nativead.p934b;

import android.widget.ProgressBar;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.p890ad.nativead.p933a.C13223a;
import com.kwad.sdk.C14385R;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.b.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C13236k extends C13223a {

    /* JADX INFO: renamed from: qA */
    private ProgressBar f56291qA;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f56291qA = (ProgressBar) findViewById(C14385R.id.ksad_video_progress);
    }

    @Override // com.kwad.components.p890ad.nativead.p933a.C13223a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f56291qA.setProgress(0);
        this.f56291qA.setVisibility(8);
        C14012m c14012m = new C14012m() { // from class: com.kwad.components.ad.nativead.b.k.1
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayProgress(long j, long j2) {
                C13236k.this.m60697ae(j != 0 ? (int) ((j2 * 100.0f) / j) : 0);
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayCompleted() {
                C13236k.this.m60698fP();
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayError(int i, int i2) {
                C13236k.this.m60698fP();
            }
        };
        this.mVideoPlayStateListener = c14012m;
        this.f56229pW.f56232pX.mo60550b((InterfaceC14011l) c14012m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ae */
    public void m60697ae(int i) {
        this.f56291qA.setProgress(i);
        if (this.f56291qA.getVisibility() == 0) {
            return;
        }
        this.f56291qA.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fP */
    public void m60698fP() {
        if (this.f56291qA.getVisibility() != 0) {
            return;
        }
        this.f56291qA.setVisibility(8);
    }
}
