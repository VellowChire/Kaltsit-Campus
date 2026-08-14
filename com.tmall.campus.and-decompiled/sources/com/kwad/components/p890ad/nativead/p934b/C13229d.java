package com.kwad.components.p890ad.nativead.p934b;

import android.view.View;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.p890ad.nativead.p933a.C13223a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.utils.C15562aq;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.b.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13229d extends C13223a {

    /* JADX INFO: renamed from: qk */
    private View f56262qk;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f56262qk = findViewById(C14385R.id.ksad_video_network_unavailable);
    }

    @Override // com.kwad.components.p890ad.nativead.p933a.C13223a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        if (C15562aq.isNetworkConnected(this.f56262qk.getContext())) {
            this.f56262qk.setVisibility(8);
            return;
        }
        this.f56262qk.setVisibility(0);
        C14012m c14012m = new C14012m() { // from class: com.kwad.components.ad.nativead.b.d.1
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayStart() {
                super.onMediaPlayStart();
                C13229d.this.m60654fH();
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlaying() {
                super.onMediaPlaying();
                C13229d.this.m60654fH();
            }
        };
        this.mVideoPlayStateListener = c14012m;
        this.f56229pW.f56232pX.mo60550b((InterfaceC14011l) c14012m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fH */
    public void m60654fH() {
        if (this.f56262qk.getVisibility() != 0) {
            return;
        }
        this.f56262qk.setVisibility(8);
    }
}
