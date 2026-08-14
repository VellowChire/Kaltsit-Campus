package com.kwad.components.p890ad.draw.presenter.p906c;

import androidx.annotation.Nullable;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.p890ad.draw.p902b.C13069a;
import com.kwad.components.p890ad.draw.p902b.C13070b;
import com.kwad.components.p890ad.draw.view.playend.DrawVideoTailFrame;
import com.kwad.components.p890ad.p932l.C13221b;
import com.kwad.sdk.C14385R;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.presenter.c.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13081a extends C13069a {

    /* JADX INFO: renamed from: dW */
    @Nullable
    private C13221b f55197dW;

    /* JADX INFO: renamed from: fs */
    private DrawVideoTailFrame f55198fs;
    private InterfaceC14011l mVideoPlayStateListener = new C14012m() { // from class: com.kwad.components.ad.draw.presenter.c.a.1
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayCompleted() {
            super.onMediaPlayCompleted();
            if (C13081a.this.f55197dW == null || !C13081a.this.f55197dW.m60605bc()) {
                C13081a.this.m59387bt();
            } else {
                C13081a.this.f55198fs.setVisibility(8);
            }
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f55198fs = (DrawVideoTailFrame) findViewById(C14385R.id.ksad_video_tail_frame);
    }

    @Override // com.kwad.components.p890ad.draw.p902b.C13069a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13070b c13070b = this.f55094dQ;
        this.f55197dW = c13070b.f55101dW;
        this.f55198fs.m59525n(c13070b.mAdTemplate);
        this.f55198fs.setAdBaseFrameLayout(this.f55094dQ.mRootContainer);
        this.f55198fs.setApkDownloadHelper(this.f55094dQ.mApkDownloadHelper);
        this.f55198fs.setVisibility(8);
        this.f55198fs.setAdInteractionListener(this.f55094dQ.f55095dB);
        this.f55094dQ.f55097dS.mo60550b(this.mVideoPlayStateListener);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f55094dQ.f55097dS.mo60549a(this.mVideoPlayStateListener);
        this.f55198fs.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bt */
    public void m59387bt() {
        this.f55198fs.m59524cc();
        this.f55198fs.setVisibility(0);
    }
}
