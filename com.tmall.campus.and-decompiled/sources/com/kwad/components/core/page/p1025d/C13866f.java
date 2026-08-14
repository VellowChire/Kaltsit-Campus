package com.kwad.components.core.page.p1025d;

import android.app.Activity;
import com.kwad.components.core.page.p1027e.C13869a;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.InterfaceC14011l;

/* JADX INFO: renamed from: com.kwad.components.core.page.d.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13866f extends AbstractC13864d {
    private C13869a mPlayModule;
    private InterfaceC14011l mVideoPlayStateListener = new C14012m() { // from class: com.kwad.components.core.page.d.f.1
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayCompleted() {
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayStart() {
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayError(int i, int i2) {
            Activity activity = C13866f.this.adT.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    };

    @Override // com.kwad.components.core.page.p1025d.AbstractC13864d, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13869a c13869a = this.adT.mPlayModule;
        this.mPlayModule = c13869a;
        c13869a.m64307a(this.mVideoPlayStateListener);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.mPlayModule.m64308b(this.mVideoPlayStateListener);
    }
}
