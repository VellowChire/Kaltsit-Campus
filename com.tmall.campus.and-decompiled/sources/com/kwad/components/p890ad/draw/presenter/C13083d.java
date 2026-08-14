package com.kwad.components.p890ad.draw.presenter;

import android.widget.TextView;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.p890ad.draw.p902b.C13069a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.utils.C15562aq;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.presenter.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13083d extends C13069a {

    /* JADX INFO: renamed from: ep */
    private TextView f55204ep;
    private InterfaceC14011l mVideoPlayStateListener = new C14012m() { // from class: com.kwad.components.ad.draw.presenter.d.1
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayStart() {
            C13083d.this.f55204ep.setVisibility(8);
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlaying() {
            C13083d.this.f55204ep.setVisibility(8);
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayError(int i, int i2) {
            C13083d.this.f55204ep.setVisibility(0);
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f55204ep = (TextView) findViewById(C14385R.id.ksad_video_fail_tip);
    }

    @Override // com.kwad.components.p890ad.draw.p902b.C13069a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        if (!C15562aq.isNetworkConnected(getContext())) {
            this.f55204ep.setVisibility(0);
        } else {
            this.f55204ep.setVisibility(8);
        }
        this.f55094dQ.f55097dS.mo60550b(this.mVideoPlayStateListener);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f55094dQ.f55097dS.mo60549a(this.mVideoPlayStateListener);
    }
}
